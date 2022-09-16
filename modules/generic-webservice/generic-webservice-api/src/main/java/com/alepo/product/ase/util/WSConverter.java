/*
 * Alepo Copyright
 */
package com.alepo.product.ase.util;

import com.alepo.product.ase.generic.KeyParamArray;
import com.alepo.product.ase.generic.Request;
import com.alepo.product.ase.generic.Response;
import com.alepo.product.ase.model.KeyParam;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.CompanyConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;


/**
 * The Class WSConverter.
 */
public final class WSConverter
{

    /** The Constant LOGGER. */
    private static final Log LOGGER = LogFactoryUtil.getLog(WSConverter.class);


    /**
     * Instantiates a new WS converter.
     */
    private WSConverter()
    {
        super();
    }


    /**
     * Process.
     *
     * @param wsRequest the ws request
     * @param operation the operation
     * @return the response
     * @throws AlepoCustomException the alepo custom exception
     */
    public static Response process(Request wsRequest, String operation) throws AlepoCustomException
    {
        DelegateContext request;
        DelegateResponse response;
        try
        {
            request = createRequestObject(wsRequest, operation);
            auothorizeSelfcareRequest(request);
        }
        catch (AlepoCustomException e)
        {
            LogFactoryUtil.getLog(WSConverter.class).fatal(e.getMessage(), e);
            response = new DelegateResponse();
            response.setStatus(e);
            return createResponseObject(response);
        }
        catch (AuthException e)
        {
            LogFactoryUtil.getLog(WSConverter.class).fatal(e.getMessage(), e);
            response = new DelegateResponse();
            response.setStatusKey(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            return createResponseObject(response);
        }
        response = DelegateHandler.getInstance().process(request);
        return createResponseObject(response);
    }


    private static void auothorizeSelfcareRequest(DelegateContext request) throws AlepoCustomException
    {
        if (request.getSource().equalsIgnoreCase("Selfcare Portal") && StringUtils.isEmpty(request.getStringValue("subscriberId"))
                && StringUtils.isEmpty(request.getStringValue("subscriberIndex")) && StringUtils.isEmpty(request.getStringValue("userId"))
                && StringUtils.isEmpty(request.getStringValue("userIndex")))
            throw new AlepoCustomException(BasicErrorCodes.KEY_SELFCARE_AUTHENTICATION_FAILURE);
    }


    /**
     * Creates the response object.
     *
     * @param delegateResponse the delegate response
     * @return the response
     */
    private static Response createResponseObject(DelegateResponse delegateResponse)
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
                    if (value != null && !value.equalsIgnoreCase("") && !value.equalsIgnoreCase("NULL"))
                    {
                        KeyParam keyParam = new KeyParam();
                        keyParam.setKey(entry.getKey());
                        keyParam.setValue(value);
                        listKeyParam.add(keyParam);
                    }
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
                if (value != null && !value.equalsIgnoreCase("") && !value.equalsIgnoreCase("NULL"))
                {
                    KeyParam kp = new KeyParam();
                    kp.setKey(newEntry.getKey());
                    kp.setValue(value);
                    keyParamList.add(kp);
                }
            }
            keyParams = new KeyParam[keyParamList.size()];
            int counter = 0;
            for (Object obj : keyParamList)
            {
                keyParams[counter++] = (KeyParam) obj;
            }
            keyParamArrays[count++].setKeyParam(keyParams);
        }
        return keyParamArrays;
    }


    /**
     * Creates the request object.
     *
     * @param request the request
     * @param operation the operation
     * @return the delegate context
     * @throws AuthException the auth exception
     */
    public static DelegateContext createRequestObject(Request request, String operation) throws AuthException
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode(operation);
        User user;
        try
        {
            user = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId());
            long userId = UserLocalServiceUtil.authenticateForBasic(PortalUtil.getDefaultCompanyId(), CompanyConstants.AUTH_TYPE_SN,
                    request.getSubSystemId(), request.getSubSystemPassword());
            if (userId == 0)
            {
                throw new AuthException(
                        "Failed to authenticate [subsystemId=" + request.getSubSystemId() + ", password=" + request.getSubSystemPassword() + "]");
            }
            if (!UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "API", userId, true))
            {
                LogFactoryUtil.getLog(WSConverter.class).error("UserId: " + userId + ", User Roles:" + user.getRoles());
                throw new AuthException("No Such User exist with Role API - [subsystemId=" + request.getSubSystemId() + ", password="
                        + request.getSubSystemPassword() + "]");
            }
            user = UserLocalServiceUtil.getUserById(userId);
            if (StringUtils.isEmpty(user.getFullName()))
            {
                ctx.setSource(user.getScreenName().toLowerCase());
            }
            else
            {
                ctx.setSource(user.getFullName());
            }
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            CompanyThreadLocal.setCompanyId(user.getCompanyId());
        }
        catch (AuthException e)
        {
            throw e;
        }
        catch (PortalException e)
        {
            LOGGER.trace(e);
        }
        catch (SystemException e)
        {
            LOGGER.trace(e);
        }
        ctx = setKeyParamInContext(request, ctx);
        return ctx;
    }


    /**
     * Sets the key param in context.
     *
     * @param request the request
     * @param ctx the ctx
     * @return the delegate context
     */
    private static DelegateContext setKeyParamInContext(Request request, DelegateContext ctx)
    {
        KeyParam[] keyParams = request.getKeyParam();
        for (KeyParam keyParam : keyParams)
        {
            String value = "";
            if (keyParam.getValue() != null)
            {
                value = keyParam.getValue();
            }
            if (keyParam.getKey() != null)
            {
                if (keyParam.getKey().equalsIgnoreCase("serviceSpeed"))
                {
                    value = value.replace("_", " ");
                }
                if (!keyParam.getKey().equalsIgnoreCase("commandName"))
                {
                    ctx.setValue(keyParam.getKey(), value);
                }
            }
        }
        return ctx;
    }
}
