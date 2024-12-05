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

import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;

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
 * The persistence utility for the subscriber reward point history service. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberRewardPointHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointHistoryPersistence
 * @generated
 */
public class SubscriberRewardPointHistoryUtil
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
    public static void clearCache(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        getPersistence().clearCache(subscriberRewardPointHistory);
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
    public static Map<Serializable, SubscriberRewardPointHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberRewardPointHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberRewardPointHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberRewardPointHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberRewardPointHistory update(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        return getPersistence().update(subscriberRewardPointHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberRewardPointHistory update(SubscriberRewardPointHistory subscriberRewardPointHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberRewardPointHistory, serviceContext);
    }


    /**
     * Returns all the subscriber reward point histories where serviceOptionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId);
    }


    /**
     * Returns a range of all the subscriber reward point histories where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward point histories where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward point histories where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public static SubscriberRewardPointHistory findByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByServiceOptionIndex_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public static SubscriberRewardPointHistory fetchByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionIndex_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public static SubscriberRewardPointHistory findByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByServiceOptionIndex_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public static SubscriberRewardPointHistory fetchByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionIndex_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the subscriber reward point histories before and after the current
     * subscriber reward point history in the ordered set where serviceOptionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rewardPointHistoryIndex the primary key of the current subscriber reward
     *            point history
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public static SubscriberRewardPointHistory[] findByServiceOptionIndex_PrevAndNext(long rewardPointHistoryIndex, long serviceOptionIndex,
            long companyId, OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByServiceOptionIndex_PrevAndNext(rewardPointHistoryIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber reward point histories where serviceOptionIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public static void removeByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        getPersistence().removeByServiceOptionIndex(serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of subscriber reward point histories where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching subscriber reward point histories
     */
    public static int countByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        return getPersistence().countByServiceOptionIndex(serviceOptionIndex, companyId);
    }


    /**
     * Returns all the subscriber reward point histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the subscriber reward point histories where companyId =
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward point histories where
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward point histories where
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public static SubscriberRewardPointHistory findByCompanyId_First(long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public static SubscriberRewardPointHistory fetchByCompanyId_First(long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point history in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public static SubscriberRewardPointHistory findByCompanyId_Last(long companyId, OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber reward point history in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public static SubscriberRewardPointHistory fetchByCompanyId_Last(long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the subscriber reward point histories before and after the current
     * subscriber reward point history in the ordered set where companyId = &#63;.
     *
     * @param rewardPointHistoryIndex the primary key of the current subscriber reward
     *            point history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public static SubscriberRewardPointHistory[] findByCompanyId_PrevAndNext(long rewardPointHistoryIndex, long companyId,
            OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(rewardPointHistoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber reward point histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber reward point histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber reward point histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber reward point history in the entity cache if it is enabled.
     *
     * @param subscriberRewardPointHistory the subscriber reward point history
     */
    public static void cacheResult(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        getPersistence().cacheResult(subscriberRewardPointHistory);
    }


    /**
     * Caches the subscriber reward point histories in the entity cache if it is enabled.
     *
     * @param subscriberRewardPointHistories the subscriber reward point histories
     */
    public static void cacheResult(List<SubscriberRewardPointHistory> subscriberRewardPointHistories)
    {
        getPersistence().cacheResult(subscriberRewardPointHistories);
    }


    /**
     * Creates a new subscriber reward point history with the primary key. Does not add
     * the subscriber reward point history to the database.
     *
     * @param rewardPointHistoryIndex the primary key for the new subscriber reward point
     *            history
     * @return the new subscriber reward point history
     */
    public static SubscriberRewardPointHistory create(long rewardPointHistoryIndex)
    {
        return getPersistence().create(rewardPointHistoryIndex);
    }


    /**
     * Removes the subscriber reward point history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history that was removed
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public static SubscriberRewardPointHistory remove(long rewardPointHistoryIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().remove(rewardPointHistoryIndex);
    }


    public static SubscriberRewardPointHistory updateImpl(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        return getPersistence().updateImpl(subscriberRewardPointHistory);
    }


    /**
     * Returns the subscriber reward point history with the primary key or throws a
     * <code>NoSuchSubscriberRewardPointHistoryException</code> if it could not be found.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public static SubscriberRewardPointHistory findByPrimaryKey(long rewardPointHistoryIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException
    {
        return getPersistence().findByPrimaryKey(rewardPointHistoryIndex);
    }


    /**
     * Returns the subscriber reward point history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history, or <code>null</code> if a subscriber
     *         reward point history with the primary key could not be found
     */
    public static SubscriberRewardPointHistory fetchByPrimaryKey(long rewardPointHistoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(rewardPointHistoryIndex);
    }


    /**
     * Returns all the subscriber reward point histories.
     *
     * @return the subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscriber reward point histories.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscriber reward point histories.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findAll(int start, int end, OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber reward point histories.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber reward point histories
     */
    public static List<SubscriberRewardPointHistory> findAll(int start, int end, OrderByComparator<SubscriberRewardPointHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber reward point histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber reward point histories.
     *
     * @return the number of subscriber reward point histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberRewardPointHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberRewardPointHistoryPersistence, SubscriberRewardPointHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberRewardPointHistoryPersistence.class);
        ServiceTracker<SubscriberRewardPointHistoryPersistence, SubscriberRewardPointHistoryPersistence> serviceTracker = new ServiceTracker<SubscriberRewardPointHistoryPersistence, SubscriberRewardPointHistoryPersistence>(
                bundle.getBundleContext(), SubscriberRewardPointHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}