/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.base.WebhookParameterLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceContext;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.liferay.portal.kernel.util.Validator;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the webhook parameter local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.provisioning.service.WebhookParameterLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameterLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.WebhookParameter", service = AopService.class)
public class WebhookParameterLocalServiceImpl extends WebhookParameterLocalServiceBaseImpl
{

    /**
     * Adds a new webhook parameter
     * 
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param name the parameter name
     * @param value the parameter value
     * @param type the parameter type (header, query, body)
     * @param serviceContext the service context
     * @return the new webhook parameter
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    public WebhookParameter addWebhookParameter(long companyId, long webhookConfigId, String name, String value, String type,
            ServiceContext serviceContext) throws PortalException, AlepoCustomException
    {
        // Validate webhook parameter
        validate(companyId, webhookConfigId, 0, name);
        // Get current date
        Date now = new Date();
        // Get next ID
        long webhookParameterId = counterLocalService.increment();
        // Create webhook parameter
        WebhookParameter webhookParameter = webhookParameterPersistence.create(webhookParameterId);
        // Set audit fields
        webhookParameter.setCompanyId(companyId);
        webhookParameter.setCreateDate(serviceContext.getCreateDate(now));
        webhookParameter.setModifiedDate(serviceContext.getModifiedDate(now));
        // Set parameter fields
        webhookParameter.setWebhookConfigId(webhookConfigId);
        webhookParameter.setName(name);
        webhookParameter.setValue(value);
        webhookParameter.setType(type);
        // Save and return
        return webhookParameterPersistence.update(webhookParameter);
    }


    /**
     * Updates a webhook parameter
     * 
     * @param webhookParameterId the primary key of the webhook parameter
     * @param name the parameter name
     * @param value the parameter value
     * @param type the parameter type (header, query, body)
     * @param serviceContext the service context
     * @return the updated webhook parameter
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    public WebhookParameter updateWebhookParameter(long webhookParameterId, String name, String value, String type, ServiceContext serviceContext)
            throws PortalException, AlepoCustomException
    {
        // Get webhook parameter
        WebhookParameter webhookParameter = webhookParameterPersistence.findByPrimaryKey(webhookParameterId);
        // Validate webhook parameter
        validate(webhookParameter.getCompanyId(), webhookParameter.getWebhookConfigId(), webhookParameterId, name);
        // Set modified date
        webhookParameter.setModifiedDate(serviceContext.getModifiedDate(null));
        // Set parameter fields
        webhookParameter.setName(name);
        webhookParameter.setValue(value);
        webhookParameter.setType(type);
        // Save and return
        return webhookParameterPersistence.update(webhookParameter);
    }


    /**
     * Batch adds or updates webhook parameters for a webhook configuration. Existing
     * parameters not included in the input lists are deleted.
     * 
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param parameterIds the list of existing parameter IDs to update (or null for new)
     * @param names the list of parameter names
     * @param values the list of parameter values
     * @param types the list of parameter types
     * @param serviceContext the service context
     * @return the list of webhook parameters
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    public List<WebhookParameter> updateWebhookParameters(long companyId, long webhookConfigId, long[] parameterIds, String[] names, String[] values,
            String[] types, ServiceContext serviceContext) throws PortalException, AlepoCustomException
    {
        List<WebhookParameter> parameters = new ArrayList<>();
        // Get existing parameters
        List<WebhookParameter> existingParameters = getParametersByWebhookConfigId(webhookConfigId);
        List<Long> processedIds = new ArrayList<>();
        // Process all parameters
        for (int i = 0; i < names.length; i++)
        {
            String name = names[i];
            String value = values[i];
            String type = types[i];
            // Skip empty name
            if (Validator.isNull(name))
            {
                continue;
            }
            WebhookParameter parameter = null;
            // Update existing or create new
            if (parameterIds != null && i < parameterIds.length && parameterIds[i] > 0)
            {
                long parameterId = parameterIds[i];
                parameter = updateWebhookParameter(parameterId, name, value, type, serviceContext);
                processedIds.add(parameterId);
            }
            else
            {
                parameter = addWebhookParameter(companyId, webhookConfigId, name, value, type, serviceContext);
                processedIds.add(parameter.getWebhookParameterId());
            }
            parameters.add(parameter);
        }
        // Delete parameters that weren't updated
        for (WebhookParameter existingParameter : existingParameters)
        {
            if (!processedIds.contains(existingParameter.getWebhookParameterId()))
            {
                deleteWebhookParameter(existingParameter.getWebhookParameterId());
            }
        }
        return parameters;
    }


    /**
     * Returns all parameters for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @return the matching webhook parameters
     */
    public List<WebhookParameter> getParametersByWebhookConfigId(long webhookConfigId)
    {
        return webhookParameterPersistence.findByWebhookConfigId(webhookConfigId);
    }


    /**
     * Returns all parameters of a specific type for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @param type the parameter type (header, query, body)
     * @return the matching webhook parameters
     */
    public List<WebhookParameter> getParametersByType(long webhookConfigId, String type)
    {
        return webhookParameterPersistence.findByWCI_Type(webhookConfigId, type);
    }


    /**
     * Returns the webhook parameter with the specified name for a webhook configuration,
     * or null if it could not be found.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param name the parameter name
     * @return the matching webhook parameter, or null if none could be found
     */
    public WebhookParameter fetchParameterByName(long companyId, long webhookConfigId, String name)
    {
        return webhookParameterPersistence.fetchByC_WCI_N(companyId, webhookConfigId, name);
    }


    /**
     * Deletes all parameters associated with a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     */
    public void deleteParametersByWebhookConfigId(long webhookConfigId)
    {
        webhookParameterPersistence.removeByWebhookConfigId(webhookConfigId);
    }


    /**
     * Validates a webhook parameter.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param webhookParameterId the primary key of the webhook parameter (0 if new)
     * @param name the parameter name
     * @throws PortalException if the webhook parameter is invalid
     */
    protected void validate(long companyId, long webhookConfigId, long webhookParameterId, String name) throws AlepoCustomException
    {
        // Check for duplicates
        WebhookParameter existingParameter = webhookParameterPersistence.fetchByC_WCI_N(companyId, webhookConfigId, name);
        if ((existingParameter != null) && (existingParameter.getWebhookParameterId() != webhookParameterId))
        {
            throw new AlepoCustomException("DUPLICATE_WEBHOOK_PARAMETER");
        }
    }
}