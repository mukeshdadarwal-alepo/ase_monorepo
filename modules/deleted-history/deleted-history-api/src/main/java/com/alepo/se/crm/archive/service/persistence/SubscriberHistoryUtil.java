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

import com.alepo.se.crm.archive.model.SubscriberHistory;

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
 * The persistence utility for the subscriber history service. This utility wraps
 * <code>com.alepo.se.crm.archive.service.persistence.impl.SubscriberHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHistoryPersistence
 * @generated
 */
public class SubscriberHistoryUtil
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
    public static void clearCache(SubscriberHistory subscriberHistory)
    {
        getPersistence().clearCache(subscriberHistory);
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
    public static Map<Serializable, SubscriberHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberHistory update(SubscriberHistory subscriberHistory)
    {
        return getPersistence().update(subscriberHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberHistory update(SubscriberHistory subscriberHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberHistory, serviceContext);
    }


    /**
     * Returns all the subscriber histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber histories
     */
    public static List<SubscriberHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @return the range of matching subscriber histories
     */
    public static List<SubscriberHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber histories
     */
    public static List<SubscriberHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber histories
     */
    public static List<SubscriberHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber history
     * @throws NoSuchSubscriberHistoryException if a matching subscriber history could not
     *             be found
     */
    public static SubscriberHistory findByCompanyId_First(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber history, or <code>null</code> if a matching
     *         subscriber history could not be found
     */
    public static SubscriberHistory fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber history
     * @throws NoSuchSubscriberHistoryException if a matching subscriber history could not
     *             be found
     */
    public static SubscriberHistory findByCompanyId_Last(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber history, or <code>null</code> if a matching
     *         subscriber history could not be found
     */
    public static SubscriberHistory fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the subscriber histories before and after the current subscriber history in
     * the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    public static SubscriberHistory[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            OrderByComparator<SubscriberHistory> orderByComparator) throws com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber history in the entity cache if it is enabled.
     *
     * @param subscriberHistory the subscriber history
     */
    public static void cacheResult(SubscriberHistory subscriberHistory)
    {
        getPersistence().cacheResult(subscriberHistory);
    }


    /**
     * Caches the subscriber histories in the entity cache if it is enabled.
     *
     * @param subscriberHistories the subscriber histories
     */
    public static void cacheResult(List<SubscriberHistory> subscriberHistories)
    {
        getPersistence().cacheResult(subscriberHistories);
    }


    /**
     * Creates a new subscriber history with the primary key. Does not add the subscriber
     * history to the database.
     *
     * @param userIndex the primary key for the new subscriber history
     * @return the new subscriber history
     */
    public static SubscriberHistory create(long userIndex)
    {
        return getPersistence().create(userIndex);
    }


    /**
     * Removes the subscriber history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history that was removed
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    public static SubscriberHistory remove(long userIndex) throws com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException
    {
        return getPersistence().remove(userIndex);
    }


    public static SubscriberHistory updateImpl(SubscriberHistory subscriberHistory)
    {
        return getPersistence().updateImpl(subscriberHistory);
    }


    /**
     * Returns the subscriber history with the primary key or throws a
     * <code>NoSuchSubscriberHistoryException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    public static SubscriberHistory findByPrimaryKey(long userIndex) throws com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException
    {
        return getPersistence().findByPrimaryKey(userIndex);
    }


    /**
     * Returns the subscriber history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history, or <code>null</code> if a subscriber history with
     *         the primary key could not be found
     */
    public static SubscriberHistory fetchByPrimaryKey(long userIndex)
    {
        return getPersistence().fetchByPrimaryKey(userIndex);
    }


    /**
     * Returns all the subscriber histories.
     *
     * @return the subscriber histories
     */
    public static List<SubscriberHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @return the range of subscriber histories
     */
    public static List<SubscriberHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber histories
     */
    public static List<SubscriberHistory> findAll(int start, int end, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber histories
     */
    public static List<SubscriberHistory> findAll(int start, int end, OrderByComparator<SubscriberHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber histories.
     *
     * @return the number of subscriber histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberHistoryPersistence, SubscriberHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberHistoryPersistence.class);
        ServiceTracker<SubscriberHistoryPersistence, SubscriberHistoryPersistence> serviceTracker = new ServiceTracker<SubscriberHistoryPersistence, SubscriberHistoryPersistence>(
                bundle.getBundleContext(), SubscriberHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}