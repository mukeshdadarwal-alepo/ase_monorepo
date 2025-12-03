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
 * Provides a wrapper for {@link WebhookExecutionLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLogLocalService
 * @generated
 */
public class WebhookExecutionLogLocalServiceWrapper implements ServiceWrapper<WebhookExecutionLogLocalService>, WebhookExecutionLogLocalService
{

    public WebhookExecutionLogLocalServiceWrapper(WebhookExecutionLogLocalService webhookExecutionLogLocalService)
    {
        _webhookExecutionLogLocalService = webhookExecutionLogLocalService;
    }


    /**
     * Adds a new webhook execution log entry to the database.
     *
     * @param webhookConfigId ID of the webhook configuration
     * @param companyId ID of the company
     * @param eventType Type of the event that triggered the webhook
     * @param modelName Name of the model that triggered the event
     * @param modelId ID of the model instance
     * @param url The processed URL that was called
     * @param httpMethod The HTTP method used (GET, POST, etc.)
     * @param requestBody The request body that was sent
     * @param responseCode The HTTP response code received
     * @param responseBody The response body received (truncated if too long)
     * @param success Whether the webhook execution was successful
     * @param errorMessage Error message if the execution failed
     * @return The created WebhookExecutionLog
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog addWebhookExecutionLog(long webhookConfigId, long companyId, String eventType,
            String modelName, String modelId, String url, String httpMethod, String requestBody, int responseCode, String responseBody,
            boolean success, String errorMessage)
    {
        return _webhookExecutionLogLocalService.addWebhookExecutionLog(webhookConfigId, companyId, eventType, modelName, modelId, url, httpMethod,
                requestBody, responseCode, responseBody, success, errorMessage);
    }


    /**
     * Adds the webhook execution log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookExecutionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookExecutionLog the webhook execution log
     * @return the webhook execution log that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog addWebhookExecutionLog(
            com.alepo.se.crm.provisioning.model.WebhookExecutionLog webhookExecutionLog)
    {
        return _webhookExecutionLogLocalService.addWebhookExecutionLog(webhookExecutionLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookExecutionLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new webhook execution log with the primary key. Does not add the webhook
     * execution log to the database.
     *
     * @param executionLogId the primary key for the new webhook execution log
     * @return the new webhook execution log
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog createWebhookExecutionLog(long executionLogId)
    {
        return _webhookExecutionLogLocalService.createWebhookExecutionLog(executionLogId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookExecutionLogLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the webhook execution log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookExecutionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log that was removed
     * @throws PortalException if a webhook execution log with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog deleteWebhookExecutionLog(long executionLogId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookExecutionLogLocalService.deleteWebhookExecutionLog(executionLogId);
    }


    /**
     * Deletes the webhook execution log from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookExecutionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookExecutionLog the webhook execution log
     * @return the webhook execution log that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog deleteWebhookExecutionLog(
            com.alepo.se.crm.provisioning.model.WebhookExecutionLog webhookExecutionLog)
    {
        return _webhookExecutionLogLocalService.deleteWebhookExecutionLog(webhookExecutionLog);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webhookExecutionLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webhookExecutionLogLocalService.dynamicQuery();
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
        return _webhookExecutionLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookExecutionLogModelImpl</code>.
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
        return _webhookExecutionLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookExecutionLogModelImpl</code>.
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
        return _webhookExecutionLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _webhookExecutionLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _webhookExecutionLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog fetchWebhookExecutionLog(long executionLogId)
    {
        return _webhookExecutionLogLocalService.fetchWebhookExecutionLog(executionLogId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webhookExecutionLogLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webhookExecutionLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webhookExecutionLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookExecutionLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the webhook execution log with the primary key.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log
     * @throws PortalException if a webhook execution log with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog getWebhookExecutionLog(long executionLogId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookExecutionLogLocalService.getWebhookExecutionLog(executionLogId);
    }


    /**
     * Returns a range of all the webhook execution logs.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of webhook execution logs
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookExecutionLog> getWebhookExecutionLogs(int start, int end)
    {
        return _webhookExecutionLogLocalService.getWebhookExecutionLogs(start, end);
    }


    /**
     * Returns the number of webhook execution logs.
     *
     * @return the number of webhook execution logs
     */
    @Override
    public int getWebhookExecutionLogsCount()
    {
        return _webhookExecutionLogLocalService.getWebhookExecutionLogsCount();
    }


    /**
     * Updates the webhook execution log in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookExecutionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookExecutionLog the webhook execution log
     * @return the webhook execution log that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookExecutionLog updateWebhookExecutionLog(
            com.alepo.se.crm.provisioning.model.WebhookExecutionLog webhookExecutionLog)
    {
        return _webhookExecutionLogLocalService.updateWebhookExecutionLog(webhookExecutionLog);
    }


    @Override
    public WebhookExecutionLogLocalService getWrappedService()
    {
        return _webhookExecutionLogLocalService;
    }


    @Override
    public void setWrappedService(WebhookExecutionLogLocalService webhookExecutionLogLocalService)
    {
        _webhookExecutionLogLocalService = webhookExecutionLogLocalService;
    }

    private WebhookExecutionLogLocalService _webhookExecutionLogLocalService;
}