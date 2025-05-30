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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsHistoryException;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the trouble tickets history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsHistoryUtil
 * @generated
 */
@ProviderType
public interface TroubleTicketsHistoryPersistence extends BasePersistence<TroubleTicketsHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TroubleTicketsHistoryUtil} to access the trouble tickets history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the trouble tickets histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the trouble tickets histories where companyId = &#63;.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @return the range of matching trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the trouble tickets histories where companyId =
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble tickets histories where companyId =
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a matching trouble tickets history
     *             could not be found
     */
    public TroubleTicketsHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator) throws NoSuchTroubleTicketsHistoryException;


    /**
     * Returns the first trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets history, or <code>null</code> if a
     *         matching trouble tickets history could not be found
     */
    public TroubleTicketsHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator);


    /**
     * Returns the last trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a matching trouble tickets history
     *             could not be found
     */
    public TroubleTicketsHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator) throws NoSuchTroubleTicketsHistoryException;


    /**
     * Returns the last trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets history, or <code>null</code> if a
     *         matching trouble tickets history could not be found
     */
    public TroubleTicketsHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator);


    /**
     * Returns the trouble tickets histories before and after the current trouble tickets
     * history in the ordered set where companyId = &#63;.
     *
     * @param troubleTicketIndex the primary key of the current trouble tickets history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    public TroubleTicketsHistory[] findByCompanyId_PrevAndNext(long troubleTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator) throws NoSuchTroubleTicketsHistoryException;


    /**
     * Removes all the trouble tickets histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of trouble tickets histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble tickets histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the trouble tickets history in the entity cache if it is enabled.
     *
     * @param troubleTicketsHistory the trouble tickets history
     */
    public void cacheResult(TroubleTicketsHistory troubleTicketsHistory);


    /**
     * Caches the trouble tickets histories in the entity cache if it is enabled.
     *
     * @param troubleTicketsHistories the trouble tickets histories
     */
    public void cacheResult(java.util.List<TroubleTicketsHistory> troubleTicketsHistories);


    /**
     * Creates a new trouble tickets history with the primary key. Does not add the
     * trouble tickets history to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets history
     * @return the new trouble tickets history
     */
    public TroubleTicketsHistory create(long troubleTicketIndex);


    /**
     * Removes the trouble tickets history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history that was removed
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    public TroubleTicketsHistory remove(long troubleTicketIndex) throws NoSuchTroubleTicketsHistoryException;


    public TroubleTicketsHistory updateImpl(TroubleTicketsHistory troubleTicketsHistory);


    /**
     * Returns the trouble tickets history with the primary key or throws a
     * <code>NoSuchTroubleTicketsHistoryException</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    public TroubleTicketsHistory findByPrimaryKey(long troubleTicketIndex) throws NoSuchTroubleTicketsHistoryException;


    /**
     * Returns the trouble tickets history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history, or <code>null</code> if a trouble tickets
     *         history with the primary key could not be found
     */
    public TroubleTicketsHistory fetchByPrimaryKey(long troubleTicketIndex);


    /**
     * Returns all the trouble tickets histories.
     *
     * @return the trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findAll();


    /**
     * Returns a range of all the trouble tickets histories.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @return the range of trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the trouble tickets histories.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble tickets histories.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble tickets histories
     */
    public java.util.List<TroubleTicketsHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketsHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the trouble tickets histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of trouble tickets histories.
     *
     * @return the number of trouble tickets histories
     */
    public int countAll();
}