package com.alepo.se.rest.api.util;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.TimeZoneHelper;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.pojo.KeyParam;
import com.alepo.se.workflow.pojo.KeyParamArray;
import com.alepo.se.workflow.pojo.Response;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;

import javax.ws.rs.core.MultivaluedMap;

import org.apache.commons.lang.StringUtils;


public class RestConverter
{

    private static final Log logger_ = LogFactoryUtil.getLog(RestConverter.class);


    /**
     * Creates the response object.
     *
     * @param delegateResponse the delegate response
     * @return the response
     */
    public static Response createResponseObject(DelegateResponse delegateResponse)
    {
        Response webserviceResponse = new Response();
        webserviceResponse.setErrorCode(String.valueOf(delegateResponse.getStatusCode()));
        webserviceResponse.setErrorMessage(delegateResponse.getStatusMessage());
        if (delegateResponse.isSucceeded())
        {
            // Pre-size collections based on expected size
            Map<String, Object> keyparamMap = delegateResponse.getKeyparamMap();
            int mapSize = keyparamMap.size();
            List<KeyParam> listKeyParam = new ArrayList<KeyParam>(mapSize);
            List<KeyParamArray> listKeyParamArray = new ArrayList<KeyParamArray>();
            KeyParamArray[] keyParamArrays = null;
            for (Entry<String, Object> entry : keyparamMap.entrySet())
            {
                if (entry.getKey().equals("rowMap"))
                {
                    keyParamArrays = getKeyParams(entry);
                }
                else
                {
                    String value = String.valueOf(entry.getValue());
                    value = value.equalsIgnoreCase("NULL") ? StringPool.BLANK : value;
                    KeyParam keyParam = new KeyParam();
                    keyParam.setKey(entry.getKey());
                    keyParam.setValue(value);
                    listKeyParam.add(keyParam);
                }
            }
            webserviceResponse = setKeyParamsInResponse(webserviceResponse, listKeyParam, listKeyParamArray, keyParamArrays);
        }
        return webserviceResponse;
    }


    /**
     * Sets the key params in response.
     *
     * @param webserviceResponse the webservice response
     * @param listKeyParam the list key param
     * @param listKeyParamArray the list key param array
     * @param keyParamArrays the key param arrays
     * @return the response
     */
    protected static Response setKeyParamsInResponse(Response webserviceResponse, List<KeyParam> listKeyParam, List<KeyParamArray> listKeyParamArray,
            KeyParamArray[] keyParamArrays)
    {
        // Use toArray() for better performance
        KeyParam[] keyParams = listKeyParam.toArray(new KeyParam[listKeyParam.size()]);
        // This loop seems incorrect - it's trying to assign to keyParamArrays which might
        // be null
        // Keep the original logic but add null check
        if (keyParamArrays != null && listKeyParamArray.size() > 0)
        {
            int count = 0;
            for (KeyParamArray keyParamArray : listKeyParamArray)
            {
                if (count < keyParamArrays.length)
                {
                    keyParamArrays[count++] = keyParamArray;
                }
            }
        }
        webserviceResponse.setKeyParam(keyParams);
        webserviceResponse.setKeyParamArray(keyParamArrays);
        return webserviceResponse;
    }


    /**
     * Gets the key params.
     *
     * @param entry the entry
     * @return the key params
     */
    @SuppressWarnings("unchecked")
    protected static KeyParamArray[] getKeyParams(Entry<String, Object> entry)
    {
        KeyParamArray[] keyParamArrays;
        Map<String, String>[] maps = (Map[]) entry.getValue();
        keyParamArrays = new KeyParamArray[maps.length];
        int count = 0;
        for (Map<String, String> map : maps)
        {
            keyParamArrays[count] = new KeyParamArray();
            // Pre-size list based on map size
            List<KeyParam> keyParamList = new ArrayList<>(map.size());
            KeyParam[] keyParams = null;
            for (Entry<String, String> newEntry : map.entrySet())
            {
                String value = String.valueOf(newEntry.getValue());
                value = value.equalsIgnoreCase("NULL") ? StringPool.BLANK : value;
                KeyParam kp = new KeyParam();
                kp.setKey(newEntry.getKey());
                kp.setValue(value);
                keyParamList.add(kp);
            }
            // Use toArray() for better performance
            keyParams = keyParamList.toArray(new KeyParam[keyParamList.size()]);
            keyParamArrays[count++].setKeyParam(keyParams);
        }
        return keyParamArrays;
    }


