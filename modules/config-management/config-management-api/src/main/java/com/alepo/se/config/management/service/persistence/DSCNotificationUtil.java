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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.model.DSCNotification;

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
 * The persistence utility for the dsc notification service. This utility wraps
 * <code>com.alepo.se.config.management.service.persistence.impl.DSCNotificationPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DSCNotificationPersistence
 * @generated
 */
public class DSCNotificationUtil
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
    public static void clearCache(DSCNotification dscNotification)
    {
        getPersistence().clearCache(dscNotification);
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
    public static Map<Serializable, DSCNotification> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<DSCNotification> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<DSCNotification> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<DSCNotification> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<DSCNotification> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static DSCNotification update(DSCNotification dscNotification)
    {
        return getPersistence().update(dscNotification);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static DSCNotification update(DSCNotification dscNotification, ServiceContext serviceContext)
    {
        return getPersistence().update(dscNotification, serviceContext);
    }


    /**
     * Returns all the dsc notifications where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dsc notifications
     */
    public static List<DSCNotification> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of matching dsc notifications
     */
    public static List<DSCNotification> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dsc notifications
     */
    public static List<DSCNotification> findByCompanyId(long companyId, int start, int end, OrderByComparator<DSCNotification> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dsc notifications
     */
    public static List<DSCNotification> findByCompanyId(long companyId, int start, int end, OrderByComparator<DSCNotification> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dsc notification
     * @throws NoSuchDSCNotificationException if a matching dsc notification could not be
     *             found
     */
    public static DSCNotification findByCompanyId_First(long companyId, OrderByComparator<DSCNotification> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchDSCNotificationException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dsc notification, or <code>null</code> if a matching dsc
     *         notification could not be found
     */
    public static DSCNotification fetchByCompanyId_First(long companyId, OrderByComparator<DSCNotification> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dsc notification
     * @throws NoSuchDSCNotificationException if a matching dsc notification could not be
     *             found
     */
    public static DSCNotification findByCompanyId_Last(long companyId, OrderByComparator<DSCNotification> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchDSCNotificationException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dsc notification, or <code>null</code> if a matching dsc
     *         notification could not be found
     */
    public static DSCNotification fetchByCompanyId_Last(long companyId, OrderByComparator<DSCNotification> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the dsc notifications before and after the current dsc notification in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current dsc notification
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    public static DSCNotification[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<DSCNotification> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchDSCNotificationException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recId, companyId, orderByComparator);
    }


    /**
     * Removes all the dsc notifications where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of dsc notifications where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dsc notifications
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the dsc notification in the entity cache if it is enabled.
     *
     * @param dscNotification the dsc notification
     */
    public static void cacheResult(DSCNotification dscNotification)
    {
        getPersistence().cacheResult(dscNotification);
    }


    /**
     * Caches the dsc notifications in the entity cache if it is enabled.
     *
     * @param dscNotifications the dsc notifications
     */
    public static void cacheResult(List<DSCNotification> dscNotifications)
    {
        getPersistence().cacheResult(dscNotifications);
    }


    /**
     * Creates a new dsc notification with the primary key. Does not add the dsc
     * notification to the database.
     *
     * @param recId the primary key for the new dsc notification
     * @return the new dsc notification
     */
    public static DSCNotification create(long recId)
    {
        return getPersistence().create(recId);
    }


    /**
     * Removes the dsc notification with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification that was removed
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    public static DSCNotification remove(long recId) throws com.alepo.se.config.management.exception.NoSuchDSCNotificationException
    {
        return getPersistence().remove(recId);
    }


    public static DSCNotification updateImpl(DSCNotification dscNotification)
    {
        return getPersistence().updateImpl(dscNotification);
    }


    /**
     * Returns the dsc notification with the primary key or throws a
     * <code>NoSuchDSCNotificationException</code> if it could not be found.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    public static DSCNotification findByPrimaryKey(long recId) throws com.alepo.se.config.management.exception.NoSuchDSCNotificationException
    {
        return getPersistence().findByPrimaryKey(recId);
    }


    /**
     * Returns the dsc notification with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification, or <code>null</code> if a dsc notification with the
     *         primary key could not be found
     */
    public static DSCNotification fetchByPrimaryKey(long recId)
    {
        return getPersistence().fetchByPrimaryKey(recId);
    }


    /**
     * Returns all the dsc notifications.
     *
     * @return the dsc notifications
     */
    public static List<DSCNotification> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of dsc notifications
     */
    public static List<DSCNotification> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dsc notifications
     */
    public static List<DSCNotification> findAll(int start, int end, OrderByComparator<DSCNotification> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dsc notifications
     */
    public static List<DSCNotification> findAll(int start, int end, OrderByComparator<DSCNotification> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the dsc notifications from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of dsc notifications.
     *
     * @return the number of dsc notifications
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static DSCNotificationPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<DSCNotificationPersistence, DSCNotificationPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(DSCNotificationPersistence.class);
        ServiceTracker<DSCNotificationPersistence, DSCNotificationPersistence> serviceTracker = new ServiceTracker<DSCNotificationPersistence, DSCNotificationPersistence>(
                bundle.getBundleContext(), DSCNotificationPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}