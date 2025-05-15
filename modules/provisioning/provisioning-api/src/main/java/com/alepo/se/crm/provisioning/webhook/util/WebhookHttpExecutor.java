package com.alepo.se.crm.provisioning.webhook.util;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookResult;
import com.alepo.se.crm.provisioning.webhook.model.WebhookDeadLetterMessage;
import com.alepo.se.crm.provisioning.webhook.service.WebhookDeadLetterService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Utility class for executing HTTP requests for webhooks.
 */
public class WebhookHttpExecutor
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookHttpExecutor.class);
    private static final int CONNECTION_TIMEOUT = 10000; // 10 seconds
    private static final int READ_TIMEOUT = 30000; // 30 seconds
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY = 2000; // 2 seconds


    /**
     * Execute an HTTP request for a webhook.
     *
     * @param url The URL to request
     * @param method The HTTP method (GET, POST, etc.)
     * @param body The request body for POST/PUT requests
     * @param headerParams The HTTP header parameters
     * @param webhook The webhook configuration
     * @return WebhookResult containing the response
     * @throws IOException If an I/O error occurs
     */
    public static WebhookResult executeHttpRequest(String url, String method, String body, List<WebhookParameter> headerParams, WebhookConfig webhook,
            WebhookDeadLetterService deadLetterService) throws IOException
    {
        WebhookResult result = new WebhookResult();
        HttpURLConnection connection = null;
        Exception lastException = null;
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++)
        {
            try
            {
                URL urlObj = new URL(url);
                connection = (HttpURLConnection) urlObj.openConnection();
                connection.setRequestMethod(method);
                connection.setConnectTimeout(CONNECTION_TIMEOUT);
                connection.setReadTimeout(READ_TIMEOUT);
                // Set headers
                if (headerParams != null)
                {
                    for (WebhookParameter param : headerParams)
                    {
                        if (param.getValue().contains("secret"))
                        {
                            String value = param.getValue().replace("{{secret}}", decryptSecret(webhook.getSecret()));
                            connection.setRequestProperty(param.getName(), value);
                        }
                        else
                        {
                            connection.setRequestProperty(param.getName(), param.getValue());
                        }
                    }
                }
                // Add default content type if not specified
                if (!"GET".equalsIgnoreCase(method) && connection.getRequestProperty("Content-Type") == null)
                {
                    connection.setRequestProperty("Content-Type", "application/json");
                }
                // Add body for POST/PUT
                if (Validator.isNotNull(body) && ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method)))
                {
                    connection.setDoOutput(true);
                    try (OutputStream os = connection.getOutputStream())
                    {
                        os.write(body.getBytes("UTF-8"));
                    }
                }
                // Get response
                int responseCode = connection.getResponseCode();
                result.setResponseCode(responseCode);
                // Read response body
                StringBuilder response = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(responseCode >= 400 ? connection.getErrorStream() : connection.getInputStream())))
                {
                    String line;
                    while ((line = reader.readLine()) != null)
                    {
                        response.append(line);
                    }
                }
                result.setResponse(response.toString());
                result.setSuccess(responseCode >= 200 && responseCode < 300);
                // If not successful (non-2xx) and deadLetterService is available, send to
                // dead letter queue
                if (!result.isSuccess() && deadLetterService != null)
                {
                    WebhookDeadLetterMessage deadLetterMessage = new WebhookDeadLetterMessage();
                    deadLetterMessage.setWebhookConfigId(webhook.getWebhookConfigId());
                    deadLetterMessage.setUrl(url);
                    deadLetterMessage.setMethod(method);
                    deadLetterMessage.setBody(body);
                    deadLetterMessage.setHeaders(convertHeaderParamsToMap(headerParams));
                    deadLetterMessage.setResponseCode(responseCode);
                    deadLetterMessage.setResponse(response.toString());
                    deadLetterMessage.setFailureReason("Non-2xx response: " + responseCode);
                    deadLetterMessage.setLastAttemptTime(new Date());
                    deadLetterMessage.setRetryCount(attempt);
                    deadLetterService.addToDeadLetterQueue(deadLetterMessage);
                    _log.warn("Request moved to ActiveMQ dead letter queue. WebhookConfigId: " + webhook.getWebhookConfigId() + ", Response Code: "
                            + responseCode);
                }
                return result;
            }
            catch (IOException e)
            {
                lastException = e;
                if (attempt < MAX_RETRIES)
                {
                    try
                    {
                        Thread.sleep(RETRY_DELAY * attempt); // Exponential backoff
                    }
                    catch (InterruptedException ie)
                    {
                        Thread.currentThread().interrupt();
                        throw new IOException("Webhook retry interrupted", ie);
                    }
                }
                // On final retry failure, add to dead letter queue if service is
                // available
                if (attempt == MAX_RETRIES && deadLetterService != null)
                {
                    WebhookDeadLetterMessage deadLetterMessage = new WebhookDeadLetterMessage();
                    deadLetterMessage.setWebhookConfigId(webhook.getWebhookConfigId());
                    deadLetterMessage.setUrl(url);
                    deadLetterMessage.setMethod(method);
                    deadLetterMessage.setBody(body);
                    deadLetterMessage.setHeaders(convertHeaderParamsToMap(headerParams));
                    deadLetterMessage.setResponseCode(0);
                    deadLetterMessage.setResponse(e.getMessage());
                    deadLetterMessage.setFailureReason("Connection error after " + MAX_RETRIES + " attempts: " + e.getMessage());
                    deadLetterMessage.setLastAttemptTime(new Date());
                    deadLetterMessage.setRetryCount(attempt);
                    deadLetterService.addToDeadLetterQueue(deadLetterMessage);
                    _log.warn("Request moved to dead letter queue due to connection error after " + MAX_RETRIES + " attempts. WebhookConfigId: "
                            + webhook.getWebhookConfigId());
                }
            }
            finally
            {
                if (connection != null)
                {
                    connection.disconnect();
                }
            }
        }
        // If we get here, all retries failed
        result.setSuccess(false);
        result.setResponseCode(0);
        result.setResponse("All retry attempts failed. Last error: " + (lastException != null ? lastException.getMessage() : "Unknown error"));
        throw new IOException("Webhook execution failed after " + MAX_RETRIES + " attempts. Last error: "
                + (lastException != null ? lastException.getMessage() : "Unknown error"), lastException);
    }


    private static String decryptSecret(String secret)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(WebhookHttpExecutor.class.getName());
        try
        {
            return algo.decrypt(secret);
        }
        catch (Exception e)
        {
            _log.error("Error decrypting secret: " + e.getMessage(), e);
        }
        return secret;
    }


    public static Map<String, String> convertHeaderParamsToMap(List<WebhookParameter> headerParams)
    {
        Map<String, String> headers = new HashMap<>();
        if (headerParams != null)
        {
            for (WebhookParameter param : headerParams)
            {
                headers.put(param.getName(), param.getValue());
            }
        }
        return headers;
    }
}