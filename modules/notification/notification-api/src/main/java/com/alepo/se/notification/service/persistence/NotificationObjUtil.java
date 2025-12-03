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

import com.alepo.se.notification.model.NotificationObj;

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
 * The persistence utility for the notification obj service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.NotificationObjPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationObjPersistence
 * @generated
 */
public class NotificationObjUtil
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
    public static void clearCache(NotificationObj notificationObj)
    {
        getPersistence().clearCache(notificationObj);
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
    public static Map<Serializable, NotificationObj> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<NotificationObj> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<NotificationObj> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<NotificationObj> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<NotificationObj> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static NotificationObj update(NotificationObj notificationObj)
    {
        return getPersistence().update(notificationObj);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static NotificationObj update(NotificationObj notificationObj, ServiceContext serviceContext)
    {
        return getPersistence().update(notificationObj, serviceContext);
    }


    /**
     * Returns all the notification objs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching notification objs
     */
    public static List<NotificationObj> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the notification objs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @return the range of matching notification objs
     */
    public static List<NotificationObj> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the notification objs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification objs
     */
    public static List<NotificationObj> findByCompanyId(long companyId, int start, int end, OrderByComparator<NotificationObj> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the notification objs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification objs
     */
    public static List<NotificationObj> findByCompanyId(long companyId, int start, int end, OrderByComparator<NotificationObj> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification obj
     * @throws NoSuchNotificationObjException if a matching notification obj could not be
     *             found
     */
    public static NotificationObj findByCompanyId_First(long companyId, OrderByComparator<NotificationObj> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchNotificationObjException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification obj, or <code>null</code> if a matching
     *         notification obj could not be found
     */
    public static NotificationObj fetchByCompanyId_First(long companyId, OrderByComparator<NotificationObj> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification obj
     * @throws NoSuchNotificationObjException if a matching notification obj could not be
     *             found
     */
    public static NotificationObj findByCompanyId_Last(long companyId, OrderByComparator<NotificationObj> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchNotificationObjException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification obj, or <code>null</code> if a matching
     *         notification obj could not be found
     */
    public static NotificationObj fetchByCompanyId_Last(long companyId, OrderByComparator<NotificationObj> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the notification objs before and after the current notification obj in the
     * ordered set where companyId = &#63;.
     *
     * @param notificationId the primary key of the current notification obj
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification obj
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    public static NotificationObj[] findByCompanyId_PrevAndNext(long notificationId, long companyId,
            OrderByComparator<NotificationObj> orderByComparator) throws com.alepo.se.notification.exception.NoSuchNotificationObjException
    {
        return getPersistence().findByCompanyId_PrevAndNext(notificationId, companyId, orderByComparator);
    }


    /**
     * Removes all the notification objs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of notification objs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching notification objs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the notification obj in the entity cache if it is enabled.
     *
     * @param notificationObj the notification obj
     */
    public static void cacheResult(NotificationObj notificationObj)
    {
        getPersistence().cacheResult(notificationObj);
    }


    /**
     * Caches the notification objs in the entity cache if it is enabled.
     *
     * @param notificationObjs the notification objs
     */
    public static void cacheResult(List<NotificationObj> notificationObjs)
    {
        getPersistence().cacheResult(notificationObjs);
    }


    /**
     * Creates a new notification obj with the primary key. Does not add the notification
     * obj to the database.
     *
     * @param notificationId the primary key for the new notification obj
     * @return the new notification obj
     */
    public static NotificationObj create(long notificationId)
    {
        return getPersistence().create(notificationId);
    }


    /**
     * Removes the notification obj with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj that was removed
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    public static NotificationObj remove(long notificationId) throws com.alepo.se.notification.exception.NoSuchNotificationObjException
    {
        return getPersistence().remove(notificationId);
    }


    public static NotificationObj updateImpl(NotificationObj notificationObj)
    {
        return getPersistence().updateImpl(notificationObj);
    }


    /**
     * Returns the notification obj with the primary key or throws a
     * <code>NoSuchNotificationObjException</code> if it could not be found.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    public static NotificationObj findByPrimaryKey(long notificationId) throws com.alepo.se.notification.exception.NoSuchNotificationObjException
    {
        return getPersistence().findByPrimaryKey(notificationId);
    }


    /**
     * Returns the notification obj with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj, or <code>null</code> if a notification obj with the
     *         primary key could not be found
     */
    public static NotificationObj fetchByPrimaryKey(long notificationId)
    {
        return getPersistence().fetchByPrimaryKey(notificationId);
    }


    /**
     * Returns all the notification objs.
     *
     * @return the notification objs
     */
    public static List<NotificationObj> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @return the range of notification objs
     */
    public static List<NotificationObj> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notification objs
     */
    public static List<NotificationObj> findAll(int start, int end, OrderByComparator<NotificationObj> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notification objs
     */
    public static List<NotificationObj> findAll(int start, int end, OrderByComparator<NotificationObj> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the notification objs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of notification objs.
     *
     * @return the number of notification objs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static NotificationObjPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<NotificationObjPersistence, NotificationObjPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(NotificationObjPersistence.class);
        ServiceTracker<NotificationObjPersistence, NotificationObjPersistence> serviceTracker = new ServiceTracker<NotificationObjPersistence, NotificationObjPersistence>(
                bundle.getBundleContext(), NotificationObjPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}