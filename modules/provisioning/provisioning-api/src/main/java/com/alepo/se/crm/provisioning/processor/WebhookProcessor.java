package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Processor for handling Webhook configurations and parameters.
 */
@Component(service = RequestProcessorAbstract.class)
public class WebhookProcessor extends GenericEntityProcessor
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookProcessor.class);
    private static final String HEADER_TYPE = "header";
    private static final String BODY_TYPE = "body";


    /**
     * Constructor for the WebhookProcessor
     */
    public WebhookProcessor(String configurationParam) throws Exception
    {
        super(configurationParam);
    }


    /**
     * Process the creation of a webhook entity and its associated parameters.
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            response = super.addEntityData(ctx, entityClass, true);
            if (response.isSucceeded())
            {
                WebhookConfig webhookConfig = (WebhookConfig) ctx.getValue("entity");
                if (webhookConfig != null)
                {
                    processParameters(ctx, webhookConfig, HEADER_TYPE);
                    // processParameters(ctx, webhookConfig, BODY_TYPE);
                    response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS);
                }
            }
        }
        catch (Exception e)
        {
            _log.error("Error creating webhook: " + e.getMessage(), e);
            throw new AlepoCustomException(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_ERROR_CREATING_WEBHOOK, e.getMessage());
        }
        return response;
    }


    /**
     * Process the update of a webhook entity and its associated parameters.
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            response = super.updateData(ctx, entityClass);
            if (response.isSucceeded())
            {
                WebhookConfig webhookConfig = (WebhookConfig) ctx.getValue("entity");
                if (webhookConfig != null)
                {
                    processParameters(ctx, webhookConfig, HEADER_TYPE);
                    // processParameters(ctx, webhookConfig, BODY_TYPE);
                    response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS);
                }
            }
        }
        catch (Exception e)
        {
            _log.error("Error updating webhook: " + e.getMessage(), e);
            throw new AlepoCustomException(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_ERROR_UPDATING_WEBHOOK, e.getMessage());
        }
        return response;
    }


    /**
     * Process the deletion of a webhook entity and its associated parameters.
     */
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            long webhookConfigId = GetterUtil.getLong(ctx.getValue("primaryKey"));
            WebhookParameterLocalServiceUtil.deleteParametersByWebhookConfigId(webhookConfigId);
            super.deleteData(ctx, entityClass);
            response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            _log.error("Error deleting webhook: " + e.getMessage(), e);
            throw new AlepoCustomException(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_ERROR_DELETING_WEBHOOK, e.getMessage());
        }
        return response;
    }


    /**
     * Process parameters of a given type (header or body) from the request
     */
    private void processParameters(DelegateContext ctx, WebhookConfig webhookConfig, String paramType) throws PortalException, SystemException
    {
        String namesKey = HEADER_TYPE.equals(paramType) ? "headerNames" : "parameterNames";
        String valuesKey = HEADER_TYPE.equals(paramType) ? "headerValues" : "parameterValues";
        String[] paramNames = getStringArray(ctx, namesKey);
        String[] paramValues = getStringArray(ctx, valuesKey);
        _log.info("Processing " + paramType + " parameters - Names: " + (paramNames != null ? String.join(", ", paramNames) : "null"));
        if (paramNames == null || paramNames.length == 0)
        {
            return;
        }
        List<WebhookParameter> existingParameters = WebhookParameterLocalServiceUtil
                .getParametersByWebhookConfigId(webhookConfig.getWebhookConfigId());
        _log.info("Existing Parameters : " + existingParameters);
        Map<String, WebhookParameter> parameterMap = existingParameters.stream().filter(param -> paramType.equals(param.getType()))
                .collect(Collectors.toMap(WebhookParameter::getName, param -> param, (param1, param2) -> param1));
        Set<Long> processedIds = new HashSet<>();
        for (int i = 0; i < paramNames.length; i++)
        {
            String paramName = paramNames[i];
            if (Validator.isNull(paramName))
            {
                continue;
            }
            String paramValue = (paramValues != null && paramValues.length > i) ? paramValues[i] : "";
            WebhookParameter parameter;
            if (parameterMap.containsKey(paramName))
            {
                parameter = parameterMap.get(paramName);
                parameter.setValue(paramValue);
                parameter = WebhookParameterLocalServiceUtil.updateWebhookParameter(parameter);
            }
            else
            {
                parameter = createParameter(webhookConfig.getWebhookConfigId(), paramName, paramValue, paramType);
            }
            if (parameter != null)
            {
                processedIds.add(parameter.getWebhookParameterId());
            }
        }
        for (WebhookParameter param : existingParameters)
        {
            if (paramType.equals(param.getType()) && !processedIds.contains(param.getWebhookParameterId()))
            {
                WebhookParameterLocalServiceUtil.deleteWebhookParameter(param);
            }
        }
    }


    /**
     * Create a new webhook parameter
     */
    private WebhookParameter createParameter(long webhookConfigId, String name, String value, String type) throws SystemException
    {
        if (StringUtils.isBlank(name))
        {
            _log.warn("Attempted to create parameter with empty name - ignoring");
            return null;
        }
        WebhookParameter parameter = WebhookParameterLocalServiceUtil
                .createWebhookParameter(CounterLocalServiceUtil.increment(WebhookParameter.class.getName()));
        parameter.setWebhookConfigId(webhookConfigId);
        parameter.setName(name);
        parameter.setValue(value != null ? value : "");
        parameter.setType(type);
        return WebhookParameterLocalServiceUtil.addWebhookParameter(parameter);
    }


    /**
     * Utility method to retrieve string array from the context
     */
    private String[] getStringArray(DelegateContext ctx, String paramName)
    {
        String value = ctx.getStringValue(paramName);
        _log.debug("Parameter " + paramName + " value: " + value);
        if (!StringUtils.isBlank(value))
        {
            return value.split(",");
        }
        return new String[0];
    }
}