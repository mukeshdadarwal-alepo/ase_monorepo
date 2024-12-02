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
 * Provides a wrapper for {@link TroubleTicketsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsLocalService
 * @generated
 */
public class TroubleTicketsLocalServiceWrapper implements ServiceWrapper<TroubleTicketsLocalService>, TroubleTicketsLocalService
{

    public TroubleTicketsLocalServiceWrapper(TroubleTicketsLocalService troubleTicketsLocalService)
    {
        _troubleTicketsLocalService = troubleTicketsLocalService;
    }


    /**
     * Adds the trouble tickets to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTickets the trouble tickets
     * @return the trouble tickets that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets addTroubleTickets(com.alepo.se.crm.tt.model.TroubleTickets troubleTickets)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketsLocalService.addTroubleTickets(troubleTickets);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble tickets with the primary key. Does not add the trouble
     * tickets to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets
     * @return the new trouble tickets
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets createTroubleTickets(long troubleTicketIndex)
    {
        return _troubleTicketsLocalService.createTroubleTickets(troubleTicketIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trouble tickets with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets that was removed
     * @throws PortalException if a trouble tickets with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets deleteTroubleTickets(long troubleTicketIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsLocalService.deleteTroubleTickets(troubleTicketIndex);
    }


    /**
     * Deletes the trouble tickets from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTickets the trouble tickets
     * @return the trouble tickets that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets deleteTroubleTickets(com.alepo.se.crm.tt.model.TroubleTickets troubleTickets)
    {
        return _troubleTicketsLocalService.deleteTroubleTickets(troubleTickets);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _troubleTicketsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _troubleTicketsLocalService.dynamicQuery();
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
        return _troubleTicketsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsModelImpl</code>.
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
        return _troubleTicketsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsModelImpl</code>.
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
        return _troubleTicketsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _troubleTicketsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _troubleTicketsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets fetchTroubleTickets(long troubleTicketIndex)
    {
        return _troubleTicketsLocalService.fetchTroubleTickets(troubleTicketIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _troubleTicketsLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves the history of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object for which history is to be
     *            retrieved.
     * @return The history of the specified trouble ticket. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory getHistory(com.alepo.se.crm.tt.model.TroubleTickets troubleTicket)
    {
        return _troubleTicketsLocalService.getHistory(troubleTicket);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _troubleTicketsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves the count of open trouble tickets for a specific subscriber.
     *
     * @param subscriberIndex The index of the subscriber to query for open trouble
     *            tickets.
     * @return The number of open trouble tickets associated with the
     *         subscriber. @AIGeneratedComment.
     */
    @Override
    public Integer getOpenTroubleTicketCountOfSubscriber(long subscriberIndex)
    {
        return _troubleTicketsLocalService.getOpenTroubleTicketCountOfSubscriber(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _troubleTicketsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves the total count of trouble tickets for a specific subscriber regardless
     * of status.
     *
     * @param subscriberIndex The index of the subscriber whose total ticket count is
     *            being queried.
     * @return The total count of trouble tickets for the subscriber. @AIGeneratedComment.
     */
    @Override
    public Integer getTroubleTicketCount(long subscriberIndex)
    {
        return _troubleTicketsLocalService.getTroubleTicketCount(subscriberIndex);
    }


    /**
     * Retrieves the count of trouble tickets for a specific subscriber filtered by
     * status.
     *
     * @param subscriberIndex The index of the subscriber whose tickets are being queried.
     * @param status The status filter for counting trouble tickets.
     * @return The count of trouble tickets matching the subscriber index and
     *         status. @AIGeneratedComment.
     */
    @Override
    public Integer getTroubleTicketCount(long subscriberIndex, int status)
    {
        return _troubleTicketsLocalService.getTroubleTicketCount(subscriberIndex, status);
    }


    /**
     * Returns the trouble tickets with the primary key.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets
     * @throws PortalException if a trouble tickets with the primary key could not be
     *             found
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets getTroubleTickets(long troubleTicketIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketsLocalService.getTroubleTickets(troubleTicketIndex);
    }


    /**
     * Returns a range of all the trouble ticketses.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of trouble ticketses
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTickets> getTroubleTicketses(int start, int end)
    {
        return _troubleTicketsLocalService.getTroubleTicketses(start, end);
    }


    /**
     * Returns the number of trouble ticketses.
     *
     * @return the number of trouble ticketses
     */
    @Override
    public int getTroubleTicketsesCount()
    {
        return _troubleTicketsLocalService.getTroubleTicketsesCount();
    }


    /**
     * Updates the hierarchy type of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object with updated hierarchy type
     *            information.
     * @return The updated trouble ticket object reflecting the new hierarchy
     *         type. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets updateTicketHierarchyType(com.alepo.se.crm.tt.model.TroubleTickets troubleTicket)
    {
        return _troubleTicketsLocalService.updateTicketHierarchyType(troubleTicket);
    }


    /**
     * Updates the trouble tickets in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTickets the trouble tickets
     * @return the trouble tickets that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTickets updateTroubleTickets(com.alepo.se.crm.tt.model.TroubleTickets troubleTickets)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketsLocalService.updateTroubleTickets(troubleTickets);
    }


    @Override
    public TroubleTicketsLocalService getWrappedService()
    {
        return _troubleTicketsLocalService;
    }


    @Override
    public void setWrappedService(TroubleTicketsLocalService troubleTicketsLocalService)
    {
        _troubleTicketsLocalService = troubleTicketsLocalService;
    }

    private TroubleTicketsLocalService _troubleTicketsLocalService;
}