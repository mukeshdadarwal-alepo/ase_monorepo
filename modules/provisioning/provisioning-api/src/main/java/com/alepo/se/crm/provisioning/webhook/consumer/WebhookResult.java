package com.alepo.se.crm.provisioning.webhook.consumer;

/**
 * Class to hold webhook execution results.
 */
public class WebhookResult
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
