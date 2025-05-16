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

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberUtil
 * @generated
 */
@ProviderType
public interface SubscriberPersistence extends BasePersistence<Subscriber>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberUtil} to access the subscriber persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the subscriber where subscriberId = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findBysubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberException;


    /**
     * Returns the subscriber where subscriberId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchBysubscriberId(String subscriberId, long companyId);


    /**
     * Returns the subscriber where subscriberId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchBysubscriberId(String subscriberId, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber where subscriberId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the subscriber that was removed
     */
    public Subscriber removeBysubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberException;


    /**
     * Returns the number of subscribers where subscriberId = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    public int countBysubscriberId(String subscriberId, long companyId);


    /**
     * Returns the subscriber where deviceToken = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findBySubscriberAssociatedWithToken(String deviceToken, long companyId) throws NoSuchSubscriberException;


    /**
     * Returns the subscriber where deviceToken = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken, long companyId);


    /**
     * Returns the subscriber where deviceToken = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber where deviceToken = &#63; and companyId = &#63; from the
     * database.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the subscriber that was removed
     */
    public Subscriber removeBySubscriberAssociatedWithToken(String deviceToken, long companyId) throws NoSuchSubscriberException;


    /**
     * Returns the number of subscribers where deviceToken = &#63; and companyId = &#63;.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    public int countBySubscriberAssociatedWithToken(String deviceToken, long companyId);


    /**
     * Returns all the subscribers where PIndex = &#63; and companyId = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @return the matching subscribers
     */
    public java.util.List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId);


    /**
     * Returns a range of all the subscribers where PIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    public java.util.List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscribers where PIndex = &#63; and companyId
     * = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    public java.util.List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns an ordered range of all the subscribers where PIndex = &#63; and companyId
     * = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    public java.util.List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber in the ordered set where PIndex = &#63; and companyId
     * = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findBySubscriberAssociatedWithPlan_First(long PIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Returns the first subscriber in the ordered set where PIndex = &#63; and companyId
     * = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    public Subscriber fetchBySubscriberAssociatedWithPlan_First(long PIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns the last subscriber in the ordered set where PIndex = &#63; and companyId =
     * &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findBySubscriberAssociatedWithPlan_Last(long PIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Returns the last subscriber in the ordered set where PIndex = &#63; and companyId =
     * &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchBySubscriberAssociatedWithPlan_Last(long PIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where PIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public Subscriber[] findBySubscriberAssociatedWithPlan_PrevAndNext(long subscriberIndex, long PIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Removes all the subscribers where PIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     */
    public void removeBySubscriberAssociatedWithPlan(long PIndex, long companyId);


    /**
     * Returns the number of subscribers where PIndex = &#63; and companyId = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    public int countBySubscriberAssociatedWithPlan(long PIndex, long companyId);


    /**
     * Returns all the subscribers where userActive = &#63; and companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @return the matching subscribers
     */
    public java.util.List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId);


    /**
     * Returns a range of all the subscribers where userActive = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    public java.util.List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscribers where userActive = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    public java.util.List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns an ordered range of all the subscribers where userActive = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    public java.util.List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findByActiveSubscriber_First(boolean userActive, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Returns the first subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    public Subscriber fetchByActiveSubscriber_First(boolean userActive, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns the last subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findByActiveSubscriber_Last(boolean userActive, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Returns the last subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchByActiveSubscriber_Last(boolean userActive, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where userActive = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public Subscriber[] findByActiveSubscriber_PrevAndNext(long subscriberIndex, boolean userActive, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Removes all the subscribers where userActive = &#63; and companyId = &#63; from the
     * database.
     *
     * @param userActive the user active
     * @param companyId the company ID
     */
    public void removeByActiveSubscriber(boolean userActive, long companyId);


    /**
     * Returns the number of subscribers where userActive = &#63; and companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    public int countByActiveSubscriber(boolean userActive, long companyId);


    /**
     * Returns all the subscribers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscribers
     */
    public java.util.List<Subscriber> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscribers where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    public java.util.List<Subscriber> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscribers where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    public java.util.List<Subscriber> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns an ordered range of all the subscribers where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    public java.util.List<Subscriber> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException;


    /**
     * Returns the first subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    public Subscriber fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns the last subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    public Subscriber findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException;


    /**
     * Returns the last subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    public Subscriber fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public Subscriber[] findByCompanyId_PrevAndNext(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException;


    /**
     * Removes all the subscribers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscribers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber in the entity cache if it is enabled.
     *
     * @param subscriber the subscriber
     */
    public void cacheResult(Subscriber subscriber);


    /**
     * Caches the subscribers in the entity cache if it is enabled.
     *
     * @param subscribers the subscribers
     */
    public void cacheResult(java.util.List<Subscriber> subscribers);


    /**
     * Creates a new subscriber with the primary key. Does not add the subscriber to the
     * database.
     *
     * @param subscriberIndex the primary key for the new subscriber
     * @return the new subscriber
     */
    public Subscriber create(long subscriberIndex);


    /**
     * Removes the subscriber with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber that was removed
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public Subscriber remove(long subscriberIndex) throws NoSuchSubscriberException;


    public Subscriber updateImpl(Subscriber subscriber);


    /**
     * Returns the subscriber with the primary key or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    public Subscriber findByPrimaryKey(long subscriberIndex) throws NoSuchSubscriberException;


    /**
     * Returns the subscriber with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber, or <code>null</code> if a subscriber with the primary key
     *         could not be found
     */
    public Subscriber fetchByPrimaryKey(long subscriberIndex);


    /**
     * Returns all the subscribers.
     *
     * @return the subscribers
     */
    public java.util.List<Subscriber> findAll();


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
    public java.util.List<Subscriber> findAll(int start, int end);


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
    public java.util.List<Subscriber> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator);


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
    public java.util.List<Subscriber> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Subscriber> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the subscribers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscribers.
     *
     * @return the number of subscribers
     */
    public int countAll();
}