    public static RestResponse createRestResponse(DelegateResponse delegateResponse)
    {
        Response responseObject = RestConverter.createResponseObject(delegateResponse);
        //
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        TimeZone tenantTimeZone = null;
        try
        {
            User user = UserLocalServiceUtil.getUser(serviceContext.getUserId());
            tenantTimeZone = user.getTimeZone();
        }
        catch (PortalException e)
        {
            logger_.error("Error Occured While fetching the Teant TimeZone : " + e.getMessage());
        }
        String version = String.valueOf(serviceContext.getAttribute("version"));
        RestResponse restResponse = new RestResponse(version);
        restResponse.setErrorCode(responseObject.getErrorCode());
        restResponse.setErrorMessage(responseObject.getErrorMessage());
        KeyParam[] responseKeyParam = responseObject.getKeyParam();
        // Note: If 'dateKeys' is not configured, ConfUtil returns blank as fallback,
        // disabling date conversion for all keys.
        // Configure 'dateKeys' with comma-separated key names (e.g.,
        // "createdDate,modifiedDate") to enable conversion for matching keys.
        Set<String> dateKeysSet = Arrays.stream(ConfUtil.get("dateKeys", StringPoolExt.BLANK).split(",")).filter(StringUtils::isNotBlank)
                .map(String::toLowerCase).collect(Collectors.toSet());
        if (responseKeyParam != null)
        {
            JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
            for (KeyParam param : responseKeyParam)
            {
                if (dateKeysSet.contains(param.getKey().toLowerCase()))
                {
                    repObjKeyParam.put(param.getKey(), convertDateToTenantTimeZone(param.getValue(), tenantTimeZone));
                }
                else
                {
                    repObjKeyParam.put(param.getKey(), param.getValue());
                }
            }
            restResponse.setKeyParam(repObjKeyParam);
        }
        //
        KeyParamArray[] responseKeyParamArray = responseObject.getKeyParamArray();
        if (responseKeyParamArray != null)
        {
            JSONArray keyParamArray = JSONFactoryUtil.createJSONArray();
            for (KeyParamArray paramArray : responseKeyParamArray)
            {
                KeyParam[] responseKeyParam1 = paramArray.getKeyParam();
                JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
                for (KeyParam param : responseKeyParam1)
                {
                    if (dateKeysSet.contains(param.getKey().toLowerCase()))
                    {
                        repObjKeyParam.put(param.getKey(), convertDateToTenantTimeZone(param.getValue(), tenantTimeZone));
                    }
                    else
                    {
                        repObjKeyParam.put(param.getKey(), param.getValue());
                    }
                }
                keyParamArray.put(repObjKeyParam);
            }
            restResponse.setKeyParamArray(keyParamArray);
        }
        return restResponse;
    }


    private static String convertDateToTenantTimeZone(String value, TimeZone tenantTimeZone)
    {
        if (StringUtils.isBlank(value))
        {
            return value;
        }
        Date parsedDate = null;
        // Attempt to parse using the OBJ date format (yyyy-MM-dd HH:mm:ss.S)
        SimpleDateFormat sdf = new SimpleDateFormat(AjaxHelper.OBJECT_DATE_FORMAT);
        sdf.setTimeZone(TimeZone.getDefault());
        try
        {
            parsedDate = sdf.parse(value);
        }
        catch (ParseException ignored)
        {
            // If OBJ format fails, attempt to parse using the configured date format
            SimpleDateFormat sdf2 = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            sdf2.setTimeZone(TimeZone.getDefault());
            try
            {
                parsedDate = sdf2.parse(value);
            }
            catch (ParseException e)
            {
                // Both parsing attempts failed; proceed without conversion
            }
        }
        if (parsedDate != null && tenantTimeZone != null)
        {
            return TimeZoneHelper.convertDateToTenantPreferredTimeZone(parsedDate, tenantTimeZone).trim();
        }
        if (parsedDate == null && tenantTimeZone != null)
        {
            logger_.warn("Timezone conversion failed - unable to convert date value " + value + " to tenant timezone");
        }
        return value.trim();
    }


    public static DelegateContext convertRequestToDelegateContext(String operation, MultivaluedMap<String, String> formParams)
            throws AlepoCustomException
    {
        // Validate all form parameters for security threats before processing
        for (Map.Entry<String, List<String>> entry : formParams.entrySet()) {
            String key = entry.getKey();
            List<String> values = entry.getValue();
            if (values != null) {
                for (String value : values) {
                    if (value != null && !value.isEmpty()) {
                        InputValidationUtil.ValidationResult validationResult = 
                            InputValidationUtil.validateInput(value, key);
                        if (!validationResult.isValid()) {
                            logger_.error("Input validation failed for field: " + key + 
                                        " - Reason: " + validationResult.getReason());
                            throw new AlepoCustomException(operation, "400", 
                                        "Invalid request parameters");
                        }
                    }
                }
            }
        }
        
        // Replace stream with traditional loop for better performance
        Map<String, Object> keyparamMap = new HashMap<>(formParams.size());
        for (Map.Entry<String, List<String>> entry : formParams.entrySet())
        {
            String key = entry.getKey();
            List<String> values = entry.getValue();
            if (!StringPool.BLANK.equalsIgnoreCase(key) && values != null && !values.isEmpty() && values.get(0) != null)
            {
                keyparamMap.put(key, values.get(0));
            }
        }
        return convertContextToDelegateContextFromMap(operation, keyparamMap);
    }


