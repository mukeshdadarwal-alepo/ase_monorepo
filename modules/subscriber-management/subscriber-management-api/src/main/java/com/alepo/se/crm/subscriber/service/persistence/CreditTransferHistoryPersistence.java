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

import com.alepo.se.crm.subscriber.exception.NoSuchCreditTransferHistoryException;
import com.alepo.se.crm.subscriber.model.CreditTransferHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the credit transfer history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistoryUtil
 * @generated
 */
@ProviderType
public interface CreditTransferHistoryPersistence extends BasePersistence<CreditTransferHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CreditTransferHistoryUtil} to access the credit transfer history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the credit transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the credit transfer histories where companyId = &#63;.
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
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @return the range of matching credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the credit transfer histories where companyId =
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
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the credit transfer histories where companyId =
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
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a matching credit transfer history
     *             could not be found
     */
    public CreditTransferHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator) throws NoSuchCreditTransferHistoryException;


    /**
     * Returns the first credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer history, or <code>null</code> if a
     *         matching credit transfer history could not be found
     */
    public CreditTransferHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator);


    /**
     * Returns the last credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a matching credit transfer history
     *             could not be found
     */
    public CreditTransferHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator) throws NoSuchCreditTransferHistoryException;


    /**
     * Returns the last credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer history, or <code>null</code> if a
     *         matching credit transfer history could not be found
     */
    public CreditTransferHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator);


    /**
     * Returns the credit transfer histories before and after the current credit transfer
     * history in the ordered set where companyId = &#63;.
     *
     * @param historyIndex the primary key of the current credit transfer history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a credit transfer history with the
     *             primary key could not be found
     */
    public CreditTransferHistory[] findByCompanyId_PrevAndNext(long historyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator) throws NoSuchCreditTransferHistoryException;


    /**
     * Removes all the credit transfer histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of credit transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the credit transfer history in the entity cache if it is enabled.
     *
     * @param creditTransferHistory the credit transfer history
     */
    public void cacheResult(CreditTransferHistory creditTransferHistory);


    /**
     * Caches the credit transfer histories in the entity cache if it is enabled.
     *
     * @param creditTransferHistories the credit transfer histories
     */
    public void cacheResult(java.util.List<CreditTransferHistory> creditTransferHistories);


    /**
     * Creates a new credit transfer history with the primary key. Does not add the credit
     * transfer history to the database.
     *
     * @param historyIndex the primary key for the new credit transfer history
     * @return the new credit transfer history
     */
    public CreditTransferHistory create(long historyIndex);


    /**
     * Removes the credit transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history that was removed
     * @throws NoSuchCreditTransferHistoryException if a credit transfer history with the
     *             primary key could not be found
     */
    public CreditTransferHistory remove(long historyIndex) throws NoSuchCreditTransferHistoryException;


    public CreditTransferHistory updateImpl(CreditTransferHistory creditTransferHistory);


    /**
     * Returns the credit transfer history with the primary key or throws a
     * <code>NoSuchCreditTransferHistoryException</code> if it could not be found.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a credit transfer history with the
     *             primary key could not be found
     */
    public CreditTransferHistory findByPrimaryKey(long historyIndex) throws NoSuchCreditTransferHistoryException;


    /**
     * Returns the credit transfer history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history, or <code>null</code> if a credit transfer
     *         history with the primary key could not be found
     */
    public CreditTransferHistory fetchByPrimaryKey(long historyIndex);


    /**
     * Returns all the credit transfer histories.
     *
     * @return the credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findAll();


    /**
     * Returns a range of all the credit transfer histories.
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
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @return the range of credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the credit transfer histories.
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
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the credit transfer histories.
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
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit transfer histories
     */
    public java.util.List<CreditTransferHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the credit transfer histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of credit transfer histories.
     *
     * @return the number of credit transfer histories
     */
    public int countAll();
}