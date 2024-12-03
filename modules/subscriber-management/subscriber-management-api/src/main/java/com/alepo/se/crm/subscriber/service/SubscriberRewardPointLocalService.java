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
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;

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

import java.util.Date;
import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for SubscriberRewardPoint. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SubscriberRewardPointLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SubscriberRewardPointLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the
     * subscriber reward point local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriberRewardPointLocalServiceUtil} if injection and service tracking are not
     * available.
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
    public SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint) throws SystemException;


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
    public SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint, List<Long> serviceOptionsidx)
            throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberRewardPoint addSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscriber reward point with the primary key. Does not add the
     * subscriber reward point to the database.
     *
     * @param rewardPointIndex the primary key for the new subscriber reward point
     * @return the new subscriber reward point
     */
    @Transactional(enabled = false)
    public SubscriberRewardPoint createSubscriberRewardPoint(long rewardPointIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public SubscriberRewardPoint deleteSubscriberRewardPoint(long rewardPointIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public SubscriberRewardPoint deleteSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointModelImpl</code>.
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


    /**
     * Expires a specific SubscriberRewardPoint entry. This method marks the reward points
     * as expired in the system, effectively removing their availability for redemption by
     * the subscriber.
     *
     * @param subscriberRewardPoint The SubscriberRewardPoint object to be expired.
     * @throws SystemException If there is an issue updating the record in the data
     *             source. @AIGeneratedComment.
     */
    public void expireSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberRewardPoint fetchSubscriberRewardPoint(long rewardPointIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberRewardPoint> getActiveRewardPoints(long subscriberIndex) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberRewardPoint> getExpireRewardPoint(Date currentDate) throws SystemException;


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
     * Retrieves the total reward points for a given subscriber index. This method queries
     * the database to find the sum of all active reward points associated with the
     * subscriber.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The total reward points associated with the subscriber index.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long getRewardPoint(long subscriberIndex) throws SystemException;


    /**
     * Returns the subscriber reward point with the primary key.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws PortalException if a subscriber reward point with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberRewardPoint getSubscriberRewardPoint(long rewardPointIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberRewardPoint> getSubscriberRewardPoints(int start, int end);


    /**
     * Returns the number of subscriber reward points.
     *
     * @return the number of subscriber reward points
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscriberRewardPointsCount();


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
    public void redeemSubscriberPoint(long subscriberIndex, long rewardPointToReedem) throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberRewardPoint updateSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint);
}