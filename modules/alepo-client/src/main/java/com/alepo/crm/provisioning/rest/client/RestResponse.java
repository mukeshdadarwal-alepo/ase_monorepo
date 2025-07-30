package com.alepo.crm.provisioning.rest.client;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.http.HttpResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The RestResponse class encapsulates the details of an HTTP response in a RESTful API.
 * It includes information such as the status code, status message, and the payload of the
 * response. This class provides constructors and methods to easily create and manipulate
 * HTTP responses.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class RestResponse
{

    private String statusMessage = "";
    private int statusCode = -1;
    private JSONObject responseObject = JSONFactoryUtil.createJSONObject();
    private JSONArray responseArray = JSONFactoryUtil.createJSONArray();
    private String subscriberId = "";


    /**
     * Creates a RestResponse object with a specific status code and message. This
     * constructor is typically used when creating a response to send to the client.
     *
     * @param code The HTTP status code of the response.
     * @param msg The message associated with the response.
     *
     * @AIGeneratedComment.
     */
    public RestResponse(int code, String msg)
    {
        statusCode = code;
        statusMessage = msg;
    }


    /**
     * Constructs a RestResponse object from an HttpResponse. This constructor parses the
     * HttpResponse and extracts necessary details such as status code and message. It may
     * throw a JSONException if the response body cannot be properly parsed.
     *
     * @param response The HttpResponse object from which to construct the RestResponse.
     * @throws JSONException If parsing the response body fails.
     *
     * @AIGeneratedComment.
     */
    public RestResponse(HttpResponse<String> response) throws JSONException
    {
        try
        {
            JSONObject jObject = null;
            String responseEntity = response.body();
            if (StringUtils.isNotBlank(responseEntity))
            {
                jObject = JSONFactoryUtil.createJSONObject(responseEntity);
            }
            this.statusCode = response.statusCode();
            if (response.statusCode() == 200)
            {
                if (jObject != null)
                {
                    responseObject = jObject;
                    if (jObject.has("subscriberId"))
                    {
                        subscriberId = jObject.get("subscriberId").toString();
                        this.statusMessage = "Request Processed successfully";
                    }
                    else if (jObject.has("status"))
                    {
                        this.statusCode = jObject.getInt("errorCode", response.statusCode());
                        this.statusMessage = jObject.getString("message", "Error Occured.");
                    }
                    else if (jObject.has("errorCode") && StringUtils.isNotBlank(jObject.getString("errorCode")))
                    {
                        this.statusCode = jObject.getInt("errorCode", 404);
                        this.statusMessage = jObject.getString("errorMessage", "Error Occured.");
                    }
                    else
                    {
                        this.statusMessage = jObject.getString("errorMessage", this.statusMessage);
                    }
                }
            }
            else
            {
                this.statusMessage = jObject.getString("errorMessage", "Error Occured.");
            }
        }
        catch (Exception e)
        {
            this.statusCode = response.statusCode();
            this.statusMessage = "Error occurred while processing the response : " + e.getMessage();
        }
    }


    /**
     * Sets the status message of the response object. This message often provides context
     * or a description associated with the response code.
     *
     * @param statusMessage The message that describes the status of the response.
     *
     * @AIGeneratedComment.
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Sets the status code for the response. The status code is used to represent the
     * result of an operation, with specific values indicating success, failure, or other
     * outcomes.
     *
     * @param statusCode The integer status code to be set for the response.
     *
     * @AIGeneratedComment.
     */
    public void setStatusCode(int statusCode)
    {
        this.statusCode = statusCode;
    }


    /**
     * Retrieves the status message associated with the response. The status message
     * provides a human-readable explanation of the status code or the result of an
     * operation.
     *
     * @return The status message as a string.
     *
     * @AIGeneratedComment.
     */
    public String getStatusMessage()
    {
        return GetterUtil.getString(StringUtils.trim(this.statusMessage), StringPool.BLANK);
    }


    /**
     * Gets the status code of the response. The status code is typically used to indicate
     * the result of an operation, with common values representing success, error, or
     * other states.
     *
     * @return The integer representing the status code of the response.
     *
     * @AIGeneratedComment.
     */
    public int getStatusCode()
    {
        return this.statusCode;
    }


    /**
     * Retrieves the JSONObject that represents the response data or status information
     * associated with the object.
     *
     * @return The response JSONObject of the object.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getResponseObject()
    {
        return responseObject;
    }


    /**
     * Sets the provided JSONObject as the response object for the object. This JSON
     * object may encapsulate the response data or status information intended for
     * client-side consumption.
     *
     * @param responseObject The JSONObject containing response data to be set.
     *
     * @AIGeneratedComment.
     */
    public void setResponseObject(JSONObject responseObject)
    {
        this.responseObject = responseObject;
    }


    /**
     * Retrieves the JSONArray that represents the response data associated with the
     * object. This array may contain multiple items of data or responses.
     *
     * @return The response JSONArray of the object.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getResponseArray()
    {
        return responseArray;
    }


    /**
     * Assigns the provided JSONArray as the response array for the object. This array may
     * contain a collection of responses or data intended for client-side consumption.
     *
     * @param responseArray The JSONArray containing response data to be set.
     *
     * @AIGeneratedComment.
     */
    public void setResponseArray(JSONArray responseArray)
    {
        this.responseArray = responseArray;
    }


    /**
     * Retrieves the subscriber ID associated with the object. This ID is used to uniquely
     * identify a user or subscriber within the system.
     *
     * @return The subscriber ID of the object.
     *
     * @AIGeneratedComment.
     */
    public String getSubscriberId()
    {
        return subscriberId;
    }


    /**
     * Sets the subscriber ID attribute of the object. The subscriber ID is typically used
     * to uniquely identify a user or subscriber within the system.
     *
     * @param subscriberId The unique identifier for the subscriber to be set.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriberId(String subscriberId)
    {
        this.subscriberId = subscriberId;
    }


    /**
     * Generates a string representation of the object's state. This typically includes
     * the values of its attributes, formatted for easy reading and debugging purposes.
     *
     * @return A string that represents the current state of the object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("{");
        buffer.append(" statusCode = ");
        buffer.append(statusCode);
        buffer.append(", statusMessage = ");
        buffer.append(statusMessage);
        buffer.append(", subscriberId = ");
        buffer.append(subscriberId);
        buffer.append("}");
        return buffer.toString();
    }
}
