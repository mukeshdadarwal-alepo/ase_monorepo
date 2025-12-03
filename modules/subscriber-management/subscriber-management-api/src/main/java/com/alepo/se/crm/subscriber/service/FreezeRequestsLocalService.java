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
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.exception.*;
import com.alepo.se.crm.subscriber.model.FreezeRequests;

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
 * Provides the local service interface for FreezeRequests. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequestsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface FreezeRequestsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.FreezeRequestsLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the freeze requests local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * FreezeRequestsLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the freeze requests to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequests the freeze requests
     * @return the freeze requests that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public FreezeRequests addFreezeRequests(FreezeRequests freezeRequests);


    /**
     * Creates a new freeze requests with the primary key. Does not add the freeze
     * requests to the database.
     *
     * @param freezeRequestIndex the primary key for the new freeze requests
     * @return the new freeze requests
     */
    @Transactional(enabled = false)
    public FreezeRequests createFreezeRequests(long freezeRequestIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Deletes the freeze requests from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequests the freeze requests
     * @return the freeze requests that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public FreezeRequests deleteFreezeRequests(FreezeRequests freezeRequests);


    /**
     * Deletes the freeze requests with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests that was removed
     * @throws PortalException if a freeze requests with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public FreezeRequests deleteFreezeRequests(long freezeRequestIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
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
    public FreezeRequests fetchFreezeRequests(long freezeRequestIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the freeze requests with the primary key.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests
     * @throws PortalException if a freeze requests with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public FreezeRequests getFreezeRequests(long freezeRequestIndex) throws PortalException;


    /**
     * Returns a range of all the freeze requestses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of freeze requestses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<FreezeRequests> getFreezeRequestses(int start, int end);


    /**
     * Returns the number of freeze requestses.
     *
     * @return the number of freeze requestses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getFreezeRequestsesCount();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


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
     * Obtains a list of active freeze requests for a subscriber that were initiated in
     * the current year. This method is used to track and manage ongoing freeze requests
     * that have not yet been resolved or closed.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @return A list of active FreezeRequests objects from the current year.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<FreezeRequests> getSubscriberCurrentYearActiveFreezeRequests(Long subscriberIndex) throws SystemException;


    /**
     * Retrieves a list of pending freeze requests for a subscriber made within the
     * current year. This method is essential for identifying requests that have been
     * initiated but not yet processed, allowing for follow-up actions to be taken.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @return A list of pending FreezeRequests objects from the current year.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<FreezeRequests> getSubscriberCurrentYearPendingFreezeRequests(Long subscriberIndex) throws SystemException;


    /**
     * Retrieves all unfreeze requests made by a subscriber in the current year. This
     * method does not impose any limit on the number of requests returned and is used
     * when all current year unfreeze requests need to be considered.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @return A list of all FreezeRequests objects made in the current year.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex) throws SystemException;


    /**
     * Fetches a list of unfreeze requests for a subscriber made within the current year,
     * limited to a specified maximum count. This method is used to ensure that the number
     * of unfreeze requests does not exceed a predefined threshold.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @param maxLimit The maximum number of unfreeze requests to retrieve.
     * @return A list of FreezeRequests objects up to the specified maxLimit.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex, int maxLimit) throws SystemException;


    /**
     * Reverts the effects of a previously executed freeze request.
     *
     * @param freezeRequests The freeze request object to be rolled back.
     * @return The updated freeze request object reflecting the
     *         rollback. @AIGeneratedComment.
     */
    public FreezeRequests rollBackFreezeRequests(FreezeRequests freezeRequests);


    /**
     * Updates the freeze requests in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeRequests the freeze requests
     * @return the freeze requests that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public FreezeRequests updateFreezeRequests(FreezeRequests freezeRequests);


    /**
     * Updates the status of a specific freeze request based on the provided response code
     * and message. This method is typically called after receiving a response from an
     * external service or process that determines the outcome of the freeze request.
     *
     * @param freezeRequestIndex The unique identifier of the freeze request to be
     *            updated.
     * @param responseCode The code indicating the result of the freeze request
     *            processing.
     * @param responseMessage A human-readable message providing additional information
     *            about the response.
     * @return The updated FreezeRequests object reflecting the new
     *         status. @AIGeneratedComment.
     */
    public FreezeRequests updateFreezeRequestStatus(long freezeRequestIndex, long responseCode, String responseMessage)
            throws PortalException, SystemException;
}