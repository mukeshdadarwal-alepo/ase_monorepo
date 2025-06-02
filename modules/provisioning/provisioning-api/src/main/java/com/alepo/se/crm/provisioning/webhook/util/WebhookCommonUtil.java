package com.alepo.se.crm.provisioning.webhook.util;

import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookResult;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Common utility methods shared between webhook components.
 */
public class WebhookCommonUtil
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookCommonUtil.class);
    private static final Pattern TEMPLATE_PATTERN = Pattern.compile("\\{\\{([^}]+)\\}\\}");


    /**
     * Creates a context map for template processing from an event message
     */
    public static Map<String, Object> createTemplateContext(EventMessage eventMessage)
    {
        Map<String, Object> context = new HashMap<>();
        try
        {
            JSONObject modelJson = JSONFactoryUtil.createJSONObject();
            for (Map.Entry<String, Object> entry : eventMessage.getModelData().entrySet())
            {
                modelJson.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            String modelKey = eventMessage.getModelName().substring(eventMessage.getModelName().lastIndexOf(".") + 1).toLowerCase();
            context.put(modelKey, modelJson);
            context.put("eventType", eventMessage.getEventType());
            context.put("eventTime", eventMessage.getEventTime());
            context.put("companyId", eventMessage.getCompanyId());
        }
        catch (Exception e)
        {
            _log.error("Error creating template context: " + e.getMessage(), e);
        }
        return context;
    }


    /**
     * Process a template string by replacing variables with values from the context.
     */
    public static String processTemplate(String template, Map<String, Object> context)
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
     * Creates a pending webhook result
     */
    public static WebhookResult createPendingResult(String message)
    {
        WebhookResult result = new WebhookResult();
        result.setSuccess(false);
        result.setResponseCode(-1);
        result.setResponse(message != null ? message : "Pending execution");
        return result;
    }


    public static Map<String, Object> addJSONContext(Map<String, Object> modelObject, String modelName)
    {
        Map<String, Object> context = new HashMap<>();
        try
        {
            JSONObject modelJson = JSONFactoryUtil.createJSONObject();
            for (Map.Entry<String, Object> entry : modelObject.entrySet())
            {
                modelJson.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            context.put(modelName, modelJson);
        }
        catch (Exception e)
        {
            _log.error("Error creating json context: for model" + modelName, e);
        }
        return context;
    }


    /**
     * Process templates for a webhook configuration
     */
    public static ProcessedWebhookData processWebhookTemplates(WebhookConfig webhook, Map<String, Object> context)
    {
        ProcessedWebhookData data = new ProcessedWebhookData();
        try
        {
            data.setProcessedUrl(processTemplate(webhook.getUrl(), context));
            data.setProcessedBody(processTemplate(webhook.getHttpBody(), context));
        }
        catch (Exception e)
        {
            _log.error("Error processing webhook templates: " + e.getMessage(), e);
        }
        return data;
    }

    /**
     * Data class to hold processed webhook templates
     */
    public static class ProcessedWebhookData
    {

        private String processedUrl;
        private String processedBody;


        public String getProcessedUrl()
        {
            return processedUrl;
        }


        public void setProcessedUrl(String url)
        {
            this.processedUrl = url;
        }


        public String getProcessedBody()
        {
            return processedBody;
        }


        public void setProcessedBody(String body)
        {
            this.processedBody = body;
        }
    }
}