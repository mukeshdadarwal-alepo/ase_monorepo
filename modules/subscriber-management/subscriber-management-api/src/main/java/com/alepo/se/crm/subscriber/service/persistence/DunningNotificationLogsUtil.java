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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;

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
 * The persistence utility for the dunning notification logs service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.DunningNotificationLogsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DunningNotificationLogsPersistence
 * @generated
 */
public class DunningNotificationLogsUtil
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
    public static void clearCache(DunningNotificationLogs dunningNotificationLogs)
    {
        getPersistence().clearCache(dunningNotificationLogs);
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
    public static Map<Serializable, DunningNotificationLogs> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<DunningNotificationLogs> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<DunningNotificationLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<DunningNotificationLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static DunningNotificationLogs update(DunningNotificationLogs dunningNotificationLogs)
    {
        return getPersistence().update(dunningNotificationLogs);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static DunningNotificationLogs update(DunningNotificationLogs dunningNotificationLogs, ServiceContext serviceContext)
    {
        return getPersistence().update(dunningNotificationLogs, serviceContext);
    }


    /**
     * Returns all the dunning notification logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dunning notification logses
     */
    public static List<DunningNotificationLogs> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the dunning notification logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of matching dunning notification logses
     */
    public static List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the dunning notification logses where companyId =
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
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dunning notification logses
     */
    public static List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dunning notification logses where companyId =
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
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dunning notification logses
     */
    public static List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DunningNotificationLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a matching dunning notification
     *             logs could not be found
     */
    public static DunningNotificationLogs findByCompanyId_First(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dunning notification logs, or <code>null</code> if a
     *         matching dunning notification logs could not be found
     */
    public static DunningNotificationLogs fetchByCompanyId_First(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a matching dunning notification
     *             logs could not be found
     */
    public static DunningNotificationLogs findByCompanyId_Last(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dunning notification logs, or <code>null</code> if a
     *         matching dunning notification logs could not be found
     */
    public static DunningNotificationLogs fetchByCompanyId_Last(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the dunning notification logses before and after the current dunning
     * notification logs in the ordered set where companyId = &#63;.
     *
     * @param notificationLogIndex the primary key of the current dunning notification
     *            logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    public static DunningNotificationLogs[] findByCompanyId_PrevAndNext(long notificationLogIndex, long companyId,
            OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(notificationLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the dunning notification logses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of dunning notification logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dunning notification logses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the dunning notification logs in the entity cache if it is enabled.
     *
     * @param dunningNotificationLogs the dunning notification logs
     */
    public static void cacheResult(DunningNotificationLogs dunningNotificationLogs)
    {
        getPersistence().cacheResult(dunningNotificationLogs);
    }


    /**
     * Caches the dunning notification logses in the entity cache if it is enabled.
     *
     * @param dunningNotificationLogses the dunning notification logses
     */
    public static void cacheResult(List<DunningNotificationLogs> dunningNotificationLogses)
    {
        getPersistence().cacheResult(dunningNotificationLogses);
    }


    /**
     * Creates a new dunning notification logs with the primary key. Does not add the
     * dunning notification logs to the database.
     *
     * @param notificationLogIndex the primary key for the new dunning notification logs
     * @return the new dunning notification logs
     */
    public static DunningNotificationLogs create(long notificationLogIndex)
    {
        return getPersistence().create(notificationLogIndex);
    }


    /**
     * Removes the dunning notification logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs that was removed
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    public static DunningNotificationLogs remove(long notificationLogIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException
    {
        return getPersistence().remove(notificationLogIndex);
    }


    public static DunningNotificationLogs updateImpl(DunningNotificationLogs dunningNotificationLogs)
    {
        return getPersistence().updateImpl(dunningNotificationLogs);
    }


    /**
     * Returns the dunning notification logs with the primary key or throws a
     * <code>NoSuchDunningNotificationLogsException</code> if it could not be found.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    public static DunningNotificationLogs findByPrimaryKey(long notificationLogIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException
    {
        return getPersistence().findByPrimaryKey(notificationLogIndex);
    }


    /**
     * Returns the dunning notification logs with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs, or <code>null</code> if a dunning
     *         notification logs with the primary key could not be found
     */
    public static DunningNotificationLogs fetchByPrimaryKey(long notificationLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(notificationLogIndex);
    }


    /**
     * Returns all the dunning notification logses.
     *
     * @return the dunning notification logses
     */
    public static List<DunningNotificationLogs> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the dunning notification logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of dunning notification logses
     */
    public static List<DunningNotificationLogs> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the dunning notification logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dunning notification logses
     */
    public static List<DunningNotificationLogs> findAll(int start, int end, OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dunning notification logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dunning notification logses
     */
    public static List<DunningNotificationLogs> findAll(int start, int end, OrderByComparator<DunningNotificationLogs> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the dunning notification logses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of dunning notification logses.
     *
     * @return the number of dunning notification logses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static DunningNotificationLogsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<DunningNotificationLogsPersistence, DunningNotificationLogsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(DunningNotificationLogsPersistence.class);
        ServiceTracker<DunningNotificationLogsPersistence, DunningNotificationLogsPersistence> serviceTracker = new ServiceTracker<DunningNotificationLogsPersistence, DunningNotificationLogsPersistence>(
                bundle.getBundleContext(), DunningNotificationLogsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}