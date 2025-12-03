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
package com.alepo.se.extension.service.persistence;

import com.alepo.se.extension.model.LoginTracker;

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
 * The persistence utility for the login tracker service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.LoginTrackerPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LoginTrackerPersistence
 * @generated
 */
public class LoginTrackerUtil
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
    public static void clearCache(LoginTracker loginTracker)
    {
        getPersistence().clearCache(loginTracker);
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
    public static Map<Serializable, LoginTracker> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<LoginTracker> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<LoginTracker> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<LoginTracker> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<LoginTracker> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static LoginTracker update(LoginTracker loginTracker)
    {
        return getPersistence().update(loginTracker);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static LoginTracker update(LoginTracker loginTracker, ServiceContext serviceContext)
    {
        return getPersistence().update(loginTracker, serviceContext);
    }


    /**
     * Returns all the login trackers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching login trackers
     */
    public static List<LoginTracker> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of matching login trackers
     */
    public static List<LoginTracker> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching login trackers
     */
    public static List<LoginTracker> findByCompanyId(long companyId, int start, int end, OrderByComparator<LoginTracker> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching login trackers
     */
    public static List<LoginTracker> findByCompanyId(long companyId, int start, int end, OrderByComparator<LoginTracker> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching login tracker
     * @throws NoSuchLoginTrackerException if a matching login tracker could not be found
     */
    public static LoginTracker findByCompanyId_First(long companyId, OrderByComparator<LoginTracker> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchLoginTrackerException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching login tracker, or <code>null</code> if a matching login
     *         tracker could not be found
     */
    public static LoginTracker fetchByCompanyId_First(long companyId, OrderByComparator<LoginTracker> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching login tracker
     * @throws NoSuchLoginTrackerException if a matching login tracker could not be found
     */
    public static LoginTracker findByCompanyId_Last(long companyId, OrderByComparator<LoginTracker> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchLoginTrackerException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching login tracker, or <code>null</code> if a matching login
     *         tracker could not be found
     */
    public static LoginTracker fetchByCompanyId_Last(long companyId, OrderByComparator<LoginTracker> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the login trackers before and after the current login tracker in the
     * ordered set where companyId = &#63;.
     *
     * @param loginTrackerIndex the primary key of the current login tracker
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    public static LoginTracker[] findByCompanyId_PrevAndNext(long loginTrackerIndex, long companyId,
            OrderByComparator<LoginTracker> orderByComparator) throws com.alepo.se.extension.exception.NoSuchLoginTrackerException
    {
        return getPersistence().findByCompanyId_PrevAndNext(loginTrackerIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the login trackers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of login trackers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching login trackers
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the login tracker in the entity cache if it is enabled.
     *
     * @param loginTracker the login tracker
     */
    public static void cacheResult(LoginTracker loginTracker)
    {
        getPersistence().cacheResult(loginTracker);
    }


    /**
     * Caches the login trackers in the entity cache if it is enabled.
     *
     * @param loginTrackers the login trackers
     */
    public static void cacheResult(List<LoginTracker> loginTrackers)
    {
        getPersistence().cacheResult(loginTrackers);
    }


    /**
     * Creates a new login tracker with the primary key. Does not add the login tracker to
     * the database.
     *
     * @param loginTrackerIndex the primary key for the new login tracker
     * @return the new login tracker
     */
    public static LoginTracker create(long loginTrackerIndex)
    {
        return getPersistence().create(loginTrackerIndex);
    }


    /**
     * Removes the login tracker with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker that was removed
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    public static LoginTracker remove(long loginTrackerIndex) throws com.alepo.se.extension.exception.NoSuchLoginTrackerException
    {
        return getPersistence().remove(loginTrackerIndex);
    }


    public static LoginTracker updateImpl(LoginTracker loginTracker)
    {
        return getPersistence().updateImpl(loginTracker);
    }


    /**
     * Returns the login tracker with the primary key or throws a
     * <code>NoSuchLoginTrackerException</code> if it could not be found.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    public static LoginTracker findByPrimaryKey(long loginTrackerIndex) throws com.alepo.se.extension.exception.NoSuchLoginTrackerException
    {
        return getPersistence().findByPrimaryKey(loginTrackerIndex);
    }


    /**
     * Returns the login tracker with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker, or <code>null</code> if a login tracker with the primary
     *         key could not be found
     */
    public static LoginTracker fetchByPrimaryKey(long loginTrackerIndex)
    {
        return getPersistence().fetchByPrimaryKey(loginTrackerIndex);
    }


    /**
     * Returns all the login trackers.
     *
     * @return the login trackers
     */
    public static List<LoginTracker> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of login trackers
     */
    public static List<LoginTracker> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of login trackers
     */
    public static List<LoginTracker> findAll(int start, int end, OrderByComparator<LoginTracker> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of login trackers
     */
    public static List<LoginTracker> findAll(int start, int end, OrderByComparator<LoginTracker> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the login trackers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of login trackers.
     *
     * @return the number of login trackers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static LoginTrackerPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<LoginTrackerPersistence, LoginTrackerPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(LoginTrackerPersistence.class);
        ServiceTracker<LoginTrackerPersistence, LoginTrackerPersistence> serviceTracker = new ServiceTracker<LoginTrackerPersistence, LoginTrackerPersistence>(
                bundle.getBundleContext(), LoginTrackerPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}