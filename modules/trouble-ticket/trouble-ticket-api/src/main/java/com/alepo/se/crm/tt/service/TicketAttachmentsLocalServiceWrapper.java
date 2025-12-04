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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link TicketAttachmentsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TicketAttachmentsLocalService
 * @generated
 */
public class TicketAttachmentsLocalServiceWrapper implements ServiceWrapper<TicketAttachmentsLocalService>, TicketAttachmentsLocalService
{

    public TicketAttachmentsLocalServiceWrapper(TicketAttachmentsLocalService ticketAttachmentsLocalService)
    {
        _ticketAttachmentsLocalService = ticketAttachmentsLocalService;
    }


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
    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments addTicketAttachments(com.alepo.se.crm.tt.model.TicketAttachments ticketAttachments)
    {
        return _ticketAttachmentsLocalService.addTicketAttachments(ticketAttachments);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ticketAttachmentsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new ticket attachments with the primary key. Does not add the ticket
     * attachments to the database.
     *
     * @param attachmentIndex the primary key for the new ticket attachments
     * @return the new ticket attachments
     */
    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments createTicketAttachments(long attachmentIndex)
    {
        return _ticketAttachmentsLocalService.createTicketAttachments(attachmentIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ticketAttachmentsLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments deleteTicketAttachments(long attachmentIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ticketAttachmentsLocalService.deleteTicketAttachments(attachmentIndex);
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
    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments deleteTicketAttachments(com.alepo.se.crm.tt.model.TicketAttachments ticketAttachments)
    {
        return _ticketAttachmentsLocalService.deleteTicketAttachments(ticketAttachments);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _ticketAttachmentsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _ticketAttachmentsLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _ticketAttachmentsLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _ticketAttachmentsLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _ticketAttachmentsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _ticketAttachmentsLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _ticketAttachmentsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments fetchTicketAttachments(long attachmentIndex)
    {
        return _ticketAttachmentsLocalService.fetchTicketAttachments(attachmentIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _ticketAttachmentsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _ticketAttachmentsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ticketAttachmentsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ticketAttachmentsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the ticket attachments with the primary key.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments
     * @throws PortalException if a ticket attachments with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments getTicketAttachments(long attachmentIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ticketAttachmentsLocalService.getTicketAttachments(attachmentIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TicketAttachments> getTicketAttachmentsByTicketIndex(long ticketIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ticketAttachmentsLocalService.getTicketAttachmentsByTicketIndex(ticketIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TicketAttachments> getTicketAttachmentses(int start, int end)
    {
        return _ticketAttachmentsLocalService.getTicketAttachmentses(start, end);
    }


    /**
     * Returns the number of ticket attachmentses.
     *
     * @return the number of ticket attachmentses
     */
    @Override
    public int getTicketAttachmentsesCount()
    {
        return _ticketAttachmentsLocalService.getTicketAttachmentsesCount();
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
    @Override
    public com.alepo.se.crm.tt.model.TicketAttachments updateTicketAttachments(com.alepo.se.crm.tt.model.TicketAttachments ticketAttachments)
    {
        return _ticketAttachmentsLocalService.updateTicketAttachments(ticketAttachments);
    }


    @Override
    public TicketAttachmentsLocalService getWrappedService()
    {
        return _ticketAttachmentsLocalService;
    }


    @Override
    public void setWrappedService(TicketAttachmentsLocalService ticketAttachmentsLocalService)
    {
        _ticketAttachmentsLocalService = ticketAttachmentsLocalService;
    }

    private TicketAttachmentsLocalService _ticketAttachmentsLocalService;
}