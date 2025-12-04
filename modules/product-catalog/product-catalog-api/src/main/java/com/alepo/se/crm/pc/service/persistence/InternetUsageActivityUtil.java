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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.InternetUsageActivity;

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
 * The persistence utility for the internet usage activity service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.InternetUsageActivityPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InternetUsageActivityPersistence
 * @generated
 */
public class InternetUsageActivityUtil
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
    public static void clearCache(InternetUsageActivity internetUsageActivity)
    {
        getPersistence().clearCache(internetUsageActivity);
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
    public static Map<Serializable, InternetUsageActivity> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InternetUsageActivity> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InternetUsageActivity> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InternetUsageActivity> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InternetUsageActivity update(InternetUsageActivity internetUsageActivity)
    {
        return getPersistence().update(internetUsageActivity);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InternetUsageActivity update(InternetUsageActivity internetUsageActivity, ServiceContext serviceContext)
    {
        return getPersistence().update(internetUsageActivity, serviceContext);
    }


    /**
     * Returns all the internet usage activities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching internet usage activities
     */
    public static List<InternetUsageActivity> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the internet usage activities where companyId = &#63;.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of matching internet usage activities
     */
    public static List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the internet usage activities where companyId =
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching internet usage activities
     */
    public static List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the internet usage activities where companyId =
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching internet usage activities
     */
    public static List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InternetUsageActivity> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching internet usage activity
     * @throws NoSuchInternetUsageActivityException if a matching internet usage activity
     *             could not be found
     */
    public static InternetUsageActivity findByCompanyId_First(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching internet usage activity, or <code>null</code> if a
     *         matching internet usage activity could not be found
     */
    public static InternetUsageActivity fetchByCompanyId_First(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching internet usage activity
     * @throws NoSuchInternetUsageActivityException if a matching internet usage activity
     *             could not be found
     */
    public static InternetUsageActivity findByCompanyId_Last(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching internet usage activity, or <code>null</code> if a
     *         matching internet usage activity could not be found
     */
    public static InternetUsageActivity fetchByCompanyId_Last(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the internet usage activities before and after the current internet usage
     * activity in the ordered set where companyId = &#63;.
     *
     * @param activityID the primary key of the current internet usage activity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    public static InternetUsageActivity[] findByCompanyId_PrevAndNext(long activityID, long companyId,
            OrderByComparator<InternetUsageActivity> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException
    {
        return getPersistence().findByCompanyId_PrevAndNext(activityID, companyId, orderByComparator);
    }


    /**
     * Removes all the internet usage activities where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of internet usage activities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching internet usage activities
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the internet usage activity in the entity cache if it is enabled.
     *
     * @param internetUsageActivity the internet usage activity
     */
    public static void cacheResult(InternetUsageActivity internetUsageActivity)
    {
        getPersistence().cacheResult(internetUsageActivity);
    }


    /**
     * Caches the internet usage activities in the entity cache if it is enabled.
     *
     * @param internetUsageActivities the internet usage activities
     */
    public static void cacheResult(List<InternetUsageActivity> internetUsageActivities)
    {
        getPersistence().cacheResult(internetUsageActivities);
    }


    /**
     * Creates a new internet usage activity with the primary key. Does not add the
     * internet usage activity to the database.
     *
     * @param activityID the primary key for the new internet usage activity
     * @return the new internet usage activity
     */
    public static InternetUsageActivity create(long activityID)
    {
        return getPersistence().create(activityID);
    }


    /**
     * Removes the internet usage activity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity that was removed
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    public static InternetUsageActivity remove(long activityID) throws com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException
    {
        return getPersistence().remove(activityID);
    }


    public static InternetUsageActivity updateImpl(InternetUsageActivity internetUsageActivity)
    {
        return getPersistence().updateImpl(internetUsageActivity);
    }


    /**
     * Returns the internet usage activity with the primary key or throws a
     * <code>NoSuchInternetUsageActivityException</code> if it could not be found.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    public static InternetUsageActivity findByPrimaryKey(long activityID) throws com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException
    {
        return getPersistence().findByPrimaryKey(activityID);
    }


    /**
     * Returns the internet usage activity with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity, or <code>null</code> if a internet usage
     *         activity with the primary key could not be found
     */
    public static InternetUsageActivity fetchByPrimaryKey(long activityID)
    {
        return getPersistence().fetchByPrimaryKey(activityID);
    }


    /**
     * Returns all the internet usage activities.
     *
     * @return the internet usage activities
     */
    public static List<InternetUsageActivity> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the internet usage activities.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of internet usage activities
     */
    public static List<InternetUsageActivity> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the internet usage activities.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of internet usage activities
     */
    public static List<InternetUsageActivity> findAll(int start, int end, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the internet usage activities.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of internet usage activities
     */
    public static List<InternetUsageActivity> findAll(int start, int end, OrderByComparator<InternetUsageActivity> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the internet usage activities from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of internet usage activities.
     *
     * @return the number of internet usage activities
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InternetUsageActivityPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InternetUsageActivityPersistence, InternetUsageActivityPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InternetUsageActivityPersistence.class);
        ServiceTracker<InternetUsageActivityPersistence, InternetUsageActivityPersistence> serviceTracker = new ServiceTracker<InternetUsageActivityPersistence, InternetUsageActivityPersistence>(
                bundle.getBundleContext(), InternetUsageActivityPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}