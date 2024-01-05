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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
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
 * The persistence utility for the subscriber service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberPersistence
 * @generated
 */
public class SubscriberUtil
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
    public static void clearCache(Subscriber subscriber)
    {
        getPersistence().clearCache(subscriber);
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
    public static Map<Serializable, Subscriber> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Subscriber> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Subscriber> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Subscriber> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Subscriber update(Subscriber subscriber)
    {
        return getPersistence().update(subscriber);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Subscriber update(Subscriber subscriber, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriber, serviceContext);
    }


    /**
     * Returns the subscriber where subscriberId = &#63; or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param subscriberId the subscriber ID
     * @return the matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public static Subscriber findBysubscriberId(String subscriberId) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBysubscriberId(subscriberId);
    }


    /**
     * Returns the subscriber where subscriberId = &#63; or returns <code>null</code> if
     * it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public static Subscriber fetchBysubscriberId(String subscriberId)
    {
        return getPersistence().fetchBysubscriberId(subscriberId);
    }


    /**
     * Returns the subscriber where subscriberId = &#63; or returns <code>null</code> if
     * it could not be found, optionally using the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public static Subscriber fetchBysubscriberId(String subscriberId, boolean useFinderCache)
    {
        return getPersistence().fetchBysubscriberId(subscriberId, useFinderCache);
    }


    /**
     * Removes the subscriber where subscriberId = &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     * @return the subscriber that was removed
     */
    public static Subscriber removeBysubscriberId(String subscriberId) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().removeBysubscriberId(subscriberId);
    }


    /**
     * Returns the number of subscribers where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @return the number of matching subscribers
     */
    public static int countBysubscriberId(String subscriberId)
    {
        return getPersistence().countBysubscriberId(subscriberId);
    }


    /**
     * Returns the subscriber where deviceToken = &#63; or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param deviceToken the device token
     * @return the matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public static Subscriber findBySubscriberAssociatedWithToken(String deviceToken)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Returns the subscriber where deviceToken = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param deviceToken the device token
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public static Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken)
    {
        return getPersistence().fetchBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Returns the subscriber where deviceToken = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param deviceToken the device token
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public static Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberAssociatedWithToken(deviceToken, useFinderCache);
    }


    /**
     * Removes the subscriber where deviceToken = &#63; from the database.
     *
     * @param deviceToken the device token
     * @return the subscriber that was removed
     */
    public static Subscriber removeBySubscriberAssociatedWithToken(String deviceToken)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().removeBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Returns the number of subscribers where deviceToken = &#63;.
     *
     * @param deviceToken the device token
     * @return the number of matching subscribers
     */
    public static int countBySubscriberAssociatedWithToken(String deviceToken)
    {
        return getPersistence().countBySubscriberAssociatedWithToken(deviceToken);
    }


    /**
     * Returns all the subscribers where PIndex = &#63;.
     *
     * @param PIndex the p index
     * @return the matching subscribers
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex);
    }


    /**
     * Returns a range of all the subscribers where PIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param PIndex the p index
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, int start, int end)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex, start, end);
    }


    /**
     * Returns an ordered range of all the subscribers where PIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param PIndex the p index
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, int start, int end,
            OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscribers where PIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param PIndex the p index
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    public static List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, int start, int end,
            OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberAssociatedWithPlan(PIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber in the ordered set where PIndex = &#63;.
     *
     * @param PIndex the p index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public static Subscriber findBySubscriberAssociatedWithPlan_First(long PIndex, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithPlan_First(PIndex, orderByComparator);
    }


    /**
     * Returns the first subscriber in the ordered set where PIndex = &#63;.
     *
     * @param PIndex the p index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    public static Subscriber fetchBySubscriberAssociatedWithPlan_First(long PIndex, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchBySubscriberAssociatedWithPlan_First(PIndex, orderByComparator);
    }


    /**
     * Returns the last subscriber in the ordered set where PIndex = &#63;.
     *
     * @param PIndex the p index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public static Subscriber findBySubscriberAssociatedWithPlan_Last(long PIndex, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithPlan_Last(PIndex, orderByComparator);
    }


    /**
     * Returns the last subscriber in the ordered set where PIndex = &#63;.
     *
     * @param PIndex the p index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public static Subscriber fetchBySubscriberAssociatedWithPlan_Last(long PIndex, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchBySubscriberAssociatedWithPlan_Last(PIndex, orderByComparator);
    }


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where PIndex = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param PIndex the p index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public static Subscriber[] findBySubscriberAssociatedWithPlan_PrevAndNext(long subscriberIndex, long PIndex,
            OrderByComparator<Subscriber> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findBySubscriberAssociatedWithPlan_PrevAndNext(subscriberIndex, PIndex, orderByComparator);
    }


    /**
     * Removes all the subscribers where PIndex = &#63; from the database.
     *
     * @param PIndex the p index
     */
    public static void removeBySubscriberAssociatedWithPlan(long PIndex)
    {
        getPersistence().removeBySubscriberAssociatedWithPlan(PIndex);
    }


    /**
     * Returns the number of subscribers where PIndex = &#63;.
     *
     * @param PIndex the p index
     * @return the number of matching subscribers
     */
    public static int countBySubscriberAssociatedWithPlan(long PIndex)
    {
        return getPersistence().countBySubscriberAssociatedWithPlan(PIndex);
    }


    /**
     * Returns all the subscribers where userActive = &#63;.
     *
     * @param userActive the user active
     * @return the matching subscribers
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive)
    {
        return getPersistence().findByActiveSubscriber(userActive);
    }


    /**
     * Returns a range of all the subscribers where userActive = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive, int start, int end)
    {
        return getPersistence().findByActiveSubscriber(userActive, start, end);
    }


    /**
     * Returns an ordered range of all the subscribers where userActive = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive, int start, int end, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findByActiveSubscriber(userActive, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscribers where userActive = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    public static List<Subscriber> findByActiveSubscriber(boolean userActive, int start, int end, OrderByComparator<Subscriber> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByActiveSubscriber(userActive, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber in the ordered set where userActive = &#63;.
     *
     * @param userActive the user active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public static Subscriber findByActiveSubscriber_First(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByActiveSubscriber_First(userActive, orderByComparator);
    }


    /**
     * Returns the first subscriber in the ordered set where userActive = &#63;.
     *
     * @param userActive the user active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    public static Subscriber fetchByActiveSubscriber_First(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchByActiveSubscriber_First(userActive, orderByComparator);
    }


    /**
     * Returns the last subscriber in the ordered set where userActive = &#63;.
     *
     * @param userActive the user active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public static Subscriber findByActiveSubscriber_Last(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByActiveSubscriber_Last(userActive, orderByComparator);
    }


    /**
     * Returns the last subscriber in the ordered set where userActive = &#63;.
     *
     * @param userActive the user active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public static Subscriber fetchByActiveSubscriber_Last(boolean userActive, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().fetchByActiveSubscriber_Last(userActive, orderByComparator);
    }


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where userActive = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param userActive the user active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public static Subscriber[] findByActiveSubscriber_PrevAndNext(long subscriberIndex, boolean userActive,
            OrderByComparator<Subscriber> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByActiveSubscriber_PrevAndNext(subscriberIndex, userActive, orderByComparator);
    }


    /**
     * Removes all the subscribers where userActive = &#63; from the database.
     *
     * @param userActive the user active
     */
    public static void removeByActiveSubscriber(boolean userActive)
    {
        getPersistence().removeByActiveSubscriber(userActive);
    }


    /**
     * Returns the number of subscribers where userActive = &#63;.
     *
     * @param userActive the user active
     * @return the number of matching subscribers
     */
    public static int countByActiveSubscriber(boolean userActive)
    {
        return getPersistence().countByActiveSubscriber(userActive);
    }


    /**
     * Caches the subscriber in the entity cache if it is enabled.
     *
     * @param subscriber the subscriber
     */
    public static void cacheResult(Subscriber subscriber)
    {
        getPersistence().cacheResult(subscriber);
    }


    /**
     * Caches the subscribers in the entity cache if it is enabled.
     *
     * @param subscribers the subscribers
     */
    public static void cacheResult(List<Subscriber> subscribers)
    {
        getPersistence().cacheResult(subscribers);
    }


    /**
     * Creates a new subscriber with the primary key. Does not add the subscriber to the
     * database.
     *
     * @param subscriberIndex the primary key for the new subscriber
     * @return the new subscriber
     */
    public static Subscriber create(long subscriberIndex)
    {
        return getPersistence().create(subscriberIndex);
    }


    /**
     * Removes the subscriber with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber that was removed
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public static Subscriber remove(long subscriberIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().remove(subscriberIndex);
    }


    public static Subscriber updateImpl(Subscriber subscriber)
    {
        return getPersistence().updateImpl(subscriber);
    }


    /**
     * Returns the subscriber with the primary key or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public static Subscriber findByPrimaryKey(long subscriberIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException
    {
        return getPersistence().findByPrimaryKey(subscriberIndex);
    }


    /**
     * Returns the subscriber with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber, or <code>null</code> if a subscriber with the primary key
     *         could not be found
     */
    public static Subscriber fetchByPrimaryKey(long subscriberIndex)
    {
        return getPersistence().fetchByPrimaryKey(subscriberIndex);
    }


    /**
     * Returns all the subscribers.
     *
     * @return the subscribers
     */
    public static List<Subscriber> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscribers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of subscribers
     */
    public static List<Subscriber> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscribers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscribers
     */
    public static List<Subscriber> findAll(int start, int end, OrderByComparator<Subscriber> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscribers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscribers
     */
    public static List<Subscriber> findAll(int start, int end, OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscribers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscribers.
     *
     * @return the number of subscribers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberPersistence, SubscriberPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberPersistence.class);
        ServiceTracker<SubscriberPersistence, SubscriberPersistence> serviceTracker = new ServiceTracker<SubscriberPersistence, SubscriberPersistence>(
                bundle.getBundleContext(), SubscriberPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}