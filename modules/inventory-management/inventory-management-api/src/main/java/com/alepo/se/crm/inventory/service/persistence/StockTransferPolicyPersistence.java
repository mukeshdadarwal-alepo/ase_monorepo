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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the stock transfer policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyUtil
 * @generated
 */
@ProviderType
public interface StockTransferPolicyPersistence extends BasePersistence<StockTransferPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * StockTransferPolicyUtil} to access the stock transfer policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the stock transfer policies where affiliateIndex = &#63; and companyId
     * = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching stock transfer policies
     */
    public java.util.List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId);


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
    public java.util.List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end);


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
    public java.util.List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public java.util.List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache);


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
    public StockTransferPolicy findByAffiliate_First(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException;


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
    public StockTransferPolicy fetchByAffiliate_First(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public StockTransferPolicy findByAffiliate_Last(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException;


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
    public StockTransferPolicy fetchByAffiliate_Last(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public StockTransferPolicy[] findByAffiliate_PrevAndNext(long policyIndex, long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException;


    /**
     * Removes all the stock transfer policies where affiliateIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public void removeByAffiliate(long affiliateIndex, long companyId);


    /**
     * Returns the number of stock transfer policies where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    public int countByAffiliate(long affiliateIndex, long companyId);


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
    public StockTransferPolicy findBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
            throws NoSuchStockTransferPolicyException;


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
    public StockTransferPolicy fetchBystockTransferPolicyName(String stockTransferPolicyName, long companyId);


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
    public StockTransferPolicy fetchBystockTransferPolicyName(String stockTransferPolicyName, long companyId, boolean useFinderCache);


    /**
     * Removes the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the stock transfer policy that was removed
     */
    public StockTransferPolicy removeBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
            throws NoSuchStockTransferPolicyException;


    /**
     * Returns the number of stock transfer policies where stockTransferPolicyName = &#63;
     * and companyId = &#63;.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    public int countBystockTransferPolicyName(String stockTransferPolicyName, long companyId);


    /**
     * Returns all the stock transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer policies
     */
    public java.util.List<StockTransferPolicy> findByCompanyId(long companyId);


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
    public java.util.List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public java.util.List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache);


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
    public StockTransferPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException;


    /**
     * Returns the first stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy, or <code>null</code> if a
     *         matching stock transfer policy could not be found
     */
    public StockTransferPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public StockTransferPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException;


    /**
     * Returns the last stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    public StockTransferPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public StockTransferPolicy[] findByCompanyId_PrevAndNext(long policyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException;


    /**
     * Removes all the stock transfer policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of stock transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the stock transfer policy in the entity cache if it is enabled.
     *
     * @param stockTransferPolicy the stock transfer policy
     */
    public void cacheResult(StockTransferPolicy stockTransferPolicy);


    /**
     * Caches the stock transfer policies in the entity cache if it is enabled.
     *
     * @param stockTransferPolicies the stock transfer policies
     */
    public void cacheResult(java.util.List<StockTransferPolicy> stockTransferPolicies);


    /**
     * Creates a new stock transfer policy with the primary key. Does not add the stock
     * transfer policy to the database.
     *
     * @param policyIndex the primary key for the new stock transfer policy
     * @return the new stock transfer policy
     */
    public StockTransferPolicy create(long policyIndex);


    /**
     * Removes the stock transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy that was removed
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    public StockTransferPolicy remove(long policyIndex) throws NoSuchStockTransferPolicyException;


    public StockTransferPolicy updateImpl(StockTransferPolicy stockTransferPolicy);


    /**
     * Returns the stock transfer policy with the primary key or throws a
     * <code>NoSuchStockTransferPolicyException</code> if it could not be found.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    public StockTransferPolicy findByPrimaryKey(long policyIndex) throws NoSuchStockTransferPolicyException;


    /**
     * Returns the stock transfer policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy, or <code>null</code> if a stock transfer policy
     *         with the primary key could not be found
     */
    public StockTransferPolicy fetchByPrimaryKey(long policyIndex);


    /**
     * Returns all the stock transfer policies.
     *
     * @return the stock transfer policies
     */
    public java.util.List<StockTransferPolicy> findAll();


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
    public java.util.List<StockTransferPolicy> findAll(int start, int end);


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
    public java.util.List<StockTransferPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator);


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
    public java.util.List<StockTransferPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the stock transfer policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of stock transfer policies.
     *
     * @return the number of stock transfer policies
     */
    public int countAll();
}