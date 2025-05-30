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

import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the subscriber reward point service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberRewardPointPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointPersistence
 * @generated
 */
public class SubscriberRewardPointUtil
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
    public static void clearCache(SubscriberRewardPoint subscriberRewardPoint)
    {
        getPersistence().clearCache(subscriberRewardPoint);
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
    public static Map<Serializable, SubscriberRewardPoint> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberRewardPoint> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberRewardPoint> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberRewardPoint> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberRewardPoint update(SubscriberRewardPoint subscriberRewardPoint)
    {
        return getPersistence().update(subscriberRewardPoint);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberRewardPoint update(SubscriberRewardPoint subscriberRewardPoint, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberRewardPoint, serviceContext);
    }


    /**
     * Returns all the subscriber reward points where subscriberIndex = &#63; and
     * expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId)
    {
        return getPersistence().findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId);
    }


    /**
     * Returns a range of all the subscriber reward points where subscriberIndex = &#63;
     * and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first subscriber reward point in the ordered set where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    public static SubscriberRewardPoint findBySubscriberActiveRewardPoints_First(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findBySubscriberActiveRewardPoints_First(subscriberIndex, expiryDate, rewardPoint, companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber reward point in the ordered set where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    public static SubscriberRewardPoint fetchBySubscriberActiveRewardPoints_First(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveRewardPoints_First(subscriberIndex, expiryDate, rewardPoint, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point in the ordered set where subscriberIndex =
     * &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    public static SubscriberRewardPoint findBySubscriberActiveRewardPoints_Last(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findBySubscriberActiveRewardPoints_Last(subscriberIndex, expiryDate, rewardPoint, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point in the ordered set where subscriberIndex =
     * &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    public static SubscriberRewardPoint fetchBySubscriberActiveRewardPoints_Last(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveRewardPoints_Last(subscriberIndex, expiryDate, rewardPoint, companyId, orderByComparator);
    }


    /**
     * Returns the subscriber reward points before and after the current subscriber reward
     * point in the ordered set where subscriberIndex = &#63; and expiryDate &ge; &#63;
     * and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param rewardPointIndex the primary key of the current subscriber reward point
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public static SubscriberRewardPoint[] findBySubscriberActiveRewardPoints_PrevAndNext(long rewardPointIndex, long subscriberIndex, Date expiryDate,
            long rewardPoint, long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findBySubscriberActiveRewardPoints_PrevAndNext(rewardPointIndex, subscriberIndex, expiryDate, rewardPoint, companyId,
                orderByComparator);
    }


    /**
     * Removes all the subscriber reward points where subscriberIndex = &#63; and
     * expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     */
    public static void removeBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId)
    {
        getPersistence().removeBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId);
    }


    /**
     * Returns the number of subscriber reward points where subscriberIndex = &#63; and
     * expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    public static int countBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId)
    {
        return getPersistence().countBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId);
    }


    /**
     * Returns all the subscriber reward points where expiryDate &lt; &#63; and expired =
     * &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId)
    {
        return getPersistence().findBySubscriberExpireRewardPoint(expiryDate, expired, companyId);
    }


    /**
     * Returns a range of all the subscriber reward points where expiryDate &lt; &#63; and
     * expired = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    public static SubscriberRewardPoint findBySubscriberExpireRewardPoint_First(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findBySubscriberExpireRewardPoint_First(expiryDate, expired, companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    public static SubscriberRewardPoint fetchBySubscriberExpireRewardPoint_First(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().fetchBySubscriberExpireRewardPoint_First(expiryDate, expired, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    public static SubscriberRewardPoint findBySubscriberExpireRewardPoint_Last(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findBySubscriberExpireRewardPoint_Last(expiryDate, expired, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    public static SubscriberRewardPoint fetchBySubscriberExpireRewardPoint_Last(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().fetchBySubscriberExpireRewardPoint_Last(expiryDate, expired, companyId, orderByComparator);
    }


    /**
     * Returns the subscriber reward points before and after the current subscriber reward
     * point in the ordered set where expiryDate &lt; &#63; and expired = &#63; and
     * companyId = &#63;.
     *
     * @param rewardPointIndex the primary key of the current subscriber reward point
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public static SubscriberRewardPoint[] findBySubscriberExpireRewardPoint_PrevAndNext(long rewardPointIndex, Date expiryDate, boolean expired,
            long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findBySubscriberExpireRewardPoint_PrevAndNext(rewardPointIndex, expiryDate, expired, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber reward points where expiryDate &lt; &#63; and expired =
     * &#63; and companyId = &#63; from the database.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     */
    public static void removeBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId)
    {
        getPersistence().removeBySubscriberExpireRewardPoint(expiryDate, expired, companyId);
    }


    /**
     * Returns the number of subscriber reward points where expiryDate &lt; &#63; and
     * expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    public static int countBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId)
    {
        return getPersistence().countBySubscriberExpireRewardPoint(expiryDate, expired, companyId);
    }


    /**
     * Returns all the subscriber reward points where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the subscriber reward points where companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where companyId =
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where companyId =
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward points
     */
    public static List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    public static SubscriberRewardPoint findByCompanyId_First(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    public static SubscriberRewardPoint fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    public static SubscriberRewardPoint findByCompanyId_Last(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    public static SubscriberRewardPoint fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the subscriber reward points before and after the current subscriber reward
     * point in the ordered set where companyId = &#63;.
     *
     * @param rewardPointIndex the primary key of the current subscriber reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public static SubscriberRewardPoint[] findByCompanyId_PrevAndNext(long rewardPointIndex, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findByCompanyId_PrevAndNext(rewardPointIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber reward points where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber reward points where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber reward point in the entity cache if it is enabled.
     *
     * @param subscriberRewardPoint the subscriber reward point
     */
    public static void cacheResult(SubscriberRewardPoint subscriberRewardPoint)
    {
        getPersistence().cacheResult(subscriberRewardPoint);
    }


    /**
     * Caches the subscriber reward points in the entity cache if it is enabled.
     *
     * @param subscriberRewardPoints the subscriber reward points
     */
    public static void cacheResult(List<SubscriberRewardPoint> subscriberRewardPoints)
    {
        getPersistence().cacheResult(subscriberRewardPoints);
    }


    /**
     * Creates a new subscriber reward point with the primary key. Does not add the
     * subscriber reward point to the database.
     *
     * @param rewardPointIndex the primary key for the new subscriber reward point
     * @return the new subscriber reward point
     */
    public static SubscriberRewardPoint create(long rewardPointIndex)
    {
        return getPersistence().create(rewardPointIndex);
    }


    /**
     * Removes the subscriber reward point with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point that was removed
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public static SubscriberRewardPoint remove(long rewardPointIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().remove(rewardPointIndex);
    }


    public static SubscriberRewardPoint updateImpl(SubscriberRewardPoint subscriberRewardPoint)
    {
        return getPersistence().updateImpl(subscriberRewardPoint);
    }


    /**
     * Returns the subscriber reward point with the primary key or throws a
     * <code>NoSuchSubscriberRewardPointException</code> if it could not be found.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public static SubscriberRewardPoint findByPrimaryKey(long rewardPointIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException
    {
        return getPersistence().findByPrimaryKey(rewardPointIndex);
    }


    /**
     * Returns the subscriber reward point with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point, or <code>null</code> if a subscriber reward
     *         point with the primary key could not be found
     */
    public static SubscriberRewardPoint fetchByPrimaryKey(long rewardPointIndex)
    {
        return getPersistence().fetchByPrimaryKey(rewardPointIndex);
    }


    /**
     * Returns all the subscriber reward points.
     *
     * @return the subscriber reward points
     */
    public static List<SubscriberRewardPoint> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscriber reward points.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of subscriber reward points
     */
    public static List<SubscriberRewardPoint> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward points.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber reward points
     */
    public static List<SubscriberRewardPoint> findAll(int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward points.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber reward points
     */
    public static List<SubscriberRewardPoint> findAll(int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber reward points from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber reward points.
     *
     * @return the number of subscriber reward points
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberRewardPointPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberRewardPointPersistence, SubscriberRewardPointPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberRewardPointPersistence.class);
        ServiceTracker<SubscriberRewardPointPersistence, SubscriberRewardPointPersistence> serviceTracker = new ServiceTracker<SubscriberRewardPointPersistence, SubscriberRewardPointPersistence>(
                bundle.getBundleContext(), SubscriberRewardPointPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}