/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.provisioning.webhook;

import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.KeyValuePair;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Utility methods for webhook operations
 * 
 * @author YourName
 */
public class WebhookUtil
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookUtil.class);
    // Pattern to match template variables in a string: {{variable.name}}
    private static final Pattern TEMPLATE_PATTERN = Pattern.compile("\\{\\{([^}]+)\\}\\}");
    // Thread pool for asynchronous webhook execution
    private static final ExecutorService _executorService = Executors.newFixedThreadPool(5);


    /**
     * Returns the list of available event types for webhooks
     * 
     * @return list of key-value pairs where key is the event type code and value is the
     *         display name
     */
    public static List<KeyValuePair> getEventTypes()
    {
        List<KeyValuePair> eventTypes = new ArrayList<>();
        // User-related events
        eventTypes.add(new KeyValuePair("subscriber.created", "Subscriber Created"));
        eventTypes.add(new KeyValuePair("subscriber.updated", "Subscriber Updated"));
        eventTypes.add(new KeyValuePair("subscriber.deleted", "Subscriber Deleted"));
        // Subscription-related events
        eventTypes.add(new KeyValuePair("servicetransaction.purchased", "Service Purchased"));
        eventTypes.add(new KeyValuePair("servicetransaction.updated", "Service Updated"));
        eventTypes.add(new KeyValuePair("servicetransaction.cancelled", "Service Cancelled"));
        eventTypes.add(new KeyValuePair("servicetransaction.expired", "Service Expired"));
        // Payment-related events
        eventTypes.add(new KeyValuePair("payment.success", "Payment Success"));
        eventTypes.add(new KeyValuePair("payment.failed", "Payment Failed"));
        eventTypes.add(new KeyValuePair("bill.generated", "Bill Generated"));
        // Custom events
        eventTypes.add(new KeyValuePair("custom.event", "Custom Event"));
        return eventTypes;
    }


    /**
     * Triggers webhooks for a specific event type
     * 
     * @param companyId the company ID
     * @param eventType the event type
     * @param contextData the context data to use for variable substitution
     */
    public static void triggerWebhooks(long companyId, String eventType, Map<String, Object> contextData)
    {
        try
        {
            List<WebhookConfig> webhooks = WebhookConfigLocalServiceUtil.getActiveWebhookConfigsByEventType(companyId, eventType);
            if (webhooks.isEmpty())
            {
                _log.debug("No active webhooks found for event type: " + eventType);
                return;
            }
            for (WebhookConfig webhook : webhooks)
            {
                if (webhook.getAsync() > 0)
                {
                    _log.debug("Executing webhook asynchronously: " + webhook.getName());
                    _executorService.submit(() -> executeWebhook(webhook, contextData));
                }
                else
                {
                    _log.debug("Executing webhook synchronously: " + webhook.getName());
                    executeWebhook(webhook, contextData);
                }
            }
        }
        catch (Exception e)
        {
            _log.error("Error triggering webhooks for event type: " + eventType, e);
        }
    }


    /**
     * Executes a webhook with the provided context data
     * 
     * @param webhook the webhook configuration
     * @param contextData the context data for variable substitution
     */
    public static void executeWebhook(WebhookConfig webhook, Map<String, Object> contextData)
    {
        HttpURLConnection connection = null;
        try
        {
            // Get webhook parameters
            List<WebhookParameter> parameters = WebhookParameterLocalServiceUtil.getParametersByWebhookConfigId(webhook.getWebhookConfigId());
            // Process URL with variable substitution
            String processedUrl = processTemplate(webhook.getUrl(), contextData);
            // Setup connection
            URL url = new URL(processedUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod(webhook.getHttpMethod());
            connection.setConnectTimeout(10000); // 10 seconds
            connection.setReadTimeout(30000);    // 30 seconds
            // Set headers
            setWebhookHeaders(connection, webhook, parameters, contextData);
            // Set request body for POST, PUT, PATCH
            if ("POST".equalsIgnoreCase(webhook.getHttpMethod()) || "PUT".equalsIgnoreCase(webhook.getHttpMethod())
                    || "PATCH".equalsIgnoreCase(webhook.getHttpMethod()))
            {
                connection.setDoOutput(true);
                String requestBody = prepareRequestBody(parameters, contextData);
                if (Validator.isNotNull(requestBody))
                {
                    connection.getOutputStream().write(requestBody.getBytes("UTF-8"));
                }
            }
            // Get response
            int responseCode = connection.getResponseCode();
            if (responseCode >= 200 && responseCode < 300)
            {
                _log.info("Webhook executed successfully: " + webhook.getName() + " (Response code: " + responseCode + ")");
            }
            else
            {
                _log.error("Webhook execution failed: " + webhook.getName() + " (Response code: " + responseCode + ")");
            }
        }
        catch (Exception e)
        {
            _log.error("Error executing webhook: " + webhook.getName(), e);
        }
        finally
        {
            if (connection != null)
            {
                connection.disconnect();
            }
        }
    }


    /**
     * Sets the HTTP headers for a webhook request
     * 
     * @param connection the HTTP connection
     * @param webhook the webhook configuration
     * @param parameters the webhook parameters
     * @param contextData the context data for variable substitution
     * @throws IOException if an I/O error occurs
     */
    private static void setWebhookHeaders(HttpURLConnection connection, WebhookConfig webhook, List<WebhookParameter> parameters,
            Map<String, Object> contextData) throws IOException
    {
        // Set content type if not specified
        boolean hasContentType = false;
        // Set basic auth if enabled
        /*
         * if (webhook.getBasicAuth() &&
         * Validator.isNotNull(webhook.getWebServiceEndPointUser()) &&
         * Validator.isNotNull(webhook.getWebServiceEndPointPassword())) { String auth =
         * webhook.getWebServiceEndPointUser() + ":" +
         * webhook.getWebServiceEndPointPassword(); byte[] encodedAuth =
         * Base64.encodeBase64(auth.getBytes()); String authHeader = "Basic " + new
         * String(encodedAuth); connection.setRequestProperty("Authorization",
         * authHeader); }
         */
        // Process header parameters
        for (WebhookParameter parameter : parameters)
        {
            if ("header".equals(parameter.getType()))
            {
                String headerName = parameter.getName();
                String headerValue = processTemplate(parameter.getValue(), contextData);
                connection.setRequestProperty(headerName, headerValue);
                if ("Content-Type".equalsIgnoreCase(headerName))
                {
                    hasContentType = true;
                }
            }
        }
        // Set default content type for POST, PUT, PATCH if not specified
        if (!hasContentType && ("POST".equalsIgnoreCase(webhook.getHttpMethod()) || "PUT".equalsIgnoreCase(webhook.getHttpMethod())
                || "PATCH".equalsIgnoreCase(webhook.getHttpMethod())))
        {
            connection.setRequestProperty("Content-Type", "application/json");
        }
    }


    /**
     * Prepares the request body for a webhook request
     * 
     * @param parameters the webhook parameters
     * @param contextData the context data for variable substitution
     * @return the request body as a string
     */
    private static String prepareRequestBody(List<WebhookParameter> parameters, Map<String, Object> contextData)
    {
        JSONObject jsonBody = JSONFactoryUtil.createJSONObject();
        // Process body parameters
        for (WebhookParameter parameter : parameters)
        {
            if ("body".equals(parameter.getType()))
            {
                String paramName = parameter.getName();
                String paramValue = processTemplate(parameter.getValue(), contextData);
                jsonBody.put(paramName, paramValue);
            }
        }
        return jsonBody.toString();
    }


    /**
     * Processes a template string by replacing variables with values from context data
     * 
     * @param template the template string with variables in {{variable.name}} format
     * @param contextData the context data containing variable values
     * @return the processed string with variables replaced
     */
    public static String processTemplate(String template, Map<String, Object> contextData)
    {
        if (Validator.isNull(template) || contextData == null || contextData.isEmpty())
        {
            return template;
        }
        StringBuffer result = new StringBuffer();
        Matcher matcher = TEMPLATE_PATTERN.matcher(template);
        while (matcher.find())
        {
            String variable = matcher.group(1);
            String[] parts = StringUtil.split(variable, '.');
            if (parts.length > 0)
            {
                String value = getNestedValue(contextData, parts);
                matcher.appendReplacement(result, value != null ? value : matcher.group(0));
            }
        }
        matcher.appendTail(result);
        return result.toString();
    }


    /**
     * Gets a nested value from context data using dot notation
     * 
     * @param contextData the context data
     * @param parts the parts of the variable name (e.g., ["subscriber", "name"])
     * @return the value or the original variable if not found
     */
    @SuppressWarnings("unchecked")
    private static String getNestedValue(Map<String, Object> contextData, String[] parts)
    {
        if (parts.length == 0)
        {
            return null;
        }
        Object current = contextData.get(parts[0]);
        for (int i = 1; i < parts.length && current != null; i++)
        {
            if (current instanceof Map)
            {
                current = ((Map<String, Object>) current).get(parts[i]);
            }
            else
            {
                return null;
            }
        }
        return current != null ? current.toString() : null;
    }


    /**
     * Tests a webhook configuration by sending a test request
     * 
     * @param webhook the webhook configuration to test
     * @return a map containing the test result information
     */
    public static Map<String, Object> testWebhook(WebhookConfig webhook)
    {
        Map<String, Object> result = new HashMap<>();
        HttpURLConnection connection = null;
        try
        {
            // Create test context data
            Map<String, Object> testData = new HashMap<>();
            Map<String, Object> subscriber = new HashMap<>();
            subscriber.put("subscriberId", "test-123");
            subscriber.put("name", "Test Subscriber");
            subscriber.put("email", "test@example.com");
            testData.put("subscriber", subscriber);
            // Process URL with variable substitution
            String processedUrl = processTemplate(webhook.getUrl(), testData);
            // Setup connection
            URL url = new URL(processedUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod(webhook.getHttpMethod());
            connection.setConnectTimeout(10000); // 10 seconds
            connection.setReadTimeout(30000);    // 30 seconds
            // Get webhook parameters
            List<WebhookParameter> parameters = WebhookParameterLocalServiceUtil.getParametersByWebhookConfigId(webhook.getWebhookConfigId());
            // Set headers
            setWebhookHeaders(connection, webhook, parameters, testData);
            // Set request body for POST, PUT, PATCH
            if ("POST".equalsIgnoreCase(webhook.getHttpMethod()) || "PUT".equalsIgnoreCase(webhook.getHttpMethod())
                    || "PATCH".equalsIgnoreCase(webhook.getHttpMethod()))
            {
                connection.setDoOutput(true);
                String requestBody = prepareRequestBody(parameters, testData);
                if (Validator.isNotNull(requestBody))
                {
                    connection.getOutputStream().write(requestBody.getBytes("UTF-8"));
                }
            }
            // Get response
            int responseCode = connection.getResponseCode();
            // Prepare result
            result.put("success", responseCode >= 200 && responseCode < 300);
            result.put("responseCode", responseCode);
            result.put("url", processedUrl);
            result.put("method", webhook.getHttpMethod());
            // Get response message if available
            String responseMessage = connection.getResponseMessage();
            if (Validator.isNotNull(responseMessage))
            {
                result.put("responseMessage", responseMessage);
            }
        }
        catch (Exception e)
        {
            result.put("success", false);
            result.put("error", e.getMessage());
            _log.error("Error testing webhook: " + webhook.getName(), e);
        }
        finally
        {
            if (connection != null)
            {
                connection.disconnect();
            }
        }
        return result;
    }


    /**
     * Validates if a webhook URL is valid and accessible
     * 
     * @param url the URL to validate
     * @return true if the URL is valid and accessible, false otherwise
     */
    public static boolean validateUrl(String url)
    {
        if (!Validator.isUrl(url))
        {
            return false;
        }
        HttpURLConnection connection = null;
        try
        {
            connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setRequestMethod("HEAD");
            connection.setConnectTimeout(5000); // 5 seconds
            connection.connect();
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
        finally
        {
            if (connection != null)
            {
                connection.disconnect();
            }
        }
    }


    /**
     * Cleanup method to shutdown the executor service - call when portlet is destroyed
     */
    public static void shutdown()
    {
        _executorService.shutdown();
    }
}