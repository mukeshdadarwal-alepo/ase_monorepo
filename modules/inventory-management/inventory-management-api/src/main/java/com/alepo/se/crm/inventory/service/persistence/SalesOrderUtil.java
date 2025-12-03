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

import com.alepo.se.crm.inventory.model.SalesOrder;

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
 * The persistence utility for the sales order service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.SalesOrderPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderPersistence
 * @generated
 */
public class SalesOrderUtil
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
    public static void clearCache(SalesOrder salesOrder)
    {
        getPersistence().clearCache(salesOrder);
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
    public static Map<Serializable, SalesOrder> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SalesOrder> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SalesOrder> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SalesOrder> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SalesOrder update(SalesOrder salesOrder)
    {
        return getPersistence().update(salesOrder);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SalesOrder update(SalesOrder salesOrder, ServiceContext serviceContext)
    {
        return getPersistence().update(salesOrder, serviceContext);
    }


    /**
     * Returns all the sales orders where systemUserIndex = &#63; and companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @return the matching sales orders
     */
    public static List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId)
    {
        return getPersistence().findBySystemUserIndex(systemUserIndex, companyId);
    }


    /**
     * Returns a range of all the sales orders where systemUserIndex = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of matching sales orders
     */
    public static List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySystemUserIndex(systemUserIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the sales orders where systemUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales orders
     */
    public static List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().findBySystemUserIndex(systemUserIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales orders where systemUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales orders
     */
    public static List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrder> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySystemUserIndex(systemUserIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public static SalesOrder findBySystemUserIndex_First(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findBySystemUserIndex_First(systemUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    public static SalesOrder fetchBySystemUserIndex_First(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().fetchBySystemUserIndex_First(systemUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public static SalesOrder findBySystemUserIndex_Last(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findBySystemUserIndex_Last(systemUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    public static SalesOrder fetchBySystemUserIndex_Last(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().fetchBySystemUserIndex_Last(systemUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the sales orders before and after the current sales order in the ordered
     * set where systemUserIndex = &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the primary key of the current sales order
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    public static SalesOrder[] findBySystemUserIndex_PrevAndNext(long salesOrderIndex, long systemUserIndex, long companyId,
            OrderByComparator<SalesOrder> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findBySystemUserIndex_PrevAndNext(salesOrderIndex, systemUserIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the sales orders where systemUserIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     */
    public static void removeBySystemUserIndex(long systemUserIndex, long companyId)
    {
        getPersistence().removeBySystemUserIndex(systemUserIndex, companyId);
    }


    /**
     * Returns the number of sales orders where systemUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    public static int countBySystemUserIndex(long systemUserIndex, long companyId)
    {
        return getPersistence().countBySystemUserIndex(systemUserIndex, companyId);
    }


    /**
     * Returns the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSalesOrderException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public static SalesOrder findByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId);
    }


    /**
     * Returns the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the matching sales order, or <code>null</code> if a matching sales order
     *         could not be found
     */
    public static SalesOrder fetchByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
    {
        return getPersistence().fetchByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId);
    }


    /**
     * Returns the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales order, or <code>null</code> if a matching sales order
     *         could not be found
     */
    public static SalesOrder fetchByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId, useFinderCache);
    }


    /**
     * Removes the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the sales order that was removed
     */
    public static SalesOrder removeByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().removeByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId);
    }


    /**
     * Returns the number of sales orders where affiliateIndex = &#63; and systemUserIndex
     * = &#63; and dispatched = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    public static int countByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
    {
        return getPersistence().countByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId);
    }


    /**
     * Returns all the sales orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales orders
     */
    public static List<SalesOrder> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the sales orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of matching sales orders
     */
    public static List<SalesOrder> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the sales orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales orders
     */
    public static List<SalesOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales orders
     */
    public static List<SalesOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrder> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public static SalesOrder findByCompanyId_First(long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    public static SalesOrder fetchByCompanyId_First(long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public static SalesOrder findByCompanyId_Last(long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    public static SalesOrder fetchByCompanyId_Last(long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the sales orders before and after the current sales order in the ordered
     * set where companyId = &#63;.
     *
     * @param salesOrderIndex the primary key of the current sales order
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    public static SalesOrder[] findByCompanyId_PrevAndNext(long salesOrderIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findByCompanyId_PrevAndNext(salesOrderIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the sales orders where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of sales orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the sales order in the entity cache if it is enabled.
     *
     * @param salesOrder the sales order
     */
    public static void cacheResult(SalesOrder salesOrder)
    {
        getPersistence().cacheResult(salesOrder);
    }


    /**
     * Caches the sales orders in the entity cache if it is enabled.
     *
     * @param salesOrders the sales orders
     */
    public static void cacheResult(List<SalesOrder> salesOrders)
    {
        getPersistence().cacheResult(salesOrders);
    }


    /**
     * Creates a new sales order with the primary key. Does not add the sales order to the
     * database.
     *
     * @param salesOrderIndex the primary key for the new sales order
     * @return the new sales order
     */
    public static SalesOrder create(long salesOrderIndex)
    {
        return getPersistence().create(salesOrderIndex);
    }


    /**
     * Removes the sales order with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order that was removed
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    public static SalesOrder remove(long salesOrderIndex) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().remove(salesOrderIndex);
    }


    public static SalesOrder updateImpl(SalesOrder salesOrder)
    {
        return getPersistence().updateImpl(salesOrder);
    }


    /**
     * Returns the sales order with the primary key or throws a
     * <code>NoSuchSalesOrderException</code> if it could not be found.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    public static SalesOrder findByPrimaryKey(long salesOrderIndex) throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException
    {
        return getPersistence().findByPrimaryKey(salesOrderIndex);
    }


    /**
     * Returns the sales order with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order, or <code>null</code> if a sales order with the primary key
     *         could not be found
     */
    public static SalesOrder fetchByPrimaryKey(long salesOrderIndex)
    {
        return getPersistence().fetchByPrimaryKey(salesOrderIndex);
    }


    /**
     * Returns all the sales orders.
     *
     * @return the sales orders
     */
    public static List<SalesOrder> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the sales orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of sales orders
     */
    public static List<SalesOrder> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the sales orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales orders
     */
    public static List<SalesOrder> findAll(int start, int end, OrderByComparator<SalesOrder> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales orders
     */
    public static List<SalesOrder> findAll(int start, int end, OrderByComparator<SalesOrder> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the sales orders from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of sales orders.
     *
     * @return the number of sales orders
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SalesOrderPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SalesOrderPersistence, SalesOrderPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SalesOrderPersistence.class);
        ServiceTracker<SalesOrderPersistence, SalesOrderPersistence> serviceTracker = new ServiceTracker<SalesOrderPersistence, SalesOrderPersistence>(
                bundle.getBundleContext(), SalesOrderPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}