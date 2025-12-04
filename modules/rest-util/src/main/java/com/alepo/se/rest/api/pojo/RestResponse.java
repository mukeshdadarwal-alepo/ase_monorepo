package com.alepo.se.rest.api.pojo;

import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.ws.rs.core.Response;


/**
 * The RestResponse class handles the creation and management of REST API responses in the
 * Alepo system.
 *
 * This class is responsible for managing response data including error codes, messages,
 * and key parameters. It provides functionality to create standardized HTTP responses
 * with appropriate status codes and handles various response scenarios including success,
 * authentication failures, and error conditions.
 *
 * @author Alepo Engineering
 * @AIGeneratedComment
 */
public class RestResponse
{

    private final Log _log = LogFactoryUtil.getLog(this.getClass());
    /** The error code. */
    private String errorCode;
    /** The error message. */
    private String errorMessage;
    /** The key param array. */
    private JSONArray keyParamArray;
    /** The key param. */
    private JSONObject keyParam;
    /** The Constant NEWLINE_TAB. */
    private static final Object NEWLINE_TAB = "\n\t";
    /** The Constant KEYPARAM_EQUAL. */
    private static final Object KEYPARAM_EQUAL = ", result[]=[";
    /** The Constant KEYPARAMARRAY_EQUAL. */
    private static final Object KEYPARAMARRAY_EQUAL = ", results[]=[";
    /** The Constant ERRORCODE_EQUAL. */
    private static final Object ERRORCODE_EQUAL = "errorCode=";
    /** The Constant ERROR_MESSAGE_EQUAL. */
    private static final Object ERROR_MESSAGE_EQUAL = ", errorMessage=";
    // The same set is member is of delegateResponse
    protected Set<Long> successStatusCodes = new HashSet<Long>(Arrays.asList(0L, 200L, 1016001L, 1018001L));
    //
    protected String version = StringPoolExt.BLANK;


    /**
     * The default constructor for RestResponse. Initializes a new RestResponse instance
     * with default values.
     *
     * @AIGeneratedComment
     */
    public RestResponse()
    {
    }


    /**
     * The constructor RestResponse, creates a new instance with specified version.
     *
     * @param version The version string to be used for this response
     * @AIGeneratedComment
     */
    public RestResponse(String version)
    {
        this.version = version;
    }


    /**
     * The method getKeyParamArray, retrieves the JSON array of key parameters. Returns
     * null if the keyParamArray is not initialized.
     *
     * @return JSONArray The array of key parameters, or null if not set
     * @AIGeneratedComment
     */
    public JSONArray getKeyParamArray()
    {
        if (keyParamArray == null)
        {
            return keyParamArray;
        }
        return keyParamArray;
    }


    /**
     * The method setKeyParamArray, sets the JSON array of key parameters. Only sets the
     * value if the provided array is not null.
     *
     * @param keyParamArray The JSON array to set as key parameters
     * @AIGeneratedComment
     */
    public void setKeyParamArray(JSONArray keyParamArray)
    {
        if (keyParamArray != null)
        {
            this.keyParamArray = keyParamArray;
        }
    }


    /**
     * The method getErrorCode, retrieves the error code associated with this response.
     *
     * @return String The error code value
     * @AIGeneratedComment
     */
    public String getErrorCode()
    {
        return errorCode;
    }


