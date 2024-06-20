package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.json.JSONObject;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;


/**
 * The ActionResponseClass serves as a standard format for representing responses in the
 * application. It encapsulates status codes, status messages, and any additional
 * information that should be sent back to the caller. This class provides a consistent
 * structure for responses, which can be used for both successful outcomes and errors.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ActionResponseClass
{

    /**
     * A set of predefined status codes that represent successful outcomes. These codes
     * are used to quickly check if a response indicates a success without needing to
     * interpret the status text.
     *
     * @AIGeneratedComment.
     */
    // The same set is member is of RestResponse
    private Set<Long> successStatusCodes = new HashSet<Long>(Arrays.asList(0L, 200L, 1016001L, 1018001L));
    private long statusCode;
    private String statusText;
    private Object entity;
    private JSONObject additionalAttributes;


    /**
     * Default constructor for ActionResponseClass. This constructor initializes a new
     * instance of the response class without setting any properties. It can be used when
     * the properties will be set using the setter methods.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass()
    {
        this.statusCode = 999999;
        this.statusText = "UNKNOWN_ERROR";
    }


    /**
     * Constructor for ActionResponseClass with an additional entity parameter. This
     * constructor is particularly useful when the response needs to include an entity
     * object along with the status code and text, such as a database record or a business
     * domain object.
     *
     * @param statusCode The numerical code representing the status of the action.
     * @param statusText The text description corresponding to the status code.
     * @param entity The entity object to be included in the response.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass(long statusCode, String statusText, Object entity)
    {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.entity = entity;
    }


    /**
     * Extended constructor for ActionResponseClass that includes additional attributes.
     * This constructor is used when the response requires not just a status code and
     * text, but also additional information that can be provided as a JSON object.
     *
     * @param statusCode The numerical code representing the status of the action.
     * @param statusText The text description corresponding to the status code.
     * @param additionalAttributes A JSONObject containing any additional data that should
     *            be included in the response.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass(long statusCode, String statusText, JSONObject additionalAttributes)
    {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.additionalAttributes = additionalAttributes;
    }


    /**
     * Sets the status code of the response. This method allows for the modification of
     * the status code after the response object has been instantiated.
     *
     * @param statusCode The new numerical status code representing the outcome of the
     *            action.
     *
     * @AIGeneratedComment.
     */
    public void setStatusCode(long statusCode)
    {
        this.statusCode = statusCode;
    }


    /**
     * Sets the status text of the response. This method allows updating the description
     * of the action's outcome after the object has been created.
     *
     * @param statusText The new text description for the status of the action.
     *
     * @AIGeneratedComment.
     */
    public void setStatusText(String statusText)
    {
        this.statusText = statusText;
    }


    /**
     * Constructor for ActionResponseClass that initializes the response with a status
     * code and status text. This is typically used when a simple response containing only
     * these two fields is sufficient.
     *
     * @param statusCode The numerical code representing the status of the action.
     * @param statusText The text description corresponding to the status code.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass(long statusCode, String statusText)
    {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.entity = null;
    }


    /**
     * Constructs a new ActionResponseClass instance for a given operation with a status
     * key and optional arguments. This constructor is used to create a response object
     * that encapsulates the result of an operation, along with any relevant status
     * information and messages.
     *
     * @param operation The operation being responded to.
     * @param statusKey The key representing the status of the operation.
     * @param args Optional arguments for formatting the status message.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass(String operation, String statusKey, String... args)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusText = status.getStatusMessage();
        this.entity = null;
    }


    /**
     * Retrieves the status text of the response. The status text provides a
     * human-readable description or message associated with the status code.
     *
     * @return A String containing the status text of the response.
     *
     * @AIGeneratedComment.
     */
    public String getStatusText()
    {
        return statusText;
    }


    /**
     * Obtains the status code of the response. The status code is typically used to
     * represent the result of the operation, such as success or error codes.
     *
     * @return A long value representing the status code of the response.
     *
     * @AIGeneratedComment.
     */
    public long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Retrieves the entity associated with the response. This entity is typically the
     * main object of interest in the response.
     *
     * @return The entity object associated with the response.
     *
     * @AIGeneratedComment.
     */
    public Object getEntity()
    {
        return entity;
    }


    /**
     * Assigns an entity to the response. The entity can be any object that is relevant to
     * the response and may be used for further processing.
     *
     * @param entity The object to be associated with the response.
     *
     * @AIGeneratedComment.
     */
    public void setEntity(Object entity)
    {
        this.entity = entity;
    }


    /**
     * Sets additional attributes for the response. This method allows for including extra
     * information that can be used for further processing or logging.
     *
     * @param additionalAttributes A JSONObject containing additional information to be
     *            associated with the response.
     *
     * @AIGeneratedComment.
     */
    public void setAdditionalAttributes(JSONObject additionalAttributes)
    {
        this.additionalAttributes = additionalAttributes;
    }


    /**
     * Fetches additional attributes associated with the response. These attributes can
     * provide more context or data that is not captured by standard response fields.
     *
     * @return A JSONObject containing additional attributes.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getAdditionalAttributes()
    {
        return additionalAttributes;
    }


    /**
     * Sets the status key for a particular operation with optional arguments for
     * formatting. The status key typically represents the outcome of the operation and
     * can be used for localized messages or logging.
     *
     * @param operation The name of the operation being performed.
     * @param statusKey The status key representing the outcome of the operation.
     * @param args Optional arguments to format the status message.
     *
     * @AIGeneratedComment.
     */
    public void setStatusKey(String operation, String statusKey, String... args)
    {
        String callerName = new Exception().getStackTrace()[1].getClassName();
        String _operation = operation + "_" + callerName.substring(callerName.lastIndexOf('.') + 1);
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(_operation, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusText = status.getStatusMessage();
    }


    /**
     * Retrieves the set of status codes that are considered successful for an operation.
     * This private method is used internally to determine the success of an operation.
     *
     * @return A set of Long values representing the successful status codes.
     *
     * @AIGeneratedComment.
     */
    private Set<Long> getSuccessStatusCodes()
    {
        return successStatusCodes;
    }


    /**
     * Determines if the operation associated with the current response was successful.
     * Success is typically evaluated based on certain status codes deemed as successful.
     *
     * @return true if the operation succeeded, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isSucceeded()
    {
        return this.getSuccessStatusCodes().contains(this.getStatusCode());
    }
}
