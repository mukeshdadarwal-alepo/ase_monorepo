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
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalService;
import com.alepo.se.crm.provisioning.service.base.WebhookConfigLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.Validator;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The implementation of the webhook config local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.provisioning.service.WebhookConfigLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfigLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.WebhookConfig", service = AopService.class)
public class WebhookConfigLocalServiceImpl extends WebhookConfigLocalServiceBaseImpl
{

    /**
     * Adds a new webhook configuration
     * 
     * @param companyId the company ID
     * @param name the name of the webhook
     * @param description the description of the webhook
     * @param eventType the event type that triggers the webhook
     * @param url the URL to call when the webhook is triggered
     * @param httpMethod the HTTP method to use (GET, POST, PUT, DELETE)
     * @param active whether the webhook is active
     * @param executionOrder the order in which to execute the webhook
     * @param async whether to call the webhook asynchronously
     * @param serviceContext the service context
     * @return the new webhook configuration
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    public WebhookConfig addWebhookConfig(long companyId, String name, String description, String eventType, String url, String httpMethod,
            boolean active, long executionOrder, int async, ServiceContext serviceContext) throws PortalException, AlepoCustomException
    {
        // Validate webhook configuration
        validate(companyId, 0, name, eventType, url, httpMethod, executionOrder);
        // Get current date
        Date now = new Date();
        // Get next ID
        long webhookConfigId = counterLocalService.increment();
        // Create webhook configuration
        WebhookConfig webhookConfig = webhookConfigPersistence.create(webhookConfigId);
        // Set audit fields
        webhookConfig.setCompanyId(companyId);
        webhookConfig.setCreateDate(serviceContext.getCreateDate(now));
        webhookConfig.setModifiedDate(serviceContext.getModifiedDate(now));
        // Set webhook fields
        webhookConfig.setName(name);
        webhookConfig.setDescription(description);
        webhookConfig.setEventType(eventType);
        webhookConfig.setUrl(url);
        webhookConfig.setHttpMethod(httpMethod);
        webhookConfig.setActive(active);
        webhookConfig.setExecutionOrder(executionOrder);
        webhookConfig.setAsync(async);
        // Save and return
        return webhookConfigPersistence.update(webhookConfig);
    }


    /**
     * Updates a webhook configuration
     * 
     * @param webhookConfigId the primary key of the webhook configuration
     * @param name the name of the webhook
     * @param description the description of the webhook
     * @param eventType the event type that triggers the webhook
     * @param url the URL to call when the webhook is triggered
     * @param httpMethod the HTTP method to use (GET, POST, PUT, DELETE)
     * @param active whether the webhook is active
     * @param executionOrder the order in which to execute the webhook
     * @param async whether to call the webhook asynchronously
     * @param serviceContext the service context
     * @return the updated webhook configuration
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    public WebhookConfig updateWebhookConfig(long webhookConfigId, String name, String description, String eventType, String url, String httpMethod,
            boolean active, long executionOrder, int async, ServiceContext serviceContext) throws PortalException, AlepoCustomException
    {
        // Get webhook configuration
        WebhookConfig webhookConfig = webhookConfigPersistence.findByPrimaryKey(webhookConfigId);
        // Validate webhook configuration
        validate(webhookConfig.getCompanyId(), webhookConfigId, name, eventType, url, httpMethod, executionOrder);
        // Set modified date
        webhookConfig.setModifiedDate(serviceContext.getModifiedDate(null));
        // Set webhook fields
        webhookConfig.setName(name);
        webhookConfig.setDescription(description);
        webhookConfig.setEventType(eventType);
        webhookConfig.setUrl(url);
        webhookConfig.setHttpMethod(httpMethod);
        webhookConfig.setActive(active);
        webhookConfig.setExecutionOrder(executionOrder);
        webhookConfig.setAsync(async);
        // Save and return
        return webhookConfigPersistence.update(webhookConfig);
    }


    /**
     * Deletes the webhook configuration with the primary key from the database. Also
     * deletes any webhook parameters associated with the configuration.
     *
     * @param webhookConfigId the primary key of the webhook configuration
     * @return the webhook configuration that was removed
     * @throws PortalException if a webhook configuration with the primary key could not
     *             be found
     */
    @Override
    public WebhookConfig deleteWebhookConfig(long webhookConfigId) throws PortalException
    {
        WebhookConfig webhookConfig = webhookConfigPersistence.findByPrimaryKey(webhookConfigId);
        // Delete all parameters associated with this webhook
        _webhookParameterLocalService.deleteParametersByWebhookConfigId(webhookConfigId);
        // Delete the webhook configuration
        return webhookConfigPersistence.remove(webhookConfigId);
    }


