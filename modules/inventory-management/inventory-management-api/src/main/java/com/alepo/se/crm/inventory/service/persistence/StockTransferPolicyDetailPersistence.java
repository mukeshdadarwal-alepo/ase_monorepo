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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the stock transfer policy detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetailUtil
 * @generated
 */
@ProviderType
public interface StockTransferPolicyDetailPersistence extends BasePersistence<StockTransferPolicyDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * StockTransferPolicyDetailUtil} to access the stock transfer policy detail
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @return the matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId);


    /**
     * Returns a range of all the stock transfer policy details where policyIndex = &#63;
     * and companyId = &#63;.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer policy details where policyIndex
     * = &#63; and companyId = &#63;.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer policy details where policyIndex
     * = &#63; and companyId = &#63;.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    public StockTransferPolicyDetail findByPolicy_First(long policyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the first stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    public StockTransferPolicyDetail fetchByPolicy_First(long policyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns the last stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    public StockTransferPolicyDetail findByPolicy_Last(long policyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the last stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    public StockTransferPolicyDetail fetchByPolicy_Last(long policyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns the stock transfer policy details before and after the current stock
     * transfer policy detail in the ordered set where policyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param stockTransferPolicyDetailPK the primary key of the current stock transfer
     *            policy detail
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    public StockTransferPolicyDetail[] findByPolicy_PrevAndNext(StockTransferPolicyDetailPK stockTransferPolicyDetailPK, long policyIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Removes all the stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     */
    public void removeByPolicy(long policyIndex, long companyId);


    /**
     * Returns the number of stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    public int countByPolicy(long policyIndex, long companyId);


    /**
     * Returns the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchStockTransferPolicyDetailException</code> if it could not be found.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    public StockTransferPolicyDetail findByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    public StockTransferPolicyDetail fetchByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId);


    /**
     * Returns the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    public StockTransferPolicyDetail fetchByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the stock transfer policy detail that was removed
     */
    public StockTransferPolicyDetail removeByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the number of stock transfer policy details where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    public int countByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId);


    /**
     * Returns all the stock transfer policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the stock transfer policy details where companyId = &#63;.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer policy details where companyId =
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer policy details where companyId =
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    public StockTransferPolicyDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the first stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    public StockTransferPolicyDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns the last stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    public StockTransferPolicyDetail findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the last stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    public StockTransferPolicyDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns the stock transfer policy details before and after the current stock
     * transfer policy detail in the ordered set where companyId = &#63;.
     *
     * @param stockTransferPolicyDetailPK the primary key of the current stock transfer
     *            policy detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    public StockTransferPolicyDetail[] findByCompanyId_PrevAndNext(StockTransferPolicyDetailPK stockTransferPolicyDetailPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Removes all the stock transfer policy details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of stock transfer policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the stock transfer policy detail in the entity cache if it is enabled.
     *
     * @param stockTransferPolicyDetail the stock transfer policy detail
     */
    public void cacheResult(StockTransferPolicyDetail stockTransferPolicyDetail);


    /**
     * Caches the stock transfer policy details in the entity cache if it is enabled.
     *
     * @param stockTransferPolicyDetails the stock transfer policy details
     */
    public void cacheResult(java.util.List<StockTransferPolicyDetail> stockTransferPolicyDetails);


    /**
     * Creates a new stock transfer policy detail with the primary key. Does not add the
     * stock transfer policy detail to the database.
     *
     * @param stockTransferPolicyDetailPK the primary key for the new stock transfer
     *            policy detail
     * @return the new stock transfer policy detail
     */
    public StockTransferPolicyDetail create(StockTransferPolicyDetailPK stockTransferPolicyDetailPK);


    /**
     * Removes the stock transfer policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail that was removed
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    public StockTransferPolicyDetail remove(StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws NoSuchStockTransferPolicyDetailException;


    public StockTransferPolicyDetail updateImpl(StockTransferPolicyDetail stockTransferPolicyDetail);


    /**
     * Returns the stock transfer policy detail with the primary key or throws a
     * <code>NoSuchStockTransferPolicyDetailException</code> if it could not be found.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    public StockTransferPolicyDetail findByPrimaryKey(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
            throws NoSuchStockTransferPolicyDetailException;


    /**
     * Returns the stock transfer policy detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail, or <code>null</code> if a stock transfer
     *         policy detail with the primary key could not be found
     */
    public StockTransferPolicyDetail fetchByPrimaryKey(StockTransferPolicyDetailPK stockTransferPolicyDetailPK);


    /**
     * Returns all the stock transfer policy details.
     *
     * @return the stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findAll();


    /**
     * Returns a range of all the stock transfer policy details.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the stock transfer policy details.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer policy details.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer policy details
     */
    public java.util.List<StockTransferPolicyDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the stock transfer policy details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of stock transfer policy details.
     *
     * @return the number of stock transfer policy details
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}