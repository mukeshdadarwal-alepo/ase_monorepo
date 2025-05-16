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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber reward point service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointUtil
 * @generated
 */
@ProviderType
public interface SubscriberRewardPointPersistence extends BasePersistence<SubscriberRewardPoint>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberRewardPointUtil} to access the subscriber reward point persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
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
    public java.util.List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId);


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
    public java.util.List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, int start, int end);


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
    public java.util.List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public java.util.List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator,
            boolean useFinderCache);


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
    public SubscriberRewardPoint findBySubscriberActiveRewardPoints_First(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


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
    public SubscriberRewardPoint fetchBySubscriberActiveRewardPoints_First(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public SubscriberRewardPoint findBySubscriberActiveRewardPoints_Last(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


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
    public SubscriberRewardPoint fetchBySubscriberActiveRewardPoints_Last(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public SubscriberRewardPoint[] findBySubscriberActiveRewardPoints_PrevAndNext(long rewardPointIndex, long subscriberIndex, Date expiryDate,
            long rewardPoint, long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws NoSuchSubscriberRewardPointException;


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
    public void removeBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId);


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
    public int countBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId);


    /**
     * Returns all the subscriber reward points where expiryDate &lt; &#63; and expired =
     * &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    public java.util.List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId);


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
    public java.util.List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start,
            int end);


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
    public java.util.List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public java.util.List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache);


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
    public SubscriberRewardPoint findBySubscriberExpireRewardPoint_First(Date expiryDate, boolean expired, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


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
    public SubscriberRewardPoint fetchBySubscriberExpireRewardPoint_First(Date expiryDate, boolean expired, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public SubscriberRewardPoint findBySubscriberExpireRewardPoint_Last(Date expiryDate, boolean expired, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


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
    public SubscriberRewardPoint fetchBySubscriberExpireRewardPoint_Last(Date expiryDate, boolean expired, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public SubscriberRewardPoint[] findBySubscriberExpireRewardPoint_PrevAndNext(long rewardPointIndex, Date expiryDate, boolean expired,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws NoSuchSubscriberRewardPointException;


    /**
     * Removes all the subscriber reward points where expiryDate &lt; &#63; and expired =
     * &#63; and companyId = &#63; from the database.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     */
    public void removeBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId);


    /**
     * Returns the number of subscriber reward points where expiryDate &lt; &#63; and
     * expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    public int countBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId);


    /**
     * Returns all the subscriber reward points where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    public java.util.List<SubscriberRewardPoint> findByCompanyId(long companyId);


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
    public java.util.List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public java.util.List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache);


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
    public SubscriberRewardPoint findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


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
    public SubscriberRewardPoint fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public SubscriberRewardPoint findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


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
    public SubscriberRewardPoint fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public SubscriberRewardPoint[] findByCompanyId_PrevAndNext(long rewardPointIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException;


    /**
     * Removes all the subscriber reward points where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber reward points where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber reward point in the entity cache if it is enabled.
     *
     * @param subscriberRewardPoint the subscriber reward point
     */
    public void cacheResult(SubscriberRewardPoint subscriberRewardPoint);


    /**
     * Caches the subscriber reward points in the entity cache if it is enabled.
     *
     * @param subscriberRewardPoints the subscriber reward points
     */
    public void cacheResult(java.util.List<SubscriberRewardPoint> subscriberRewardPoints);


    /**
     * Creates a new subscriber reward point with the primary key. Does not add the
     * subscriber reward point to the database.
     *
     * @param rewardPointIndex the primary key for the new subscriber reward point
     * @return the new subscriber reward point
     */
    public SubscriberRewardPoint create(long rewardPointIndex);


    /**
     * Removes the subscriber reward point with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point that was removed
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public SubscriberRewardPoint remove(long rewardPointIndex) throws NoSuchSubscriberRewardPointException;


    public SubscriberRewardPoint updateImpl(SubscriberRewardPoint subscriberRewardPoint);


    /**
     * Returns the subscriber reward point with the primary key or throws a
     * <code>NoSuchSubscriberRewardPointException</code> if it could not be found.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    public SubscriberRewardPoint findByPrimaryKey(long rewardPointIndex) throws NoSuchSubscriberRewardPointException;


    /**
     * Returns the subscriber reward point with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point, or <code>null</code> if a subscriber reward
     *         point with the primary key could not be found
     */
    public SubscriberRewardPoint fetchByPrimaryKey(long rewardPointIndex);


    /**
     * Returns all the subscriber reward points.
     *
     * @return the subscriber reward points
     */
    public java.util.List<SubscriberRewardPoint> findAll();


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
    public java.util.List<SubscriberRewardPoint> findAll(int start, int end);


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
    public java.util.List<SubscriberRewardPoint> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator);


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
    public java.util.List<SubscriberRewardPoint> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber reward points from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber reward points.
     *
     * @return the number of subscriber reward points
     */
    public int countAll();
}