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

import com.alepo.se.crm.provisioning.model.WebhookConfig;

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
 * The persistence utility for the webhook config service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.WebhookConfigPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfigPersistence
 * @generated
 */
public class WebhookConfigUtil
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
    public static void clearCache(WebhookConfig webhookConfig)
    {
        getPersistence().clearCache(webhookConfig);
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
    public static Map<Serializable, WebhookConfig> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<WebhookConfig> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<WebhookConfig> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<WebhookConfig> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static WebhookConfig update(WebhookConfig webhookConfig)
    {
        return getPersistence().update(webhookConfig);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static WebhookConfig update(WebhookConfig webhookConfig, ServiceContext serviceContext)
    {
        return getPersistence().update(webhookConfig, serviceContext);
    }


    /**
     * Returns all the webhook configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook configs
     */
    public static List<WebhookConfig> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the webhook configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public static List<WebhookConfig> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookConfig> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByCompanyId_First(long companyId, OrderByComparator<WebhookConfig> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByCompanyId_First(long companyId, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByCompanyId_Last(long companyId, OrderByComparator<WebhookConfig> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByCompanyId_Last(long companyId, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public static WebhookConfig[] findByCompanyId_PrevAndNext(long webhookConfigId, long companyId,
            OrderByComparator<WebhookConfig> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByCompanyId_PrevAndNext(webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of webhook configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook configs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns all the webhook configs where companyId = &#63; and eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configs
     */
    public static List<WebhookConfig> findByEventType(long companyId, String eventType)
    {
        return getPersistence().findByEventType(companyId, eventType);
    }


    /**
     * Returns a range of all the webhook configs where companyId = &#63; and eventType =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public static List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end)
    {
        return getPersistence().findByEventType(companyId, eventType, start, end);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().findByEventType(companyId, eventType, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEventType(companyId, eventType, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByEventType_First(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByEventType_First(companyId, eventType, orderByComparator);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByEventType_First(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByEventType_First(companyId, eventType, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByEventType_Last(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByEventType_Last(companyId, eventType, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByEventType_Last(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByEventType_Last(companyId, eventType, orderByComparator);
    }


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63; and eventType = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public static WebhookConfig[] findByEventType_PrevAndNext(long webhookConfigId, long companyId, String eventType,
            OrderByComparator<WebhookConfig> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByEventType_PrevAndNext(webhookConfigId, companyId, eventType, orderByComparator);
    }


    /**
     * Removes all the webhook configs where companyId = &#63; and eventType = &#63; from
     * the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     */
    public static void removeByEventType(long companyId, String eventType)
    {
        getPersistence().removeByEventType(companyId, eventType);
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType =
     * &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the number of matching webhook configs
     */
    public static int countByEventType(long companyId, String eventType)
    {
        return getPersistence().countByEventType(companyId, eventType);
    }


    /**
     * Returns all the webhook configs where companyId = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @return the matching webhook configs
     */
    public static List<WebhookConfig> findByIsActive(long companyId, boolean active)
    {
        return getPersistence().findByIsActive(companyId, active);
    }


    /**
     * Returns a range of all the webhook configs where companyId = &#63; and active =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public static List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end)
    {
        return getPersistence().findByIsActive(companyId, active, start, end);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().findByIsActive(companyId, active, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByIsActive(companyId, active, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByIsActive_First(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByIsActive_First(companyId, active, orderByComparator);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByIsActive_First(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByIsActive_First(companyId, active, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByIsActive_Last(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByIsActive_Last(companyId, active, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByIsActive_Last(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByIsActive_Last(companyId, active, orderByComparator);
    }


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63; and active = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public static WebhookConfig[] findByIsActive_PrevAndNext(long webhookConfigId, long companyId, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByIsActive_PrevAndNext(webhookConfigId, companyId, active, orderByComparator);
    }


    /**
     * Removes all the webhook configs where companyId = &#63; and active = &#63; from the
     * database.
     *
     * @param companyId the company ID
     * @param active the active
     */
    public static void removeByIsActive(long companyId, boolean active)
    {
        getPersistence().removeByIsActive(companyId, active);
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @return the number of matching webhook configs
     */
    public static int countByIsActive(long companyId, boolean active)
    {
        return getPersistence().countByIsActive(companyId, active);
    }


    /**
     * Returns all the webhook configs where companyId = &#63; and eventType = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @return the matching webhook configs
     */
    public static List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active)
    {
        return getPersistence().findByActiveEventType(companyId, eventType, active);
    }


    /**
     * Returns a range of all the webhook configs where companyId = &#63; and eventType =
     * &#63; and active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public static List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end)
    {
        return getPersistence().findByActiveEventType(companyId, eventType, active, start, end);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().findByActiveEventType(companyId, eventType, active, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public static List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByActiveEventType(companyId, eventType, active, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByActiveEventType_First(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByActiveEventType_First(companyId, eventType, active, orderByComparator);
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByActiveEventType_First(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByActiveEventType_First(companyId, eventType, active, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByActiveEventType_Last(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByActiveEventType_Last(companyId, eventType, active, orderByComparator);
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public static WebhookConfig fetchByActiveEventType_Last(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().fetchByActiveEventType_Last(companyId, eventType, active, orderByComparator);
    }


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63; and eventType = &#63; and active = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public static WebhookConfig[] findByActiveEventType_PrevAndNext(long webhookConfigId, long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByActiveEventType_PrevAndNext(webhookConfigId, companyId, eventType, active, orderByComparator);
    }


    /**
     * Removes all the webhook configs where companyId = &#63; and eventType = &#63; and
     * active = &#63; from the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     */
    public static void removeByActiveEventType(long companyId, String eventType, boolean active)
    {
        getPersistence().removeByActiveEventType(companyId, eventType, active);
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType = &#63;
     * and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @return the number of matching webhook configs
     */
    public static int countByActiveEventType(long companyId, String eventType, boolean active)
    {
        return getPersistence().countByActiveEventType(companyId, eventType, active);
    }


    /**
     * Returns the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; or throws a
     * <code>NoSuchWebhookConfigException</code> if it could not be found.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public static WebhookConfig findByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByHttpMethod(companyId, eventType, httpMethod, executionOrder);
    }


    /**
     * Returns the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the matching webhook config, or <code>null</code> if a matching webhook
     *         config could not be found
     */
    public static WebhookConfig fetchByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
    {
        return getPersistence().fetchByHttpMethod(companyId, eventType, httpMethod, executionOrder);
    }


    /**
     * Returns the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @param useFinderCache whether to use the finder cache
     * @return the matching webhook config, or <code>null</code> if a matching webhook
     *         config could not be found
     */
    public static WebhookConfig fetchByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder, boolean useFinderCache)
    {
        return getPersistence().fetchByHttpMethod(companyId, eventType, httpMethod, executionOrder, useFinderCache);
    }


    /**
     * Removes the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; from the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the webhook config that was removed
     */
    public static WebhookConfig removeByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().removeByHttpMethod(companyId, eventType, httpMethod, executionOrder);
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType = &#63;
     * and httpMethod = &#63; and executionOrder = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the number of matching webhook configs
     */
    public static int countByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
    {
        return getPersistence().countByHttpMethod(companyId, eventType, httpMethod, executionOrder);
    }


    /**
     * Caches the webhook config in the entity cache if it is enabled.
     *
     * @param webhookConfig the webhook config
     */
    public static void cacheResult(WebhookConfig webhookConfig)
    {
        getPersistence().cacheResult(webhookConfig);
    }


    /**
     * Caches the webhook configs in the entity cache if it is enabled.
     *
     * @param webhookConfigs the webhook configs
     */
    public static void cacheResult(List<WebhookConfig> webhookConfigs)
    {
        getPersistence().cacheResult(webhookConfigs);
    }


    /**
     * Creates a new webhook config with the primary key. Does not add the webhook config
     * to the database.
     *
     * @param webhookConfigId the primary key for the new webhook config
     * @return the new webhook config
     */
    public static WebhookConfig create(long webhookConfigId)
    {
        return getPersistence().create(webhookConfigId);
    }


    /**
     * Removes the webhook config with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config that was removed
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public static WebhookConfig remove(long webhookConfigId) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().remove(webhookConfigId);
    }


    public static WebhookConfig updateImpl(WebhookConfig webhookConfig)
    {
        return getPersistence().updateImpl(webhookConfig);
    }


    /**
     * Returns the webhook config with the primary key or throws a
     * <code>NoSuchWebhookConfigException</code> if it could not be found.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public static WebhookConfig findByPrimaryKey(long webhookConfigId) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException
    {
        return getPersistence().findByPrimaryKey(webhookConfigId);
    }


    /**
     * Returns the webhook config with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config, or <code>null</code> if a webhook config with the
     *         primary key could not be found
     */
    public static WebhookConfig fetchByPrimaryKey(long webhookConfigId)
    {
        return getPersistence().fetchByPrimaryKey(webhookConfigId);
    }


    /**
     * Returns all the webhook configs.
     *
     * @return the webhook configs
     */
    public static List<WebhookConfig> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of webhook configs
     */
    public static List<WebhookConfig> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of webhook configs
     */
    public static List<WebhookConfig> findAll(int start, int end, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of webhook configs
     */
    public static List<WebhookConfig> findAll(int start, int end, OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the webhook configs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of webhook configs.
     *
     * @return the number of webhook configs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static WebhookConfigPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<WebhookConfigPersistence, WebhookConfigPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(WebhookConfigPersistence.class);
        ServiceTracker<WebhookConfigPersistence, WebhookConfigPersistence> serviceTracker = new ServiceTracker<WebhookConfigPersistence, WebhookConfigPersistence>(
                bundle.getBundleContext(), WebhookConfigPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}