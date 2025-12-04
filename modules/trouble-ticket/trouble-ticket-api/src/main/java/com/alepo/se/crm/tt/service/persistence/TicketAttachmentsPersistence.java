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

import com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException;
import com.alepo.se.crm.tt.model.TicketAttachments;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the ticket attachments service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TicketAttachmentsUtil
 * @generated
 */
@ProviderType
public interface TicketAttachmentsPersistence extends BasePersistence<TicketAttachments>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TicketAttachmentsUtil} to access the ticket attachments persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the ticket attachmentses where ticketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @return the matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId);


    /**
     * Returns a range of all the ticket attachmentses where ticketIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the ticket attachmentses where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns an ordered range of all the ticket attachmentses where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    public TicketAttachments findByTicketAttachmentsByTicketIndex_First(long ticketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException;


    /**
     * Returns the first ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    public TicketAttachments fetchByTicketAttachmentsByTicketIndex_First(long ticketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns the last ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    public TicketAttachments findByTicketAttachmentsByTicketIndex_Last(long ticketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException;


    /**
     * Returns the last ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    public TicketAttachments fetchByTicketAttachmentsByTicketIndex_Last(long ticketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns the ticket attachmentses before and after the current ticket attachments in
     * the ordered set where ticketIndex = &#63; and companyId = &#63;.
     *
     * @param attachmentIndex the primary key of the current ticket attachments
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    public TicketAttachments[] findByTicketAttachmentsByTicketIndex_PrevAndNext(long attachmentIndex, long ticketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException;


    /**
     * Removes all the ticket attachmentses where ticketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     */
    public void removeByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId);


    /**
     * Returns the number of ticket attachmentses where ticketIndex = &#63; and companyId
     * = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @return the number of matching ticket attachmentses
     */
    public int countByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId);


    /**
     * Returns all the ticket attachmentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByCompanyId(long companyId);


    /**
     * Returns a range of all the ticket attachmentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the ticket attachmentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns an ordered range of all the ticket attachmentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket attachmentses
     */
    public java.util.List<TicketAttachments> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    public TicketAttachments findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException;


    /**
     * Returns the first ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    public TicketAttachments fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns the last ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    public TicketAttachments findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException;


    /**
     * Returns the last ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    public TicketAttachments fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns the ticket attachmentses before and after the current ticket attachments in
     * the ordered set where companyId = &#63;.
     *
     * @param attachmentIndex the primary key of the current ticket attachments
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    public TicketAttachments[] findByCompanyId_PrevAndNext(long attachmentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException;


    /**
     * Removes all the ticket attachmentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of ticket attachmentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching ticket attachmentses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the ticket attachments in the entity cache if it is enabled.
     *
     * @param ticketAttachments the ticket attachments
     */
    public void cacheResult(TicketAttachments ticketAttachments);


    /**
     * Caches the ticket attachmentses in the entity cache if it is enabled.
     *
     * @param ticketAttachmentses the ticket attachmentses
     */
    public void cacheResult(java.util.List<TicketAttachments> ticketAttachmentses);


    /**
     * Creates a new ticket attachments with the primary key. Does not add the ticket
     * attachments to the database.
     *
     * @param attachmentIndex the primary key for the new ticket attachments
     * @return the new ticket attachments
     */
    public TicketAttachments create(long attachmentIndex);


    /**
     * Removes the ticket attachments with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments that was removed
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    public TicketAttachments remove(long attachmentIndex) throws NoSuchTicketAttachmentsException;


    public TicketAttachments updateImpl(TicketAttachments ticketAttachments);


    /**
     * Returns the ticket attachments with the primary key or throws a
     * <code>NoSuchTicketAttachmentsException</code> if it could not be found.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    public TicketAttachments findByPrimaryKey(long attachmentIndex) throws NoSuchTicketAttachmentsException;


    /**
     * Returns the ticket attachments with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments, or <code>null</code> if a ticket attachments with
     *         the primary key could not be found
     */
    public TicketAttachments fetchByPrimaryKey(long attachmentIndex);


    /**
     * Returns all the ticket attachmentses.
     *
     * @return the ticket attachmentses
     */
    public java.util.List<TicketAttachments> findAll();


    /**
     * Returns a range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of ticket attachmentses
     */
    public java.util.List<TicketAttachments> findAll(int start, int end);


    /**
     * Returns an ordered range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of ticket attachmentses
     */
    public java.util.List<TicketAttachments> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator);


    /**
     * Returns an ordered range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of ticket attachmentses
     */
    public java.util.List<TicketAttachments> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the ticket attachmentses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of ticket attachmentses.
     *
     * @return the number of ticket attachmentses
     */
    public int countAll();
}