    public static DelegateContext convertRequestToDelegateContext(String operation, Map<String, String[]> parameterMap) throws AlepoCustomException
    {
        // Validate all parameters for security threats before processing
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
            String key = entry.getKey();
            String[] values = entry.getValue();
            if (values != null) {
                for (String value : values) {
                    if (value != null && !value.isEmpty()) {
                        InputValidationUtil.ValidationResult validationResult = 
                            InputValidationUtil.validateInput(value, key);
                        if (!validationResult.isValid()) {
                            logger_.error("Input validation failed for field: " + key + 
                                        " - Reason: " + validationResult.getReason());
                            throw new AlepoCustomException(operation, "400", 
                                        "Invalid request parameters");
                        }
                    }
                }
            }
        }
        
        // Replace stream with traditional loop for better performance
        Map<String, Object> keyparamMap = new HashMap<>(parameterMap.size());
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet())
        {
            String key = entry.getKey();
            String[] values = entry.getValue();
            if (!StringPool.BLANK.equalsIgnoreCase(key) && values != null && values.length > 0 && values[0] != null)
            {
                keyparamMap.put(key, values[0]);
            }
        }
        return convertContextToDelegateContextFromMap(operation, keyparamMap);
    }


    private static DelegateContext convertContextToDelegateContextFromMap(String operation, Map<String, Object> keyparamMap)
            throws AlepoCustomException
    {
        keyparamMap.entrySet().removeIf(entry -> "operation".equalsIgnoreCase(entry.getKey()));
        DelegateContext context = new DelegateContext();
        try
        {
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            User user = UserLocalServiceUtil.getUser(serviceContext.getUserId());
            UserObjectThreadLocal.setObject(
                    new UserThreadObject(user, serviceContext.getHeaders().getOrDefault("x-forwarded-for", serviceContext.getRemoteAddr())));
            context.setOperationCode(operation);
            context.getKeyparamMap().putAll(keyparamMap);
            context.setUser(user);
            context.setPerformedBy(user.getUserId());
            context.setSource(getSource(user));
            if (keyparamMap.containsKey("affiliateIndex"))
            {
                context.setValue("raiseForAffiliateIndex", keyparamMap.get("affiliateIndex"));
            }
            long affiliateIndex = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId()).getAffiliateIndex();
            if (affiliateIndex != 0)
            {
                context.setValue("affiliateIndex", affiliateIndex);
                context.setValue("isMposRequest", Boolean.TRUE);
            }
            convertDatesToSystemTimeZone(context, user.getTimeZone());
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, e.getMessage());
        }
        return context;
    }


    private static void convertDatesToSystemTimeZone(DelegateContext context, TimeZone tenantTimeZone)
    {
        List<String> dateKeysList = Arrays.asList(ConfUtil.get("dateKeys", StringPoolExt.BLANK).split(StringPoolExt.COMMA));
        for (String key : dateKeysList)
        {
            if (context.containsKey(key))
            {
                context.setValue(key, TimeZoneHelper.convertToSystemTimeZone(context.getStringValue(key), tenantTimeZone));
            }
        }
    }


    private static String getOperationNameOrThrowError(Map<String, Object> keyparamMap) throws AlepoCustomException
    {
        if (keyparamMap.containsKey(StringPoolExt.OPERATION))
        {
            return GetterUtil.getString(keyparamMap.get(StringPoolExt.OPERATION));
        }
        throw new AlepoCustomException(BasicErrorCodes.KEY_OPERATION_NOT_SUPPORTED);
    }


    private static String getSource(User user)
    {
        try
        {
            return user.getExpandoBridge().hasAttribute("source")
                    ? GetterUtil.getString(user.getExpandoBridge().getAttribute("source"))
                    : user.getFullName();
        }
        catch (Exception e)
        {
            return user.getFullName();
        }
    }


    /**
     * Converts a JSON input string to a DelegateContext
     *
     * @param operation The operation name
     * @param jsonObject The JSON object containing parameters
     * @return DelegateContext with the operation and parameters set
     * @throws AlepoCustomException If there's an error during conversion
     *
     * @author aditi.sardeshpande
     */
    public static DelegateContext convertJsonToDelegateContext(String operation, org.json.JSONObject jsonObject) throws AlepoCustomException
    {
        try
        {
            // Pre-size map based on JSON object size
            final Map<String, Object> keyparamMap = new HashMap<>(jsonObject.length());
            // Extract all properties from the JSON object and put them in the map
            Iterator<String> keys = jsonObject.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                Object value = jsonObject.opt(key);
                // Handle different types of JSON values
                if (value instanceof org.json.JSONObject || value instanceof org.json.JSONArray)
                {
                    // For nested objects and arrays, convert to string representation
                    keyparamMap.put(key, value.toString());
                }
                else
                {
                    // For primitive types, add directly
                    keyparamMap.put(key, value);
                }
            }
            logger_.debug("Converted JSON to keyparamMap with " + keyparamMap.size() + " entries");
            return convertContextToDelegateContextFromMap(operation, keyparamMap);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error converting JSON to DelegateContext: " + e.getMessage());
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INVALID_JSON_RECEIVED);
        }
    }
}
