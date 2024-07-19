package com.alepo.se.crm.subscriber.activity.billing;

import java.util.Map;


/**
 * Represents the response of a billing operation.
 *
 * This class encapsulates the details of the response including status code, status
 * message, and a map of response data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillingResponse
{

    private int statusCode;
    private String statusMessage;
    private Map<String, String> response;


    /**
     * Constructs a new BillingResponse with the specified execution code, status message,
     * and response data.
     *
     * @param executionCode The execution code of the billing operation.
     * @param statusMessage The status message for the billing response.
     * @param response The map containing the response data.
     *
     * @AIGeneratedComment.
     */
    public BillingResponse(int executionCode, String statusMessage, Map<String, String> response)
    {
        this.statusCode = executionCode;
        this.statusMessage = statusMessage;
        this.response = response;
    }


    /**
     * Retrieves the status message of the billing response.
     *
     * @return The string status message of the billing response.
     *
     * @AIGeneratedComment.
     */
    public String getStatusMessage()
    {
        return statusMessage;
    }


    /**
     * Sets the status message of the billing response.
     *
     * @param statusMessage The string representing the status message to be set.
     *
     * @AIGeneratedComment.
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Retrieves the response data of the billing operation.
     *
     * @return A map containing the response data.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getResponse()
    {
        return response;
    }


    /**
     * Sets the response data for the billing operation.
     *
     * @param response A map containing the response data to be set.
     *
     * @AIGeneratedComment.
     */
    public void setResponse(Map<String, String> response)
    {
        this.response = response;
    }


    /**
     * Retrieves the status code of the billing response.
     *
     * @return The integer status code of the billing response.
     *
     * @AIGeneratedComment.
     */
    public int getStatusCode()
    {
        return statusCode;
    }


    /**
     * Sets the status code of the billing response.
     *
     * @param statusCode The integer representing the status code to be set.
     *
     * @AIGeneratedComment.
     */
    public void setStatusCode(int statusCode)
    {
        this.statusCode = statusCode;
    }
}
