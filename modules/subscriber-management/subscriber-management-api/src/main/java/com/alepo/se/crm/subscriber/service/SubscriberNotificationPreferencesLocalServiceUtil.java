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

import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for SubscriberNotificationPreferences. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberNotificationPreferencesLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferencesLocalService
 * @generated
 */
public class SubscriberNotificationPreferencesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SubscriberNotificationPreferencesLocalServiceImpl</code> and rerun ServiceBuilder
     * to regenerate this class.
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
    public static void addSubNotificationPreferences(String eventName, long subscriberIndex) throws PortalException, SystemException
    {
        getService().addSubNotificationPreferences(eventName, subscriberIndex);
    }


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
    public static SubscriberNotificationPreferences addSubscriberNotificationPreferences(
            SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return getService().addSubscriberNotificationPreferences(subscriberNotificationPreferences);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber notification preferences with the primary key. Does not
     * add the subscriber notification preferences to the database.
     *
     * @param subscriberNotificationPreferencesPK the primary key for the new subscriber
     *            notification preferences
     * @return the new subscriber notification preferences
     */
    public static SubscriberNotificationPreferences createSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return getService().createSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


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
    public static SubscriberNotificationPreferences deleteSubNotificationPreferences(String eventName, long subscriberIndex)
            throws PortalException, SystemException
    {
        return getService().deleteSubNotificationPreferences(eventName, subscriberIndex);
    }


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
    public static SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(
            SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return getService().deleteSubscriberNotificationPreferences(subscriberNotificationPreferences);
    }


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
    public static SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws PortalException
    {
        return getService().deleteSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberNotificationPreferencesModelImpl</code>.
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


    public static SubscriberNotificationPreferences fetchSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return getService().fetchSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
    }


    /**
     * Retrieves a list of subscription notification preferences for a specific event
     * name. This method returns all subscriber indices that are subscribed to the given
     * event.
     *
     * @param eventName The name of the event for which to find subscription preferences.
     * @return A list of SubscriberNotificationPreferences associated with the given event
     *         name. @AIGeneratedComment.
     */
    public static List<SubscriberNotificationPreferences> findByEventName(String eventName)
    {
        return getService().findByEventName(eventName);
    }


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
    public static SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex)
    {
        return getService().findByEventNameAndSubscriberIndex(eventName, subscriberIndex);
    }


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
    public static List<SubscriberNotificationPreferences> findBySubscriberIndex(long SubscriberIndex)
    {
        return getService().findBySubscriberIndex(SubscriberIndex);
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
     * Returns the subscriber notification preferences with the primary key.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences
     * @throws PortalException if a subscriber notification preferences with the primary
     *             key could not be found
     */
    public static SubscriberNotificationPreferences getSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws PortalException
    {
        return getService().getSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
    }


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
    public static List<SubscriberNotificationPreferences> getSubscriberNotificationPreferenceses(int start, int end)
    {
        return getService().getSubscriberNotificationPreferenceses(start, end);
    }


    /**
     * Returns the number of subscriber notification preferenceses.
     *
     * @return the number of subscriber notification preferenceses
     */
    public static int getSubscriberNotificationPreferencesesCount()
    {
        return getService().getSubscriberNotificationPreferencesesCount();
    }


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
    public static SubscriberNotificationPreferences updateSubscriberNotificationPreferences(
            SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return getService().updateSubscriberNotificationPreferences(subscriberNotificationPreferences);
    }


    public static SubscriberNotificationPreferencesLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriberNotificationPreferencesLocalService _service;
}