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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the webhook execution log service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.WebhookExecutionLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLogPersistence
 * @generated
 */
public class WebhookExecutionLogUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(WebhookExecutionLog webhookExecutionLog)
    {
        getPersistence().clearCache(webhookExecutionLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, WebhookExecutionLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<WebhookExecutionLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<WebhookExecutionLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<WebhookExecutionLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static WebhookExecutionLog update(WebhookExecutionLog webhookExecutionLog)
    {
        return getPersistence().update(webhookExecutionLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static WebhookExecutionLog update(WebhookExecutionLog webhookExecutionLog, ServiceContext serviceContext)
    {
        return getPersistence().update(webhookExecutionLog, serviceContext);
    }


    /**
     * Returns all the webhook execution logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the webhook execution logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByCompanyId_First(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByCompanyId_First(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByCompanyId_Last(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByCompanyId_Last(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog[] findByCompanyId_PrevAndNext(long executionLogId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(executionLogId, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook execution logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of webhook execution logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns all the webhook execution logs where webhookConfigId = &#63; and companyId
     * = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId);
    }


    /**
     * Returns a range of all the webhook execution logs where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByWebhookConfigId_First(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByWebhookConfigId_First(webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Returns the first webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByWebhookConfigId_First(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByWebhookConfigId_First(webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByWebhookConfigId_Last(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByWebhookConfigId_Last(webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByWebhookConfigId_Last(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByWebhookConfigId_Last(webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where webhookConfigId = &#63; and companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog[] findByWebhookConfigId_PrevAndNext(long executionLogId, long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByWebhookConfigId_PrevAndNext(executionLogId, webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook execution logs where webhookConfigId = &#63; and companyId
     * = &#63; from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     */
    public static void removeByWebhookConfigId(long webhookConfigId, long companyId)
    {
        getPersistence().removeByWebhookConfigId(webhookConfigId, companyId);
    }


    /**
     * Returns the number of webhook execution logs where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public static int countByWebhookConfigId(long webhookConfigId, long companyId)
    {
        return getPersistence().countByWebhookConfigId(webhookConfigId, companyId);
    }


    /**
     * Returns all the webhook execution logs where eventType = &#63; and companyId =
     * &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByEventType(String eventType, long companyId)
    {
        return getPersistence().findByEventType(eventType, companyId);
    }


    /**
     * Returns a range of all the webhook execution logs where eventType = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end)
    {
        return getPersistence().findByEventType(eventType, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where eventType = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findByEventType(eventType, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where eventType = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEventType(eventType, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByEventType_First(String eventType, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByEventType_First(eventType, companyId, orderByComparator);
    }


    /**
     * Returns the first webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByEventType_First(String eventType, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByEventType_First(eventType, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByEventType_Last(String eventType, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByEventType_Last(eventType, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByEventType_Last(String eventType, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByEventType_Last(eventType, companyId, orderByComparator);
    }


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where eventType = &#63; and companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog[] findByEventType_PrevAndNext(long executionLogId, String eventType, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByEventType_PrevAndNext(executionLogId, eventType, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook execution logs where eventType = &#63; and companyId =
     * &#63; from the database.
     *
     * @param eventType the event type
     * @param companyId the company ID
     */
    public static void removeByEventType(String eventType, long companyId)
    {
        getPersistence().removeByEventType(eventType, companyId);
    }


    /**
     * Returns the number of webhook execution logs where eventType = &#63; and companyId
     * = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public static int countByEventType(String eventType, long companyId)
    {
        return getPersistence().countByEventType(eventType, companyId);
    }


    /**
     * Returns all the webhook execution logs where success = &#63; and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findBySuccess(boolean success, long companyId)
    {
        return getPersistence().findBySuccess(success, companyId);
    }


    /**
     * Returns a range of all the webhook execution logs where success = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param success the success
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end)
    {
        return getPersistence().findBySuccess(success, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where success = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param success the success
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findBySuccess(success, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where success = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param success the success
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySuccess(success, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook execution log in the ordered set where success = &#63;
     * and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findBySuccess_First(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findBySuccess_First(success, companyId, orderByComparator);
    }


    /**
     * Returns the first webhook execution log in the ordered set where success = &#63;
     * and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchBySuccess_First(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchBySuccess_First(success, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where success = &#63; and
     * companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findBySuccess_Last(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findBySuccess_Last(success, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where success = &#63; and
     * companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchBySuccess_Last(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchBySuccess_Last(success, companyId, orderByComparator);
    }


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where success = &#63; and companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog[] findBySuccess_PrevAndNext(long executionLogId, boolean success, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findBySuccess_PrevAndNext(executionLogId, success, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook execution logs where success = &#63; and companyId = &#63;
     * from the database.
     *
     * @param success the success
     * @param companyId the company ID
     */
    public static void removeBySuccess(boolean success, long companyId)
    {
        getPersistence().removeBySuccess(success, companyId);
    }


    /**
     * Returns the number of webhook execution logs where success = &#63; and companyId =
     * &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public static int countBySuccess(boolean success, long companyId)
    {
        return getPersistence().countBySuccess(success, companyId);
    }


    /**
     * Returns all the webhook execution logs where modelName = &#63; and modelId = &#63;
     * and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId)
    {
        return getPersistence().findByModelInfo(modelName, modelId, companyId);
    }


    /**
     * Returns a range of all the webhook execution logs where modelName = &#63; and
     * modelId = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end)
    {
        return getPersistence().findByModelInfo(modelName, modelId, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findByModelInfo(modelName, modelId, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook execution logs where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public static List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByModelInfo(modelName, modelId, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByModelInfo_First(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByModelInfo_First(modelName, modelId, companyId, orderByComparator);
    }


    /**
     * Returns the first webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByModelInfo_First(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByModelInfo_First(modelName, modelId, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public static WebhookExecutionLog findByModelInfo_Last(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByModelInfo_Last(modelName, modelId, companyId, orderByComparator);
    }


    /**
     * Returns the last webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public static WebhookExecutionLog fetchByModelInfo_Last(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().fetchByModelInfo_Last(modelName, modelId, companyId, orderByComparator);
    }


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where modelName = &#63; and modelId = &#63; and companyId =
     * &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog[] findByModelInfo_PrevAndNext(long executionLogId, String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByModelInfo_PrevAndNext(executionLogId, modelName, modelId, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook execution logs where modelName = &#63; and modelId = &#63;
     * and companyId = &#63; from the database.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     */
    public static void removeByModelInfo(String modelName, String modelId, long companyId)
    {
        getPersistence().removeByModelInfo(modelName, modelId, companyId);
    }


    /**
     * Returns the number of webhook execution logs where modelName = &#63; and modelId =
     * &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public static int countByModelInfo(String modelName, String modelId, long companyId)
    {
        return getPersistence().countByModelInfo(modelName, modelId, companyId);
    }


    /**
     * Caches the webhook execution log in the entity cache if it is enabled.
     *
     * @param webhookExecutionLog the webhook execution log
     */
    public static void cacheResult(WebhookExecutionLog webhookExecutionLog)
    {
        getPersistence().cacheResult(webhookExecutionLog);
    }


    /**
     * Caches the webhook execution logs in the entity cache if it is enabled.
     *
     * @param webhookExecutionLogs the webhook execution logs
     */
    public static void cacheResult(List<WebhookExecutionLog> webhookExecutionLogs)
    {
        getPersistence().cacheResult(webhookExecutionLogs);
    }


    /**
     * Creates a new webhook execution log with the primary key. Does not add the webhook
     * execution log to the database.
     *
     * @param executionLogId the primary key for the new webhook execution log
     * @return the new webhook execution log
     */
    public static WebhookExecutionLog create(long executionLogId)
    {
        return getPersistence().create(executionLogId);
    }


    /**
     * Removes the webhook execution log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log that was removed
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog remove(long executionLogId) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().remove(executionLogId);
    }


    public static WebhookExecutionLog updateImpl(WebhookExecutionLog webhookExecutionLog)
    {
        return getPersistence().updateImpl(webhookExecutionLog);
    }


    /**
     * Returns the webhook execution log with the primary key or throws a
     * <code>NoSuchWebhookExecutionLogException</code> if it could not be found.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public static WebhookExecutionLog findByPrimaryKey(long executionLogId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException
    {
        return getPersistence().findByPrimaryKey(executionLogId);
    }


    /**
     * Returns the webhook execution log with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log, or <code>null</code> if a webhook execution log
     *         with the primary key could not be found
     */
    public static WebhookExecutionLog fetchByPrimaryKey(long executionLogId)
    {
        return getPersistence().fetchByPrimaryKey(executionLogId);
    }


    /**
     * Returns all the webhook execution logs.
     *
     * @return the webhook execution logs
     */
    public static List<WebhookExecutionLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the webhook execution logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of webhook execution logs
     */
    public static List<WebhookExecutionLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the webhook execution logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of webhook execution logs
     */
    public static List<WebhookExecutionLog> findAll(int start, int end, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook execution logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of webhook execution logs
     */
    public static List<WebhookExecutionLog> findAll(int start, int end, OrderByComparator<WebhookExecutionLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the webhook execution logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of webhook execution logs.
     *
     * @return the number of webhook execution logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static WebhookExecutionLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<WebhookExecutionLogPersistence, WebhookExecutionLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(WebhookExecutionLogPersistence.class);
        ServiceTracker<WebhookExecutionLogPersistence, WebhookExecutionLogPersistence> serviceTracker = new ServiceTracker<WebhookExecutionLogPersistence, WebhookExecutionLogPersistence>(
                bundle.getBundleContext(), WebhookExecutionLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}