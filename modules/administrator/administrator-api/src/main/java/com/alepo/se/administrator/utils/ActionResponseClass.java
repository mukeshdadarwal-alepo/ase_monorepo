/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.json.JSONObject;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;


// TODO: Auto-generated Javadoc
/**
 * The class ActionResponse represents the portlet response to an action request.
 */
public class ActionResponseClass
{

    // The same set is member is of RestResponse
    private Set<Long> successStatusCodes = new HashSet<Long>(Arrays.asList(0L, 200L, 1016001L, 1018001L));
    /** The status code. */
    private long statusCode;
    /** The status text. */
    private String statusText;
    /** The entity. */
    private Object entity;
    /** The additional attributes. */
    private JSONObject additionalAttributes;


    /**
     * Instantiates a new action response class.
     */
    public ActionResponseClass()
    {
        this.statusCode = 999999;
        this.statusText = "UNKNOWN_ERROR";
    }


    /**
     * Instantiates a new action response class based on status code, status text and
     * object entity.
     * 
     * @param statusCode the status code
     * @param statusText the status text
     * @param entity the entity
     */
    public ActionResponseClass(long statusCode, String statusText, Object entity)
    {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.entity = entity;
    }


    /**
     * Instantiates a new action response class based on status code, status text and JSON
     * object additional attributes.
     * 
     * @param statusCode the status code
     * @param statusText the status text
     * @param additionalAttributes the additional attributes
     */
    public ActionResponseClass(long statusCode, String statusText, JSONObject additionalAttributes)
    {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.additionalAttributes = additionalAttributes;
    }


    /**
     * Sets the status code for the response.
     * 
     * @param statusCode the new status code
     */
    public void setStatusCode(long statusCode)
    {
        this.statusCode = statusCode;
    }


    /**
     * Sets the status text for the response.
     * 
     * @param statusText the new status text
     */
    public void setStatusText(String statusText)
    {
        this.statusText = statusText;
    }


    /**
     * Instantiates a new action response class based on status code and status text.
     * 
     * @param statusCode the status code
     * @param statusText the status text
     */
    public ActionResponseClass(long statusCode, String statusText)
    {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.entity = null;
    }


    /**
     * Instantiates a new action response class based on operation, status key and
     * multiple arguments.
     *
     * @param operation the operation
     * @param statusKey the status key
     * @param args the args
     */
    public ActionResponseClass(String operation, String statusKey, String... args)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusText = status.getStatusMessage();
        this.entity = null;
    }


    /**
     * Returns the status text for the response.
     * 
     * @return the status text
     */
    public String getStatusText()
    {
        return statusText;
    }


    /**
     * Returns the status code for the response.
     * 
     * @return the status code
     */
    public long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Returns the entity for the response.
     * 
     * @return the entity
     */
    public Object getEntity()
    {
        return entity;
    }


    /**
     * Sets the new entity for the response.
     * 
     * @param entity the new entity
     */
    public void setEntity(Object entity)
    {
        this.entity = entity;
    }


    /**
     * Sets the new additional attributes.
     * 
     * @param additionalAttributes the new additional attributes
     */
    public void setAdditionalAttributes(JSONObject additionalAttributes)
    {
        this.additionalAttributes = additionalAttributes;
    }


    /**
     * Returns the additional attributes.
     * 
     * @return the additional attributes
     */
    public JSONObject getAdditionalAttributes()
    {
        return additionalAttributes;
    }


    /**
     * Sets the status key for the response.
     * 
     * @param operation the operation
     * @param statusKey the status key
     * @param args the args
     */
    public void setStatusKey(String operation, String statusKey, String... args)
    {
        String callerName = new Exception().getStackTrace()[1].getClassName();
        String _operation = operation + "_" + callerName.substring(callerName.lastIndexOf('.') + 1);
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(_operation, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusText = status.getStatusMessage();
    }


    private Set<Long> getSuccessStatusCodes()
    {
        return successStatusCodes;
    }


    public boolean isSucceeded()
    {
        return this.getSuccessStatusCodes().contains(this.getStatusCode());
    }
}
