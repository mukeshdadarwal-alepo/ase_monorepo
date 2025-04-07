package com.alepo.se.crm.provisioning.webhook.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Processor for handling Webhook configurations and parameters. This processor extends
 * GenericEntityProcessor to provide specific handling for WebhookConfig and
 * WebhookParameter entities including creation, updates, and deletion.
 */
@Component(service = RequestProcessorAbstract.class)
public class WebhookProcessor extends GenericEntityProcessor
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookProcessor.class);


    /**
     * Constructor for the WebhookProcessor
     * 
     * @param configurationParam The configuration parameter for this processor
     * @throws Exception If there is an error during processor initialization
     */
    public WebhookProcessor(String configurationParam) throws Exception
    {
        super(configurationParam);
    }


    /**
     * Default constructor required for OSGi component
     */
    public WebhookProcessor() throws Exception
    {
        super("");
    }


    /**
     * Process the creation of a webhook entity and its associated parameters.
     * 
     * @param ctx The delegate context containing the request information
     * @param entityClass The class of the entity to create
     * @return DelegateResponse containing the result of the creation operation
     * @throws AlepoCustomException if there is an error during creation
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            // First, add the webhook configuration
            response = super.addEntityData(ctx, entityClass, true);
            if (response.isSucceeded())
            {
                WebhookConfig webhookConfig = (WebhookConfig) ctx.getValue("entity");
                if (webhookConfig != null)
                {
                    // Process headers
                    processParameters(ctx, webhookConfig, "header");
                    // Process body parameters
                    processParameters(ctx, webhookConfig, "body");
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
     * 
     * @param ctx The delegate context containing the request information
     * @param entityClass The class of the entity to update
     * @return DelegateResponse containing the result of the update operation
     * @throws AlepoCustomException if there is an error during update
     */
    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            // Update the webhook configuration first
            response = super.updateData(ctx, entityClass);
            if (response.isSucceeded())
            {
                WebhookConfig webhookConfig = (WebhookConfig) ctx.getValue("entity");
                if (webhookConfig != null)
                {
                    // Delete existing parameters that are not in the current request
                    List<WebhookParameter> existingParameters = WebhookParameterLocalServiceUtil
                            .getParametersByWebhookConfigId(webhookConfig.getWebhookConfigId());
                    Map<Long, Boolean> processedParamIds = new HashMap<>();
                    // Process header parameters
                    processParameters(ctx, webhookConfig, "header", processedParamIds);
                    // Process body parameters
                    processParameters(ctx, webhookConfig, "body", processedParamIds);
                    // Delete parameters that are no longer present
                    for (WebhookParameter param : existingParameters)
                    {
                        if (!processedParamIds.containsKey(param.getWebhookParameterId()))
                        {
                            WebhookParameterLocalServiceUtil.deleteWebhookParameter(param);
                        }
                    }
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
     * 
     * @param ctx The delegate context containing the request information
     * @param entityClass The class of the entity to delete
     * @return DelegateResponse containing the result of the deletion operation
     * @throws AlepoCustomException if there is an error during deletion
     */
    @Override
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            long webhookConfigId = GetterUtil.getLong(ctx.getValue("primaryKey"));
            // Delete associated webhook parameters first
            WebhookParameterLocalServiceUtil.deleteParametersByWebhookConfigId(webhookConfigId);
            // Then delete the webhook configuration itself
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
     * 
     * @param ctx The delegate context
     * @param webhookConfig The webhook configuration
     * @param paramType The parameter type ("header" or "body")
     * @throws PortalException if there is an error with the portal
     * @throws SystemException if there is a system error
     */
    private void processParameters(DelegateContext ctx, WebhookConfig webhookConfig, String paramType) throws PortalException, SystemException
    {
        processParameters(ctx, webhookConfig, paramType, new HashMap<>());
    }


    /**
     * Process parameters of a given type (header or body) from the request
     * 
     * @param ctx The delegate context
     * @param webhookConfig The webhook configuration
     * @param paramType The parameter type ("header" or "body")
     * @param processedParamIds Map to track processed parameter IDs
     * @throws PortalException if there is an error with the portal
     * @throws SystemException if there is a system error
     */
    private void processParameters(DelegateContext ctx, WebhookConfig webhookConfig, String paramType, Map<Long, Boolean> processedParamIds)
            throws PortalException, SystemException
    {
        String[] paramNames;
        String[] paramValues;
        String[] paramIds;
        if ("header".equals(paramType))
        {
            paramNames = getStringArray(ctx, "headerNames");
            paramValues = getStringArray(ctx, "headerValues");
            paramIds = getStringArray(ctx, "headerIds");
        }
        else
        { // body params
            paramNames = getStringArray(ctx, "parameterNames");
            paramValues = getStringArray(ctx, "parameterValues");
            paramIds = getStringArray(ctx, "parameterIds");
        }
        // If there are no parameters, return early
        if (paramNames == null || paramNames.length == 0)
        {
            return;
        }
        for (int i = 0; i < paramNames.length; i++)
        {
            // Skip empty parameter names
            if (Validator.isNull(paramNames[i]))
            {
                continue;
            }
            String paramName = paramNames[i];
            String paramValue = (paramValues != null && paramValues.length > i) ? paramValues[i] : "";
            long paramId = (paramIds != null && paramIds.length > i) ? GetterUtil.getLong(paramIds[i], 0) : 0;
            WebhookParameter parameter;
            if (paramId > 0)
            {
                // Update existing parameter
                try
                {
                    parameter = WebhookParameterLocalServiceUtil.getWebhookParameter(paramId);
                    parameter.setName(paramName);
                    parameter.setValue(paramValue);
                    parameter.setType(paramType);
                    parameter = WebhookParameterLocalServiceUtil.updateWebhookParameter(parameter);
                    // Mark this parameter as processed
                    processedParamIds.put(paramId, Boolean.TRUE);
                }
                catch (PortalException e)
                {
                    // If the parameter doesn't exist, create a new one
                    parameter = createParameter(webhookConfig.getCompanyId(), webhookConfig.getWebhookConfigId(), paramName, paramValue, paramType);
                }
            }
            else
            {
                // Create new parameter
                parameter = createParameter(webhookConfig.getCompanyId(), webhookConfig.getWebhookConfigId(), paramName, paramValue, paramType);
            }
        }
    }


    /**
     * Create a new webhook parameter
     * 
     * @param companyId The company ID
     * @param webhookConfigId The webhook configuration ID
     * @param name The parameter name
     * @param value The parameter value
     * @param type The parameter type (header, body)
     * @return The created WebhookParameter
     * @throws SystemException if there is a system error
     */
    private WebhookParameter createParameter(long companyId, long webhookConfigId, String name, String value, String type) throws SystemException
    {
        WebhookParameter parameter = WebhookParameterLocalServiceUtil
                .createWebhookParameter(CounterLocalServiceUtil.increment(WebhookParameter.class.getName()));
        parameter.setCompanyId(companyId);
        parameter.setWebhookConfigId(webhookConfigId);
        parameter.setName(name);
        parameter.setValue(value);
        parameter.setType(type);
        return WebhookParameterLocalServiceUtil.addWebhookParameter(parameter);
    }


    /**
     * Utility method to retrieve string array from the context
     * 
     * @param ctx The delegate context
     * @param paramName The parameter name
     * @return Array of strings or null if not found
     */
    private String[] getStringArray(DelegateContext ctx, String paramName)
    {
        Object value = ctx.getValue(paramName);
        if (value == null)
        {
            return new String[0];
        }
        if (value instanceof String[])
        {
            return (String[]) value;
        }
        else if (value instanceof String)
        {
            return new String[]{(String) value};
        }
        return new String[0];
    }
}