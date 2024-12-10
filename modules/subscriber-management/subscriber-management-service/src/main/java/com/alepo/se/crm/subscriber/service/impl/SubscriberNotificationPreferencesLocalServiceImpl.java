package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException;
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;
import com.alepo.se.crm.subscriber.service.base.SubscriberNotificationPreferencesLocalServiceBaseImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The SubscriberNotificationPreferencesLocalServiceImpl class provides the implementation
 * for the local service that manages subscriber notification preferences. It handles the
 * business logic for adding, deleting, and querying subscription preferences. This class
 * extends the base implementation to provide service-specific methods.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences", service = AopService.class)
public class SubscriberNotificationPreferencesLocalServiceImpl extends SubscriberNotificationPreferencesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use <code>com.alepo.se.crm.subscriber.service.
     * SubscriberNotificationPreferencesLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.
     * SubscriberNotificationPreferencesLocalServiceUtil</code>.
     */

    /**
     * Finds the subscription notification preference for a specific event and subscriber
     * index. This method returns the particular subscription preference linking a
     * subscriber to an event, allowing for individual preference retrieval.
     *
     * @param eventName The name of the event linked to the subscription.
     * @param subscriberIndex The index of the subscriber for whom to find the
     *            subscription preference.
     * @return The SubscriberNotificationPreferences instance if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex)
    {
        try
        {
            return this.subscriberNotificationPreferencesPersistence.findByEventNameAndSubscriberIndex(eventName, subscriberIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSubscriberNotificationPreferencesException | SystemException e)
        {
            return null;
        }
    }


    /**
     * Retrieves a list of subscription notification preferences for a specific event
     * name. This method returns all subscriber indices that are subscribed to the given
     * event.
     *
     * @param eventName The name of the event for which to find subscription preferences.
     * @return A list of SubscriberNotificationPreferences associated with the given event
     *         name.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberNotificationPreferences> findByEventName(String eventName)
    {
        try
        {
            return this.subscriberNotificationPreferencesPersistence.findByEventName(eventName, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Retrieves a list of subscription notification preferences for a specific subscriber
     * index. This method fetches all the events to which a subscriber is subscribed,
     * based on their index.
     *
     * @param SubscriberIndex The index of the subscriber for whom to find subscription
     *            preferences.
     * @return A list of SubscriberNotificationPreferences associated with the given
     *         subscriber index.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long SubscriberIndex)
    {
        try
        {
            return this.subscriberNotificationPreferencesPersistence.findBySubscriberIndex(SubscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Deletes a subscription notification preference for a given event and subscriber
     * index. This removes the association between a subscriber and an event, effectively
     * stopping future notifications for that event.
     *
     * @param eventName The name of the event for which to delete the subscription.
     * @param subscriberIndex The index of the subscriber whose subscription is to be
     *            deleted.
     * @return The deleted SubscriberNotificationPreferences instance.
     *
     * @AIGeneratedComment.
     */
    public SubscriberNotificationPreferences deleteSubNotificationPreferences(String eventName, long subscriberIndex)
            throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesPK primaryKey = new SubscriberNotificationPreferencesPK(eventName, subscriberIndex);
        return this.subscriberNotificationPreferencesLocalService.deleteSubscriberNotificationPreferences(primaryKey);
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
     * @throws PortalException If there is a portal-level failure.
     *
     * @AIGeneratedComment.
     */
    public void addSubNotificationPreferences(String eventName, long subscriberIndex) throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesPK primaryKey = new SubscriberNotificationPreferencesPK(eventName, subscriberIndex);
        SubscriberNotificationPreferences subPrefes = subscriberNotificationPreferencesLocalService
                .createSubscriberNotificationPreferences(primaryKey);
        subPrefes.setSubscriberIndex(subscriberIndex);
        subPrefes.setEventName(eventName);
        this.subscriberNotificationPreferencesLocalService.addSubscriberNotificationPreferences(subPrefes);
    }
}
