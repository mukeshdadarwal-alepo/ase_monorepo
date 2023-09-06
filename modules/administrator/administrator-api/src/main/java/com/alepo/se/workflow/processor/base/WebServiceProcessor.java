/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.websevice.generic.BusinessDomainServiceSoap;
import com.alepo.websevice.generic.BusinessDomainServiceSoapServiceLocator;
import com.alepo.websevice.generic.KeyParam;
import com.alepo.websevice.generic.KeyParamArray;
import com.alepo.websevice.generic.Request;
import com.alepo.websevice.generic.Response;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsUtil;

import java.net.URL;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class WebServiceProcessor processes the web service request and calls the web
 * server to get the final parameter.
 */
@Component(service = RequestProcessorAbstract.class)
public class WebServiceProcessor extends RequestProcessorAbstract
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(WebServiceProcessor.class.getName());


    /**
     * Instantiates a new web service processor.
     * 
     * @param configurationParam the configuration param
     * @throws Exception the exception
     */
    public WebServiceProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Calls the web server.
     * 
     * @param endpointurl the endpointurl
     * @param request the request
     * @param operation the operation
     * @return the response
     */
    public Response callWebserver(String endpointurl, Request request, String operation)
    {
        logger_.info("endpointUrl: " + endpointurl);
        logger_.info("operation: " + operation);
        Response response = null;
        try
        {
            BusinessDomainServiceSoapServiceLocator locator = new BusinessDomainServiceSoapServiceLocator();
            BusinessDomainServiceSoap f = locator.getPortlet_ase_BusinessDomainService(new URL(endpointurl));
            response = f.ASE_BusinessService(request, operation);
            logger_.debug("response :" + response);
            logger_.debug("errorCode: " + response.getErrorCode());
            KeyParamArray[] keyParamArrays = response.getKeyParamArray();
            if ((response.getErrorCode().equals("0") || response.getErrorCode().equals("200")) && keyParamArrays != null)
            {
                for (KeyParamArray keyParamArray : keyParamArrays)
                {
                    KeyParam[] columns = keyParamArray.getKeyParam();
                    for (KeyParam column : columns)
                    {
                        logger_.debug("key: " + column.getKey() + ", value: " + column.getValue());
                    }
                }
            }
        }
        catch (Throwable th)
        {
            logger_.error(th.getMessage());
            logger_.debug(th);
        }
        return response;
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.
     * alepo .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        String currentCommand = ctx.getOperationCode();
        try
        {
            Request request = new Request();
            request.setSubSystemId(GetterUtil.getString(PropsUtil.get("ems.api.user")));
            request.setSubSystemPassword(GetterUtil.getString(PropsUtil.get("ems.api.password")));
            request.setSessionId(ctx.getSource());
            request.setKeyParam(getKeyParams(ctx.getKeyparamMap()));
            String configParam = "";
            String operationName = "";
            if (getConfigurationParamName() != null && getConfigurationParamName().contains("|"))
            {
                String externalParams[] = getConfigurationParamName().split(Pattern.quote("|"));
                configParam = externalParams[0];
                if (configParam.startsWith("config."))
                {
                    String[] groupKey = configParam.replace("config.", "").split("\\.");
                    configParam = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", groupKey[0], groupKey[1]);// ConfUtil.getInstance().getKeyValue(groupKey[0],
                                                                                                                                      // groupKey[1],
                                                                                                                                      // "");
                }
                operationName = externalParams[1];
                if (operationName.contains("ctx."))
                {
                    operationName = ctx.getValue("ctx.loopBackCommand").toString();
                }
                logger_.info("configParam: " + configParam + ", operationName: " + operationName);
            }
            else
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
            }
            logger_.info("configUrl: " + configParam);
            if (StringUtils.isEmpty(configParam))
            {
                throw new Exception("configuration not found");
            }
            String endPointUrl = configParam.replace("Portlet_notification_NotificationService", "Portlet_ase_FunctionalDomainService");
            ctx.setOperationCode(operationName);
            Response response = callWebserver(endPointUrl, request, ctx.getOperationCode());
            delegateResponse = getDelegateResponse(response, delegateResponse);
        }
        catch (AlepoCustomException e)
        {
            logger_.debug(e);
            logger_.error(e.getMessage());
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getErrorMessage());
        }
        catch (Exception e)
        {
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR, e.getMessage());
            logger_.debug(e);
            logger_.error(e.getMessage());
        }
        finally
        {
            ctx.setOperationCode(currentCommand);
        }
        return delegateResponse;
    }


    /**
     * Returns the delegate response.
     * 
     * @param response the response
     * @param delegateResponse the delegate response
     * @return the delegate response
     */
    public DelegateResponse getDelegateResponse(Response response, DelegateResponse delegateResponse)
    {
        if (!("200".equalsIgnoreCase(response.getErrorCode()) || "0".equalsIgnoreCase(response.getErrorCode())))
        {
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_FAILED);
        }
        else
        {
            KeyParam[] keyparams = response.getKeyParam();
            if (keyparams != null)
            {
                for (int i = 0; i < keyparams.length; i++)
                {
                    delegateResponse.setValue(keyparams[i].getKey(), keyparams[i].getValue());
                }
            }
            KeyParamArray[] keyparamsArray = response.getKeyParamArray();
            if (keyparamsArray != null)
            {
                Map rowMaps[] = new Map[keyparamsArray.length];
                int i = 0;
                for (KeyParamArray keyParamArray : keyparamsArray)
                {
                    Map<String, String> temp = new TreeMap<String, String>();
                    KeyParam[] columns = keyParamArray.getKeyParam();
                    for (KeyParam column : columns)
                    {
                        temp.put(column.getKey(), column.getValue());
                    }
                    rowMaps[i] = temp;
                    i++;
                }
                delegateResponse.setValue("rowMap", rowMaps);
            }
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        return delegateResponse;
    }


    /**
     * Returns the key parameter.
     * 
     * @param map the map
     * @return the key params
     */
    public static KeyParam[] getKeyParams(Map<String, Object> map)
    {
        KeyParam[] keyParams = new KeyParam[map.size()];
        int count = 0;
        for (Entry<String, Object> e : map.entrySet())
        {
            KeyParam keyParam = new KeyParam();
            keyParam.setKey(e.getKey());
            keyParam.setValue(e.getValue() + "");
            keyParams[count++] = keyParam;
        }
        return keyParams;
    }
}
