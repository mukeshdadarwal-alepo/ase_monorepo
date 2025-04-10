package com.alepo.se.rest.api.util;

import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.audit.AuditRequestThreadLocal;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.servlet.PortalSessionContext;
import com.liferay.portal.kernel.servlet.PortalSessionThreadLocal;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.GetterUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MultivaluedHashMap;
import javax.ws.rs.core.MultivaluedMap;


public class RestUtil
{

    private final static Log logger_ = LogFactoryUtil.getLog(RestUtil.class);
    private static final String CONTENT_TYPE_HEADER = "Content-Type";
    private static final String JSON_CONTENT_TYPE = "application/json";
    private static final String FORM_PARAM_SEPARATOR = "&";
    private static final String KEY_VALUE_SEPARATOR = "=";


    public static boolean validateQueryParam(MultivaluedMap<String, String> queryParams, String[] requiredKeys, boolean allowNone)
    {
        boolean isRequiredKeyExist = true;
        for (String key : requiredKeys)
        {
            if (!queryParams.containsKey(key))
            {
                isRequiredKeyExist = false;
                break;
            }
        }
        if (queryParams.size() == 0 && allowNone)
        {
            return true;
        }
        else if (!isRequiredKeyExist)
        {
            queryParams.add("invalidQueryParam", GetterUtil.getString(queryParams.entrySet().stream().findFirst().get().getKey(), StringPool.BLANK));
        }
        return isRequiredKeyExist;
    }
    /**
     * Clears and invalidates the HTTP session associated with the given request. This
     * method performs thorough cleanup of session-related data and contexts.
     *
     * @param httpServletRequest The HTTP servlet request object
     */
    public static void clearAndInvalidateSession(HttpServletRequest httpServletRequest)
    {
        logger_.trace("trying to clear and invalidate the session ");
        HttpSession session = httpServletRequest.getSession(false);
        if (session != null)
        {
            session.setMaxInactiveInterval(1);
            httpServletRequest.removeAttribute("HTTPS_INITIAL");
            PortalSessionContext.remove(session.getId());
            SessionMessages.clear(httpServletRequest);
            session.invalidate();
        }
        AuditRequestThreadLocal.removeAuditThreadLocal();
        ServiceContextThreadLocal.pushServiceContext(null);
        if (PortalSessionThreadLocal.getHttpSession() != null)
        {
            PortalSessionThreadLocal.setHttpSession(null);
        }
    }

    /**
    * The method processRequestBody, processes HTTP request bodies in multiple formats and converts them to a uniform parameter map.
    * 
    * This utility method handles both JSON and URL-encoded form data by detecting the content type from HTTP headers.
    * For JSON input, it parses the content into a JSONObject and extracts all key-value pairs.
    * For form data, it splits the input string by separators and extracts individual parameters.
    * The method performs null checks on inputs to prevent NullPointerExceptions and handles parsing exceptions gracefully.
    * 
    * @param jsonBody The request body as string, which can be either JSON or form-encoded data
    * @param headers HTTP headers containing content type information
    * @return MultivaluedMap containing all parameters extracted from the input, with keys and their corresponding values
    * @throws JSONException If the JSON parsing fails due to malformed input
    * @throws IllegalArgumentException If the input contains invalid format
    * @AIGeneratedComment.
    */
    public static final MultivaluedMap<String, String> processRequestBody(String jsonBody, HttpHeaders headers)
    {
        MultivaluedMap<String, String> formParams = new MultivaluedHashMap<>();
        if (headers == null || jsonBody == null)
        {
            return formParams;
        }
        String contentType = headers.getHeaderString(CONTENT_TYPE_HEADER);
        if (contentType != null && contentType.contains(JSON_CONTENT_TYPE))
        {
            try
            {
                JSONObject jsonObject = JSONFactoryUtil.createJSONObject(jsonBody);
                // Convert JSON to form parameters
                for (String key : jsonObject.keySet())
                {
                    Object value = jsonObject.get(key);
                    if (value != null)
                    {
                        formParams.add(key, value.toString());
                    }
                }
            }
            catch (JSONException e)
            {
                logger_.error("Error parsing JSON input: " + e.getMessage(), e);
            }
            catch (IllegalArgumentException e)
            {
                logger_.error("Invalid JSON format: " + e.getMessage(), e);
            }
        }
        else if (!jsonBody.isEmpty())
        {
            // This handles the case when the body contains "key1=value1&key2=value2" format
            String[] pairs = jsonBody.split(FORM_PARAM_SEPARATOR);
            for (String pair : pairs)
            {
                if (!pair.isEmpty())
                {
                    String[] keyValue = pair.split(KEY_VALUE_SEPARATOR, 2);
                    if (keyValue.length == 2)
                    {
                        String key = keyValue[0];
                        String value = keyValue[1];
                        formParams.add(key, value);
                    }
                }
            }
        }
        return formParams;
    }
}
