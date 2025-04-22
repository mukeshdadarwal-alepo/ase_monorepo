package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookExecutionLogLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;


/**
 * Processor for webhook executions based on received events. Handles the execution of
 * webhook requests and processes their results.
 *
 * @author AIGenerated
 */
@Component(immediate = true, service = WebhookProcessor.class)
public class WebhookProcessor
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookProcessor.class);
    private static final int CONNECTION_TIMEOUT = 10000; // 10 seconds
    private static final int READ_TIMEOUT = 30000; // 30 seconds
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY = 2000; // 2 seconds
    // Pattern to match template variables in a string: {{variable.name}}
    private static Pattern TEMPLATE_PATTERN = Pattern.compile("\\{\\{([^}]+)\\}\\}");
    // Thread pool for asynchronous webhook execution
    private ExecutorService executorService;


    @Activate
    protected void activate()
    {
        executorService = Executors.newFixedThreadPool(5);
        _log.info("WebhookProcessor activated");
    }


    @Deactivate
    protected void deactivate()
    {
        if (executorService != null)
        {
            executorService.shutdown();
        }
        _log.info("WebhookProcessor deactivated");
    }


    /**
     * Process an event message by finding and executing relevant webhooks.
     *
     * @param eventMessage The event message to process
     */
    public void processEvent(EventMessage eventMessage)
    {
        try
        {
            // Find active webhooks for this event type
            List<WebhookConfig> webhooks = WebhookConfigLocalServiceUtil.getActiveWebhookConfigsByEventType(eventMessage.getEventType(),
                    eventMessage.getCompanyId());
            if (webhooks == null || webhooks.isEmpty())
            {
                _log.debug("No active webhooks found for event type: " + eventMessage.getEventType());
                return;
            }
            // Convert model data to a JSON object for templating
            JSONObject modelJson = JSONFactoryUtil.createJSONObject();
            for (Map.Entry<String, Object> entry : eventMessage.getModelData().entrySet())
            {
                modelJson.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            // Create context for template processing
            Map<String, Object> context = new HashMap<>();
            context.put(eventMessage.getModelName().substring(eventMessage.getModelName().lastIndexOf(".") + 1).toLowerCase(), modelJson);
            context.put("eventType", eventMessage.getEventType());
            context.put("eventTime", eventMessage.getEventTime());
            context.put("companyId", eventMessage.getCompanyId());
            // Execute webhooks
            for (WebhookConfig webhook : webhooks)
            {
                executeWebhook(webhook, context, eventMessage);
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing event: " + e.getMessage(), e);
        }
    }


    /**
     * Execute a webhook asynchronously with the given context.
     *
     * @param webhook The webhook configuration to execute
     * @param context The context for template variable substitution
     * @param eventMessage The original event message
     */
    private void executeWebhook(WebhookConfig webhook, Map<String, Object> context, EventMessage eventMessage)
    {
        executorService.submit(() -> {
            try
            {
                // Process URL and body templates
                String processedUrl = processTemplate(webhook.getUrl(), context);
                String processedBody = processTemplate(webhook.getHttpBody(), context);
                // Get webhook parameters
                List<WebhookParameter> headerParams = WebhookParameterLocalServiceUtil
                        .getWebhookParametersByConfigIdAndType(webhook.getWebhookConfigId());
                // Execute HTTP request
                WebhookResult result = executeHttpRequest(processedUrl, webhook.getHttpMethod(), processedBody, headerParams, webhook);
                // Log webhook execution
                logWebhookExecution(webhook, result, eventMessage, processedUrl, processedBody);
            }
            catch (Exception e)
            {
                _log.error("Error executing webhook: " + e.getMessage(), e);
                // Log webhook failure
                WebhookResult failedResult = new WebhookResult();
                failedResult.setSuccess(false);
                failedResult.setResponseCode(0);
                failedResult.setResponse("Exception: " + e.getMessage());
                logWebhookExecution(webhook, failedResult, eventMessage, webhook.getUrl(), webhook.getHttpBody());
            }
        });
    }


    /**
     * Execute an HTTP request for a webhook.
     *
     * @param url The URL to request
     * @param method The HTTP method (GET, POST, etc.)
     * @param body The request body for POST/PUT requests
     * @param headerParams The HTTP header parameters
     * @return WebhookResult containing the response
     * @throws IOException If an I/O error occurs
     */
    private WebhookResult executeHttpRequest(String url, String method, String body, List<WebhookParameter> headerParams, WebhookConfig webhook)
            throws IOException
    {
        WebhookResult result = new WebhookResult();
        HttpURLConnection connection = null;
        Exception lastException = null;
        // Log the request details before execution
        StringBuilder requestLog = new StringBuilder("\nWebhook Request Details:\n");
        requestLog.append("URL: ").append(url).append("\n");
        requestLog.append("Method: ").append(method).append("\n");
        requestLog.append("Request Body: ").append(body).append("\n");
        requestLog.append("Headers:\n");
        if (headerParams != null)
        {
            for (WebhookParameter param : headerParams)
            {
                requestLog.append("  ").append(param.getName()).append(": ").append(param.getValue()).append("\n");
            }
        }
        _log.info(requestLog.toString());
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
                // Log the response details
                StringBuilder responseLog = new StringBuilder("\nWebhook Response Details:\n");
                responseLog.append("Attempt: ").append(attempt).append("\n");
                responseLog.append("Response Code: ").append(responseCode).append("\n");
                responseLog.append("Response Headers:\n");
                for (Map.Entry<String, List<String>> header : connection.getHeaderFields().entrySet())
                {
                    if (header.getKey() != null)
                    { // Skip status line
                        responseLog.append("  ").append(header.getKey()).append(": ").append(String.join(", ", header.getValue())).append("\n");
                    }
                }
                responseLog.append("Response Body: ").append(response.toString()).append("\n");
                responseLog.append("Success: ").append(result.isSuccess()).append("\n");
                _log.info(responseLog.toString());
                // If successful, break the retry loop
                return result;
            }
            catch (IOException e)
            {
                lastException = e;
                StringBuilder errorLog = new StringBuilder("\nWebhook Error Details:\n");
                errorLog.append("Attempt: ").append(attempt).append("\n");
                errorLog.append("Error Type: ").append(e.getClass().getName()).append("\n");
                errorLog.append("Error Message: ").append(e.getMessage()).append("\n");
                errorLog.append("Stack Trace:\n");
                for (StackTraceElement element : e.getStackTrace())
                {
                    errorLog.append("  ").append(element.toString()).append("\n");
                }
                _log.error(errorLog.toString());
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


    /**
     * Process a template string by replacing variables with values from the context.
     *
     * @param template The template string with variables in {{variable}} format
     * @param context The context containing variable values
     * @return Processed string with variables replaced
     */
    private String processTemplate(String template, Map<String, Object> context)
    {
        if (Validator.isNull(template))
        {
            return "";
        }
        StringBuffer result = new StringBuffer();
        Matcher matcher = TEMPLATE_PATTERN.matcher(template);
        while (matcher.find())
        {
            String variable = matcher.group(1);
            String[] parts = variable.split("\\.");
            Object value = context;
            for (String part : parts)
            {
                if (value instanceof Map)
                {
                    value = ((Map<?, ?>) value).get(part);
                }
                else if (value instanceof JSONObject)
                {
                    value = ((JSONObject) value).get(part);
                }
                else
                {
                    value = null;
                    break;
                }
            }
            String replacement = (value != null) ? value.toString() : "";
            matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(result);
        return result.toString();
    }


    /**
     * Log the webhook execution result to the database and application log.
     *
     * @param webhook The webhook that was executed
     * @param result The execution result
     * @param eventMessage The original event message
     * @param processedUrl The processed URL with variables replaced
     * @param processedBody The processed body with variables replaced
     */
    private void logWebhookExecution(WebhookConfig webhook, WebhookResult result, EventMessage eventMessage, String processedUrl,
            String processedBody)
    {
        try
        {
            // Get model ID if available in the model data
            String modelId = "";
            if (eventMessage.getModelData().containsKey("subscriberIndex"))
            {
                modelId = String.valueOf(eventMessage.getModelData().get("subscriberIndex"));
            }
            else if (eventMessage.getModelData().containsKey("id"))
            {
                modelId = String.valueOf(eventMessage.getModelData().get("id"));
            }
            // Create log entry in database
            WebhookExecutionLogLocalServiceUtil.addWebhookExecutionLog(webhook.getWebhookConfigId(), eventMessage.getCompanyId(),
                    eventMessage.getEventType(), eventMessage.getModelName(), modelId, processedUrl, webhook.getHttpMethod(), processedBody,
                    result.getResponseCode(), StringUtil.shorten(result.getResponse(), 4000), // Limit
                                                                                              // response
                                                                                              // size
                    result.isSuccess(), result.isSuccess() ? "" : "Error: Response code " + result.getResponseCode());
            // Also log to application log
            if (result.isSuccess())
            {
                _log.info("Webhook executed successfully: " + webhook.getName() + ", EventType: " + webhook.getEventType() + ", ResponseCode: "
                        + result.getResponseCode());
            }
            else
            {
                _log.error("Webhook execution failed: " + webhook.getName() + ", EventType: " + webhook.getEventType() + ", ResponseCode: "
                        + result.getResponseCode() + ", Response: " + StringUtil.shorten(result.getResponse(), 200));
            }
        }
        catch (Exception e)
        {
            _log.error("Error logging webhook execution: " + e.getMessage(), e);
        }
    }


    private String decryptSecret(String secret)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.decrypt(secret);
        }
        catch (Exception e)
        {
        }
        return secret;
    }

    /**
     * Class to hold webhook execution results.
     */
    private static class WebhookResult
    {

        private boolean success;
        private int responseCode;
        private String response;


        public boolean isSuccess()
        {
            return success;
        }


        public void setSuccess(boolean success)
        {
            this.success = success;
        }


        public int getResponseCode()
        {
            return responseCode;
        }


        public void setResponseCode(int responseCode)
        {
            this.responseCode = responseCode;
        }


        public String getResponse()
        {
            return response;
        }


        public void setResponse(String response)
        {
            this.response = response;
        }
    }
}