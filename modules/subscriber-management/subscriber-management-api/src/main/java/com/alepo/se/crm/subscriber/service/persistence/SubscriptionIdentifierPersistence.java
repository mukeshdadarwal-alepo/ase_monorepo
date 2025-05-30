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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscription identifier service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierUtil
 * @generated
 */
@ProviderType
public interface SubscriptionIdentifierPersistence extends BasePersistence<SubscriptionIdentifier>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriptionIdentifierUtil} to access the subscription identifier persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; and companyId =
     * &#63; or throws a <code>NoSuchSubscriptionIdentifierException</code> if it could
     * not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, long companyId) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, long companyId);


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, long companyId, boolean useFinderCache);


    /**
     * Removes the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the subscription identifier that was removed
     */
    public SubscriptionIdentifier removeBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, long companyId) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and identifierValue = &#63; and subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, long companyId);


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue, long companyId)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue, long companyId);


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue, long companyId,
            boolean useFinderCache);


    /**
     * Removes the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the subscription identifier that was removed
     */
    public SubscriptionIdentifier removeBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue, long companyId)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and identifierValue = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue, long companyId);


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey,
            String subscriptionType, long companyId);


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and identifierKey = &#63; and subscriptionType = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey,
            String subscriptionType, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63; and companyId =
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey,
            String subscriptionType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63; and companyId =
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey,
            String subscriptionType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberTypeAndIdentifier_First(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberTypeAndIdentifier_First(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberTypeAndIdentifier_Last(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberTypeAndIdentifier_Last(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and identifierKey =
     * &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier[] findBySubscriberTypeAndIdentifier_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String identifierKey, String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and subscriptionType = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     */
    public void removeBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType, long companyId);


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType, long companyId);


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId);


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and subscriptionType = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and subscriptionType = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and subscriptionType = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberIndexAndType_First(long subscriberIndex, String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberIndexAndType_First(long subscriberIndex, String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberIndexAndType_Last(long subscriberIndex, String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberIndexAndType_Last(long subscriberIndex, String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and subscriptionType =
     * &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier[] findBySubscriberIndexAndType_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String subscriptionType, long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     */
    public void removeBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId);


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId);


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier[] findBySubscriberIndex_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId);


    /**
     * Returns the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId, boolean useFinderCache);


    /**
     * Removes the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; and companyId = &#63; from the database.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the subscription identifier that was removed
     */
    public SubscriptionIdentifier removeByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the number of subscription identifiers where identifierKey = &#63; and
     * identifierValue = &#63; and companyId = &#63;.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId);


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId);


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and identifierKey = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63; and companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberAndIdentifierKey_First(long subscriberIndex, String identifierKey, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberAndIdentifierKey_First(long subscriberIndex, String identifierKey, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findBySubscriberAndIdentifierKey_Last(long subscriberIndex, String identifierKey, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchBySubscriberAndIdentifierKey_Last(long subscriberIndex, String identifierKey, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and identifierKey =
     * &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier[] findBySubscriberAndIdentifierKey_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String identifierKey, long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException;


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     */
    public void removeBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId);


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId);


    /**
     * Returns the subscription identifier where identifierValue = &#63; and companyId =
     * &#63; or throws a <code>NoSuchSubscriptionIdentifierException</code> if it could
     * not be found.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findByIdentifierValue(String identifierValue, long companyId) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the subscription identifier where identifierValue = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchByIdentifierValue(String identifierValue, long companyId);


    /**
     * Returns the subscription identifier where identifierValue = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchByIdentifierValue(String identifierValue, long companyId, boolean useFinderCache);


    /**
     * Removes the subscription identifier where identifierValue = &#63; and companyId =
     * &#63; from the database.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the subscription identifier that was removed
     */
    public SubscriptionIdentifier removeByIdentifierValue(String identifierValue, long companyId) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the number of subscription identifiers where identifierValue = &#63; and
     * companyId = &#63;.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countByIdentifierValue(String identifierValue, long companyId);


    /**
     * Returns all the subscription identifiers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscription identifiers where companyId = &#63;.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscription identifiers where companyId =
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns an ordered range of all the subscription identifiers where companyId =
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscription identifier in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the first subscription identifier in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the last subscription identifier in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    public SubscriptionIdentifier findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the last subscription identifier in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    public SubscriptionIdentifier fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier[] findByCompanyId_PrevAndNext(long subscriptionIdentifierIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException;


    /**
     * Removes all the subscription identifiers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscription identifiers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscription identifier in the entity cache if it is enabled.
     *
     * @param subscriptionIdentifier the subscription identifier
     */
    public void cacheResult(SubscriptionIdentifier subscriptionIdentifier);


    /**
     * Caches the subscription identifiers in the entity cache if it is enabled.
     *
     * @param subscriptionIdentifiers the subscription identifiers
     */
    public void cacheResult(java.util.List<SubscriptionIdentifier> subscriptionIdentifiers);


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    public SubscriptionIdentifier create(long subscriptionIdentifierIndex);


    /**
     * Removes the subscription identifier with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier that was removed
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier remove(long subscriptionIdentifierIndex) throws NoSuchSubscriptionIdentifierException;


    public SubscriptionIdentifier updateImpl(SubscriptionIdentifier subscriptionIdentifier);


    /**
     * Returns the subscription identifier with the primary key or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public SubscriptionIdentifier findByPrimaryKey(long subscriptionIdentifierIndex) throws NoSuchSubscriptionIdentifierException;


    /**
     * Returns the subscription identifier with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier, or <code>null</code> if a subscription
     *         identifier with the primary key could not be found
     */
    public SubscriptionIdentifier fetchByPrimaryKey(long subscriptionIdentifierIndex);


    /**
     * Returns all the subscription identifiers.
     *
     * @return the subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findAll();


    /**
     * Returns a range of all the subscription identifiers.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscription identifiers.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator);


    /**
     * Returns an ordered range of all the subscription identifiers.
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
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscription identifiers
     */
    public java.util.List<SubscriptionIdentifier> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscription identifiers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
     */
    public int countAll();
}