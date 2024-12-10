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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.model.StockTransferPolicy;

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
 * The persistence utility for the stock transfer policy service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.StockTransferPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyPersistence
 * @generated
 */
public class StockTransferPolicyUtil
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
    public static void clearCache(StockTransferPolicy stockTransferPolicy)
    {
        getPersistence().clearCache(stockTransferPolicy);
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
    public static Map<Serializable, StockTransferPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<StockTransferPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<StockTransferPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<StockTransferPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static StockTransferPolicy update(StockTransferPolicy stockTransferPolicy)
    {
        return getPersistence().update(stockTransferPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static StockTransferPolicy update(StockTransferPolicy stockTransferPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(stockTransferPolicy, serviceContext);
    }


    /**
     * Returns all the stock transfer policies where affiliateIndex = &#63; and companyId
     * = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId)
    {
        return getPersistence().findByAffiliate(affiliateIndex, companyId);
    }


    /**
     * Returns a range of all the stock transfer policies where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end)
    {
        return getPersistence().findByAffiliate(affiliateIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().findByAffiliate(affiliateIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAffiliate(affiliateIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    public static StockTransferPolicy findByAffiliate_First(long affiliateIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByAffiliate_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy, or <code>null</code> if a
     *         matching stock transfer policy could not be found
     */
    public static StockTransferPolicy fetchByAffiliate_First(long affiliateIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().fetchByAffiliate_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    public static StockTransferPolicy findByAffiliate_Last(long affiliateIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByAffiliate_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    public static StockTransferPolicy fetchByAffiliate_Last(long affiliateIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().fetchByAffiliate_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer policies before and after the current stock transfer
     * policy in the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param policyIndex the primary key of the current stock transfer policy
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    public static StockTransferPolicy[] findByAffiliate_PrevAndNext(long policyIndex, long affiliateIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByAffiliate_PrevAndNext(policyIndex, affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer policies where affiliateIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public static void removeByAffiliate(long affiliateIndex, long companyId)
    {
        getPersistence().removeByAffiliate(affiliateIndex, companyId);
    }


    /**
     * Returns the number of stock transfer policies where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    public static int countByAffiliate(long affiliateIndex, long companyId)
    {
        return getPersistence().countByAffiliate(affiliateIndex, companyId);
    }


    /**
     * Returns the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; or throws a <code>NoSuchStockTransferPolicyException</code> if it
     * could not be found.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    public static StockTransferPolicy findBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findBystockTransferPolicyName(stockTransferPolicyName, companyId);
    }


    /**
     * Returns the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    public static StockTransferPolicy fetchBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
    {
        return getPersistence().fetchBystockTransferPolicyName(stockTransferPolicyName, companyId);
    }


    /**
     * Returns the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    public static StockTransferPolicy fetchBystockTransferPolicyName(String stockTransferPolicyName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBystockTransferPolicyName(stockTransferPolicyName, companyId, useFinderCache);
    }


    /**
     * Removes the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the stock transfer policy that was removed
     */
    public static StockTransferPolicy removeBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().removeBystockTransferPolicyName(stockTransferPolicyName, companyId);
    }


    /**
     * Returns the number of stock transfer policies where stockTransferPolicyName = &#63;
     * and companyId = &#63;.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    public static int countBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
    {
        return getPersistence().countBystockTransferPolicyName(stockTransferPolicyName, companyId);
    }


    /**
     * Returns all the stock transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the stock transfer policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policies
     */
    public static List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    public static StockTransferPolicy findByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy, or <code>null</code> if a
     *         matching stock transfer policy could not be found
     */
    public static StockTransferPolicy fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    public static StockTransferPolicy findByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    public static StockTransferPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer policies before and after the current stock transfer
     * policy in the ordered set where companyId = &#63;.
     *
     * @param policyIndex the primary key of the current stock transfer policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    public static StockTransferPolicy[] findByCompanyId_PrevAndNext(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(policyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of stock transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the stock transfer policy in the entity cache if it is enabled.
     *
     * @param stockTransferPolicy the stock transfer policy
     */
    public static void cacheResult(StockTransferPolicy stockTransferPolicy)
    {
        getPersistence().cacheResult(stockTransferPolicy);
    }


    /**
     * Caches the stock transfer policies in the entity cache if it is enabled.
     *
     * @param stockTransferPolicies the stock transfer policies
     */
    public static void cacheResult(List<StockTransferPolicy> stockTransferPolicies)
    {
        getPersistence().cacheResult(stockTransferPolicies);
    }


    /**
     * Creates a new stock transfer policy with the primary key. Does not add the stock
     * transfer policy to the database.
     *
     * @param policyIndex the primary key for the new stock transfer policy
     * @return the new stock transfer policy
     */
    public static StockTransferPolicy create(long policyIndex)
    {
        return getPersistence().create(policyIndex);
    }


    /**
     * Removes the stock transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy that was removed
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    public static StockTransferPolicy remove(long policyIndex) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().remove(policyIndex);
    }


    public static StockTransferPolicy updateImpl(StockTransferPolicy stockTransferPolicy)
    {
        return getPersistence().updateImpl(stockTransferPolicy);
    }


    /**
     * Returns the stock transfer policy with the primary key or throws a
     * <code>NoSuchStockTransferPolicyException</code> if it could not be found.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    public static StockTransferPolicy findByPrimaryKey(long policyIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException
    {
        return getPersistence().findByPrimaryKey(policyIndex);
    }


    /**
     * Returns the stock transfer policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy, or <code>null</code> if a stock transfer policy
     *         with the primary key could not be found
     */
    public static StockTransferPolicy fetchByPrimaryKey(long policyIndex)
    {
        return getPersistence().fetchByPrimaryKey(policyIndex);
    }


    /**
     * Returns all the stock transfer policies.
     *
     * @return the stock transfer policies
     */
    public static List<StockTransferPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the stock transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of stock transfer policies
     */
    public static List<StockTransferPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer policies
     */
    public static List<StockTransferPolicy> findAll(int start, int end, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer policies
     */
    public static List<StockTransferPolicy> findAll(int start, int end, OrderByComparator<StockTransferPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the stock transfer policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of stock transfer policies.
     *
     * @return the number of stock transfer policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static StockTransferPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<StockTransferPolicyPersistence, StockTransferPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(StockTransferPolicyPersistence.class);
        ServiceTracker<StockTransferPolicyPersistence, StockTransferPolicyPersistence> serviceTracker = new ServiceTracker<StockTransferPolicyPersistence, StockTransferPolicyPersistence>(
                bundle.getBundleContext(), StockTransferPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}