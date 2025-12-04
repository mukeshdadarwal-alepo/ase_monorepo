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

import com.alepo.se.crm.tt.model.TicketAttachments;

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
 * The persistence utility for the ticket attachments service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TicketAttachmentsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TicketAttachmentsPersistence
 * @generated
 */
public class TicketAttachmentsUtil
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
    public static void clearCache(TicketAttachments ticketAttachments)
    {
        getPersistence().clearCache(ticketAttachments);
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
    public static Map<Serializable, TicketAttachments> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TicketAttachments> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TicketAttachments> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TicketAttachments> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TicketAttachments update(TicketAttachments ticketAttachments)
    {
        return getPersistence().update(ticketAttachments);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TicketAttachments update(TicketAttachments ticketAttachments, ServiceContext serviceContext)
    {
        return getPersistence().update(ticketAttachments, serviceContext);
    }


    /**
     * Returns all the ticket attachmentses where ticketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @return the matching ticket attachmentses
     */
    public static List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId)
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex(ticketIndex, companyId);
    }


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
    public static List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end)
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, start, end);
    }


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
    public static List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end,
            OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static TicketAttachments findByTicketAttachmentsByTicketIndex_First(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex_First(ticketIndex, companyId, orderByComparator);
    }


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
    public static TicketAttachments fetchByTicketAttachmentsByTicketIndex_First(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().fetchByTicketAttachmentsByTicketIndex_First(ticketIndex, companyId, orderByComparator);
    }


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
    public static TicketAttachments findByTicketAttachmentsByTicketIndex_Last(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex_Last(ticketIndex, companyId, orderByComparator);
    }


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
    public static TicketAttachments fetchByTicketAttachmentsByTicketIndex_Last(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().fetchByTicketAttachmentsByTicketIndex_Last(ticketIndex, companyId, orderByComparator);
    }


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
    public static TicketAttachments[] findByTicketAttachmentsByTicketIndex_PrevAndNext(long attachmentIndex, long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByTicketAttachmentsByTicketIndex_PrevAndNext(attachmentIndex, ticketIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the ticket attachmentses where ticketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     */
    public static void removeByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId)
    {
        getPersistence().removeByTicketAttachmentsByTicketIndex(ticketIndex, companyId);
    }


    /**
     * Returns the number of ticket attachmentses where ticketIndex = &#63; and companyId
     * = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @return the number of matching ticket attachmentses
     */
    public static int countByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId)
    {
        return getPersistence().countByTicketAttachmentsByTicketIndex(ticketIndex, companyId);
    }


    /**
     * Returns all the ticket attachmentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching ticket attachmentses
     */
    public static List<TicketAttachments> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<TicketAttachments> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<TicketAttachments> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<TicketAttachments> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketAttachments> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static TicketAttachments findByCompanyId_First(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    public static TicketAttachments fetchByCompanyId_First(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static TicketAttachments findByCompanyId_Last(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    public static TicketAttachments fetchByCompanyId_Last(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static TicketAttachments[] findByCompanyId_PrevAndNext(long attachmentIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(attachmentIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the ticket attachmentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of ticket attachmentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching ticket attachmentses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the ticket attachments in the entity cache if it is enabled.
     *
     * @param ticketAttachments the ticket attachments
     */
    public static void cacheResult(TicketAttachments ticketAttachments)
    {
        getPersistence().cacheResult(ticketAttachments);
    }


    /**
     * Caches the ticket attachmentses in the entity cache if it is enabled.
     *
     * @param ticketAttachmentses the ticket attachmentses
     */
    public static void cacheResult(List<TicketAttachments> ticketAttachmentses)
    {
        getPersistence().cacheResult(ticketAttachmentses);
    }


    /**
     * Creates a new ticket attachments with the primary key. Does not add the ticket
     * attachments to the database.
     *
     * @param attachmentIndex the primary key for the new ticket attachments
     * @return the new ticket attachments
     */
    public static TicketAttachments create(long attachmentIndex)
    {
        return getPersistence().create(attachmentIndex);
    }


    /**
     * Removes the ticket attachments with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments that was removed
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    public static TicketAttachments remove(long attachmentIndex) throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().remove(attachmentIndex);
    }


    public static TicketAttachments updateImpl(TicketAttachments ticketAttachments)
    {
        return getPersistence().updateImpl(ticketAttachments);
    }


    /**
     * Returns the ticket attachments with the primary key or throws a
     * <code>NoSuchTicketAttachmentsException</code> if it could not be found.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    public static TicketAttachments findByPrimaryKey(long attachmentIndex) throws com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException
    {
        return getPersistence().findByPrimaryKey(attachmentIndex);
    }


    /**
     * Returns the ticket attachments with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments, or <code>null</code> if a ticket attachments with
     *         the primary key could not be found
     */
    public static TicketAttachments fetchByPrimaryKey(long attachmentIndex)
    {
        return getPersistence().fetchByPrimaryKey(attachmentIndex);
    }


    /**
     * Returns all the ticket attachmentses.
     *
     * @return the ticket attachmentses
     */
    public static List<TicketAttachments> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<TicketAttachments> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<TicketAttachments> findAll(int start, int end, OrderByComparator<TicketAttachments> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<TicketAttachments> findAll(int start, int end, OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the ticket attachmentses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of ticket attachmentses.
     *
     * @return the number of ticket attachmentses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TicketAttachmentsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TicketAttachmentsPersistence, TicketAttachmentsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TicketAttachmentsPersistence.class);
        ServiceTracker<TicketAttachmentsPersistence, TicketAttachmentsPersistence> serviceTracker = new ServiceTracker<TicketAttachmentsPersistence, TicketAttachmentsPersistence>(
                bundle.getBundleContext(), TicketAttachmentsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}