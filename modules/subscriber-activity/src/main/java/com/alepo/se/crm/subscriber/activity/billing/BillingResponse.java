/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class BillingResponse provides response about the subscriber's billing account.
 */
public class BillingResponse
{

    /** The status code. */
    private int statusCode;
    
    /** The status message. */
    private String statusMessage;
    
    /** The response. */
    private Map<String, String> response;


    /**
     * Instantiates a new billing response.
     *
     * @param executionCode the execution code
     * @param statusMessage the status message
     * @param response the response
     */
    public BillingResponse(int executionCode, String statusMessage, Map<String, String> response)
    {
        this.statusCode = executionCode;
        this.statusMessage = statusMessage;
        this.response = response;
    }


    /**
     * Returns the status message.
     *
     * @return the status message
     */
    public String getStatusMessage()
    {
        return statusMessage;
    }


    /**
     * Sets the status message.
     *
     * @param statusMessage the new status message
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Returns the response.
     *
     * @return the response
     */
    public Map<String, String> getResponse()
    {
        return response;
    }


    /**
     * Sets the response.
     *
     * @param response the response
     */
    public void setResponse(Map<String, String> response)
    {
        this.response = response;
    }


    /**
     * Returns the status code.
     *
     * @return the status code
     */
    public int getStatusCode()
    {
        return statusCode;
    }


    /**
     * Sets the status code.
     *
     * @param statusCode the new status code
     */
    public void setStatusCode(int statusCode)
    {
        this.statusCode = statusCode;
    }
}