    /**
     * Returns all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the matching webhook configurations
     */
    public List<WebhookConfig> getWebhookConfigsByCompanyId(long companyId)
    {
        return webhookConfigPersistence.findByCompanyId(companyId);
    }


    /**
     * Returns a range of all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configurations
     * @param end the upper bound of the range of webhook configurations (not inclusive)
     * @return the range of matching webhook configurations
     */
    public List<WebhookConfig> getWebhookConfigsByCompanyId(long companyId, int start, int end)
    {
        return webhookConfigPersistence.findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configurations
     * @param end the upper bound of the range of webhook configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by
     * @return the ordered range of matching webhook configurations
     */
    public List<WebhookConfig> getWebhookConfigsByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return webhookConfigPersistence.findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns the number of webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the number of matching webhook configurations
     */
    public int getWebhookConfigsCountByCompanyId(long companyId)
    {
        return webhookConfigPersistence.countByCompanyId(companyId);
    }


    /**
     * Returns all webhook configurations for the company and event type.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configurations
     */
    public List<WebhookConfig> getWebhookConfigsByEventType(long companyId, String eventType)
    {
        return webhookConfigPersistence.findByC_ET(companyId, eventType);
    }


    /**
     * Returns all active webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the matching webhook configurations
     */
    public List<WebhookConfig> getActiveWebhookConfigs(long companyId)
    {
        return webhookConfigPersistence.findByC_A(companyId, true);
    }


    /**
     * Returns all webhook configurations for the company and event type that are active.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configurations
     */
    public List<WebhookConfig> getActiveWebhookConfigsByEventType(long companyId, String eventType)
    {
        return webhookConfigPersistence.findByC_ET_A(companyId, eventType, true);
    }


    /**
     * Returns the webhook configuration for the company, event type, HTTP method and
     * execution order, or null if it could not be found.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the HTTP method
     * @param executionOrder the execution order
     * @return the matching webhook configuration, or null if a matching webhook could not
     *         be found
     */
    public WebhookConfig fetchWebhookConfigByUniqueKey(long companyId, String eventType, String httpMethod, long executionOrder)
    {
        return webhookConfigPersistence.fetchByC_ET_HM_EO(companyId, eventType, httpMethod, executionOrder);
    }


    /**
     * Validates a webhook configuration.
     *
     * @param companyId the company ID
     * @param webhookConfigId the primary key of the webhook configuration (0 if new)
     * @param name the name of the webhook
     * @param eventType the event type
     * @param url the webhook URL
     * @param httpMethod the HTTP method
     * @param executionOrder the execution order
     * @throws PortalException if the webhook configuration is invalid
     * @throws AlepoCustomException
     */
    protected void validate(long companyId, long webhookConfigId, String name, String eventType, String url, String httpMethod, long executionOrder)
            throws PortalException, AlepoCustomException
    {
        // Validate name
        if (Validator.isNull(name))
        {
            throw new AlepoCustomException("NAME_REQUIRED");
        }
        // Validate event type
        if (Validator.isNull(eventType))
        {
            throw new AlepoCustomException("EVENTTYPE_REQUIRED");
        }
        // Validate URL
        if (Validator.isNull(url) || !Validator.isUrl(url))
        {
            throw new AlepoCustomException("InvalidWebhookUrl");
        }
        // Validate HTTP method
        if (Validator.isNull(httpMethod))
        {
            throw new AlepoCustomException("HTTP_METHOD_REQUIRED");
        }
        // Check for duplicates
        WebhookConfig existingWebhook = webhookConfigPersistence.fetchByC_ET_HM_EO(companyId, eventType, httpMethod, executionOrder);
        if ((existingWebhook != null) && (existingWebhook.getWebhookConfigId() != webhookConfigId))
        {
            throw new AlepoCustomException("DUPLICATE_WEBHOOK_CONFIG");
        }
    }

    @Reference
    private WebhookParameterLocalService _webhookParameterLocalService;
}