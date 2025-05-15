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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for TroubleTickets. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface TroubleTicketsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketsLocalServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the trouble tickets local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * TroubleTicketsLocalServiceUtil} if injection and service tracking are not
     * available.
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
    @Indexable(type = IndexableType.REINDEX)
    public TroubleTickets addTroubleTickets(TroubleTickets troubleTickets) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new trouble tickets with the primary key. Does not add the trouble
     * tickets to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets
     * @return the new trouble tickets
     */
    @Transactional(enabled = false)
    public TroubleTickets createTroubleTickets(long troubleTicketIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public TroubleTickets deleteTroubleTickets(long troubleTicketIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public TroubleTickets deleteTroubleTickets(TroubleTickets troubleTickets);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public TroubleTickets fetchTroubleTickets(long troubleTicketIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves the history of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object for which history is to be
     *            retrieved.
     * @return The history of the specified trouble ticket. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public TroubleTicketsHistory getHistory(TroubleTickets troubleTicket);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Retrieves the count of open trouble tickets for a specific subscriber.
     *
     * @param subscriberIndex The index of the subscriber to query for open trouble
     *            tickets.
     * @return The number of open trouble tickets associated with the
     *         subscriber. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Integer getOpenTroubleTicketCountOfSubscriber(long subscriberIndex);


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Retrieves the total count of trouble tickets for a specific subscriber regardless
     * of status.
     *
     * @param subscriberIndex The index of the subscriber whose total ticket count is
     *            being queried.
     * @return The total count of trouble tickets for the subscriber. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Integer getTroubleTicketCount(long subscriberIndex);


    /**
     * Retrieves the count of trouble tickets for a specific subscriber filtered by
     * status.
     *
     * @param subscriberIndex The index of the subscriber whose tickets are being queried.
     * @param status The status filter for counting trouble tickets.
     * @return The count of trouble tickets matching the subscriber index and
     *         status. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Integer getTroubleTicketCount(long subscriberIndex, int status);


    /**
     * Returns the trouble tickets with the primary key.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets
     * @throws PortalException if a trouble tickets with the primary key could not be
     *             found
     * @throws SystemException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public TroubleTickets getTroubleTickets(long troubleTicketIndex) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<TroubleTickets> getTroubleTicketses(int start, int end);


    /**
     * Returns the number of trouble ticketses.
     *
     * @return the number of trouble ticketses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getTroubleTicketsesCount();


    /**
     * Updates the hierarchy type of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object with updated hierarchy type
     *            information.
     * @return The updated trouble ticket object reflecting the new hierarchy
     *         type. @AIGeneratedComment.
     */
    public TroubleTickets updateTicketHierarchyType(TroubleTickets troubleTicket);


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
    @Indexable(type = IndexableType.REINDEX)
    public TroubleTickets updateTroubleTickets(TroubleTickets troubleTickets) throws SystemException;
}