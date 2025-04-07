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

import com.alepo.se.crm.provisioning.model.WebhookConfig;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for WebhookConfig. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.impl.WebhookConfigLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfigLocalService
 * @generated
 */
public class WebhookConfigLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.WebhookConfigLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static WebhookConfig addWebhookConfig(long companyId, String name, String description, String eventType, String url, String httpMethod,
            boolean active, long executionOrder, int async, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, PortalException
    {
        return getService().addWebhookConfig(companyId, name, description, eventType, url, httpMethod, active, executionOrder, async, serviceContext);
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
    public static WebhookConfig addWebhookConfig(WebhookConfig webhookConfig)
    {
        return getService().addWebhookConfig(webhookConfig);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new webhook config with the primary key. Does not add the webhook config
     * to the database.
     *
     * @param webhookConfigId the primary key for the new webhook config
     * @return the new webhook config
     */
    public static WebhookConfig createWebhookConfig(long webhookConfigId)
    {
        return getService().createWebhookConfig(webhookConfigId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static WebhookConfig deleteWebhookConfig(long webhookConfigId) throws PortalException
    {
        return getService().deleteWebhookConfig(webhookConfigId);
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
    public static WebhookConfig deleteWebhookConfig(WebhookConfig webhookConfig)
    {
        return getService().deleteWebhookConfig(webhookConfig);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static WebhookConfig fetchWebhookConfig(long webhookConfigId)
    {
        return getService().fetchWebhookConfig(webhookConfigId);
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
    public static WebhookConfig fetchWebhookConfigByUniqueKey(long companyId, String eventType, String httpMethod, long executionOrder)
    {
        return getService().fetchWebhookConfigByUniqueKey(companyId, eventType, httpMethod, executionOrder);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns all active webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the matching webhook configurations
     */
    public static List<WebhookConfig> getActiveWebhookConfigs(long companyId)
    {
        return getService().getActiveWebhookConfigs(companyId);
    }


    /**
     * Returns all webhook configurations for the company and event type that are active.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configurations
     */
    public static List<WebhookConfig> getActiveWebhookConfigsByEventType(long companyId, String eventType)
    {
        return getService().getActiveWebhookConfigsByEventType(companyId, eventType);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the webhook config with the primary key.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config
     * @throws PortalException if a webhook config with the primary key could not be found
     */
    public static WebhookConfig getWebhookConfig(long webhookConfigId) throws PortalException
    {
        return getService().getWebhookConfig(webhookConfigId);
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
    public static List<WebhookConfig> getWebhookConfigs(int start, int end)
    {
        return getService().getWebhookConfigs(start, end);
    }


    /**
     * Returns all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the matching webhook configurations
     */
    public static List<WebhookConfig> getWebhookConfigsByCompanyId(long companyId)
    {
        return getService().getWebhookConfigsByCompanyId(companyId);
    }


    /**
     * Returns a range of all webhook configurations for the company.
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configurations
     * @param end the upper bound of the range of webhook configurations (not inclusive)
     * @return the range of matching webhook configurations
     */
    public static List<WebhookConfig> getWebhookConfigsByCompanyId(long companyId, int start, int end)
    {
        return getService().getWebhookConfigsByCompanyId(companyId, start, end);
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
    public static List<WebhookConfig> getWebhookConfigsByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getService().getWebhookConfigsByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns all webhook configurations for the company and event type.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configurations
     */
    public static List<WebhookConfig> getWebhookConfigsByEventType(long companyId, String eventType)
    {
        return getService().getWebhookConfigsByEventType(companyId, eventType);
    }


    /**
     * Returns the number of webhook configs.
     *
     * @return the number of webhook configs
     */
    public static int getWebhookConfigsCount()
    {
        return getService().getWebhookConfigsCount();
    }


    /**
     * Returns the number of webhook configurations for the company.
     *
     * @param companyId the company ID
     * @return the number of matching webhook configurations
     */
    public static int getWebhookConfigsCountByCompanyId(long companyId)
    {
        return getService().getWebhookConfigsCountByCompanyId(companyId);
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
    public static WebhookConfig updateWebhookConfig(long webhookConfigId, String name, String description, String eventType, String url,
            String httpMethod, boolean active, long executionOrder, int async, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, PortalException
    {
        return getService().updateWebhookConfig(webhookConfigId, name, description, eventType, url, httpMethod, active, executionOrder, async,
                serviceContext);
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
    public static WebhookConfig updateWebhookConfig(WebhookConfig webhookConfig)
    {
        return getService().updateWebhookConfig(webhookConfig);
    }


    public static WebhookConfigLocalService getService()
    {
        return _service;
    }

    private static volatile WebhookConfigLocalService _service;
}