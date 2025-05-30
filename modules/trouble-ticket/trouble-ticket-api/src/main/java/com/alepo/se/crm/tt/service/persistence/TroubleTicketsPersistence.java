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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException;
import com.alepo.se.crm.tt.model.TroubleTickets;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the trouble tickets service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsUtil
 * @generated
 */
@ProviderType
public interface TroubleTicketsPersistence extends BasePersistence<TroubleTickets>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TroubleTicketsUtil} to access the trouble tickets persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the trouble ticketses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticketses
     */
    public java.util.List<TroubleTickets> findByCompanyId(long companyId);


    /**
     * Returns a range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of matching trouble ticketses
     */
    public java.util.List<TroubleTickets> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticketses
     */
    public java.util.List<TroubleTickets> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticketses
     */
    public java.util.List<TroubleTickets> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets
     * @throws NoSuchTroubleTicketsException if a matching trouble tickets could not be
     *             found
     */
    public TroubleTickets findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator)
            throws NoSuchTroubleTicketsException;


    /**
     * Returns the first trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets, or <code>null</code> if a matching
     *         trouble tickets could not be found
     */
    public TroubleTickets fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator);


    /**
     * Returns the last trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets
     * @throws NoSuchTroubleTicketsException if a matching trouble tickets could not be
     *             found
     */
    public TroubleTickets findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator)
            throws NoSuchTroubleTicketsException;


    /**
     * Returns the last trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets, or <code>null</code> if a matching
     *         trouble tickets could not be found
     */
    public TroubleTickets fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator);


    /**
     * Returns the trouble ticketses before and after the current trouble tickets in the
     * ordered set where companyId = &#63;.
     *
     * @param troubleTicketIndex the primary key of the current trouble tickets
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    public TroubleTickets[] findByCompanyId_PrevAndNext(long troubleTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator) throws NoSuchTroubleTicketsException;


    /**
     * Removes all the trouble ticketses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of trouble ticketses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticketses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the trouble tickets in the entity cache if it is enabled.
     *
     * @param troubleTickets the trouble tickets
     */
    public void cacheResult(TroubleTickets troubleTickets);


    /**
     * Caches the trouble ticketses in the entity cache if it is enabled.
     *
     * @param troubleTicketses the trouble ticketses
     */
    public void cacheResult(java.util.List<TroubleTickets> troubleTicketses);


    /**
     * Creates a new trouble tickets with the primary key. Does not add the trouble
     * tickets to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets
     * @return the new trouble tickets
     */
    public TroubleTickets create(long troubleTicketIndex);


    /**
     * Removes the trouble tickets with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets that was removed
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    public TroubleTickets remove(long troubleTicketIndex) throws NoSuchTroubleTicketsException;


    public TroubleTickets updateImpl(TroubleTickets troubleTickets);


    /**
     * Returns the trouble tickets with the primary key or throws a
     * <code>NoSuchTroubleTicketsException</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    public TroubleTickets findByPrimaryKey(long troubleTicketIndex) throws NoSuchTroubleTicketsException;


    /**
     * Returns the trouble tickets with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets, or <code>null</code> if a trouble tickets with the
     *         primary key could not be found
     */
    public TroubleTickets fetchByPrimaryKey(long troubleTicketIndex);


    /**
     * Returns all the trouble ticketses.
     *
     * @return the trouble ticketses
     */
    public java.util.List<TroubleTickets> findAll();


    /**
     * Returns a range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of trouble ticketses
     */
    public java.util.List<TroubleTickets> findAll(int start, int end);


    /**
     * Returns an ordered range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticketses
     */
    public java.util.List<TroubleTickets> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticketses
     */
    public java.util.List<TroubleTickets> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTickets> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the trouble ticketses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of trouble ticketses.
     *
     * @return the number of trouble ticketses
     */
    public int countAll();
}