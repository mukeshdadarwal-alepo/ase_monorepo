package com.alepo.se.rest.api.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.pojo.KeyParam;
import com.alepo.se.workflow.pojo.KeyParamArray;
import com.alepo.se.workflow.pojo.Response;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.MultivaluedMap;

import org.apache.commons.lang.StringUtils;


public class RestConverter
{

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
        if (delegateResponse.getStatusCode() == 0 || delegateResponse.getStatusCode() == 1016001 || delegateResponse.getStatusCode() == 1018001)
        {
            List<KeyParam> listKeyParam = new ArrayList<KeyParam>();
            List<KeyParamArray> listKeyParamArray = new ArrayList<KeyParamArray>();
            KeyParamArray[] keyParamArrays = null;
            for (Entry<String, Object> entry : delegateResponse.getKeyparamMap().entrySet())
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
        /**
         * The following code is added for AAA EMS Specific changes , to meet the
         * compatibility of errorCode and errorMessage responses.
         */
        if (delegateResponse.getKeyparamMap().containsKey("errorMsg"))
        {
            webserviceResponse.setErrorCode(delegateResponse.getStatusMessage());
            webserviceResponse.setErrorMessage(GetterUtil.getString(delegateResponse.getKeyparamMap().get("errorMsg"), StringPool.BLANK));
        }
        // TODO : The following code is specifically added to pass the ems ATDD test
        // cases, to correct it later with some better way
        if (delegateResponse.getStatusKey().equalsIgnoreCase(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE))
        {
            webserviceResponse.setErrorCode(delegateResponse.getStatusMessage());
            webserviceResponse.setErrorMessage("Incorrect User Name / Password for API authentication");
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
    private static Response setKeyParamsInResponse(Response webserviceResponse, List<KeyParam> listKeyParam, List<KeyParamArray> listKeyParamArray,
            KeyParamArray[] keyParamArrays)
    {
        KeyParam[] keyParams = new KeyParam[listKeyParam.size()];
        int count = 0;
        for (KeyParam keyParam : listKeyParam)
        {
            keyParams[count++] = keyParam;
        }
        for (KeyParamArray keyParamArray : listKeyParamArray)
        {
            keyParamArrays[count++] = keyParamArray;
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
    private static KeyParamArray[] getKeyParams(Entry<String, Object> entry)
    {
        KeyParamArray[] keyParamArrays;
        Map<String, String>[] maps = (Map[]) entry.getValue();
        keyParamArrays = new KeyParamArray[maps.length];
        int count = 0;
        for (Map<String, String> map : maps)
        {
            keyParamArrays[count] = new KeyParamArray();
            List<KeyParam> keyParamList = new ArrayList<>();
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
            keyParams = new KeyParam[keyParamList.size()];
            int counter = 0;
            for (KeyParam keyParam : keyParamList)
            {
                keyParams[counter++] = keyParam;
            }
            keyParamArrays[count++].setKeyParam(keyParams);
        }
        return keyParamArrays;
    }


    public static RestResponse createRestResponse(DelegateResponse delegateResponse)
    {
        Response responseObject = RestConverter.createResponseObject(delegateResponse);
        //
        RestResponse restResponse = new RestResponse();
        restResponse.setErrorCode(responseObject.getErrorCode());
        restResponse.setErrorMessage(responseObject.getErrorMessage());
        KeyParam[] responseKeyParam = responseObject.getKeyParam();
        // Set RestResponse Object values
        if (responseKeyParam != null)
        {
            JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
            for (KeyParam param : responseKeyParam)
            {
                repObjKeyParam.put(param.getKey(), param.getValue());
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
                    repObjKeyParam.put(param.getKey(), param.getValue());
                }
                keyParamArray.put(repObjKeyParam);
            }
            restResponse.setKeyParamArray(keyParamArray);
        }
        return restResponse;
    }


    public static DelegateContext convertRequestToDelegateContext(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
            throws AlepoCustomException
    {
        DelegateContext context = new DelegateContext();
        Map<String, Object> keyparamMap = formParams.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().get(0)));
        String operation = getOperationNameOrThrowError(keyparamMap);
        try
        {
            User user = getUser(httpServletRequest);
            if (user == null)
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, "User not found!");
            }
            else if (!user.isActive())
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INACTIVE_USER,
                        "System user account is not Active");
            }
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            if (!UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "API", user.getUserId(), true))
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INSUFFICIENT_ROLE,
                        "Insufficient Role - API - [subsystemId=" + user.getUserId() + "]");
            }
            context.setOperationCode(operation);
            context.getKeyparamMap().putAll(keyparamMap);
            context.setUser(user);
            context.setValue("performBy", user.getUserId());
            if (StringUtils.isEmpty(user.getFullName()))
            {
                context.setSource(user.getScreenName().toLowerCase());
            }
            else
            {
                context.setSource(user.getFullName());
            }
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, e.getMessage());
        }
        return context;
    }


    private static String getOperationNameOrThrowError(Map<String, Object> keyparamMap) throws AlepoCustomException
    {
        if (keyparamMap.containsKey(StringPoolExt.OPERATION))
        {
            return GetterUtil.getString(keyparamMap.get(StringPoolExt.OPERATION));
        }
        throw new AlepoCustomException(BasicErrorCodes.KEY_OPERATION_NOT_SUPPORTED);
    }


    private static User getUser(HttpServletRequest httpServletRequest) throws PortalException
    {
        User user = PortalUtil.getUser(httpServletRequest);
        return user.isDefaultUser() ? null : user;
    }
}
