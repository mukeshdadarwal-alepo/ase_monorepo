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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException;
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber notification preferences service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferencesUtil
 * @generated
 */
@ProviderType
public interface SubscriberNotificationPreferencesPersistence extends BasePersistence<SubscriberNotificationPreferences>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberNotificationPreferencesUtil} to access the subscriber notification
     * preferences persistence. Modify <code>service.xml</code> and rerun ServiceBuilder
     * to regenerate this interface.
     */
    /**
     * Returns the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberNotificationPreferencesException</code> if it could not be
     * found.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferences, or <code>null</code> if a
     *         matching subscriber notification preferences could not be found
     */
    public SubscriberNotificationPreferences fetchByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId);


    /**
     * Returns the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber notification preferences, or <code>null</code> if a
     *         matching subscriber notification preferences could not be found
     */
    public SubscriberNotificationPreferences fetchByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; from the database.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber notification preferences that was removed
     */
    public SubscriberNotificationPreferences removeByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the number of subscriber notification preferenceses where eventName = &#63;
     * and subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public int countByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId);


    /**
     * Returns all the subscriber notification preferenceses where eventName = &#63; and
     * companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId);


    /**
     * Returns a range of all the subscriber notification preferenceses where eventName =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * eventName = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * eventName = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findByEventName_First(String eventName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences, or
     *         <code>null</code> if a matching subscriber notification preferences could
     *         not be found
     */
    public SubscriberNotificationPreferences fetchByEventName_First(String eventName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findByEventName_Last(String eventName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences, or <code>null</code>
     *         if a matching subscriber notification preferences could not be found
     */
    public SubscriberNotificationPreferences fetchByEventName_Last(String eventName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns the subscriber notification preferenceses before and after the current
     * subscriber notification preferences in the ordered set where eventName = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the current
     *            subscriber notification preferences
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    public SubscriberNotificationPreferences[] findByEventName_PrevAndNext(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK,
            String eventName, long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Removes all the subscriber notification preferenceses where eventName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param eventName the event name
     * @param companyId the company ID
     */
    public void removeByEventName(String eventName, long companyId);


    /**
     * Returns the number of subscriber notification preferenceses where eventName = &#63;
     * and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public int countByEventName(String eventName, long companyId);


    /**
     * Returns all the subscriber notification preferenceses where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns a range of all the subscriber notification preferenceses where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences, or
     *         <code>null</code> if a matching subscriber notification preferences could
     *         not be found
     */
    public SubscriberNotificationPreferences fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences, or <code>null</code>
     *         if a matching subscriber notification preferences could not be found
     */
    public SubscriberNotificationPreferences fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns the subscriber notification preferenceses before and after the current
     * subscriber notification preferences in the ordered set where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the current
     *            subscriber notification preferences
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    public SubscriberNotificationPreferences[] findBySubscriberIndex_PrevAndNext(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Removes all the subscriber notification preferenceses where subscriberIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the number of subscriber notification preferenceses where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the subscriber notification preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber notification preferenceses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences, or
     *         <code>null</code> if a matching subscriber notification preferences could
     *         not be found
     */
    public SubscriberNotificationPreferences fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    public SubscriberNotificationPreferences findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences, or <code>null</code>
     *         if a matching subscriber notification preferences could not be found
     */
    public SubscriberNotificationPreferences fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns the subscriber notification preferenceses before and after the current
     * subscriber notification preferences in the ordered set where companyId = &#63;.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the current
     *            subscriber notification preferences
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    public SubscriberNotificationPreferences[] findByCompanyId_PrevAndNext(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Removes all the subscriber notification preferenceses where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber notification preferenceses where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber notification preferences in the entity cache if it is
     * enabled.
     *
     * @param subscriberNotificationPreferences the subscriber notification preferences
     */
    public void cacheResult(SubscriberNotificationPreferences subscriberNotificationPreferences);


    /**
     * Caches the subscriber notification preferenceses in the entity cache if it is
     * enabled.
     *
     * @param subscriberNotificationPreferenceses the subscriber notification
     *            preferenceses
     */
    public void cacheResult(java.util.List<SubscriberNotificationPreferences> subscriberNotificationPreferenceses);


    /**
     * Creates a new subscriber notification preferences with the primary key. Does not
     * add the subscriber notification preferences to the database.
     *
     * @param subscriberNotificationPreferencesPK the primary key for the new subscriber
     *            notification preferences
     * @return the new subscriber notification preferences
     */
    public SubscriberNotificationPreferences create(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK);


    /**
     * Removes the subscriber notification preferences with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences that was removed
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    public SubscriberNotificationPreferences remove(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws NoSuchSubscriberNotificationPreferencesException;


    public SubscriberNotificationPreferences updateImpl(SubscriberNotificationPreferences subscriberNotificationPreferences);


    /**
     * Returns the subscriber notification preferences with the primary key or throws a
     * <code>NoSuchSubscriberNotificationPreferencesException</code> if it could not be
     * found.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    public SubscriberNotificationPreferences findByPrimaryKey(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws NoSuchSubscriberNotificationPreferencesException;


    /**
     * Returns the subscriber notification preferences with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences, or <code>null</code> if a
     *         subscriber notification preferences with the primary key could not be found
     */
    public SubscriberNotificationPreferences fetchByPrimaryKey(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK);


    /**
     * Returns all the subscriber notification preferenceses.
     *
     * @return the subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findAll();


    /**
     * Returns a range of all the subscriber notification preferenceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber notification preferenceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber notification preferenceses
     */
    public java.util.List<SubscriberNotificationPreferences> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber notification preferenceses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber notification preferenceses.
     *
     * @return the number of subscriber notification preferenceses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}