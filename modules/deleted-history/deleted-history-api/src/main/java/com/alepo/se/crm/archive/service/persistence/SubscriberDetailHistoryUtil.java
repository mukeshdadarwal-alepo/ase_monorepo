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
package com.alepo.se.crm.archive.service.persistence;

import com.alepo.se.crm.archive.model.SubscriberDetailHistory;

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
 * The persistence utility for the subscriber detail history service. This utility wraps
 * <code>com.alepo.se.crm.archive.service.persistence.impl.SubscriberDetailHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailHistoryPersistence
 * @generated
 */
public class SubscriberDetailHistoryUtil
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
    public static void clearCache(SubscriberDetailHistory subscriberDetailHistory)
    {
        getPersistence().clearCache(subscriberDetailHistory);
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
    public static Map<Serializable, SubscriberDetailHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberDetailHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberDetailHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberDetailHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberDetailHistory update(SubscriberDetailHistory subscriberDetailHistory)
    {
        return getPersistence().update(subscriberDetailHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberDetailHistory update(SubscriberDetailHistory subscriberDetailHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberDetailHistory, serviceContext);
    }


    /**
     * Returns all the subscriber detail histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the subscriber detail histories where companyId = &#63;.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of matching subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories where companyId =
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories where companyId =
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberDetailHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a matching subscriber detail
     *             history could not be found
     */
    public static SubscriberDetailHistory findByCompanyId_First(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail history, or <code>null</code> if a
     *         matching subscriber detail history could not be found
     */
    public static SubscriberDetailHistory fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a matching subscriber detail
     *             history could not be found
     */
    public static SubscriberDetailHistory findByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail history, or <code>null</code> if a
     *         matching subscriber detail history could not be found
     */
    public static SubscriberDetailHistory fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the subscriber detail histories before and after the current subscriber
     * detail history in the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    public static SubscriberDetailHistory[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber detail histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber detail histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber detail histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber detail history in the entity cache if it is enabled.
     *
     * @param subscriberDetailHistory the subscriber detail history
     */
    public static void cacheResult(SubscriberDetailHistory subscriberDetailHistory)
    {
        getPersistence().cacheResult(subscriberDetailHistory);
    }


    /**
     * Caches the subscriber detail histories in the entity cache if it is enabled.
     *
     * @param subscriberDetailHistories the subscriber detail histories
     */
    public static void cacheResult(List<SubscriberDetailHistory> subscriberDetailHistories)
    {
        getPersistence().cacheResult(subscriberDetailHistories);
    }


    /**
     * Creates a new subscriber detail history with the primary key. Does not add the
     * subscriber detail history to the database.
     *
     * @param userIndex the primary key for the new subscriber detail history
     * @return the new subscriber detail history
     */
    public static SubscriberDetailHistory create(long userIndex)
    {
        return getPersistence().create(userIndex);
    }


    /**
     * Removes the subscriber detail history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history that was removed
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    public static SubscriberDetailHistory remove(long userIndex) throws com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException
    {
        return getPersistence().remove(userIndex);
    }


    public static SubscriberDetailHistory updateImpl(SubscriberDetailHistory subscriberDetailHistory)
    {
        return getPersistence().updateImpl(subscriberDetailHistory);
    }


    /**
     * Returns the subscriber detail history with the primary key or throws a
     * <code>NoSuchSubscriberDetailHistoryException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    public static SubscriberDetailHistory findByPrimaryKey(long userIndex)
            throws com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException
    {
        return getPersistence().findByPrimaryKey(userIndex);
    }


    /**
     * Returns the subscriber detail history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history, or <code>null</code> if a subscriber detail
     *         history with the primary key could not be found
     */
    public static SubscriberDetailHistory fetchByPrimaryKey(long userIndex)
    {
        return getPersistence().fetchByPrimaryKey(userIndex);
    }


    /**
     * Returns all the subscriber detail histories.
     *
     * @return the subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findAll(int start, int end, OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber detail histories
     */
    public static List<SubscriberDetailHistory> findAll(int start, int end, OrderByComparator<SubscriberDetailHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber detail histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber detail histories.
     *
     * @return the number of subscriber detail histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberDetailHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberDetailHistoryPersistence, SubscriberDetailHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberDetailHistoryPersistence.class);
        ServiceTracker<SubscriberDetailHistoryPersistence, SubscriberDetailHistoryPersistence> serviceTracker = new ServiceTracker<SubscriberDetailHistoryPersistence, SubscriberDetailHistoryPersistence>(
                bundle.getBundleContext(), SubscriberDetailHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}