    /**
     * The method setErrorCode, sets the error code for this response.
     *
     * @param errorCode The error code to set
     * @AIGeneratedComment
     */
    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }


    /**
     * The method getErrorMessage, retrieves the error message associated with this
     * response.
     *
     * @return String The error message
     * @AIGeneratedComment
     */
    public String getErrorMessage()
    {
        return errorMessage;
    }


    /**
     * The method setErrorMessage, sets the error message for this response.
     *
     * @param errorMessage The error message to set
     * @AIGeneratedComment
     */
    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }


    /**
     * The method getKeyParam, retrieves the JSON object containing key parameters.
     * Returns null if the keyParam is not initialized.
     *
     * @return JSONObject The key parameters object, or null if not set
     * @AIGeneratedComment
     */
    public JSONObject getKeyParam()
    {
        if (keyParam == null)
        {
            return null;
        }
        return keyParam;
    }


    /**
     * The method setKeyParam, sets the JSON object of key parameters. Only sets the value
     * if the provided object is not null.
     *
     * @param keyParams The JSON object to set as key parameters
     * @AIGeneratedComment
     */
    public void setKeyParam(JSONObject keyParams)
    {
        if (keyParams != null)
        {
            this.keyParam = keyParams;
        }
    }


    /**
     * The method toString, creates a string representation of the RestResponse object.
     * Includes error code, error message, key parameters, and key parameter array in the
     * output.
     *
     * @return String The string representation of the RestResponse object
     * @AIGeneratedComment
     */
    public String toString()
    {
        // Pre-size StringBuilder for better performance
        // Estimate: opening brace(1) + errorCode label(10) + errorCode(10) + 
        // errorMessage label(15) + errorMessage(50) + keyparam label(15) + 
        // keyParam(100) + keyParamArray label(15) + keyParamArray(200)
        StringBuilder buff = new StringBuilder(416);
        buff.append(StringPoolExt.OPENING_CURLY_BRACE);
        buff.append(ERRORCODE_EQUAL);
        buff.append(errorCode);
        buff.append(ERROR_MESSAGE_EQUAL);
        buff.append(errorMessage);
        buff.append(KEYPARAM_EQUAL);
        buff.append(keyParam);
        buff.append(KEYPARAMARRAY_EQUAL);
        buff.append(keyParamArray);
        return buff.toString();
    }


    /**
     * The method toStringWithErrorCode, creates a JSON string representation including
     * error details. Processes the response data and converts it to a JSON string format
     * with error code mapping.
     *
     * @return String JSON string representation of the response with error details
     * @AIGeneratedComment
     */
    protected String toStringWithErrorCode()
    {
        JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
        /**
         * TODO: This is the correct place for errorCode to errorKey mapping which is
         * currently done in EMSRestConverter.createResponseObject using
         * EMSRestConverter.mapErrorKeyToErrorCode -- once this change is done there is no
         * need of customized EMSRestConvertor
         */
        repObjKeyParam.put("errorCode", getErrorCode());
        repObjKeyParam.put("errorMessage", getErrorMessage());
        String arrayResponseKey = "response";
        if (getKeyParam() != null && getKeyParam().keySet().contains("listName"))
        {
            arrayResponseKey = String.valueOf(getKeyParam().get("listName"));
            getKeyParam().remove("listName");
        }
        if (getKeyParam() != null && getKeyParam().length() > 0)
        {
            if (version.equalsIgnoreCase("CRM-11.x"))
            {
                repObjKeyParam.put(arrayResponseKey, getKeyParam());
            }
            else
            {
                // Replace iterator with enhanced for loop for better performance
                for (String key : getKeyParam().keySet())
                {
                    repObjKeyParam.put(key, tryToParseJSON(getKeyParam().get(key)));
                }
            }
        }
        if (getKeyParamArray() != null && getKeyParamArray().length() > 0)
        {
            repObjKeyParam.put(arrayResponseKey, parseNestedJsonArrayElements());
        }
        return repObjKeyParam.toString();
    }


    /**
     * The method tryToParseJSON, attempts to parse an object as JSON. First attempts to
     * parse as JSONObject, then as JSONArray, returns original object if parsing fails.
     *
     * @param object The object to parse as JSON
     * @return Object The parsed JSON object or the original object if parsing fails
     * @AIGeneratedComment
     */
    protected Object tryToParseJSON(Object object)
    {
        try
        {
            return JSONFactoryUtil.createJSONObject((String) object);
        }
        catch (Exception e)
        {
            try
            {
                return JSONFactoryUtil.createJSONArray((String) object);
            }
            catch (Exception e2)
            {
                // TODO: handle exception
            }
            return object;
        }
    }


    /**
     * The method createResponse, creates an HTTP response based on the error code.
     * Determines the appropriate HTTP status code and creates a response with or without
     * error details.
     *
     * @param withErrorCode Boolean flag indicating whether to include error code in
     *            response
     * @return Response The HTTP response object
     *
     *         This method needs to be changed to return the http status code depending on
     *         the delegate.statusCode and the Error_Messages.properties needs to be
     *         changed to categorize all the status code as per status code Example : from
     *         RECORD_NOT_FOUND=100000103 should be changed
     *         ...................................... to RECORD_NOT_FOUND=204000001
     *         (204-000-001) ....................................... Explanation :
     *         ([http_status_code]-[module_id]-[error_id]).......................... OR
     *         for specific error code to SUBSCRIBER_RECORD_NOT_FOUND=204000001
     *         (204-100-001) For mandatory message which is client side error of status
     *         400 Http Status Code : The 422 (Unprocessable Entity) For subscriber Id
     *         missing , it should be MESSAGE_MANDATORY_PARAMETER_MISSING=422100001 -
     *         ([http_status_Unprocessable_entiry]-[subscriber_module_id]-[subscriber_error_id])
     *         For inventory missing while adding subscriber, it should be
     *         MESSAGE_MANDATORY_PARAMETER_MISSING=422100002 -
     *         ([http_status_Unprocessable_entiry]-[subscriber_module_id]-[subscriber_error_id])
     *
     * @param withErrorCode Boolean flag indicating whether to include error code in
     *            response
     * @return Response The HTTP response object
     *
     */
    public Response createResponse(boolean withErrorCode)
    {
        if (successStatusCodes.contains(GetterUtil.getLong(getErrorCode(), -1)))
        {
            return httpResponse(200, withErrorCode);
        }
        else if (getErrorCode()
                .equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_CONTENT_NOT_FOUND))))
        {
            return httpResponse(204, withErrorCode);
        }
        else if (getErrorCode()
                .equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_UNKNOWN_ERROR))))
        {
            return httpResponse(500, withErrorCode);
        }
        else if (getErrorCode()
                .equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE)))
                || getErrorCode().equals("authenticationFailed"))
        {
            return httpResponseWithMessage(401);
        }
        else if (getErrorCode().equals(String
                .valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INSUFFICIENT_ROLE))))
        {
            return httpResponseWithMessage(403);
        }
        else if (getErrorCode()
                .equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_RESOURCE_NOT_FOUND)))
                || getErrorCode().equals("resourceNotFound") 
                || getErrorCode().equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_RECORD_NOT_FOUND) )))
        {
            return httpResponseWithMessage(404);
        }
        else if (getErrorCode().equals(String
                .valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_USER_NOT_ALLOWED_TO_PERFORM_OPERATION))))
        {
            return httpResponseWithMessage(403);
        }
        else
        {
            return httpResponseWithMessage(400);
        }
    }


    /**
     * The method toStringWithoutErrorCode, creates a JSON string representation without
     * error details. Processes the response data and converts it to a JSON string format
     * without error code mapping.
     *
     * @return String JSON string representation of the response without error details
     * @AIGeneratedComment
     */
    private String toStringWithoutErrorCode()
    {
        JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
        String arrayResponseKey = "response";
        if (getKeyParam() != null && getKeyParam().keySet().contains("JsonResponse"))
        {
            return getKeyParam().get("JsonResponse").toString();
        }
        if (getKeyParam() != null && getKeyParam().keySet().contains("listName"))
        {
            arrayResponseKey = String.valueOf(getKeyParam().get("listName"));
            getKeyParam().remove("listName");
        }
        if (getKeyParam() != null && getKeyParam().length() > 0)
        {
            // Replace iterator with enhanced for loop for better performance
            for (String key : getKeyParam().keySet())
            {
                repObjKeyParam.put(key, getKeyParam().get(key));
            }
        }
        if (getKeyParamArray() != null && getKeyParamArray().length() > 0)
        {
            repObjKeyParam.put(arrayResponseKey, parseNestedJsonArrayElements());
        }
        return repObjKeyParam.toString();
    }


    /**
     * Parses a JSONArray containing nested JSON elements. This method processes each
     * element in the array, attempting to parse any nested JSON structures within them.
     * 
     * The method performs the following operations: 1. Validates the input array for null
     * or empty conditions 2. Creates a new JSONArray to store processed elements 3.
     * Iterates through each element in the input array 4. Processes each element to
     * handle any nested JSON structures
     * 
     * @return JSONArray A new array containing all processed elements with parsed nested
     *         JSON structures. Returns an empty JSONArray if input is null or empty.
     */
    private JSONArray parseNestedJsonArrayElements()
    {
        if (getKeyParamArray() == null || getKeyParamArray().length() == 0)
        {
            return JSONFactoryUtil.createJSONArray();
        }
        JSONArray processedArray = JSONFactoryUtil.createJSONArray();
        for (int i = 0; i < getKeyParamArray().length(); i++)
        {
            JSONObject processedObject = parseJsonElement(getKeyParamArray().get(i));
            if (processedObject != null)
            {
                processedArray.put(processedObject);
            }
        }
        return processedArray;
    }


    /**
     * Parses a single JSON element and processes any nested JSON structures within it.
     * This method converts the input element to a JSON object and processes all its
     * key-value pairs.
     * 
     * The method performs the following steps: 1. Converts the input element to a JSON
     * object 2. Creates a new JSON object to store processed values 3. Iterates through
     * all keys in the input object 4. Processes each value, parsing any nested JSON
     * structures
     * 
     * @param element The object to be parsed as a JSON element. Should be a valid JSON
     *            string representation.
     * @return JSONObject A new JSON object with all nested structures properly parsed.
     *         Returns null if parsing fails.
     */
    private JSONObject parseJsonElement(Object element)
    {
        try
        {
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject(String.valueOf(element));
            JSONObject processedObject = JSONFactoryUtil.createJSONObject();
            Iterator<String> keys = jsonObject.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                Object value = jsonObject.get(key);
                processedObject.put(key, tryToParseJSON(value));
            }
            return processedObject;
        }
        catch (Exception e)
        {
            _log.debug("Failed to parse JSON element: " + e.getMessage());
            return null;
        }
    }


    /**
     * The method httpResponse, creates an HTTP response with specified status code.
     * Creates response with or without error code based on the withErrorCode parameter.
     *
     * @param statusCode The HTTP status code to use
     * @param withErrorCode Boolean flag indicating whether to include error code
     * @return Response The HTTP response object
     * @AIGeneratedComment
     */
    private Response httpResponse(int statusCode, boolean withErrorCode)
    {
        Response response = null;
        if (withErrorCode)
        {
            response = Response.status(statusCode).entity(toStringWithErrorCode()).build();
        }
        else
        {
            response = Response.status(statusCode).entity(toStringWithoutErrorCode()).build();
        }
        _log.debug("Rest request ended, returning response !");
        return response;
    }


    /**
     * The method httpResponseWithMessage, creates an HTTP response with error details.
     * Creates a response including error code and message with the specified status code.
     *
     * @param statusCode The HTTP status code to use
     * @return Response The HTTP response object with error details
     * @AIGeneratedComment
     */
    private Response httpResponseWithMessage(int statusCode)
    {
        JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
        repObjKeyParam.put("errorCode", getErrorCode());
        repObjKeyParam.put("errorMessage", getErrorMessage());
        _log.debug("Rest request ended, returning response !");
        return Response.status(statusCode).entity(repObjKeyParam.toString()).build();
    }
}
