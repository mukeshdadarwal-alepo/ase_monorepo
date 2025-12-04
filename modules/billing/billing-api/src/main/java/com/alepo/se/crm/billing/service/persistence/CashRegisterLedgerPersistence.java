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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException;
import com.alepo.se.crm.billing.model.CashRegisterLedger;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the cash register ledger service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedgerUtil
 * @generated
 */
@ProviderType
public interface CashRegisterLedgerPersistence extends BasePersistence<CashRegisterLedger>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CashRegisterLedgerUtil} to access the cash register ledger persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the cash register ledgers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findByCompanyId(long companyId);


    /**
     * Returns a range of all the cash register ledgers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @return the range of matching cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the cash register ledgers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator);


    /**
     * Returns an ordered range of all the cash register ledgers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a matching cash register ledger could
     *             not be found
     */
    public CashRegisterLedger findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator) throws NoSuchCashRegisterLedgerException;


    /**
     * Returns the first cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register ledger, or <code>null</code> if a matching
     *         cash register ledger could not be found
     */
    public CashRegisterLedger fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator);


    /**
     * Returns the last cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a matching cash register ledger could
     *             not be found
     */
    public CashRegisterLedger findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator) throws NoSuchCashRegisterLedgerException;


    /**
     * Returns the last cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register ledger, or <code>null</code> if a matching
     *         cash register ledger could not be found
     */
    public CashRegisterLedger fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator);


    /**
     * Returns the cash register ledgers before and after the current cash register ledger
     * in the ordered set where companyId = &#63;.
     *
     * @param ledgerIndex the primary key of the current cash register ledger
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    public CashRegisterLedger[] findByCompanyId_PrevAndNext(long ledgerIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator) throws NoSuchCashRegisterLedgerException;


    /**
     * Removes all the cash register ledgers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of cash register ledgers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cash register ledgers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the cash register ledger in the entity cache if it is enabled.
     *
     * @param cashRegisterLedger the cash register ledger
     */
    public void cacheResult(CashRegisterLedger cashRegisterLedger);


    /**
     * Caches the cash register ledgers in the entity cache if it is enabled.
     *
     * @param cashRegisterLedgers the cash register ledgers
     */
    public void cacheResult(java.util.List<CashRegisterLedger> cashRegisterLedgers);


    /**
     * Creates a new cash register ledger with the primary key. Does not add the cash
     * register ledger to the database.
     *
     * @param ledgerIndex the primary key for the new cash register ledger
     * @return the new cash register ledger
     */
    public CashRegisterLedger create(long ledgerIndex);


    /**
     * Removes the cash register ledger with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger that was removed
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    public CashRegisterLedger remove(long ledgerIndex) throws NoSuchCashRegisterLedgerException;


    public CashRegisterLedger updateImpl(CashRegisterLedger cashRegisterLedger);


    /**
     * Returns the cash register ledger with the primary key or throws a
     * <code>NoSuchCashRegisterLedgerException</code> if it could not be found.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    public CashRegisterLedger findByPrimaryKey(long ledgerIndex) throws NoSuchCashRegisterLedgerException;


    /**
     * Returns the cash register ledger with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger, or <code>null</code> if a cash register ledger
     *         with the primary key could not be found
     */
    public CashRegisterLedger fetchByPrimaryKey(long ledgerIndex);


    /**
     * Returns all the cash register ledgers.
     *
     * @return the cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findAll();


    /**
     * Returns a range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @return the range of cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findAll(int start, int end);


    /**
     * Returns an ordered range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator);


    /**
     * Returns an ordered range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash register ledgers
     */
    public java.util.List<CashRegisterLedger> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterLedger> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the cash register ledgers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of cash register ledgers.
     *
     * @return the number of cash register ledgers
     */
    public int countAll();
}