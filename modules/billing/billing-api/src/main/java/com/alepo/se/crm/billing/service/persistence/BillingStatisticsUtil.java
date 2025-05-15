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

import com.alepo.se.crm.billing.model.BillingStatistics;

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
 * The persistence utility for the billing statistics service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.BillingStatisticsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingStatisticsPersistence
 * @generated
 */
public class BillingStatisticsUtil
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
    public static void clearCache(BillingStatistics billingStatistics)
    {
        getPersistence().clearCache(billingStatistics);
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
    public static Map<Serializable, BillingStatistics> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BillingStatistics> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BillingStatistics> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BillingStatistics> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BillingStatistics> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BillingStatistics update(BillingStatistics billingStatistics)
    {
        return getPersistence().update(billingStatistics);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BillingStatistics update(BillingStatistics billingStatistics, ServiceContext serviceContext)
    {
        return getPersistence().update(billingStatistics, serviceContext);
    }


    /**
     * Returns the billing statistics where status = &#63; and companyId = &#63; or throws
     * a <code>NoSuchBillingStatisticsException</code> if it could not be found.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the matching billing statistics
     * @throws NoSuchBillingStatisticsException if a matching billing statistics could not
     *             be found
     */
    public static BillingStatistics findByBillingStatisticsByStatus(String status, long companyId)
            throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().findByBillingStatisticsByStatus(status, companyId);
    }


    /**
     * Returns the billing statistics where status = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the matching billing statistics, or <code>null</code> if a matching billing
     *         statistics could not be found
     */
    public static BillingStatistics fetchByBillingStatisticsByStatus(String status, long companyId)
    {
        return getPersistence().fetchByBillingStatisticsByStatus(status, companyId);
    }


    /**
     * Returns the billing statistics where status = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param status the status
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching billing statistics, or <code>null</code> if a matching billing
     *         statistics could not be found
     */
    public static BillingStatistics fetchByBillingStatisticsByStatus(String status, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByBillingStatisticsByStatus(status, companyId, useFinderCache);
    }


    /**
     * Removes the billing statistics where status = &#63; and companyId = &#63; from the
     * database.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the billing statistics that was removed
     */
    public static BillingStatistics removeByBillingStatisticsByStatus(String status, long companyId)
            throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().removeByBillingStatisticsByStatus(status, companyId);
    }


    /**
     * Returns the number of billing statisticses where status = &#63; and companyId =
     * &#63;.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching billing statisticses
     */
    public static int countByBillingStatisticsByStatus(String status, long companyId)
    {
        return getPersistence().countByBillingStatisticsByStatus(status, companyId);
    }


    /**
     * Returns all the billing statisticses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billing statisticses
     */
    public static List<BillingStatistics> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the billing statisticses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @return the range of matching billing statisticses
     */
    public static List<BillingStatistics> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the billing statisticses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing statisticses
     */
    public static List<BillingStatistics> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillingStatistics> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing statisticses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing statisticses
     */
    public static List<BillingStatistics> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillingStatistics> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first billing statistics in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing statistics
     * @throws NoSuchBillingStatisticsException if a matching billing statistics could not
     *             be found
     */
    public static BillingStatistics findByCompanyId_First(long companyId, OrderByComparator<BillingStatistics> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first billing statistics in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing statistics, or <code>null</code> if a matching
     *         billing statistics could not be found
     */
    public static BillingStatistics fetchByCompanyId_First(long companyId, OrderByComparator<BillingStatistics> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last billing statistics in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing statistics
     * @throws NoSuchBillingStatisticsException if a matching billing statistics could not
     *             be found
     */
    public static BillingStatistics findByCompanyId_Last(long companyId, OrderByComparator<BillingStatistics> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last billing statistics in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing statistics, or <code>null</code> if a matching
     *         billing statistics could not be found
     */
    public static BillingStatistics fetchByCompanyId_Last(long companyId, OrderByComparator<BillingStatistics> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the billing statisticses before and after the current billing statistics in
     * the ordered set where companyId = &#63;.
     *
     * @param billingStatisticsIndex the primary key of the current billing statistics
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing statistics
     * @throws NoSuchBillingStatisticsException if a billing statistics with the primary
     *             key could not be found
     */
    public static BillingStatistics[] findByCompanyId_PrevAndNext(long billingStatisticsIndex, long companyId,
            OrderByComparator<BillingStatistics> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(billingStatisticsIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the billing statisticses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of billing statisticses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billing statisticses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the billing statistics in the entity cache if it is enabled.
     *
     * @param billingStatistics the billing statistics
     */
    public static void cacheResult(BillingStatistics billingStatistics)
    {
        getPersistence().cacheResult(billingStatistics);
    }


    /**
     * Caches the billing statisticses in the entity cache if it is enabled.
     *
     * @param billingStatisticses the billing statisticses
     */
    public static void cacheResult(List<BillingStatistics> billingStatisticses)
    {
        getPersistence().cacheResult(billingStatisticses);
    }


    /**
     * Creates a new billing statistics with the primary key. Does not add the billing
     * statistics to the database.
     *
     * @param billingStatisticsIndex the primary key for the new billing statistics
     * @return the new billing statistics
     */
    public static BillingStatistics create(long billingStatisticsIndex)
    {
        return getPersistence().create(billingStatisticsIndex);
    }


    /**
     * Removes the billing statistics with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics that was removed
     * @throws NoSuchBillingStatisticsException if a billing statistics with the primary
     *             key could not be found
     */
    public static BillingStatistics remove(long billingStatisticsIndex) throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().remove(billingStatisticsIndex);
    }


    public static BillingStatistics updateImpl(BillingStatistics billingStatistics)
    {
        return getPersistence().updateImpl(billingStatistics);
    }


    /**
     * Returns the billing statistics with the primary key or throws a
     * <code>NoSuchBillingStatisticsException</code> if it could not be found.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics
     * @throws NoSuchBillingStatisticsException if a billing statistics with the primary
     *             key could not be found
     */
    public static BillingStatistics findByPrimaryKey(long billingStatisticsIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException
    {
        return getPersistence().findByPrimaryKey(billingStatisticsIndex);
    }


    /**
     * Returns the billing statistics with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics, or <code>null</code> if a billing statistics with
     *         the primary key could not be found
     */
    public static BillingStatistics fetchByPrimaryKey(long billingStatisticsIndex)
    {
        return getPersistence().fetchByPrimaryKey(billingStatisticsIndex);
    }


    /**
     * Returns all the billing statisticses.
     *
     * @return the billing statisticses
     */
    public static List<BillingStatistics> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the billing statisticses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @return the range of billing statisticses
     */
    public static List<BillingStatistics> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the billing statisticses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billing statisticses
     */
    public static List<BillingStatistics> findAll(int start, int end, OrderByComparator<BillingStatistics> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing statisticses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billing statisticses
     */
    public static List<BillingStatistics> findAll(int start, int end, OrderByComparator<BillingStatistics> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the billing statisticses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of billing statisticses.
     *
     * @return the number of billing statisticses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BillingStatisticsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BillingStatisticsPersistence, BillingStatisticsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BillingStatisticsPersistence.class);
        ServiceTracker<BillingStatisticsPersistence, BillingStatisticsPersistence> serviceTracker = new ServiceTracker<BillingStatisticsPersistence, BillingStatisticsPersistence>(
                bundle.getBundleContext(), BillingStatisticsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}