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
 * Provides a wrapper for {@link SubscriberNotificationPreferencesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferencesLocalService
 * @generated
 */
public class SubscriberNotificationPreferencesLocalServiceWrapper
        implements
            ServiceWrapper<SubscriberNotificationPreferencesLocalService>,
            SubscriberNotificationPreferencesLocalService
{

    public SubscriberNotificationPreferencesLocalServiceWrapper(
            SubscriberNotificationPreferencesLocalService subscriberNotificationPreferencesLocalService)
    {
        _subscriberNotificationPreferencesLocalService = subscriberNotificationPreferencesLocalService;
    }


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
    @Override
    public void addSubNotificationPreferences(String eventName, long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberNotificationPreferencesLocalService.addSubNotificationPreferences(eventName, subscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences addSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return _subscriberNotificationPreferencesLocalService.addSubscriberNotificationPreferences(subscriberNotificationPreferences);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberNotificationPreferencesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber notification preferences with the primary key. Does not
     * add the subscriber notification preferences to the database.
     *
     * @param subscriberNotificationPreferencesPK the primary key for the new subscriber
     *            notification preferences
     * @return the new subscriber notification preferences
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences createSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return _subscriberNotificationPreferencesLocalService.createSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberNotificationPreferencesLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences deleteSubNotificationPreferences(String eventName,
            long subscriberIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberNotificationPreferencesLocalService.deleteSubNotificationPreferences(eventName, subscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return _subscriberNotificationPreferencesLocalService.deleteSubscriberNotificationPreferences(subscriberNotificationPreferences);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences deleteSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberNotificationPreferencesLocalService.deleteSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberNotificationPreferencesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberNotificationPreferencesLocalService.dynamicQuery();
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
        return _subscriberNotificationPreferencesLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _subscriberNotificationPreferencesLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _subscriberNotificationPreferencesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberNotificationPreferencesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberNotificationPreferencesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences fetchSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return _subscriberNotificationPreferencesLocalService.fetchSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences> findByEventName(String eventName)
    {
        return _subscriberNotificationPreferencesLocalService.findByEventName(eventName);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName,
            long subscriberIndex)
    {
        return _subscriberNotificationPreferencesLocalService.findByEventNameAndSubscriberIndex(eventName, subscriberIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences> findBySubscriberIndex(long SubscriberIndex)
    {
        return _subscriberNotificationPreferencesLocalService.findBySubscriberIndex(SubscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberNotificationPreferencesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberNotificationPreferencesLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences getSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberNotificationPreferencesLocalService.getSubscriberNotificationPreferences(subscriberNotificationPreferencesPK);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences> getSubscriberNotificationPreferenceses(int start,
            int end)
    {
        return _subscriberNotificationPreferencesLocalService.getSubscriberNotificationPreferenceses(start, end);
    }


    /**
     * Returns the number of subscriber notification preferenceses.
     *
     * @return the number of subscriber notification preferenceses
     */
    @Override
    public int getSubscriberNotificationPreferencesesCount()
    {
        return _subscriberNotificationPreferencesLocalService.getSubscriberNotificationPreferencesesCount();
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences updateSubscriberNotificationPreferences(
            com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return _subscriberNotificationPreferencesLocalService.updateSubscriberNotificationPreferences(subscriberNotificationPreferences);
    }


    @Override
    public SubscriberNotificationPreferencesLocalService getWrappedService()
    {
        return _subscriberNotificationPreferencesLocalService;
    }


    @Override
    public void setWrappedService(SubscriberNotificationPreferencesLocalService subscriberNotificationPreferencesLocalService)
    {
        _subscriberNotificationPreferencesLocalService = subscriberNotificationPreferencesLocalService;
    }

    private SubscriberNotificationPreferencesLocalService _subscriberNotificationPreferencesLocalService;
}