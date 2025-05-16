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

import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;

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
 * The persistence utility for the subscription identifier service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriptionIdentifierPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierPersistence
 * @generated
 */
public class SubscriptionIdentifierUtil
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
    public static void clearCache(SubscriptionIdentifier subscriptionIdentifier)
    {
        getPersistence().clearCache(subscriptionIdentifier);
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
    public static Map<Serializable, SubscriptionIdentifier> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriptionIdentifier> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriptionIdentifier> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriptionIdentifier> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriptionIdentifier update(SubscriptionIdentifier subscriptionIdentifier)
    {
        return getPersistence().update(subscriptionIdentifier);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriptionIdentifier update(SubscriptionIdentifier subscriptionIdentifier, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriptionIdentifier, serviceContext);
    }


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
    public static SubscriptionIdentifier findBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue, subscriptionType,
                companyId);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType, long companyId)
    {
        return getPersistence().fetchBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue, subscriptionType,
                companyId);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue, subscriptionType,
                companyId, useFinderCache);
    }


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
    public static SubscriptionIdentifier removeBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().removeBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue, subscriptionType,
                companyId);
    }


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
    public static int countBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, long companyId)
    {
        return getPersistence().countBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue, subscriptionType,
                companyId);
    }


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
    public static SubscriptionIdentifier findBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue,
            long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue, companyId);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue,
            long companyId)
    {
        return getPersistence().fetchBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue, companyId);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue, companyId, useFinderCache);
    }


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
    public static SubscriptionIdentifier removeBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue,
            long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().removeBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue, companyId);
    }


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
    public static int countBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue, long companyId)
    {
        return getPersistence().countBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue, companyId);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId)
    {
        return getPersistence().findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, companyId);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, companyId, start, end);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, companyId, start, end,
                orderByComparator);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, companyId, start, end,
                orderByComparator, useFinderCache);
    }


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
    public static SubscriptionIdentifier findBySubscriberTypeAndIdentifier_First(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberTypeAndIdentifier_First(subscriberIndex, identifierKey, subscriptionType, companyId,
                orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberTypeAndIdentifier_First(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberTypeAndIdentifier_First(subscriberIndex, identifierKey, subscriptionType, companyId,
                orderByComparator);
    }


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
    public static SubscriptionIdentifier findBySubscriberTypeAndIdentifier_Last(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberTypeAndIdentifier_Last(subscriberIndex, identifierKey, subscriptionType, companyId,
                orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberTypeAndIdentifier_Last(long subscriberIndex, String identifierKey, String subscriptionType,
            long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberTypeAndIdentifier_Last(subscriberIndex, identifierKey, subscriptionType, companyId,
                orderByComparator);
    }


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
    public static SubscriptionIdentifier[] findBySubscriberTypeAndIdentifier_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String identifierKey, String subscriptionType, long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberTypeAndIdentifier_PrevAndNext(subscriptionIdentifierIndex, subscriberIndex, identifierKey,
                subscriptionType, companyId, orderByComparator);
    }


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
    public static void removeBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType, long companyId)
    {
        getPersistence().removeBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, companyId);
    }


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
    public static int countBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType, long companyId)
    {
        return getPersistence().countBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, companyId);
    }


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public static List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId)
    {
        return getPersistence().findBySubscriberIndexAndType(subscriberIndex, subscriptionType, companyId);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId, int start,
            int end)
    {
        return getPersistence().findBySubscriberIndexAndType(subscriberIndex, subscriptionType, companyId, start, end);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId, int start,
            int end, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findBySubscriberIndexAndType(subscriberIndex, subscriptionType, companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId, int start,
            int end, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndexAndType(subscriberIndex, subscriptionType, companyId, start, end, orderByComparator,
                useFinderCache);
    }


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
    public static SubscriptionIdentifier findBySubscriberIndexAndType_First(long subscriberIndex, String subscriptionType, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIndexAndType_First(subscriberIndex, subscriptionType, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberIndexAndType_First(long subscriberIndex, String subscriptionType, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndexAndType_First(subscriberIndex, subscriptionType, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier findBySubscriberIndexAndType_Last(long subscriberIndex, String subscriptionType, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIndexAndType_Last(subscriberIndex, subscriptionType, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberIndexAndType_Last(long subscriberIndex, String subscriptionType, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndexAndType_Last(subscriberIndex, subscriptionType, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier[] findBySubscriberIndexAndType_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String subscriptionType, long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIndexAndType_PrevAndNext(subscriptionIdentifierIndex, subscriberIndex, subscriptionType, companyId,
                orderByComparator);
    }


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     */
    public static void removeBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId)
    {
        getPersistence().removeBySubscriberIndexAndType(subscriberIndex, subscriptionType, companyId);
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public static int countBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, long companyId)
    {
        return getPersistence().countBySubscriberIndexAndType(subscriberIndex, subscriptionType, companyId);
    }


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public static List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriptionIdentifier findBySubscriberIndex_First(long subscriberIndex, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier[] findBySubscriberIndex_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberIndex_PrevAndNext(subscriptionIdentifierIndex, subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public static void removeBySubscriberIndex(long subscriberIndex, long companyId)
    {
        getPersistence().removeBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public static int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex, companyId);
    }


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
    public static SubscriptionIdentifier findByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findByIdentifierKeyAndValue(identifierKey, identifierValue, companyId);
    }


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
    public static SubscriptionIdentifier fetchByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId)
    {
        return getPersistence().fetchByIdentifierKeyAndValue(identifierKey, identifierValue, companyId);
    }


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
    public static SubscriptionIdentifier fetchByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByIdentifierKeyAndValue(identifierKey, identifierValue, companyId, useFinderCache);
    }


    /**
     * Removes the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; and companyId = &#63; from the database.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the subscription identifier that was removed
     */
    public static SubscriptionIdentifier removeByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().removeByIdentifierKeyAndValue(identifierKey, identifierValue, companyId);
    }


    /**
     * Returns the number of subscription identifiers where identifierKey = &#63; and
     * identifierValue = &#63; and companyId = &#63;.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public static int countByIdentifierKeyAndValue(String identifierKey, String identifierValue, long companyId)
    {
        return getPersistence().countByIdentifierKeyAndValue(identifierKey, identifierValue, companyId);
    }


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public static List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId)
    {
        return getPersistence().findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, companyId);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId, int start,
            int end)
    {
        return getPersistence().findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, companyId, start, end);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId, int start,
            int end, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId, int start,
            int end, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, companyId, start, end, orderByComparator,
                useFinderCache);
    }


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
    public static SubscriptionIdentifier findBySubscriberAndIdentifierKey_First(long subscriberIndex, String identifierKey, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberAndIdentifierKey_First(subscriberIndex, identifierKey, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberAndIdentifierKey_First(long subscriberIndex, String identifierKey, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberAndIdentifierKey_First(subscriberIndex, identifierKey, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier findBySubscriberAndIdentifierKey_Last(long subscriberIndex, String identifierKey, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberAndIdentifierKey_Last(subscriberIndex, identifierKey, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchBySubscriberAndIdentifierKey_Last(long subscriberIndex, String identifierKey, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchBySubscriberAndIdentifierKey_Last(subscriberIndex, identifierKey, companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier[] findBySubscriberAndIdentifierKey_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String identifierKey, long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findBySubscriberAndIdentifierKey_PrevAndNext(subscriptionIdentifierIndex, subscriberIndex, identifierKey, companyId,
                orderByComparator);
    }


    /**
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     */
    public static void removeBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId)
    {
        getPersistence().removeBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, companyId);
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public static int countBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, long companyId)
    {
        return getPersistence().countBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, companyId);
    }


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
    public static SubscriptionIdentifier findByIdentifierValue(String identifierValue, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findByIdentifierValue(identifierValue, companyId);
    }


    /**
     * Returns the subscription identifier where identifierValue = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    public static SubscriptionIdentifier fetchByIdentifierValue(String identifierValue, long companyId)
    {
        return getPersistence().fetchByIdentifierValue(identifierValue, companyId);
    }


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
    public static SubscriptionIdentifier fetchByIdentifierValue(String identifierValue, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByIdentifierValue(identifierValue, companyId, useFinderCache);
    }


    /**
     * Removes the subscription identifier where identifierValue = &#63; and companyId =
     * &#63; from the database.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the subscription identifier that was removed
     */
    public static SubscriptionIdentifier removeByIdentifierValue(String identifierValue, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().removeByIdentifierValue(identifierValue, companyId);
    }


    /**
     * Returns the number of subscription identifiers where identifierValue = &#63; and
     * companyId = &#63;.
     *
     * @param identifierValue the identifier value
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public static int countByIdentifierValue(String identifierValue, long companyId)
    {
        return getPersistence().countByIdentifierValue(identifierValue, companyId);
    }


    /**
     * Returns all the subscription identifiers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscription identifiers
     */
    public static List<SubscriptionIdentifier> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<SubscriptionIdentifier> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<SubscriptionIdentifier> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriptionIdentifier> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriptionIdentifier findByCompanyId_First(long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchByCompanyId_First(long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier findByCompanyId_Last(long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static SubscriptionIdentifier[] findByCompanyId_PrevAndNext(long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findByCompanyId_PrevAndNext(subscriptionIdentifierIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscription identifiers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscription identifiers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscription identifiers
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscription identifier in the entity cache if it is enabled.
     *
     * @param subscriptionIdentifier the subscription identifier
     */
    public static void cacheResult(SubscriptionIdentifier subscriptionIdentifier)
    {
        getPersistence().cacheResult(subscriptionIdentifier);
    }


    /**
     * Caches the subscription identifiers in the entity cache if it is enabled.
     *
     * @param subscriptionIdentifiers the subscription identifiers
     */
    public static void cacheResult(List<SubscriptionIdentifier> subscriptionIdentifiers)
    {
        getPersistence().cacheResult(subscriptionIdentifiers);
    }


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    public static SubscriptionIdentifier create(long subscriptionIdentifierIndex)
    {
        return getPersistence().create(subscriptionIdentifierIndex);
    }


    /**
     * Removes the subscription identifier with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier that was removed
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public static SubscriptionIdentifier remove(long subscriptionIdentifierIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().remove(subscriptionIdentifierIndex);
    }


    public static SubscriptionIdentifier updateImpl(SubscriptionIdentifier subscriptionIdentifier)
    {
        return getPersistence().updateImpl(subscriptionIdentifier);
    }


    /**
     * Returns the subscription identifier with the primary key or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    public static SubscriptionIdentifier findByPrimaryKey(long subscriptionIdentifierIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getPersistence().findByPrimaryKey(subscriptionIdentifierIndex);
    }


    /**
     * Returns the subscription identifier with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier, or <code>null</code> if a subscription
     *         identifier with the primary key could not be found
     */
    public static SubscriptionIdentifier fetchByPrimaryKey(long subscriptionIdentifierIndex)
    {
        return getPersistence().fetchByPrimaryKey(subscriptionIdentifierIndex);
    }


    /**
     * Returns all the subscription identifiers.
     *
     * @return the subscription identifiers
     */
    public static List<SubscriptionIdentifier> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<SubscriptionIdentifier> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<SubscriptionIdentifier> findAll(int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<SubscriptionIdentifier> findAll(int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscription identifiers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriptionIdentifierPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriptionIdentifierPersistence, SubscriptionIdentifierPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriptionIdentifierPersistence.class);
        ServiceTracker<SubscriptionIdentifierPersistence, SubscriptionIdentifierPersistence> serviceTracker = new ServiceTracker<SubscriptionIdentifierPersistence, SubscriptionIdentifierPersistence>(
                bundle.getBundleContext(), SubscriptionIdentifierPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}