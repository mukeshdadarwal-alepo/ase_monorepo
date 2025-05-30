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

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the sales order service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderUtil
 * @generated
 */
@ProviderType
public interface SalesOrderPersistence extends BasePersistence<SalesOrder>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SalesOrderUtil} to access the sales order persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the sales orders where systemUserIndex = &#63; and companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @return the matching sales orders
     */
    public java.util.List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId);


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
    public java.util.List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end);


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
    public java.util.List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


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
    public java.util.List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator, boolean useFinderCache);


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
    public SalesOrder findBySystemUserIndex_First(long systemUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException;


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
    public SalesOrder fetchBySystemUserIndex_First(long systemUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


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
    public SalesOrder findBySystemUserIndex_Last(long systemUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException;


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
    public SalesOrder fetchBySystemUserIndex_Last(long systemUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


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
    public SalesOrder[] findBySystemUserIndex_PrevAndNext(long salesOrderIndex, long systemUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException;


    /**
     * Removes all the sales orders where systemUserIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     */
    public void removeBySystemUserIndex(long systemUserIndex, long companyId);


    /**
     * Returns the number of sales orders where systemUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    public int countBySystemUserIndex(long systemUserIndex, long companyId);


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
    public SalesOrder findByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
            throws NoSuchSalesOrderException;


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
    public SalesOrder fetchByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId);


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
    public SalesOrder fetchByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId,
            boolean useFinderCache);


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
    public SalesOrder removeByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
            throws NoSuchSalesOrderException;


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
    public int countByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId);


    /**
     * Returns all the sales orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales orders
     */
    public java.util.List<SalesOrder> findByCompanyId(long companyId);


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
    public java.util.List<SalesOrder> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<SalesOrder> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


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
    public java.util.List<SalesOrder> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public SalesOrder findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator)
            throws NoSuchSalesOrderException;


    /**
     * Returns the first sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    public SalesOrder fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


    /**
     * Returns the last sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    public SalesOrder findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator)
            throws NoSuchSalesOrderException;


    /**
     * Returns the last sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    public SalesOrder fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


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
    public SalesOrder[] findByCompanyId_PrevAndNext(long salesOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException;


    /**
     * Removes all the sales orders where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of sales orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the sales order in the entity cache if it is enabled.
     *
     * @param salesOrder the sales order
     */
    public void cacheResult(SalesOrder salesOrder);


    /**
     * Caches the sales orders in the entity cache if it is enabled.
     *
     * @param salesOrders the sales orders
     */
    public void cacheResult(java.util.List<SalesOrder> salesOrders);


    /**
     * Creates a new sales order with the primary key. Does not add the sales order to the
     * database.
     *
     * @param salesOrderIndex the primary key for the new sales order
     * @return the new sales order
     */
    public SalesOrder create(long salesOrderIndex);


    /**
     * Removes the sales order with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order that was removed
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    public SalesOrder remove(long salesOrderIndex) throws NoSuchSalesOrderException;


    public SalesOrder updateImpl(SalesOrder salesOrder);


    /**
     * Returns the sales order with the primary key or throws a
     * <code>NoSuchSalesOrderException</code> if it could not be found.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    public SalesOrder findByPrimaryKey(long salesOrderIndex) throws NoSuchSalesOrderException;


    /**
     * Returns the sales order with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order, or <code>null</code> if a sales order with the primary key
     *         could not be found
     */
    public SalesOrder fetchByPrimaryKey(long salesOrderIndex);


    /**
     * Returns all the sales orders.
     *
     * @return the sales orders
     */
    public java.util.List<SalesOrder> findAll();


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
    public java.util.List<SalesOrder> findAll(int start, int end);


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
    public java.util.List<SalesOrder> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator);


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
    public java.util.List<SalesOrder> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SalesOrder> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the sales orders from the database.
     */
    public void removeAll();


    /**
     * Returns the number of sales orders.
     *
     * @return the number of sales orders
     */
    public int countAll();
}