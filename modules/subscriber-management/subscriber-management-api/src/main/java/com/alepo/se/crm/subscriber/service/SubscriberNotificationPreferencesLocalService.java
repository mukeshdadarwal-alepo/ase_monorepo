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
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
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
 * Provides the local service interface for SubscriberNotificationPreferences. Methods of
 * this service will not have security checks based on the propagated JAAS credentials
 * because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferencesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SubscriberNotificationPreferencesLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SubscriberNotificationPreferencesLocalServiceImpl</code> and rerun ServiceBuilder
     * to automatically copy the method declarations to this interface. Consume the
     * subscriber notification preferences local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriberNotificationPreferencesLocalServiceUtil} if injection and service
     * tracking are not available.
     */
    /**
     * Adds a subscription notification preference for a specific event and subscriber.
     * This method creates a new entry in the database linking the subscriber to the
     * event, enabling them to receive notifications when the event occurs.
     *
     * @param eventName The name of the event to subscribe to.
     * @param subscriberIndex The index of the subscriber who wants to receive
     *            notifications.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure. @AIGeneratedComment.
     */
    public void addSubNotificationPreferences(String eventName, long subscriberIndex) throws PortalException, SystemException;


    /**
     * Adds the subscriber notification preferences to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * SubscriberNotificationPreferencesLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberNotificationPreferences the subscriber notification preferences
     * @return the subscriber notification preferences that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberNotificationPreferences addSubscriberNotificationPreferences(
            SubscriberNotificationPreferences subscriberNotificationPreferences);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscriber notification preferences with the primary key. Does not
     * add the subscriber notification preferences to the database.
     *
     * @param subscriberNotificationPreferencesPK the primary key for the new subscriber
     *            notification preferences
     * @return the new subscriber notification preferences
     */
    @Transactional(enabled = false)
    public SubscriberNotificationPreferences createSubscriberNotificationPreferences(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes a subscription notification preference for a given event and subscriber
     * index. This removes the association between a subscriber and an event, effectively
     * stopping future notifications for that event.
     *
     * @param eventName The name of the event for which to delete the subscription.
     * @param subscriberIndex The index of the subscriber whose subscription is to be
     *            deleted.
     * @return The deleted SubscriberNotificationPreferences
     *         instance. @AIGeneratedComment.
     */
    public SubscriberNotificationPreferences deleteSubNotificationPreferences(String eventName, long subscriberIndex)
            throws PortalException, SystemException;


    /**
     * Deletes the subscriber notification preferences from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * SubscriberNotificationPreferencesLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberNotificationPreferences the subscriber notification preferences
     * @return the subscriber notification preferences that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(
            SubscriberNotificationPreferences subscriberNotificationPreferences);


    /**
     * Deletes the subscriber notification preferences with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * SubscriberNotificationPreferencesLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences that was removed
     * @throws PortalException if a subscriber notification preferences with the primary
     *             key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK) throws PortalException;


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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberNotificationPreferencesModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberNotificationPreferencesModelImpl</code>.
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
    public SubscriberNotificationPreferences fetchSubscriberNotificationPreferences(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK);


    /**
     * Retrieves a list of subscription notification preferences for a specific event
     * name. This method returns all subscriber indices that are subscribed to the given
     * event.
     *
     * @param eventName The name of the event for which to find subscription preferences.
     * @return A list of SubscriberNotificationPreferences associated with the given event
     *         name. @AIGeneratedComment.
     */
    public List<SubscriberNotificationPreferences> findByEventName(String eventName);


    /**
     * Finds the subscription notification preference for a specific event and subscriber
     * index. This method returns the particular subscription preference linking a
     * subscriber to an event, allowing for individual preference retrieval.
     *
     * @param eventName The name of the event linked to the subscription.
     * @param subscriberIndex The index of the subscriber for whom to find the
     *            subscription preference.
     * @return The SubscriberNotificationPreferences instance if found, otherwise
     *         null. @AIGeneratedComment.
     */
    public SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex);


    /**
     * Retrieves a list of subscription notification preferences for a specific subscriber
     * index. This method fetches all the events to which a subscriber is subscribed,
     * based on their index.
     *
     * @param SubscriberIndex The index of the subscriber for whom to find subscription
     *            preferences.
     * @return A list of SubscriberNotificationPreferences associated with the given
     *         subscriber index. @AIGeneratedComment.
     */
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long SubscriberIndex);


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
     * Returns the subscriber notification preferences with the primary key.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences
     * @throws PortalException if a subscriber notification preferences with the primary
     *             key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberNotificationPreferences getSubscriberNotificationPreferences(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK) throws PortalException;


    /**
     * Returns a range of all the subscriber notification preferenceses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of subscriber notification preferenceses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberNotificationPreferences> getSubscriberNotificationPreferenceses(int start, int end);


    /**
     * Returns the number of subscriber notification preferenceses.
     *
     * @return the number of subscriber notification preferenceses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscriberNotificationPreferencesesCount();


    /**
     * Updates the subscriber notification preferences in the database or adds it if it
     * does not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * SubscriberNotificationPreferencesLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberNotificationPreferences the subscriber notification preferences
     * @return the subscriber notification preferences that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberNotificationPreferences updateSubscriberNotificationPreferences(
            SubscriberNotificationPreferences subscriberNotificationPreferences);
}