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
package com.alepo.se.crm.archive.service.persistence;

import com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException;
import com.alepo.se.crm.archive.model.BankInstancesHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bank instances history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesHistoryUtil
 * @generated
 */
@ProviderType
public interface BankInstancesHistoryPersistence extends BasePersistence<BankInstancesHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BankInstancesHistoryUtil} to access the bank instances history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the bank instances histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank instances histories
     */
    public java.util.List<BankInstancesHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the bank instances histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @return the range of matching bank instances histories
     */
    public java.util.List<BankInstancesHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bank instances histories where companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instances histories
     */
    public java.util.List<BankInstancesHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator);


    /**
     * Returns an ordered range of all the bank instances histories where companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instances histories
     */
    public java.util.List<BankInstancesHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bank instances history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances history
     * @throws NoSuchBankInstancesHistoryException if a matching bank instances history
     *             could not be found
     */
    public BankInstancesHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator) throws NoSuchBankInstancesHistoryException;


    /**
     * Returns the first bank instances history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances history, or <code>null</code> if a
     *         matching bank instances history could not be found
     */
    public BankInstancesHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator);


    /**
     * Returns the last bank instances history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances history
     * @throws NoSuchBankInstancesHistoryException if a matching bank instances history
     *             could not be found
     */
    public BankInstancesHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator) throws NoSuchBankInstancesHistoryException;


    /**
     * Returns the last bank instances history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances history, or <code>null</code> if a
     *         matching bank instances history could not be found
     */
    public BankInstancesHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator);


    /**
     * Returns the bank instances histories before and after the current bank instances
     * history in the ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances history
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    public BankInstancesHistory[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator) throws NoSuchBankInstancesHistoryException;


    /**
     * Removes all the bank instances histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of bank instances histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank instances histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the bank instances history in the entity cache if it is enabled.
     *
     * @param bankInstancesHistory the bank instances history
     */
    public void cacheResult(BankInstancesHistory bankInstancesHistory);


    /**
     * Caches the bank instances histories in the entity cache if it is enabled.
     *
     * @param bankInstancesHistories the bank instances histories
     */
    public void cacheResult(java.util.List<BankInstancesHistory> bankInstancesHistories);


    /**
     * Creates a new bank instances history with the primary key. Does not add the bank
     * instances history to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances history
     * @return the new bank instances history
     */
    public BankInstancesHistory create(long bankInstanceIndex);


    /**
     * Removes the bank instances history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history that was removed
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    public BankInstancesHistory remove(long bankInstanceIndex) throws NoSuchBankInstancesHistoryException;


    public BankInstancesHistory updateImpl(BankInstancesHistory bankInstancesHistory);


    /**
     * Returns the bank instances history with the primary key or throws a
     * <code>NoSuchBankInstancesHistoryException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    public BankInstancesHistory findByPrimaryKey(long bankInstanceIndex) throws NoSuchBankInstancesHistoryException;


    /**
     * Returns the bank instances history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history, or <code>null</code> if a bank instances
     *         history with the primary key could not be found
     */
    public BankInstancesHistory fetchByPrimaryKey(long bankInstanceIndex);


    /**
     * Returns all the bank instances histories.
     *
     * @return the bank instances histories
     */
    public java.util.List<BankInstancesHistory> findAll();


    /**
     * Returns a range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @return the range of bank instances histories
     */
    public java.util.List<BankInstancesHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank instances histories
     */
    public java.util.List<BankInstancesHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator);


    /**
     * Returns an ordered range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank instances histories
     */
    public java.util.List<BankInstancesHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstancesHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the bank instances histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of bank instances histories.
     *
     * @return the number of bank instances histories
     */
    public int countAll();
}