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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.model.UserAccumulateDays;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the user accumulate days service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.UserAccumulateDaysPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDaysPersistence
 * @generated
 */
public class UserAccumulateDaysUtil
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
    public static void clearCache(UserAccumulateDays userAccumulateDays)
    {
        getPersistence().clearCache(userAccumulateDays);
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
    public static Map<Serializable, UserAccumulateDays> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<UserAccumulateDays> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<UserAccumulateDays> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<UserAccumulateDays> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static UserAccumulateDays update(UserAccumulateDays userAccumulateDays)
    {
        return getPersistence().update(userAccumulateDays);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static UserAccumulateDays update(UserAccumulateDays userAccumulateDays, ServiceContext serviceContext)
    {
        return getPersistence().update(userAccumulateDays, serviceContext);
    }


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or throws a <code>NoSuchUserAccumulateDaysException</code> if
     * it could not be found.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    public static UserAccumulateDays findByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
            throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().findByUserAccumulateDays(userIndex, adjustedOnDate, companyId);
    }


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the matching user accumulate days, or <code>null</code> if a matching user
     *         accumulate days could not be found
     */
    public static UserAccumulateDays fetchByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
    {
        return getPersistence().fetchByUserAccumulateDays(userIndex, adjustedOnDate, companyId);
    }


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching user accumulate days, or <code>null</code> if a matching user
     *         accumulate days could not be found
     */
    public static UserAccumulateDays fetchByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByUserAccumulateDays(userIndex, adjustedOnDate, companyId, useFinderCache);
    }


    /**
     * Removes the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the user accumulate days that was removed
     */
    public static UserAccumulateDays removeByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
            throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().removeByUserAccumulateDays(userIndex, adjustedOnDate, companyId);
    }


    /**
     * Returns the number of user accumulate dayses where userIndex = &#63; and
     * adjustedOnDate = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the number of matching user accumulate dayses
     */
    public static int countByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
    {
        return getPersistence().countByUserAccumulateDays(userIndex, adjustedOnDate, companyId);
    }


    /**
     * Returns all the user accumulate dayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user accumulate dayses
     */
    public static List<UserAccumulateDays> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of matching user accumulate dayses
     */
    public static List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user accumulate dayses
     */
    public static List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user accumulate dayses
     */
    public static List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<UserAccumulateDays> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    public static UserAccumulateDays findByCompanyId_First(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user accumulate days, or <code>null</code> if a matching
     *         user accumulate days could not be found
     */
    public static UserAccumulateDays fetchByCompanyId_First(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    public static UserAccumulateDays findByCompanyId_Last(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user accumulate days, or <code>null</code> if a matching
     *         user accumulate days could not be found
     */
    public static UserAccumulateDays fetchByCompanyId_Last(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the user accumulate dayses before and after the current user accumulate
     * days in the ordered set where companyId = &#63;.
     *
     * @param accumulateDaysIndex the primary key of the current user accumulate days
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    public static UserAccumulateDays[] findByCompanyId_PrevAndNext(long accumulateDaysIndex, long companyId,
            OrderByComparator<UserAccumulateDays> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().findByCompanyId_PrevAndNext(accumulateDaysIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the user accumulate dayses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of user accumulate dayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user accumulate dayses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the user accumulate days in the entity cache if it is enabled.
     *
     * @param userAccumulateDays the user accumulate days
     */
    public static void cacheResult(UserAccumulateDays userAccumulateDays)
    {
        getPersistence().cacheResult(userAccumulateDays);
    }


    /**
     * Caches the user accumulate dayses in the entity cache if it is enabled.
     *
     * @param userAccumulateDayses the user accumulate dayses
     */
    public static void cacheResult(List<UserAccumulateDays> userAccumulateDayses)
    {
        getPersistence().cacheResult(userAccumulateDayses);
    }


    /**
     * Creates a new user accumulate days with the primary key. Does not add the user
     * accumulate days to the database.
     *
     * @param accumulateDaysIndex the primary key for the new user accumulate days
     * @return the new user accumulate days
     */
    public static UserAccumulateDays create(long accumulateDaysIndex)
    {
        return getPersistence().create(accumulateDaysIndex);
    }


    /**
     * Removes the user accumulate days with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days that was removed
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    public static UserAccumulateDays remove(long accumulateDaysIndex) throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().remove(accumulateDaysIndex);
    }


    public static UserAccumulateDays updateImpl(UserAccumulateDays userAccumulateDays)
    {
        return getPersistence().updateImpl(userAccumulateDays);
    }


    /**
     * Returns the user accumulate days with the primary key or throws a
     * <code>NoSuchUserAccumulateDaysException</code> if it could not be found.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    public static UserAccumulateDays findByPrimaryKey(long accumulateDaysIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException
    {
        return getPersistence().findByPrimaryKey(accumulateDaysIndex);
    }


    /**
     * Returns the user accumulate days with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days, or <code>null</code> if a user accumulate days
     *         with the primary key could not be found
     */
    public static UserAccumulateDays fetchByPrimaryKey(long accumulateDaysIndex)
    {
        return getPersistence().fetchByPrimaryKey(accumulateDaysIndex);
    }


    /**
     * Returns all the user accumulate dayses.
     *
     * @return the user accumulate dayses
     */
    public static List<UserAccumulateDays> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of user accumulate dayses
     */
    public static List<UserAccumulateDays> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user accumulate dayses
     */
    public static List<UserAccumulateDays> findAll(int start, int end, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user accumulate dayses
     */
    public static List<UserAccumulateDays> findAll(int start, int end, OrderByComparator<UserAccumulateDays> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the user accumulate dayses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of user accumulate dayses.
     *
     * @return the number of user accumulate dayses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static UserAccumulateDaysPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<UserAccumulateDaysPersistence, UserAccumulateDaysPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(UserAccumulateDaysPersistence.class);
        ServiceTracker<UserAccumulateDaysPersistence, UserAccumulateDaysPersistence> serviceTracker = new ServiceTracker<UserAccumulateDaysPersistence, UserAccumulateDaysPersistence>(
                bundle.getBundleContext(), UserAccumulateDaysPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}