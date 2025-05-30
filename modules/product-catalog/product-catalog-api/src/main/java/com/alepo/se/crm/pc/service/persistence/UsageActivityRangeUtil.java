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

import com.alepo.se.crm.pc.model.UsageActivityRange;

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
 * The persistence utility for the usage activity range service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.UsageActivityRangePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UsageActivityRangePersistence
 * @generated
 */
public class UsageActivityRangeUtil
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
    public static void clearCache(UsageActivityRange usageActivityRange)
    {
        getPersistence().clearCache(usageActivityRange);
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
    public static Map<Serializable, UsageActivityRange> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<UsageActivityRange> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<UsageActivityRange> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<UsageActivityRange> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static UsageActivityRange update(UsageActivityRange usageActivityRange)
    {
        return getPersistence().update(usageActivityRange);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static UsageActivityRange update(UsageActivityRange usageActivityRange, ServiceContext serviceContext)
    {
        return getPersistence().update(usageActivityRange, serviceContext);
    }


    /**
     * Returns all the usage activity ranges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching usage activity ranges
     */
    public static List<UsageActivityRange> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of matching usage activity ranges
     */
    public static List<UsageActivityRange> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching usage activity ranges
     */
    public static List<UsageActivityRange> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching usage activity ranges
     */
    public static List<UsageActivityRange> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<UsageActivityRange> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching usage activity range
     * @throws NoSuchUsageActivityRangeException if a matching usage activity range could
     *             not be found
     */
    public static UsageActivityRange findByCompanyId_First(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching usage activity range, or <code>null</code> if a matching
     *         usage activity range could not be found
     */
    public static UsageActivityRange fetchByCompanyId_First(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching usage activity range
     * @throws NoSuchUsageActivityRangeException if a matching usage activity range could
     *             not be found
     */
    public static UsageActivityRange findByCompanyId_Last(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching usage activity range, or <code>null</code> if a matching
     *         usage activity range could not be found
     */
    public static UsageActivityRange fetchByCompanyId_Last(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the usage activity ranges before and after the current usage activity range
     * in the ordered set where companyId = &#63;.
     *
     * @param activityRangeID the primary key of the current usage activity range
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    public static UsageActivityRange[] findByCompanyId_PrevAndNext(long activityRangeID, long companyId,
            OrderByComparator<UsageActivityRange> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(activityRangeID, companyId, orderByComparator);
    }


    /**
     * Removes all the usage activity ranges where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of usage activity ranges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching usage activity ranges
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the usage activity range in the entity cache if it is enabled.
     *
     * @param usageActivityRange the usage activity range
     */
    public static void cacheResult(UsageActivityRange usageActivityRange)
    {
        getPersistence().cacheResult(usageActivityRange);
    }


    /**
     * Caches the usage activity ranges in the entity cache if it is enabled.
     *
     * @param usageActivityRanges the usage activity ranges
     */
    public static void cacheResult(List<UsageActivityRange> usageActivityRanges)
    {
        getPersistence().cacheResult(usageActivityRanges);
    }


    /**
     * Creates a new usage activity range with the primary key. Does not add the usage
     * activity range to the database.
     *
     * @param activityRangeID the primary key for the new usage activity range
     * @return the new usage activity range
     */
    public static UsageActivityRange create(long activityRangeID)
    {
        return getPersistence().create(activityRangeID);
    }


    /**
     * Removes the usage activity range with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range that was removed
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    public static UsageActivityRange remove(long activityRangeID) throws com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException
    {
        return getPersistence().remove(activityRangeID);
    }


    public static UsageActivityRange updateImpl(UsageActivityRange usageActivityRange)
    {
        return getPersistence().updateImpl(usageActivityRange);
    }


    /**
     * Returns the usage activity range with the primary key or throws a
     * <code>NoSuchUsageActivityRangeException</code> if it could not be found.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    public static UsageActivityRange findByPrimaryKey(long activityRangeID) throws com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException
    {
        return getPersistence().findByPrimaryKey(activityRangeID);
    }


    /**
     * Returns the usage activity range with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range, or <code>null</code> if a usage activity range
     *         with the primary key could not be found
     */
    public static UsageActivityRange fetchByPrimaryKey(long activityRangeID)
    {
        return getPersistence().fetchByPrimaryKey(activityRangeID);
    }


    /**
     * Returns all the usage activity ranges.
     *
     * @return the usage activity ranges
     */
    public static List<UsageActivityRange> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of usage activity ranges
     */
    public static List<UsageActivityRange> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of usage activity ranges
     */
    public static List<UsageActivityRange> findAll(int start, int end, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of usage activity ranges
     */
    public static List<UsageActivityRange> findAll(int start, int end, OrderByComparator<UsageActivityRange> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the usage activity ranges from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of usage activity ranges.
     *
     * @return the number of usage activity ranges
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static UsageActivityRangePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<UsageActivityRangePersistence, UsageActivityRangePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(UsageActivityRangePersistence.class);
        ServiceTracker<UsageActivityRangePersistence, UsageActivityRangePersistence> serviceTracker = new ServiceTracker<UsageActivityRangePersistence, UsageActivityRangePersistence>(
                bundle.getBundleContext(), UsageActivityRangePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}