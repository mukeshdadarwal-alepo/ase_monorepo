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
package com.alepo.se.crm.provisioning.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link WebhookConfigLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfigLocalService
 * @generated
 */
public class WebhookConfigLocalServiceWrapper implements ServiceWrapper<WebhookConfigLocalService>, WebhookConfigLocalService
{

    public WebhookConfigLocalServiceWrapper(WebhookConfigLocalService webhookConfigLocalService)
    {
        _webhookConfigLocalService = webhookConfigLocalService;
    }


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
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig addWebhookConfig(long companyId, String name, String description, String eventType,
            String url, String httpMethod, boolean active, long executionOrder, int async,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.addWebhookConfig(companyId, name, description, eventType, url, httpMethod, active, executionOrder, async,
                serviceContext);
    }


    /**
     * Adds the webhook config to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookConfigLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookConfig the webhook config
     * @return the webhook config that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig addWebhookConfig(com.alepo.se.crm.provisioning.model.WebhookConfig webhookConfig)
    {
        return _webhookConfigLocalService.addWebhookConfig(webhookConfig);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new webhook config with the primary key. Does not add the webhook config
     * to the database.
     *
     * @param webhookConfigId the primary key for the new webhook config
     * @return the new webhook config
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig createWebhookConfig(long webhookConfigId)
    {
        return _webhookConfigLocalService.createWebhookConfig(webhookConfigId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the webhook config with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookConfigLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config that was removed
     * @throws PortalException if a webhook config with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig deleteWebhookConfig(long webhookConfigId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.deleteWebhookConfig(webhookConfigId);
    }


    /**
     * Deletes the webhook config from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookConfigLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookConfig the webhook config
     * @return the webhook config that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig deleteWebhookConfig(com.alepo.se.crm.provisioning.model.WebhookConfig webhookConfig)
    {
        return _webhookConfigLocalService.deleteWebhookConfig(webhookConfig);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webhookConfigLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webhookConfigLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _webhookConfigLocalService.dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _webhookConfigLocalService.dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _webhookConfigLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _webhookConfigLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _webhookConfigLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig fetchWebhookConfig(long webhookConfigId)
    {
        return _webhookConfigLocalService.fetchWebhookConfig(webhookConfigId);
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
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig fetchWebhookConfigByUniqueKey(long companyId, String eventType, String httpMethod,
            long executionOrder)
    {
        return _webhookConfigLocalService.fetchWebhookConfigByUniqueKey(companyId, eventType, httpMethod, executionOrder);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webhookConfigLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns all active webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the matching webhook configurations
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getActiveWebhookConfigs(long companyId)
    {
        return _webhookConfigLocalService.getActiveWebhookConfigs(companyId);
    }


    /**
     * Returns all webhook configurations for the company and event type that are active.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configurations
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getActiveWebhookConfigsByEventType(long companyId, String eventType)
    {
        return _webhookConfigLocalService.getActiveWebhookConfigsByEventType(companyId, eventType);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webhookConfigLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webhookConfigLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the webhook config with the primary key.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config
     * @throws PortalException if a webhook config with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig getWebhookConfig(long webhookConfigId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.getWebhookConfig(webhookConfigId);
    }


    /**
     * Returns a range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of webhook configs
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getWebhookConfigs(int start, int end)
    {
        return _webhookConfigLocalService.getWebhookConfigs(start, end);
    }


    /**
     * Returns all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the matching webhook configurations
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getWebhookConfigsByCompanyId(long companyId)
    {
        return _webhookConfigLocalService.getWebhookConfigsByCompanyId(companyId);
    }


    /**
     * Returns a range of all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configurations
     * @param end the upper bound of the range of webhook configurations (not inclusive)
     * @return the range of matching webhook configurations
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getWebhookConfigsByCompanyId(long companyId, int start, int end)
    {
        return _webhookConfigLocalService.getWebhookConfigsByCompanyId(companyId, start, end);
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
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getWebhookConfigsByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<com.alepo.se.crm.provisioning.model.WebhookConfig> orderByComparator)
    {
        return _webhookConfigLocalService.getWebhookConfigsByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns all webhook configurations for the company and event type.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configurations
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookConfig> getWebhookConfigsByEventType(long companyId, String eventType)
    {
        return _webhookConfigLocalService.getWebhookConfigsByEventType(companyId, eventType);
    }


    /**
     * Returns the number of webhook configs.
     *
     * @return the number of webhook configs
     */
    @Override
    public int getWebhookConfigsCount()
    {
        return _webhookConfigLocalService.getWebhookConfigsCount();
    }


    /**
     * Returns the number of webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the number of matching webhook configurations
     */
    @Override
    public int getWebhookConfigsCountByCompanyId(long companyId)
    {
        return _webhookConfigLocalService.getWebhookConfigsCountByCompanyId(companyId);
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
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig updateWebhookConfig(long webhookConfigId, String name, String description,
            String eventType, String url, String httpMethod, boolean active, long executionOrder, int async,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookConfigLocalService.updateWebhookConfig(webhookConfigId, name, description, eventType, url, httpMethod, active, executionOrder,
                async, serviceContext);
    }


    /**
     * Updates the webhook config in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookConfigLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookConfig the webhook config
     * @return the webhook config that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookConfig updateWebhookConfig(com.alepo.se.crm.provisioning.model.WebhookConfig webhookConfig)
    {
        return _webhookConfigLocalService.updateWebhookConfig(webhookConfig);
    }


    @Override
    public WebhookConfigLocalService getWrappedService()
    {
        return _webhookConfigLocalService;
    }


    @Override
    public void setWrappedService(WebhookConfigLocalService webhookConfigLocalService)
    {
        _webhookConfigLocalService = webhookConfigLocalService;
    }

    private WebhookConfigLocalService _webhookConfigLocalService;
}