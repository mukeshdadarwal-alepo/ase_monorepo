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

import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the subscriber notification preferences service. This
 * utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberNotificationPreferencesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferencesPersistence
 * @generated
 */
public class SubscriberNotificationPreferencesUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        getPersistence().clearCache(subscriberNotificationPreferences);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, SubscriberNotificationPreferences> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberNotificationPreferences> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberNotificationPreferences> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberNotificationPreferences> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberNotificationPreferences update(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return getPersistence().update(subscriberNotificationPreferences);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberNotificationPreferences update(SubscriberNotificationPreferences subscriberNotificationPreferences,
            ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberNotificationPreferences, serviceContext);
    }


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
    public static SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByEventNameAndSubscriberIndex(eventName, subscriberIndex, companyId);
    }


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
    public static SubscriberNotificationPreferences fetchByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
    {
        return getPersistence().fetchByEventNameAndSubscriberIndex(eventName, subscriberIndex, companyId);
    }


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
    public static SubscriberNotificationPreferences fetchByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByEventNameAndSubscriberIndex(eventName, subscriberIndex, companyId, useFinderCache);
    }


    /**
     * Removes the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; from the database.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber notification preferences that was removed
     */
    public static SubscriberNotificationPreferences removeByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().removeByEventNameAndSubscriberIndex(eventName, subscriberIndex, companyId);
    }


    /**
     * Returns the number of subscriber notification preferenceses where eventName = &#63;
     * and subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public static int countByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
    {
        return getPersistence().countByEventNameAndSubscriberIndex(eventName, subscriberIndex, companyId);
    }


    /**
     * Returns all the subscriber notification preferenceses where eventName = &#63; and
     * companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    public static List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId)
    {
        return getPersistence().findByEventName(eventName, companyId);
    }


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
    public static List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end)
    {
        return getPersistence().findByEventName(eventName, companyId, start, end);
    }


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
    public static List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().findByEventName(eventName, companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEventName(eventName, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriberNotificationPreferences findByEventName_First(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByEventName_First(eventName, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences fetchByEventName_First(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().fetchByEventName_First(eventName, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences findByEventName_Last(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByEventName_Last(eventName, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences fetchByEventName_Last(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().fetchByEventName_Last(eventName, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences[] findByEventName_PrevAndNext(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK, String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByEventName_PrevAndNext(subscriberNotificationPreferencesPK, eventName, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber notification preferenceses where eventName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param eventName the event name
     * @param companyId the company ID
     */
    public static void removeByEventName(String eventName, long companyId)
    {
        getPersistence().removeByEventName(eventName, companyId);
    }


    /**
     * Returns the number of subscriber notification preferenceses where eventName = &#63;
     * and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public static int countByEventName(String eventName, long companyId)
    {
        return getPersistence().countByEventName(eventName, companyId);
    }


    /**
     * Returns all the subscriber notification preferenceses where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    public static List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId);
    }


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
    public static List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end);
    }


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
    public static List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriberNotificationPreferences findBySubscriberIndex_First(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences[] findBySubscriberIndex_PrevAndNext(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK, long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findBySubscriberIndex_PrevAndNext(subscriberNotificationPreferencesPK, subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber notification preferenceses where subscriberIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public static void removeBySubscriberIndex(long subscriberIndex, long companyId)
    {
        getPersistence().removeBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the number of subscriber notification preferenceses where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public static int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns all the subscriber notification preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    public static List<SubscriberNotificationPreferences> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriberNotificationPreferences findByCompanyId_First(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences fetchByCompanyId_First(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences findByCompanyId_Last(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences fetchByCompanyId_Last(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static SubscriberNotificationPreferences[] findByCompanyId_PrevAndNext(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(subscriberNotificationPreferencesPK, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber notification preferenceses where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber notification preferenceses where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber notification preferences in the entity cache if it is
     * enabled.
     *
     * @param subscriberNotificationPreferences the subscriber notification preferences
     */
    public static void cacheResult(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        getPersistence().cacheResult(subscriberNotificationPreferences);
    }


    /**
     * Caches the subscriber notification preferenceses in the entity cache if it is
     * enabled.
     *
     * @param subscriberNotificationPreferenceses the subscriber notification
     *            preferenceses
     */
    public static void cacheResult(List<SubscriberNotificationPreferences> subscriberNotificationPreferenceses)
    {
        getPersistence().cacheResult(subscriberNotificationPreferenceses);
    }


    /**
     * Creates a new subscriber notification preferences with the primary key. Does not
     * add the subscriber notification preferences to the database.
     *
     * @param subscriberNotificationPreferencesPK the primary key for the new subscriber
     *            notification preferences
     * @return the new subscriber notification preferences
     */
    public static SubscriberNotificationPreferences create(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return getPersistence().create(subscriberNotificationPreferencesPK);
    }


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
    public static SubscriberNotificationPreferences remove(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().remove(subscriberNotificationPreferencesPK);
    }


    public static SubscriberNotificationPreferences updateImpl(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return getPersistence().updateImpl(subscriberNotificationPreferences);
    }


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
    public static SubscriberNotificationPreferences findByPrimaryKey(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException
    {
        return getPersistence().findByPrimaryKey(subscriberNotificationPreferencesPK);
    }


    /**
     * Returns the subscriber notification preferences with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences, or <code>null</code> if a
     *         subscriber notification preferences with the primary key could not be found
     */
    public static SubscriberNotificationPreferences fetchByPrimaryKey(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return getPersistence().fetchByPrimaryKey(subscriberNotificationPreferencesPK);
    }


    /**
     * Returns all the subscriber notification preferenceses.
     *
     * @return the subscriber notification preferenceses
     */
    public static List<SubscriberNotificationPreferences> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<SubscriberNotificationPreferences> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<SubscriberNotificationPreferences> findAll(int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<SubscriberNotificationPreferences> findAll(int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber notification preferenceses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber notification preferenceses.
     *
     * @return the number of subscriber notification preferenceses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static SubscriberNotificationPreferencesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberNotificationPreferencesPersistence, SubscriberNotificationPreferencesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberNotificationPreferencesPersistence.class);
        ServiceTracker<SubscriberNotificationPreferencesPersistence, SubscriberNotificationPreferencesPersistence> serviceTracker = new ServiceTracker<SubscriberNotificationPreferencesPersistence, SubscriberNotificationPreferencesPersistence>(
                bundle.getBundleContext(), SubscriberNotificationPreferencesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}