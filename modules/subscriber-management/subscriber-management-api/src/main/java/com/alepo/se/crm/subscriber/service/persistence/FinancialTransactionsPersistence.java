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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException;
import com.alepo.se.crm.subscriber.model.FinancialTransactions;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the financial transactions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FinancialTransactionsUtil
 * @generated
 */
@ProviderType
public interface FinancialTransactionsPersistence extends BasePersistence<FinancialTransactions>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * FinancialTransactionsUtil} to access the financial transactions persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Caches the financial transactions in the entity cache if it is enabled.
     *
     * @param financialTransactions the financial transactions
     */
    public void cacheResult(FinancialTransactions financialTransactions);


    /**
     * Caches the financial transactionses in the entity cache if it is enabled.
     *
     * @param financialTransactionses the financial transactionses
     */
    public void cacheResult(java.util.List<FinancialTransactions> financialTransactionses);


    /**
     * Creates a new financial transactions with the primary key. Does not add the
     * financial transactions to the database.
     *
     * @param financialTransactionIndex the primary key for the new financial transactions
     * @return the new financial transactions
     */
    public FinancialTransactions create(long financialTransactionIndex);


    /**
     * Removes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    public FinancialTransactions remove(long financialTransactionIndex) throws NoSuchFinancialTransactionsException;


    public FinancialTransactions updateImpl(FinancialTransactions financialTransactions);


    /**
     * Returns the financial transactions with the primary key or throws a
     * <code>NoSuchFinancialTransactionsException</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    public FinancialTransactions findByPrimaryKey(long financialTransactionIndex) throws NoSuchFinancialTransactionsException;


    /**
     * Returns the financial transactions with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions, or <code>null</code> if a financial
     *         transactions with the primary key could not be found
     */
    public FinancialTransactions fetchByPrimaryKey(long financialTransactionIndex);


    /**
     * Returns all the financial transactionses.
     *
     * @return the financial transactionses
     */
    public java.util.List<FinancialTransactions> findAll();


    /**
     * Returns a range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of financial transactionses
     */
    public java.util.List<FinancialTransactions> findAll(int start, int end);


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of financial transactionses
     */
    public java.util.List<FinancialTransactions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FinancialTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of financial transactionses
     */
    public java.util.List<FinancialTransactions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FinancialTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the financial transactionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of financial transactionses.
     *
     * @return the number of financial transactionses
     */
    public int countAll();
}