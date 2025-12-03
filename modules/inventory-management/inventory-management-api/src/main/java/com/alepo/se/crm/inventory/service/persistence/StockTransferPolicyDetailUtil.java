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

import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;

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
 * The persistence utility for the stock transfer policy detail service. This utility
 * wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.StockTransferPolicyDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetailPersistence
 * @generated
 */
public class StockTransferPolicyDetailUtil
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
    public static void clearCache(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        getPersistence().clearCache(stockTransferPolicyDetail);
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
    public static Map<Serializable, StockTransferPolicyDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<StockTransferPolicyDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<StockTransferPolicyDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<StockTransferPolicyDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static StockTransferPolicyDetail update(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return getPersistence().update(stockTransferPolicyDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static StockTransferPolicyDetail update(StockTransferPolicyDetail stockTransferPolicyDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(stockTransferPolicyDetail, serviceContext);
    }


    /**
     * Returns all the stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @return the matching stock transfer policy details
     */
    public static List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId)
    {
        return getPersistence().findByPolicy(policyIndex, companyId);
    }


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
    public static List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPolicy(policyIndex, companyId, start, end);
    }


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
    public static List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().findByPolicy(policyIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPolicy(policyIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static StockTransferPolicyDetail findByPolicy_First(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByPolicy_First(policyIndex, companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail fetchByPolicy_First(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByPolicy_First(policyIndex, companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail findByPolicy_Last(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByPolicy_Last(policyIndex, companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail fetchByPolicy_Last(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByPolicy_Last(policyIndex, companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail[] findByPolicy_PrevAndNext(StockTransferPolicyDetailPK stockTransferPolicyDetailPK, long policyIndex,
            long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByPolicy_PrevAndNext(stockTransferPolicyDetailPK, policyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     */
    public static void removeByPolicy(long policyIndex, long companyId)
    {
        getPersistence().removeByPolicy(policyIndex, companyId);
    }


    /**
     * Returns the number of stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    public static int countByPolicy(long policyIndex, long companyId)
    {
        return getPersistence().countByPolicy(policyIndex, companyId);
    }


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
    public static StockTransferPolicyDetail findByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId);
    }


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
    public static StockTransferPolicyDetail fetchByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
    {
        return getPersistence().fetchByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId);
    }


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
    public static StockTransferPolicyDetail fetchByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the stock transfer policy detail that was removed
     */
    public static StockTransferPolicyDetail removeByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().removeByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the number of stock transfer policy details where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    public static int countByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
    {
        return getPersistence().countByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns all the stock transfer policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer policy details
     */
    public static List<StockTransferPolicyDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static StockTransferPolicyDetail findByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail findByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static StockTransferPolicyDetail[] findByCompanyId_PrevAndNext(StockTransferPolicyDetailPK stockTransferPolicyDetailPK, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(stockTransferPolicyDetailPK, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer policy details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of stock transfer policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the stock transfer policy detail in the entity cache if it is enabled.
     *
     * @param stockTransferPolicyDetail the stock transfer policy detail
     */
    public static void cacheResult(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        getPersistence().cacheResult(stockTransferPolicyDetail);
    }


    /**
     * Caches the stock transfer policy details in the entity cache if it is enabled.
     *
     * @param stockTransferPolicyDetails the stock transfer policy details
     */
    public static void cacheResult(List<StockTransferPolicyDetail> stockTransferPolicyDetails)
    {
        getPersistence().cacheResult(stockTransferPolicyDetails);
    }


    /**
     * Creates a new stock transfer policy detail with the primary key. Does not add the
     * stock transfer policy detail to the database.
     *
     * @param stockTransferPolicyDetailPK the primary key for the new stock transfer
     *            policy detail
     * @return the new stock transfer policy detail
     */
    public static StockTransferPolicyDetail create(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return getPersistence().create(stockTransferPolicyDetailPK);
    }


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
    public static StockTransferPolicyDetail remove(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().remove(stockTransferPolicyDetailPK);
    }


    public static StockTransferPolicyDetail updateImpl(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return getPersistence().updateImpl(stockTransferPolicyDetail);
    }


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
    public static StockTransferPolicyDetail findByPrimaryKey(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException
    {
        return getPersistence().findByPrimaryKey(stockTransferPolicyDetailPK);
    }


    /**
     * Returns the stock transfer policy detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail, or <code>null</code> if a stock transfer
     *         policy detail with the primary key could not be found
     */
    public static StockTransferPolicyDetail fetchByPrimaryKey(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return getPersistence().fetchByPrimaryKey(stockTransferPolicyDetailPK);
    }


    /**
     * Returns all the stock transfer policy details.
     *
     * @return the stock transfer policy details
     */
    public static List<StockTransferPolicyDetail> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<StockTransferPolicyDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<StockTransferPolicyDetail> findAll(int start, int end, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<StockTransferPolicyDetail> findAll(int start, int end, OrderByComparator<StockTransferPolicyDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the stock transfer policy details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of stock transfer policy details.
     *
     * @return the number of stock transfer policy details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static StockTransferPolicyDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<StockTransferPolicyDetailPersistence, StockTransferPolicyDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(StockTransferPolicyDetailPersistence.class);
        ServiceTracker<StockTransferPolicyDetailPersistence, StockTransferPolicyDetailPersistence> serviceTracker = new ServiceTracker<StockTransferPolicyDetailPersistence, StockTransferPolicyDetailPersistence>(
                bundle.getBundleContext(), StockTransferPolicyDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}