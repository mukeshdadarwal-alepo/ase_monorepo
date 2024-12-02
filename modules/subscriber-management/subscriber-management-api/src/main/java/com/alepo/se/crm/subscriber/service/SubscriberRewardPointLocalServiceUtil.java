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

import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for SubscriberRewardPoint. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberRewardPointLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointLocalService
 * @generated
 */
public class SubscriberRewardPointLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SubscriberRewardPointLocalServiceImpl</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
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
    public static SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint) throws SystemException
    {
        return getService().addSubscriberRewardPoint(subscriberIndex, rewardPoint);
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
    public static SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint, List<Long> serviceOptionsidx)
            throws SystemException
    {
        return getService().addSubscriberRewardPoint(subscriberIndex, rewardPoint, serviceOptionsidx);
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
    public static SubscriberRewardPoint addSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint)
    {
        return getService().addSubscriberRewardPoint(subscriberRewardPoint);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber reward point with the primary key. Does not add the
     * subscriber reward point to the database.
     *
     * @param rewardPointIndex the primary key for the new subscriber reward point
     * @return the new subscriber reward point
     */
    public static SubscriberRewardPoint createSubscriberRewardPoint(long rewardPointIndex)
    {
        return getService().createSubscriberRewardPoint(rewardPointIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static SubscriberRewardPoint deleteSubscriberRewardPoint(long rewardPointIndex) throws PortalException
    {
        return getService().deleteSubscriberRewardPoint(rewardPointIndex);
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
    public static SubscriberRewardPoint deleteSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint)
    {
        return getService().deleteSubscriberRewardPoint(subscriberRewardPoint);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointModelImpl</code>.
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


    /**
     * Expires a specific SubscriberRewardPoint entry. This method marks the reward points
     * as expired in the system, effectively removing their availability for redemption by
     * the subscriber.
     *
     * @param subscriberRewardPoint The SubscriberRewardPoint object to be expired.
     * @throws SystemException If there is an issue updating the record in the data
     *             source. @AIGeneratedComment.
     */
    public static void expireSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint) throws SystemException
    {
        getService().expireSubscriberRewardPoint(subscriberRewardPoint);
    }


    public static SubscriberRewardPoint fetchSubscriberRewardPoint(long rewardPointIndex)
    {
        return getService().fetchSubscriberRewardPoint(rewardPointIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static List<SubscriberRewardPoint> getActiveRewardPoints(long subscriberIndex) throws SystemException
    {
        return getService().getActiveRewardPoints(subscriberIndex);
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
    public static List<SubscriberRewardPoint> getExpireRewardPoint(java.util.Date currentDate) throws SystemException
    {
        return getService().getExpireRewardPoint(currentDate);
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
     * Retrieves the total reward points for a given subscriber index. This method queries
     * the database to find the sum of all active reward points associated with the
     * subscriber.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The total reward points associated with the subscriber index.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    public static long getRewardPoint(long subscriberIndex) throws SystemException
    {
        return getService().getRewardPoint(subscriberIndex);
    }


    /**
     * Returns the subscriber reward point with the primary key.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws PortalException if a subscriber reward point with the primary key could not
     *             be found
     */
    public static SubscriberRewardPoint getSubscriberRewardPoint(long rewardPointIndex) throws PortalException
    {
        return getService().getSubscriberRewardPoint(rewardPointIndex);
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
    public static List<SubscriberRewardPoint> getSubscriberRewardPoints(int start, int end)
    {
        return getService().getSubscriberRewardPoints(start, end);
    }


    /**
     * Returns the number of subscriber reward points.
     *
     * @return the number of subscriber reward points
     */
    public static int getSubscriberRewardPointsCount()
    {
        return getService().getSubscriberRewardPointsCount();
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
    public static void redeemSubscriberPoint(long subscriberIndex, long rewardPointToReedem) throws SystemException
    {
        getService().redeemSubscriberPoint(subscriberIndex, rewardPointToReedem);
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
    public static SubscriberRewardPoint updateSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint)
    {
        return getService().updateSubscriberRewardPoint(subscriberRewardPoint);
    }


    public static SubscriberRewardPointLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriberRewardPointLocalService _service;
}