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
 * Provides a wrapper for {@link SubscriberRewardPointLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointLocalService
 * @generated
 */
public class SubscriberRewardPointLocalServiceWrapper implements ServiceWrapper<SubscriberRewardPointLocalService>, SubscriberRewardPointLocalService
{

    public SubscriberRewardPointLocalServiceWrapper(SubscriberRewardPointLocalService subscriberRewardPointLocalService)
    {
        _subscriberRewardPointLocalService = subscriberRewardPointLocalService;
    }


    /**
     * Adds reward points to a subscriber's account. This method creates a new
     * SubscriberRewardPoint entry with the provided points and associates it with the
     * given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param rewardPoint The number of reward points to add to the subscriber's account.
     * @return The newly created SubscriberRewardPoint object.
     * @throws SystemException If there is an issue creating the record in the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberRewardPointLocalService.addSubscriberRewardPoint(subscriberIndex, rewardPoint);
    }


    /**
     * Adds reward points to a subscriber's account with associated service options. This
     * method creates a new SubscriberRewardPoint entry with the provided points, links it
     * to the given subscriber index, and associates it with the specified service
     * options.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param rewardPoint The number of reward points to add.
     * @param serviceOptionsidx A list of service option identifiers that the reward
     *            points are associated with.
     * @return The newly created SubscriberRewardPoint object.
     * @throws SystemException If there is an issue creating the record in the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint,
            java.util.List<Long> serviceOptionsidx) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberRewardPointLocalService.addSubscriberRewardPoint(subscriberIndex, rewardPoint, serviceOptionsidx);
    }


    /**
     * Adds the subscriber reward point to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberRewardPoint the subscriber reward point
     * @return the subscriber reward point that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint addSubscriberRewardPoint(
            com.alepo.se.crm.subscriber.model.SubscriberRewardPoint subscriberRewardPoint)
    {
        return _subscriberRewardPointLocalService.addSubscriberRewardPoint(subscriberRewardPoint);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber reward point with the primary key. Does not add the
     * subscriber reward point to the database.
     *
     * @param rewardPointIndex the primary key for the new subscriber reward point
     * @return the new subscriber reward point
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint createSubscriberRewardPoint(long rewardPointIndex)
    {
        return _subscriberRewardPointLocalService.createSubscriberRewardPoint(rewardPointIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber reward point with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point that was removed
     * @throws PortalException if a subscriber reward point with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint deleteSubscriberRewardPoint(long rewardPointIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointLocalService.deleteSubscriberRewardPoint(rewardPointIndex);
    }


    /**
     * Deletes the subscriber reward point from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberRewardPoint the subscriber reward point
     * @return the subscriber reward point that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint deleteSubscriberRewardPoint(
            com.alepo.se.crm.subscriber.model.SubscriberRewardPoint subscriberRewardPoint)
    {
        return _subscriberRewardPointLocalService.deleteSubscriberRewardPoint(subscriberRewardPoint);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberRewardPointLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberRewardPointLocalService.dynamicQuery();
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
        return _subscriberRewardPointLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointModelImpl</code>.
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
        return _subscriberRewardPointLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointModelImpl</code>.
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
        return _subscriberRewardPointLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberRewardPointLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberRewardPointLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Expires a specific SubscriberRewardPoint entry. This method marks the reward points
     * as expired in the system, effectively removing their availability for redemption by
     * the subscriber.
     *
     * @param subscriberRewardPoint The SubscriberRewardPoint object to be expired.
     * @throws SystemException If there is an issue updating the record in the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public void expireSubscriberRewardPoint(com.alepo.se.crm.subscriber.model.SubscriberRewardPoint subscriberRewardPoint)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberRewardPointLocalService.expireSubscriberRewardPoint(subscriberRewardPoint);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint fetchSubscriberRewardPoint(long rewardPointIndex)
    {
        return _subscriberRewardPointLocalService.fetchSubscriberRewardPoint(rewardPointIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberRewardPointLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of active reward points for a given subscriber. This method
     * fetches all reward points that are currently active and not expired for the
     * subscriber.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of active SubscriberRewardPoint objects for the subscriber.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberRewardPoint> getActiveRewardPoints(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberRewardPointLocalService.getActiveRewardPoints(subscriberIndex);
    }


    /**
     * Retrieves a list of SubscriberRewardPoint entries that are set to expire on the
     * given date. This method is used to identify all reward points that need to be
     * expired from the system.
     *
     * @param currentDate The date to check for expiring reward points.
     * @return A list of SubscriberRewardPoint objects that are due to expire on the
     *         specified date.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberRewardPoint> getExpireRewardPoint(java.util.Date currentDate)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberRewardPointLocalService.getExpireRewardPoint(currentDate);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberRewardPointLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberRewardPointLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves the total reward points for a given subscriber index. This method queries
     * the database to find the sum of all active reward points associated with the
     * subscriber.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The total reward points associated with the subscriber index.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public long getRewardPoint(long subscriberIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberRewardPointLocalService.getRewardPoint(subscriberIndex);
    }


    /**
     * Returns the subscriber reward point with the primary key.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws PortalException if a subscriber reward point with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint getSubscriberRewardPoint(long rewardPointIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointLocalService.getSubscriberRewardPoint(rewardPointIndex);
    }


    /**
     * Returns a range of all the subscriber reward points.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of subscriber reward points
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberRewardPoint> getSubscriberRewardPoints(int start, int end)
    {
        return _subscriberRewardPointLocalService.getSubscriberRewardPoints(start, end);
    }


    /**
     * Returns the number of subscriber reward points.
     *
     * @return the number of subscriber reward points
     */
    @Override
    public int getSubscriberRewardPointsCount()
    {
        return _subscriberRewardPointLocalService.getSubscriberRewardPointsCount();
    }


    /**
     * Redeems a specified number of reward points for a subscriber. This method deducts
     * the given number of reward points from the subscriber's total points, provided that
     * the subscriber has enough points to redeem.
     *
     * @param subscriberIndex The unique identifier for the subscriber whose points are to
     *            be redeemed.
     * @param rewardPointToReedem The number of reward points to redeem.
     * @throws SystemException If there is an issue with the redemption process or data
     *             access. @AIGeneratedComment.
     */
    @Override
    public void redeemSubscriberPoint(long subscriberIndex, long rewardPointToReedem) throws com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberRewardPointLocalService.redeemSubscriberPoint(subscriberIndex, rewardPointToReedem);
    }


    /**
     * Updates the subscriber reward point in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberRewardPoint the subscriber reward point
     * @return the subscriber reward point that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPoint updateSubscriberRewardPoint(
            com.alepo.se.crm.subscriber.model.SubscriberRewardPoint subscriberRewardPoint)
    {
        return _subscriberRewardPointLocalService.updateSubscriberRewardPoint(subscriberRewardPoint);
    }


    @Override
    public SubscriberRewardPointLocalService getWrappedService()
    {
        return _subscriberRewardPointLocalService;
    }


    @Override
    public void setWrappedService(SubscriberRewardPointLocalService subscriberRewardPointLocalService)
    {
        _subscriberRewardPointLocalService = subscriberRewardPointLocalService;
    }

    private SubscriberRewardPointLocalService _subscriberRewardPointLocalService;
}