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

import com.alepo.se.crm.tt.model.TroubleTickets;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TroubleTickets. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketsLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsLocalService
 * @generated
 */
public class TroubleTicketsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketsLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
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
    public static TroubleTickets addTroubleTickets(TroubleTickets troubleTickets) throws SystemException
    {
        return getService().addTroubleTickets(troubleTickets);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble tickets with the primary key. Does not add the trouble
     * tickets to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets
     * @return the new trouble tickets
     */
    public static TroubleTickets createTroubleTickets(long troubleTicketIndex)
    {
        return getService().createTroubleTickets(troubleTicketIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static TroubleTickets deleteTroubleTickets(long troubleTicketIndex) throws PortalException
    {
        return getService().deleteTroubleTickets(troubleTicketIndex);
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
    public static TroubleTickets deleteTroubleTickets(TroubleTickets troubleTickets)
    {
        return getService().deleteTroubleTickets(troubleTickets);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsModelImpl</code>.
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


    public static TroubleTickets fetchTroubleTickets(long troubleTicketIndex)
    {
        return getService().fetchTroubleTickets(troubleTicketIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves the history of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object for which history is to be
     *            retrieved.
     * @return The history of the specified trouble ticket. @AIGeneratedComment.
     */
    public static com.alepo.se.crm.tt.model.TroubleTicketsHistory getHistory(TroubleTickets troubleTicket)
    {
        return getService().getHistory(troubleTicket);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves the count of open trouble tickets for a specific subscriber.
     *
     * @param subscriberIndex The index of the subscriber to query for open trouble
     *            tickets.
     * @return The number of open trouble tickets associated with the
     *         subscriber. @AIGeneratedComment.
     */
    public static Integer getOpenTroubleTicketCountOfSubscriber(long subscriberIndex)
    {
        return getService().getOpenTroubleTicketCountOfSubscriber(subscriberIndex);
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
     * Retrieves the total count of trouble tickets for a specific subscriber regardless
     * of status.
     *
     * @param subscriberIndex The index of the subscriber whose total ticket count is
     *            being queried.
     * @return The total count of trouble tickets for the subscriber. @AIGeneratedComment.
     */
    public static Integer getTroubleTicketCount(long subscriberIndex)
    {
        return getService().getTroubleTicketCount(subscriberIndex);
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
    public static Integer getTroubleTicketCount(long subscriberIndex, int status)
    {
        return getService().getTroubleTicketCount(subscriberIndex, status);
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
    public static TroubleTickets getTroubleTickets(long troubleTicketIndex) throws PortalException, SystemException
    {
        return getService().getTroubleTickets(troubleTicketIndex);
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
    public static List<TroubleTickets> getTroubleTicketses(int start, int end)
    {
        return getService().getTroubleTicketses(start, end);
    }


    /**
     * Returns the number of trouble ticketses.
     *
     * @return the number of trouble ticketses
     */
    public static int getTroubleTicketsesCount()
    {
        return getService().getTroubleTicketsesCount();
    }


    /**
     * Updates the hierarchy type of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object with updated hierarchy type
     *            information.
     * @return The updated trouble ticket object reflecting the new hierarchy
     *         type. @AIGeneratedComment.
     */
    public static TroubleTickets updateTicketHierarchyType(TroubleTickets troubleTicket)
    {
        return getService().updateTicketHierarchyType(troubleTicket);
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
    public static TroubleTickets updateTroubleTickets(TroubleTickets troubleTickets) throws SystemException
    {
        return getService().updateTroubleTickets(troubleTickets);
    }


    public static TroubleTicketsLocalService getService()
    {
        return _service;
    }

    private static volatile TroubleTicketsLocalService _service;
}