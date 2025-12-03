package com.alepo.se.crm.provisioning.webhook.model;

import java.util.Date;
import java.util.Map;


/**
 * Model class for webhook messages that failed delivery and are stored in the dead letter
 * queue.
 */
public class WebhookDeadLetterMessage
{

    private long webhookConfigId;
    private String url;
    private String method;
    private String body;
    private Map<String, String> headers;
    private int responseCode;
    private String response;
    private String failureReason;
    private Date lastAttemptTime;
    private int retryCount;
    private Date nextRetryTime;

    // Getters and Setters
    public long getWebhookConfigId()
    {
        return webhookConfigId;
    }


    public void setWebhookConfigId(long webhookConfigId)
    {
        this.webhookConfigId = webhookConfigId;
    }


    public String getUrl()
    {
        return url;
    }


    public void setUrl(String url)
    {
        this.url = url;
    }


    public String getMethod()
    {
        return method;
    }


    public void setMethod(String method)
    {
        this.method = method;
    }


    public String getBody()
    {
        return body;
    }


    public void setBody(String body)
    {
        this.body = body;
    }


    public Map<String, String> getHeaders()
    {
        return headers;
    }


    public void setHeaders(Map<String, String> headers)
    {
        this.headers = headers;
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


    public String getFailureReason()
    {
        return failureReason;
    }


    public void setFailureReason(String failureReason)
    {
        this.failureReason = failureReason;
    }


    public Date getLastAttemptTime()
    {
        return lastAttemptTime;
    }


    public void setLastAttemptTime(Date lastAttemptTime)
    {
        this.lastAttemptTime = lastAttemptTime;
    }


    public int getRetryCount()
    {
        return retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        this.retryCount = retryCount;
    }


    public Date getNextRetryTime()
    {
        return nextRetryTime;
    }


    public void setNextRetryTime(Date nextRetryTime)
    {
        this.nextRetryTime = nextRetryTime;
    }
}