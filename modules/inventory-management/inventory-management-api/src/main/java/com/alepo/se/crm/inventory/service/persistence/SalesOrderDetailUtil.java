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

import com.alepo.se.crm.inventory.model.SalesOrderDetail;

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
 * The persistence utility for the sales order detail service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.SalesOrderDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetailPersistence
 * @generated
 */
public class SalesOrderDetailUtil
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
    public static void clearCache(SalesOrderDetail salesOrderDetail)
    {
        getPersistence().clearCache(salesOrderDetail);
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
    public static Map<Serializable, SalesOrderDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SalesOrderDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SalesOrderDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SalesOrderDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SalesOrderDetail update(SalesOrderDetail salesOrderDetail)
    {
        return getPersistence().update(salesOrderDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SalesOrderDetail update(SalesOrderDetail salesOrderDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(salesOrderDetail, serviceContext);
    }


    /**
     * Returns all the sales order details where salesOrderIndex = &#63; and companyId =
     * &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @return the matching sales order details
     */
    public static List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId)
    {
        return getPersistence().findBySalesOrderIndex(salesOrderIndex, companyId);
    }


    /**
     * Returns a range of all the sales order details where salesOrderIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of matching sales order details
     */
    public static List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySalesOrderIndex(salesOrderIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the sales order details where salesOrderIndex =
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales order details
     */
    public static List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().findBySalesOrderIndex(salesOrderIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales order details where salesOrderIndex =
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales order details
     */
    public static List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySalesOrderIndex(salesOrderIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public static SalesOrderDetail findBySalesOrderIndex_First(long salesOrderIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findBySalesOrderIndex_First(salesOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public static SalesOrderDetail fetchBySalesOrderIndex_First(long salesOrderIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().fetchBySalesOrderIndex_First(salesOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public static SalesOrderDetail findBySalesOrderIndex_Last(long salesOrderIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findBySalesOrderIndex_Last(salesOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public static SalesOrderDetail fetchBySalesOrderIndex_Last(long salesOrderIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().fetchBySalesOrderIndex_Last(salesOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the sales order details before and after the current sales order detail in
     * the ordered set where salesOrderIndex = &#63; and companyId = &#63;.
     *
     * @param salesOrderDetailIndex the primary key of the current sales order detail
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public static SalesOrderDetail[] findBySalesOrderIndex_PrevAndNext(long salesOrderDetailIndex, long salesOrderIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findBySalesOrderIndex_PrevAndNext(salesOrderDetailIndex, salesOrderIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the sales order details where salesOrderIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     */
    public static void removeBySalesOrderIndex(long salesOrderIndex, long companyId)
    {
        getPersistence().removeBySalesOrderIndex(salesOrderIndex, companyId);
    }


    /**
     * Returns the number of sales order details where salesOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    public static int countBySalesOrderIndex(long salesOrderIndex, long companyId)
    {
        return getPersistence().countBySalesOrderIndex(salesOrderIndex, companyId);
    }


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchSalesOrderDetailException</code> if it could not be found.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public static SalesOrderDetail findBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId);
    }


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching sales order detail, or <code>null</code> if a matching sales
     *         order detail could not be found
     */
    public static SalesOrderDetail fetchBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
    {
        return getPersistence().fetchBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId);
    }


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales order detail, or <code>null</code> if a matching sales
     *         order detail could not be found
     */
    public static SalesOrderDetail fetchBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId, useFinderCache);
    }


    /**
     * Removes the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; from the database.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the sales order detail that was removed
     */
    public static SalesOrderDetail removeBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().removeBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId);
    }


    /**
     * Returns the number of sales order details where salesOrderIndex = &#63; and
     * serialNumber = &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    public static int countBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
    {
        return getPersistence().countBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId);
    }


    /**
     * Returns all the sales order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales order details
     */
    public static List<SalesOrderDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of matching sales order details
     */
    public static List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales order details
     */
    public static List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales order details
     */
    public static List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public static SalesOrderDetail findByCompanyId_First(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public static SalesOrderDetail fetchByCompanyId_First(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public static SalesOrderDetail findByCompanyId_Last(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public static SalesOrderDetail fetchByCompanyId_Last(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the sales order details before and after the current sales order detail in
     * the ordered set where companyId = &#63;.
     *
     * @param salesOrderDetailIndex the primary key of the current sales order detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public static SalesOrderDetail[] findByCompanyId_PrevAndNext(long salesOrderDetailIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(salesOrderDetailIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the sales order details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of sales order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the sales order detail in the entity cache if it is enabled.
     *
     * @param salesOrderDetail the sales order detail
     */
    public static void cacheResult(SalesOrderDetail salesOrderDetail)
    {
        getPersistence().cacheResult(salesOrderDetail);
    }


    /**
     * Caches the sales order details in the entity cache if it is enabled.
     *
     * @param salesOrderDetails the sales order details
     */
    public static void cacheResult(List<SalesOrderDetail> salesOrderDetails)
    {
        getPersistence().cacheResult(salesOrderDetails);
    }


    /**
     * Creates a new sales order detail with the primary key. Does not add the sales order
     * detail to the database.
     *
     * @param salesOrderDetailIndex the primary key for the new sales order detail
     * @return the new sales order detail
     */
    public static SalesOrderDetail create(long salesOrderDetailIndex)
    {
        return getPersistence().create(salesOrderDetailIndex);
    }


    /**
     * Removes the sales order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail that was removed
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public static SalesOrderDetail remove(long salesOrderDetailIndex) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().remove(salesOrderDetailIndex);
    }


    public static SalesOrderDetail updateImpl(SalesOrderDetail salesOrderDetail)
    {
        return getPersistence().updateImpl(salesOrderDetail);
    }


    /**
     * Returns the sales order detail with the primary key or throws a
     * <code>NoSuchSalesOrderDetailException</code> if it could not be found.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public static SalesOrderDetail findByPrimaryKey(long salesOrderDetailIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException
    {
        return getPersistence().findByPrimaryKey(salesOrderDetailIndex);
    }


    /**
     * Returns the sales order detail with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail, or <code>null</code> if a sales order detail with
     *         the primary key could not be found
     */
    public static SalesOrderDetail fetchByPrimaryKey(long salesOrderDetailIndex)
    {
        return getPersistence().fetchByPrimaryKey(salesOrderDetailIndex);
    }


    /**
     * Returns all the sales order details.
     *
     * @return the sales order details
     */
    public static List<SalesOrderDetail> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of sales order details
     */
    public static List<SalesOrderDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales order details
     */
    public static List<SalesOrderDetail> findAll(int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales order details
     */
    public static List<SalesOrderDetail> findAll(int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the sales order details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of sales order details.
     *
     * @return the number of sales order details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SalesOrderDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SalesOrderDetailPersistence, SalesOrderDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SalesOrderDetailPersistence.class);
        ServiceTracker<SalesOrderDetailPersistence, SalesOrderDetailPersistence> serviceTracker = new ServiceTracker<SalesOrderDetailPersistence, SalesOrderDetailPersistence>(
                bundle.getBundleContext(), SalesOrderDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}