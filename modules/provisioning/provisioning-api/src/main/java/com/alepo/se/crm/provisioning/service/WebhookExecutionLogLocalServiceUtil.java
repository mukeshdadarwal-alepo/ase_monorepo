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

import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for WebhookExecutionLog. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.impl.WebhookExecutionLogLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLogLocalService
 * @generated
 */
public class WebhookExecutionLogLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.
     * WebhookExecutionLogLocalServiceImpl</code> and rerun ServiceBuilder to regenerate
     * this class.
     */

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
    public static WebhookExecutionLog addWebhookExecutionLog(long webhookConfigId, long companyId, String eventType, String modelName, String modelId,
            String url, String httpMethod, String requestBody, int responseCode, String responseBody, boolean success, String errorMessage)
    {
        return getService().addWebhookExecutionLog(webhookConfigId, companyId, eventType, modelName, modelId, url, httpMethod, requestBody,
                responseCode, responseBody, success, errorMessage);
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
    public static WebhookExecutionLog addWebhookExecutionLog(WebhookExecutionLog webhookExecutionLog)
    {
        return getService().addWebhookExecutionLog(webhookExecutionLog);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new webhook execution log with the primary key. Does not add the webhook
     * execution log to the database.
     *
     * @param executionLogId the primary key for the new webhook execution log
     * @return the new webhook execution log
     */
    public static WebhookExecutionLog createWebhookExecutionLog(long executionLogId)
    {
        return getService().createWebhookExecutionLog(executionLogId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static WebhookExecutionLog deleteWebhookExecutionLog(long executionLogId) throws PortalException
    {
        return getService().deleteWebhookExecutionLog(executionLogId);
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
    public static WebhookExecutionLog deleteWebhookExecutionLog(WebhookExecutionLog webhookExecutionLog)
    {
        return getService().deleteWebhookExecutionLog(webhookExecutionLog);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookExecutionLogModelImpl</code>.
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


    public static WebhookExecutionLog fetchWebhookExecutionLog(long executionLogId)
    {
        return getService().fetchWebhookExecutionLog(executionLogId);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     * Returns the webhook execution log with the primary key.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log
     * @throws PortalException if a webhook execution log with the primary key could not
     *             be found
     */
    public static WebhookExecutionLog getWebhookExecutionLog(long executionLogId) throws PortalException
    {
        return getService().getWebhookExecutionLog(executionLogId);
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
    public static List<WebhookExecutionLog> getWebhookExecutionLogs(int start, int end)
    {
        return getService().getWebhookExecutionLogs(start, end);
    }


    /**
     * Returns the number of webhook execution logs.
     *
     * @return the number of webhook execution logs
     */
    public static int getWebhookExecutionLogsCount()
    {
        return getService().getWebhookExecutionLogsCount();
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
    public static WebhookExecutionLog updateWebhookExecutionLog(WebhookExecutionLog webhookExecutionLog)
    {
        return getService().updateWebhookExecutionLog(webhookExecutionLog);
    }


    public static WebhookExecutionLogLocalService getService()
    {
        return _service;
    }

    private static volatile WebhookExecutionLogLocalService _service;
}