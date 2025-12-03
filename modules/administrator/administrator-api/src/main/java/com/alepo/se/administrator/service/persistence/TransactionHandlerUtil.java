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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.TransactionHandler;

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
 * The persistence utility for the transaction handler service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.TransactionHandlerPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandlerPersistence
 * @generated
 */
public class TransactionHandlerUtil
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
    public static void clearCache(TransactionHandler transactionHandler)
    {
        getPersistence().clearCache(transactionHandler);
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
    public static Map<Serializable, TransactionHandler> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TransactionHandler> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TransactionHandler> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TransactionHandler> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TransactionHandler> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TransactionHandler update(TransactionHandler transactionHandler)
    {
        return getPersistence().update(transactionHandler);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TransactionHandler update(TransactionHandler transactionHandler, ServiceContext serviceContext)
    {
        return getPersistence().update(transactionHandler, serviceContext);
    }


    /**
     * Caches the transaction handler in the entity cache if it is enabled.
     *
     * @param transactionHandler the transaction handler
     */
    public static void cacheResult(TransactionHandler transactionHandler)
    {
        getPersistence().cacheResult(transactionHandler);
    }


    /**
     * Caches the transaction handlers in the entity cache if it is enabled.
     *
     * @param transactionHandlers the transaction handlers
     */
    public static void cacheResult(List<TransactionHandler> transactionHandlers)
    {
        getPersistence().cacheResult(transactionHandlers);
    }


    /**
     * Creates a new transaction handler with the primary key. Does not add the
     * transaction handler to the database.
     *
     * @param queryId the primary key for the new transaction handler
     * @return the new transaction handler
     */
    public static TransactionHandler create(long queryId)
    {
        return getPersistence().create(queryId);
    }


    /**
     * Removes the transaction handler with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler that was removed
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    public static TransactionHandler remove(long queryId) throws com.alepo.se.administrator.exception.NoSuchTransactionHandlerException
    {
        return getPersistence().remove(queryId);
    }


    public static TransactionHandler updateImpl(TransactionHandler transactionHandler)
    {
        return getPersistence().updateImpl(transactionHandler);
    }


    /**
     * Returns the transaction handler with the primary key or throws a
     * <code>NoSuchTransactionHandlerException</code> if it could not be found.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    public static TransactionHandler findByPrimaryKey(long queryId) throws com.alepo.se.administrator.exception.NoSuchTransactionHandlerException
    {
        return getPersistence().findByPrimaryKey(queryId);
    }


    /**
     * Returns the transaction handler with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler, or <code>null</code> if a transaction handler with
     *         the primary key could not be found
     */
    public static TransactionHandler fetchByPrimaryKey(long queryId)
    {
        return getPersistence().fetchByPrimaryKey(queryId);
    }


    /**
     * Returns all the transaction handlers.
     *
     * @return the transaction handlers
     */
    public static List<TransactionHandler> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the transaction handlers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @return the range of transaction handlers
     */
    public static List<TransactionHandler> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the transaction handlers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of transaction handlers
     */
    public static List<TransactionHandler> findAll(int start, int end, OrderByComparator<TransactionHandler> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the transaction handlers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of transaction handlers
     */
    public static List<TransactionHandler> findAll(int start, int end, OrderByComparator<TransactionHandler> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the transaction handlers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of transaction handlers.
     *
     * @return the number of transaction handlers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TransactionHandlerPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TransactionHandlerPersistence, TransactionHandlerPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TransactionHandlerPersistence.class);
        ServiceTracker<TransactionHandlerPersistence, TransactionHandlerPersistence> serviceTracker = new ServiceTracker<TransactionHandlerPersistence, TransactionHandlerPersistence>(
                bundle.getBundleContext(), TransactionHandlerPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}