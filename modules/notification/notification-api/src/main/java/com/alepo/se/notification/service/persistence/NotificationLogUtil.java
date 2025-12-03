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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.model.NotificationLog;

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
 * The persistence utility for the notification log service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.NotificationLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationLogPersistence
 * @generated
 */
public class NotificationLogUtil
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
    public static void clearCache(NotificationLog notificationLog)
    {
        getPersistence().clearCache(notificationLog);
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
    public static Map<Serializable, NotificationLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<NotificationLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<NotificationLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<NotificationLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static NotificationLog update(NotificationLog notificationLog)
    {
        return getPersistence().update(notificationLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static NotificationLog update(NotificationLog notificationLog, ServiceContext serviceContext)
    {
        return getPersistence().update(notificationLog, serviceContext);
    }


    /**
     * Returns all the notification logs where notificationId = &#63; and companyId =
     * &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @return the matching notification logs
     */
    public static List<NotificationLog> findBynotificationId(long notificationId, long companyId)
    {
        return getPersistence().findBynotificationId(notificationId, companyId);
    }


    /**
     * Returns a range of all the notification logs where notificationId = &#63; and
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
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of matching notification logs
     */
    public static List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end)
    {
        return getPersistence().findBynotificationId(notificationId, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the notification logs where notificationId = &#63;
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
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification logs
     */
    public static List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end,
            OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().findBynotificationId(notificationId, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the notification logs where notificationId = &#63;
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
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification logs
     */
    public static List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end,
            OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBynotificationId(notificationId, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public static NotificationLog findBynotificationId_First(long notificationId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator) throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findBynotificationId_First(notificationId, companyId, orderByComparator);
    }


    /**
     * Returns the first notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public static NotificationLog fetchBynotificationId_First(long notificationId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().fetchBynotificationId_First(notificationId, companyId, orderByComparator);
    }


    /**
     * Returns the last notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public static NotificationLog findBynotificationId_Last(long notificationId, long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findBynotificationId_Last(notificationId, companyId, orderByComparator);
    }


    /**
     * Returns the last notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public static NotificationLog fetchBynotificationId_Last(long notificationId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().fetchBynotificationId_Last(notificationId, companyId, orderByComparator);
    }


    /**
     * Returns the notification logs before and after the current notification log in the
     * ordered set where notificationId = &#63; and companyId = &#63;.
     *
     * @param notificationLogId the primary key of the current notification log
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public static NotificationLog[] findBynotificationId_PrevAndNext(long notificationLogId, long notificationId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator) throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findBynotificationId_PrevAndNext(notificationLogId, notificationId, companyId, orderByComparator);
    }


    /**
     * Removes all the notification logs where notificationId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     */
    public static void removeBynotificationId(long notificationId, long companyId)
    {
        getPersistence().removeBynotificationId(notificationId, companyId);
    }


    /**
     * Returns the number of notification logs where notificationId = &#63; and companyId
     * = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @return the number of matching notification logs
     */
    public static int countBynotificationId(long notificationId, long companyId)
    {
        return getPersistence().countBynotificationId(notificationId, companyId);
    }


    /**
     * Returns all the notification logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching notification logs
     */
    public static List<NotificationLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of matching notification logs
     */
    public static List<NotificationLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification logs
     */
    public static List<NotificationLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification logs
     */
    public static List<NotificationLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<NotificationLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public static NotificationLog findByCompanyId_First(long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public static NotificationLog fetchByCompanyId_First(long companyId, OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public static NotificationLog findByCompanyId_Last(long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public static NotificationLog fetchByCompanyId_Last(long companyId, OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the notification logs before and after the current notification log in the
     * ordered set where companyId = &#63;.
     *
     * @param notificationLogId the primary key of the current notification log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public static NotificationLog[] findByCompanyId_PrevAndNext(long notificationLogId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator) throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(notificationLogId, companyId, orderByComparator);
    }


    /**
     * Removes all the notification logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of notification logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching notification logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the notification log in the entity cache if it is enabled.
     *
     * @param notificationLog the notification log
     */
    public static void cacheResult(NotificationLog notificationLog)
    {
        getPersistence().cacheResult(notificationLog);
    }


    /**
     * Caches the notification logs in the entity cache if it is enabled.
     *
     * @param notificationLogs the notification logs
     */
    public static void cacheResult(List<NotificationLog> notificationLogs)
    {
        getPersistence().cacheResult(notificationLogs);
    }


    /**
     * Creates a new notification log with the primary key. Does not add the notification
     * log to the database.
     *
     * @param notificationLogId the primary key for the new notification log
     * @return the new notification log
     */
    public static NotificationLog create(long notificationLogId)
    {
        return getPersistence().create(notificationLogId);
    }


    /**
     * Removes the notification log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log that was removed
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public static NotificationLog remove(long notificationLogId) throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().remove(notificationLogId);
    }


    public static NotificationLog updateImpl(NotificationLog notificationLog)
    {
        return getPersistence().updateImpl(notificationLog);
    }


    /**
     * Returns the notification log with the primary key or throws a
     * <code>NoSuchNotificationLogException</code> if it could not be found.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public static NotificationLog findByPrimaryKey(long notificationLogId) throws com.alepo.se.notification.exception.NoSuchNotificationLogException
    {
        return getPersistence().findByPrimaryKey(notificationLogId);
    }


    /**
     * Returns the notification log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log, or <code>null</code> if a notification log with the
     *         primary key could not be found
     */
    public static NotificationLog fetchByPrimaryKey(long notificationLogId)
    {
        return getPersistence().fetchByPrimaryKey(notificationLogId);
    }


    /**
     * Returns all the notification logs.
     *
     * @return the notification logs
     */
    public static List<NotificationLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of notification logs
     */
    public static List<NotificationLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notification logs
     */
    public static List<NotificationLog> findAll(int start, int end, OrderByComparator<NotificationLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notification logs
     */
    public static List<NotificationLog> findAll(int start, int end, OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the notification logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of notification logs.
     *
     * @return the number of notification logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static NotificationLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<NotificationLogPersistence, NotificationLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(NotificationLogPersistence.class);
        ServiceTracker<NotificationLogPersistence, NotificationLogPersistence> serviceTracker = new ServiceTracker<NotificationLogPersistence, NotificationLogPersistence>(
                bundle.getBundleContext(), NotificationLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}