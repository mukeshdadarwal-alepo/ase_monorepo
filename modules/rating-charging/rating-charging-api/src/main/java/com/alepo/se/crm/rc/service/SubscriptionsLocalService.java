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
package com.alepo.se.crm.rc.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.Subscriptions;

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
 * Provides the local service interface for Subscriptions. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface SubscriptionsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.SubscriptionsLocalServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the subscriptions local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriptionsLocalServiceUtil} if injection and service tracking are not available.
     */
    /**
     * Adds the subscriptions to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptions the subscriptions
     * @return the subscriptions that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public Subscriptions addSubscriptions(Subscriptions subscriptions) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscriptions with the primary key. Does not add the subscriptions to
     * the database.
     *
     * @param subscriptionIndex the primary key for the new subscriptions
     * @return the new subscriptions
     */
    @Transactional(enabled = false)
    public Subscriptions createSubscriptions(long subscriptionIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the subscriptions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions that was removed
     * @throws PortalException if a subscriptions with the primary key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public Subscriptions deleteSubscriptions(long subscriptionIndex) throws PortalException;


    /**
     * Deletes the subscriptions from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptions the subscriptions
     * @return the subscriptions that was removed
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public Subscriptions deleteSubscriptions(Subscriptions subscriptions) throws SystemException;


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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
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
     * Fetches a subscription from the database using the provided Subscriptions object.
     * This method uses the details in the provided subscriptions object to query the
     * database and populate the object with additional details as retrieved.
     *
     * @param subscriptions The Subscriptions object to use for the database query.
     * @return The Subscriptions object populated with data from the database.
     * @throws SystemException If there is a system-level error during the database
     *             operation. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriptions fetchFromDatabase(Subscriptions subscriptions) throws SystemException;


    /**
     * Fetches a subscription using its unique identifier encapsulated within the provided
     * Subscriptions object. This method is used to retrieve a subscription record from
     * the system using the identifier that is already a part of the subscriptions object
     * passed to it.
     *
     * @param subscriptions The Subscriptions object containing the unique identifier.
     * @return The retrieved Subscriptions object with full details from the database.
     * @throws SystemException If there is a system-level failure.
     * @throws AlepoRollBackException If there is a failure that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriptions fetchSubscriptionByIdentifier(Subscriptions subscriptions) throws AlepoRollBackException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriptions fetchSubscriptions(long subscriptionIndex);


    /**
     * Retrieves a subscription based on the service identifier name and value. This
     * method searches for a subscription that matches the given service identifier name
     * and value pair.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @return The matching Subscriptions object, or null if no match is
     *         found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriptions fetchSubscriptionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws AlepoRollBackException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
     * Returns the subscriptions with the primary key.
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions
     * @throws PortalException if a subscriptions with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriptions getSubscriptions(long subscriptionIndex) throws PortalException;


    /**
     * Retrieves a subscription by the subscriber index. This method queries the database
     * for a subscription associated with the provided subscriber index. The subscriber
     * index is a unique identifier for the subscriber within the system.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return The Subscriptions object associated with the specified subscriber index, or
     *         null if not found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriptions getSubscriptionsBySubscriberIndex(String subscriberIndex);


    /**
     * Returns a range of all the subscriptionses.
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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @return the range of subscriptionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Subscriptions> getSubscriptionses(int start, int end);


    /**
     * Returns the number of subscriptionses.
     *
     * @return the number of subscriptionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscriptionsesCount();


    /**
     * Updates the subscriptions in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptions the subscriptions
     * @return the subscriptions that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public Subscriptions updateSubscriptions(Subscriptions subscriptions);


    /**
     * Updates the subscription details in the system. This method updates the record of a
     * subscription in the database. The merge parameter determines whether the update
     * should be a full replacement or a merge with existing data.
     *
     * @param subscriptions The Subscriptions object containing the updated details.
     * @param merge A boolean flag indicating if the update should be merged with the
     *            existing record.
     * @return The updated Subscriptions object.
     * @throws SystemException If there is a system-level error during the update process.
     * @throws AlepoRollBackException If the update cannot be completed and requires a
     *             transaction rollback. @AIGeneratedComment.
     */
    public Subscriptions updateSubscriptions(Subscriptions subscriptions, boolean merge) throws AlepoRollBackException, SystemException;
}