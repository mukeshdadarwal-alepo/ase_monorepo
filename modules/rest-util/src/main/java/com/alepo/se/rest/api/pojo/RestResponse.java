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
    private Set<Long> successStatusCodes = new HashSet<Long>(Arrays.asList(0L, 200L, 1016001L, 1018001L));
    //
    private String version = StringPoolExt.BLANK;


    public RestResponse()
    {
    }


    public RestResponse(String version)
    {
        this.version = version;
    }


    /**
     * Gets the key param array.
     *
     * @return the keyParamArray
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
     * Sets the key param array.
     *
     * @param keyParamArray the keyParamArray to set
     */
    public void setKeyParamArray(JSONArray keyParamArray)
    {
        if (keyParamArray != null)
        {
            this.keyParamArray = keyParamArray;
        }
    }


    /**
     * Gets the error code.
     *
     * @return the errorCode
     */
    public String getErrorCode()
    {
        return errorCode;
    }


    /**
     * Sets the error code.
     *
     * @param errorCode the errorCode to set
     */
    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }


    /**
     * Gets the error message.
     *
     * @return the errorMessage
     */
    public String getErrorMessage()
    {
        return errorMessage;
    }


    /**
     * Sets the error message.
     *
     * @param errorMessage the errorMessage to set
     */
    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }


    /**
     * Gets the key param.
     *
     * @return the key param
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
     * Sets the key param.
     *
     * @param keyParams the new key param
     */
    public void setKeyParam(JSONObject keyParams)
    {
        if (keyParams != null)
        {
            this.keyParam = keyParams;
        }
    }


    /*
     * (non-Javadoc)
     *
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        StringBuilder buff = new StringBuilder(StringPoolExt.OPENING_CURLY_BRACE);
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


    private String toStringWithErrorCode()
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
            if (version.equalsIgnoreCase("CRM-v11.x"))
            {
                repObjKeyParam.put(arrayResponseKey, getKeyParam());
            }
            else
            {
                Iterator<String> iterator = getKeyParam().keySet().iterator();
                while (iterator.hasNext())
                {
                    String key = (String) iterator.next();
                    repObjKeyParam.put(key, tryToParseJSON(getKeyParam().get(key)));
                }
            }
        }
        if (getKeyParamArray() != null && getKeyParamArray().length() > 0)
        {
            repObjKeyParam.put(arrayResponseKey, getKeyParamArray());
        }
        return repObjKeyParam.toString();
    }


    private Object tryToParseJSON(Object object)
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
     * This method needs to be changed to return the http status code depending on the
     * delegate.statusCode and the Error_Messages.properties needs to be changed to
     * categorize all the status code as per status code Example : from
     * RECORD_NOT_FOUND=100000103 should be changed ......................................
     * to RECORD_NOT_FOUND=204000001 (204-000-001) .......................................
     * Explanation : ([http_status_code]-[module_id]-[error_id])..........................
     * OR for specific error code to SUBSCRIBER_RECORD_NOT_FOUND=204000001 (204-100-001)
     * For mandatory message which is client side error of status 400 Http Status Code :
     * The 422 (Unprocessable Entity) For subscriber Id missing , it should be
     * MESSAGE_MANDATORY_PARAMETER_MISSING=422100001 -
     * ([http_status_Unprocessable_entiry]-[subscriber_module_id]-[subscriber_error_id])
     * For inventory missing while adding subscriber, it should be
     * MESSAGE_MANDATORY_PARAMETER_MISSING=422100002 -
     * ([http_status_Unprocessable_entiry]-[subscriber_module_id]-[subscriber_error_id])
     *
     * @param withErrorCode
     * @return
     */
    public Response createResponse(boolean withErrorCode)
    {
        /**
         * what data is returned should not depend on the erroCode , it should return all
         * data received from delegateResponse
         */
        if (successStatusCodes.contains(GetterUtil.getLong(getErrorCode(), -1)))
        {
            return httpResponse(200, withErrorCode);
        }
        // ATDD is check for response body with errorCode 204 , instead of relying on http
        // error code, so following check is commented
        else if (getErrorCode()
                .equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_CONTENT_NOT_FOUND)))
        // || getErrorCode()
        // .equals(String.valueOf(StatusCodeUtil.getInstance().getStatusCode(StringPool.BLANK,
        // BasicErrorCodes.KEY_RECORD_NOT_FOUND)))
        )
        {
            // return Response.status(204).build();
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
                || getErrorCode().equals("resourceNotFound"))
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
            Iterator<String> iterator = getKeyParam().keySet().iterator();
            while (iterator.hasNext())
            {
                String key = (String) iterator.next();
                repObjKeyParam.put(key, getKeyParam().get(key));
            }
        }
        if (getKeyParamArray() != null && getKeyParamArray().length() > 0)
        {
            repObjKeyParam.put(arrayResponseKey, getKeyParamArray());
        }
        return repObjKeyParam.toString();
    }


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


    private Response httpResponseWithMessage(int statusCode)
    {
        JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
        repObjKeyParam.put("errorCode", getErrorCode());
        repObjKeyParam.put("errorMessage", getErrorMessage());
        _log.debug("Rest request ended, returning response !");
        return Response.status(statusCode).entity(repObjKeyParam.toString()).build();
    }
}
