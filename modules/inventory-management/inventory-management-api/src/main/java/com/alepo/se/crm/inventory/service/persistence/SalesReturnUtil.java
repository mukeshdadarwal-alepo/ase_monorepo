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

import com.alepo.se.crm.inventory.exception.NoSuchSalesReturnException;
import com.alepo.se.crm.inventory.model.SalesReturn;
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
 * The persistence utility for the sales return service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.SalesReturnPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnPersistence
 * @generated
 */
public class SalesReturnUtil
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
    public static void clearCache(SalesReturn salesReturn)
    {
        getPersistence().clearCache(salesReturn);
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
    public static Map<Serializable, SalesReturn> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SalesReturn> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SalesReturn> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SalesReturn> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SalesReturn> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SalesReturn update(SalesReturn salesReturn)
    {
        return getPersistence().update(salesReturn);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SalesReturn update(SalesReturn salesReturn, ServiceContext serviceContext)
    {
        return getPersistence().update(salesReturn, serviceContext);
    }


    /**
     * Caches the sales return in the entity cache if it is enabled.
     *
     * @param salesReturn the sales return
     */
    public static void cacheResult(SalesReturn salesReturn)
    {
        getPersistence().cacheResult(salesReturn);
    }


    /**
     * Caches the sales returns in the entity cache if it is enabled.
     *
     * @param salesReturns the sales returns
     */
    public static void cacheResult(List<SalesReturn> salesReturns)
    {
        getPersistence().cacheResult(salesReturns);
    }


    /**
     * Creates a new sales return with the primary key. Does not add the sales return to
     * the database.
     *
     * @param returnIndex the primary key for the new sales return
     * @return the new sales return
     */
    public static SalesReturn create(long returnIndex)
    {
        return getPersistence().create(returnIndex);
    }


    /**
     * Removes the sales return with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return that was removed
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    public static SalesReturn remove(long returnIndex) throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnException
    {
        return getPersistence().remove(returnIndex);
    }


    public static SalesReturn updateImpl(SalesReturn salesReturn)
    {
        return getPersistence().updateImpl(salesReturn);
    }


    /**
     * Returns the sales return with the primary key or throws a
     * <code>NoSuchSalesReturnException</code> if it could not be found.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    public static SalesReturn findByPrimaryKey(long returnIndex) throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnException
    {
        return getPersistence().findByPrimaryKey(returnIndex);
    }


    /**
     * Returns the sales return with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return, or <code>null</code> if a sales return with the primary
     *         key could not be found
     */
    public static SalesReturn fetchByPrimaryKey(long returnIndex)
    {
        return getPersistence().fetchByPrimaryKey(returnIndex);
    }


    /**
     * Returns all the sales returns.
     *
     * @return the sales returns
     */
    public static List<SalesReturn> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @return the range of sales returns
     */
    public static List<SalesReturn> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales returns
     */
    public static List<SalesReturn> findAll(int start, int end, OrderByComparator<SalesReturn> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales returns
     */
    public static List<SalesReturn> findAll(int start, int end, OrderByComparator<SalesReturn> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the sales returns from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of sales returns.
     *
     * @return the number of sales returns
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SalesReturnPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SalesReturnPersistence, SalesReturnPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SalesReturnPersistence.class);
        ServiceTracker<SalesReturnPersistence, SalesReturnPersistence> serviceTracker = new ServiceTracker<SalesReturnPersistence, SalesReturnPersistence>(
                bundle.getBundleContext(), SalesReturnPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}