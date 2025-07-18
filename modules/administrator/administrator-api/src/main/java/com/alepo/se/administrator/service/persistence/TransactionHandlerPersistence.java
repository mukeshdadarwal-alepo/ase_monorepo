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

import com.alepo.se.administrator.exception.NoSuchTransactionHandlerException;
import com.alepo.se.administrator.model.TransactionHandler;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the transaction handler service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandlerUtil
 * @generated
 */
@ProviderType
public interface TransactionHandlerPersistence extends BasePersistence<TransactionHandler>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TransactionHandlerUtil} to access the transaction handler persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Caches the transaction handler in the entity cache if it is enabled.
     *
     * @param transactionHandler the transaction handler
     */
    public void cacheResult(TransactionHandler transactionHandler);


    /**
     * Caches the transaction handlers in the entity cache if it is enabled.
     *
     * @param transactionHandlers the transaction handlers
     */
    public void cacheResult(java.util.List<TransactionHandler> transactionHandlers);


    /**
     * Creates a new transaction handler with the primary key. Does not add the
     * transaction handler to the database.
     *
     * @param queryId the primary key for the new transaction handler
     * @return the new transaction handler
     */
    public TransactionHandler create(long queryId);


    /**
     * Removes the transaction handler with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler that was removed
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    public TransactionHandler remove(long queryId) throws NoSuchTransactionHandlerException;


    public TransactionHandler updateImpl(TransactionHandler transactionHandler);


    /**
     * Returns the transaction handler with the primary key or throws a
     * <code>NoSuchTransactionHandlerException</code> if it could not be found.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    public TransactionHandler findByPrimaryKey(long queryId) throws NoSuchTransactionHandlerException;


    /**
     * Returns the transaction handler with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler, or <code>null</code> if a transaction handler with
     *         the primary key could not be found
     */
    public TransactionHandler fetchByPrimaryKey(long queryId);


    /**
     * Returns all the transaction handlers.
     *
     * @return the transaction handlers
     */
    public java.util.List<TransactionHandler> findAll();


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
    public java.util.List<TransactionHandler> findAll(int start, int end);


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
    public java.util.List<TransactionHandler> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TransactionHandler> orderByComparator);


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
    public java.util.List<TransactionHandler> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TransactionHandler> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the transaction handlers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of transaction handlers.
     *
     * @return the number of transaction handlers
     */
    public int countAll();
}