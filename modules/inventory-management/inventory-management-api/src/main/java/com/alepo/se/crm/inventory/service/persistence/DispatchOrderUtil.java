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

import com.alepo.se.crm.inventory.model.DispatchOrder;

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
 * The persistence utility for the dispatch order service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.DispatchOrderPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderPersistence
 * @generated
 */
public class DispatchOrderUtil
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
    public static void clearCache(DispatchOrder dispatchOrder)
    {
        getPersistence().clearCache(dispatchOrder);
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
    public static Map<Serializable, DispatchOrder> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<DispatchOrder> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<DispatchOrder> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<DispatchOrder> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<DispatchOrder> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static DispatchOrder update(DispatchOrder dispatchOrder)
    {
        return getPersistence().update(dispatchOrder);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static DispatchOrder update(DispatchOrder dispatchOrder, ServiceContext serviceContext)
    {
        return getPersistence().update(dispatchOrder, serviceContext);
    }


    /**
     * Returns all the dispatch orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dispatch orders
     */
    public static List<DispatchOrder> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the dispatch orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @return the range of matching dispatch orders
     */
    public static List<DispatchOrder> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the dispatch orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dispatch orders
     */
    public static List<DispatchOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<DispatchOrder> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dispatch orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dispatch orders
     */
    public static List<DispatchOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<DispatchOrder> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order
     * @throws NoSuchDispatchOrderException if a matching dispatch order could not be
     *             found
     */
    public static DispatchOrder findByCompanyId_First(long companyId, OrderByComparator<DispatchOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order, or <code>null</code> if a matching
     *         dispatch order could not be found
     */
    public static DispatchOrder fetchByCompanyId_First(long companyId, OrderByComparator<DispatchOrder> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order
     * @throws NoSuchDispatchOrderException if a matching dispatch order could not be
     *             found
     */
    public static DispatchOrder findByCompanyId_Last(long companyId, OrderByComparator<DispatchOrder> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order, or <code>null</code> if a matching
     *         dispatch order could not be found
     */
    public static DispatchOrder fetchByCompanyId_Last(long companyId, OrderByComparator<DispatchOrder> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the dispatch orders before and after the current dispatch order in the
     * ordered set where companyId = &#63;.
     *
     * @param dispatchOrderIndex the primary key of the current dispatch order
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dispatch order
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    public static DispatchOrder[] findByCompanyId_PrevAndNext(long dispatchOrderIndex, long companyId,
            OrderByComparator<DispatchOrder> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderException
    {
        return getPersistence().findByCompanyId_PrevAndNext(dispatchOrderIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the dispatch orders where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of dispatch orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dispatch orders
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the dispatch order in the entity cache if it is enabled.
     *
     * @param dispatchOrder the dispatch order
     */
    public static void cacheResult(DispatchOrder dispatchOrder)
    {
        getPersistence().cacheResult(dispatchOrder);
    }


    /**
     * Caches the dispatch orders in the entity cache if it is enabled.
     *
     * @param dispatchOrders the dispatch orders
     */
    public static void cacheResult(List<DispatchOrder> dispatchOrders)
    {
        getPersistence().cacheResult(dispatchOrders);
    }


    /**
     * Creates a new dispatch order with the primary key. Does not add the dispatch order
     * to the database.
     *
     * @param dispatchOrderIndex the primary key for the new dispatch order
     * @return the new dispatch order
     */
    public static DispatchOrder create(long dispatchOrderIndex)
    {
        return getPersistence().create(dispatchOrderIndex);
    }


    /**
     * Removes the dispatch order with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param dispatchOrderIndex the primary key of the dispatch order
     * @return the dispatch order that was removed
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    public static DispatchOrder remove(long dispatchOrderIndex) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderException
    {
        return getPersistence().remove(dispatchOrderIndex);
    }


    public static DispatchOrder updateImpl(DispatchOrder dispatchOrder)
    {
        return getPersistence().updateImpl(dispatchOrder);
    }


    /**
     * Returns the dispatch order with the primary key or throws a
     * <code>NoSuchDispatchOrderException</code> if it could not be found.
     *
     * @param dispatchOrderIndex the primary key of the dispatch order
     * @return the dispatch order
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    public static DispatchOrder findByPrimaryKey(long dispatchOrderIndex) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderException
    {
        return getPersistence().findByPrimaryKey(dispatchOrderIndex);
    }


    /**
     * Returns the dispatch order with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param dispatchOrderIndex the primary key of the dispatch order
     * @return the dispatch order, or <code>null</code> if a dispatch order with the
     *         primary key could not be found
     */
    public static DispatchOrder fetchByPrimaryKey(long dispatchOrderIndex)
    {
        return getPersistence().fetchByPrimaryKey(dispatchOrderIndex);
    }


    /**
     * Returns all the dispatch orders.
     *
     * @return the dispatch orders
     */
    public static List<DispatchOrder> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the dispatch orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @return the range of dispatch orders
     */
    public static List<DispatchOrder> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the dispatch orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dispatch orders
     */
    public static List<DispatchOrder> findAll(int start, int end, OrderByComparator<DispatchOrder> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dispatch orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dispatch orders
     */
    public static List<DispatchOrder> findAll(int start, int end, OrderByComparator<DispatchOrder> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the dispatch orders from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of dispatch orders.
     *
     * @return the number of dispatch orders
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static DispatchOrderPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<DispatchOrderPersistence, DispatchOrderPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(DispatchOrderPersistence.class);
        ServiceTracker<DispatchOrderPersistence, DispatchOrderPersistence> serviceTracker = new ServiceTracker<DispatchOrderPersistence, DispatchOrderPersistence>(
                bundle.getBundleContext(), DispatchOrderPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}