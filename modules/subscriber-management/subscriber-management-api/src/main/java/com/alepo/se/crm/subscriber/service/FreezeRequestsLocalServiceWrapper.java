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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link FreezeRequestsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequestsLocalService
 * @generated
 */
public class FreezeRequestsLocalServiceWrapper implements FreezeRequestsLocalService, ServiceWrapper<FreezeRequestsLocalService>
{

    public FreezeRequestsLocalServiceWrapper(FreezeRequestsLocalService freezeRequestsLocalService)
    {
        _freezeRequestsLocalService = freezeRequestsLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests addFreezeRequests(com.alepo.se.crm.subscriber.model.FreezeRequests freezeRequests)
    {
        return _freezeRequestsLocalService.addFreezeRequests(freezeRequests);
    }


    /**
     * Creates a new freeze requests with the primary key. Does not add the freeze
     * requests to the database.
     *
     * @param freezeRequestIndex the primary key for the new freeze requests
     * @return the new freeze requests
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests createFreezeRequests(long freezeRequestIndex)
    {
        return _freezeRequestsLocalService.createFreezeRequests(freezeRequestIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeRequestsLocalService.createPersistedModel(primaryKeyObj);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests deleteFreezeRequests(com.alepo.se.crm.subscriber.model.FreezeRequests freezeRequests)
    {
        return _freezeRequestsLocalService.deleteFreezeRequests(freezeRequests);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests deleteFreezeRequests(long freezeRequestIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeRequestsLocalService.deleteFreezeRequests(freezeRequestIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeRequestsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _freezeRequestsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _freezeRequestsLocalService.dynamicQuery();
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
        return _freezeRequestsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl</code>.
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
        return _freezeRequestsLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _freezeRequestsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _freezeRequestsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _freezeRequestsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests fetchFreezeRequests(long freezeRequestIndex)
    {
        return _freezeRequestsLocalService.fetchFreezeRequests(freezeRequestIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _freezeRequestsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the freeze requests with the primary key.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests
     * @throws PortalException if a freeze requests with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests getFreezeRequests(long freezeRequestIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeRequestsLocalService.getFreezeRequests(freezeRequestIndex);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.FreezeRequests> getFreezeRequestses(int start, int end)
    {
        return _freezeRequestsLocalService.getFreezeRequestses(start, end);
    }


    /**
     * Returns the number of freeze requestses.
     *
     * @return the number of freeze requestses
     */
    @Override
    public int getFreezeRequestsesCount()
    {
        return _freezeRequestsLocalService.getFreezeRequestsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _freezeRequestsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _freezeRequestsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeRequestsLocalService.getPersistedModel(primaryKeyObj);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.FreezeRequests> getSubscriberCurrentYearActiveFreezeRequests(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _freezeRequestsLocalService.getSubscriberCurrentYearActiveFreezeRequests(subscriberIndex);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.FreezeRequests> getSubscriberCurrentYearPendingFreezeRequests(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _freezeRequestsLocalService.getSubscriberCurrentYearPendingFreezeRequests(subscriberIndex);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _freezeRequestsLocalService.getSubscriberCurrentYearUnFreezeRequests(subscriberIndex);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex,
            int maxLimit) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _freezeRequestsLocalService.getSubscriberCurrentYearUnFreezeRequests(subscriberIndex, maxLimit);
    }


    /**
     * Reverts the effects of a previously executed freeze request.
     *
     * @param freezeRequests The freeze request object to be rolled back.
     * @return The updated freeze request object reflecting the
     *         rollback. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests rollBackFreezeRequests(com.alepo.se.crm.subscriber.model.FreezeRequests freezeRequests)
    {
        return _freezeRequestsLocalService.rollBackFreezeRequests(freezeRequests);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests updateFreezeRequests(com.alepo.se.crm.subscriber.model.FreezeRequests freezeRequests)
    {
        return _freezeRequestsLocalService.updateFreezeRequests(freezeRequests);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.FreezeRequests updateFreezeRequestStatus(long freezeRequestIndex, long responseCode,
            String responseMessage) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _freezeRequestsLocalService.updateFreezeRequestStatus(freezeRequestIndex, responseCode, responseMessage);
    }


    @Override
    public FreezeRequestsLocalService getWrappedService()
    {
        return _freezeRequestsLocalService;
    }


    @Override
    public void setWrappedService(FreezeRequestsLocalService freezeRequestsLocalService)
    {
        _freezeRequestsLocalService = freezeRequestsLocalService;
    }

    private FreezeRequestsLocalService _freezeRequestsLocalService;
}