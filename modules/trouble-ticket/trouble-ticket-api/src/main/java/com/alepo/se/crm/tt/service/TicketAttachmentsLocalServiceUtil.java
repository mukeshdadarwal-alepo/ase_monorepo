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
package com.alepo.se.crm.tt.service;

import com.alepo.se.crm.tt.model.TicketAttachments;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TicketAttachments. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.TicketAttachmentsLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TicketAttachmentsLocalService
 * @generated
 */
public class TicketAttachmentsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TicketAttachmentsLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the ticket attachments to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TicketAttachmentsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ticketAttachments the ticket attachments
     * @return the ticket attachments that was added
     */
    public static TicketAttachments addTicketAttachments(TicketAttachments ticketAttachments)
    {
        return getService().addTicketAttachments(ticketAttachments);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new ticket attachments with the primary key. Does not add the ticket
     * attachments to the database.
     *
     * @param attachmentIndex the primary key for the new ticket attachments
     * @return the new ticket attachments
     */
    public static TicketAttachments createTicketAttachments(long attachmentIndex)
    {
        return getService().createTicketAttachments(attachmentIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the ticket attachments with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TicketAttachmentsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments that was removed
     * @throws PortalException if a ticket attachments with the primary key could not be
     *             found
     */
    public static TicketAttachments deleteTicketAttachments(long attachmentIndex) throws PortalException
    {
        return getService().deleteTicketAttachments(attachmentIndex);
    }


    /**
     * Deletes the ticket attachments from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TicketAttachmentsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ticketAttachments the ticket attachments
     * @return the ticket attachments that was removed
     */
    public static TicketAttachments deleteTicketAttachments(TicketAttachments ticketAttachments)
    {
        return getService().deleteTicketAttachments(ticketAttachments);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.tt.model.impl.TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.tt.model.impl.TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static TicketAttachments fetchTicketAttachments(long attachmentIndex)
    {
        return getService().fetchTicketAttachments(attachmentIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the ticket attachments with the primary key.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments
     * @throws PortalException if a ticket attachments with the primary key could not be
     *             found
     */
    public static TicketAttachments getTicketAttachments(long attachmentIndex) throws PortalException
    {
        return getService().getTicketAttachments(attachmentIndex);
    }


    /**
     * Retrieves a list of TicketAttachments associated with a given ticket index.
     *
     * @param ticketIndex The index of the ticket for which attachments are to be
     *            retrieved.
     * @return A list of TicketAttachments corresponding to the specified ticket index.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    public static List<TicketAttachments> getTicketAttachmentsByTicketIndex(long ticketIndex) throws SystemException
    {
        return getService().getTicketAttachmentsByTicketIndex(ticketIndex);
    }


    /**
     * Returns a range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.tt.model.impl.TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of ticket attachmentses
     */
    public static List<TicketAttachments> getTicketAttachmentses(int start, int end)
    {
        return getService().getTicketAttachmentses(start, end);
    }


    /**
     * Returns the number of ticket attachmentses.
     *
     * @return the number of ticket attachmentses
     */
    public static int getTicketAttachmentsesCount()
    {
        return getService().getTicketAttachmentsesCount();
    }


    /**
     * Updates the ticket attachments in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TicketAttachmentsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ticketAttachments the ticket attachments
     * @return the ticket attachments that was updated
     */
    public static TicketAttachments updateTicketAttachments(TicketAttachments ticketAttachments)
    {
        return getService().updateTicketAttachments(ticketAttachments);
    }


    public static TicketAttachmentsLocalService getService()
    {
        return _service;
    }

    private static volatile TicketAttachmentsLocalService _service;
}