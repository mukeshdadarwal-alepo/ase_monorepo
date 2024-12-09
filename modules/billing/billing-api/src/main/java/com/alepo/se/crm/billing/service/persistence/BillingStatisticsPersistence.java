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

import com.alepo.se.crm.billing.exception.NoSuchBillingStatisticsException;
import com.alepo.se.crm.billing.model.BillingStatistics;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the billing statistics service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingStatisticsUtil
 * @generated
 */
@ProviderType
public interface BillingStatisticsPersistence extends BasePersistence<BillingStatistics>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BillingStatisticsUtil} to access the billing statistics persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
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
    public BillingStatistics findByBillingStatisticsByStatus(String status, long companyId) throws NoSuchBillingStatisticsException;


    /**
     * Returns the billing statistics where status = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the matching billing statistics, or <code>null</code> if a matching billing
     *         statistics could not be found
     */
    public BillingStatistics fetchByBillingStatisticsByStatus(String status, long companyId);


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
    public BillingStatistics fetchByBillingStatisticsByStatus(String status, long companyId, boolean useFinderCache);


    /**
     * Removes the billing statistics where status = &#63; and companyId = &#63; from the
     * database.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the billing statistics that was removed
     */
    public BillingStatistics removeByBillingStatisticsByStatus(String status, long companyId) throws NoSuchBillingStatisticsException;


    /**
     * Returns the number of billing statisticses where status = &#63; and companyId =
     * &#63;.
     *
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching billing statisticses
     */
    public int countByBillingStatisticsByStatus(String status, long companyId);


    /**
     * Returns all the billing statisticses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billing statisticses
     */
    public java.util.List<BillingStatistics> findByCompanyId(long companyId);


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
    public java.util.List<BillingStatistics> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<BillingStatistics> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator);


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
    public java.util.List<BillingStatistics> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator, boolean useFinderCache);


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
    public BillingStatistics findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator) throws NoSuchBillingStatisticsException;


    /**
     * Returns the first billing statistics in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing statistics, or <code>null</code> if a matching
     *         billing statistics could not be found
     */
    public BillingStatistics fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator);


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
    public BillingStatistics findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator) throws NoSuchBillingStatisticsException;


    /**
     * Returns the last billing statistics in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing statistics, or <code>null</code> if a matching
     *         billing statistics could not be found
     */
    public BillingStatistics fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator);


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
    public BillingStatistics[] findByCompanyId_PrevAndNext(long billingStatisticsIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator) throws NoSuchBillingStatisticsException;


    /**
     * Removes all the billing statisticses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of billing statisticses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billing statisticses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the billing statistics in the entity cache if it is enabled.
     *
     * @param billingStatistics the billing statistics
     */
    public void cacheResult(BillingStatistics billingStatistics);


    /**
     * Caches the billing statisticses in the entity cache if it is enabled.
     *
     * @param billingStatisticses the billing statisticses
     */
    public void cacheResult(java.util.List<BillingStatistics> billingStatisticses);


    /**
     * Creates a new billing statistics with the primary key. Does not add the billing
     * statistics to the database.
     *
     * @param billingStatisticsIndex the primary key for the new billing statistics
     * @return the new billing statistics
     */
    public BillingStatistics create(long billingStatisticsIndex);


    /**
     * Removes the billing statistics with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics that was removed
     * @throws NoSuchBillingStatisticsException if a billing statistics with the primary
     *             key could not be found
     */
    public BillingStatistics remove(long billingStatisticsIndex) throws NoSuchBillingStatisticsException;


    public BillingStatistics updateImpl(BillingStatistics billingStatistics);


    /**
     * Returns the billing statistics with the primary key or throws a
     * <code>NoSuchBillingStatisticsException</code> if it could not be found.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics
     * @throws NoSuchBillingStatisticsException if a billing statistics with the primary
     *             key could not be found
     */
    public BillingStatistics findByPrimaryKey(long billingStatisticsIndex) throws NoSuchBillingStatisticsException;


    /**
     * Returns the billing statistics with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics, or <code>null</code> if a billing statistics with
     *         the primary key could not be found
     */
    public BillingStatistics fetchByPrimaryKey(long billingStatisticsIndex);


    /**
     * Returns all the billing statisticses.
     *
     * @return the billing statisticses
     */
    public java.util.List<BillingStatistics> findAll();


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
    public java.util.List<BillingStatistics> findAll(int start, int end);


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
    public java.util.List<BillingStatistics> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator);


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
    public java.util.List<BillingStatistics> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingStatistics> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the billing statisticses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of billing statisticses.
     *
     * @return the number of billing statisticses
     */
    public int countAll();
}