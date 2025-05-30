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

import com.alepo.se.crm.subscriber.model.PinHistory;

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
 * The persistence utility for the pin history service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.PinHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PinHistoryPersistence
 * @generated
 */
public class PinHistoryUtil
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
    public static void clearCache(PinHistory pinHistory)
    {
        getPersistence().clearCache(pinHistory);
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
    public static Map<Serializable, PinHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PinHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PinHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PinHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PinHistory update(PinHistory pinHistory)
    {
        return getPersistence().update(pinHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PinHistory update(PinHistory pinHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(pinHistory, serviceContext);
    }


    /**
     * Returns all the pin histories where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching pin histories
     */
    public static List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns a range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of matching pin histories
     */
    public static List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pin histories
     */
    public static List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pin histories
     */
    public static List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<PinHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public static PinHistory findBySubscriberIndex_First(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public static PinHistory fetchBySubscriberIndex_First(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public static PinHistory findBySubscriberIndex_Last(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public static PinHistory fetchBySubscriberIndex_Last(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the pin histories before and after the current pin history in the ordered
     * set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param pinHistoryIndex the primary key of the current pin history
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public static PinHistory[] findBySubscriberIndex_PrevAndNext(long pinHistoryIndex, long subscriberIndex, long companyId,
            OrderByComparator<PinHistory> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findBySubscriberIndex_PrevAndNext(pinHistoryIndex, subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the pin histories where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public static void removeBySubscriberIndex(long subscriberIndex, long companyId)
    {
        getPersistence().removeBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the number of pin histories where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching pin histories
     */
    public static int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns all the pin histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pin histories
     */
    public static List<PinHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of matching pin histories
     */
    public static List<PinHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pin histories
     */
    public static List<PinHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pin histories
     */
    public static List<PinHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<PinHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public static PinHistory findByCompanyId_First(long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public static PinHistory fetchByCompanyId_First(long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public static PinHistory findByCompanyId_Last(long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public static PinHistory fetchByCompanyId_Last(long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the pin histories before and after the current pin history in the ordered
     * set where companyId = &#63;.
     *
     * @param pinHistoryIndex the primary key of the current pin history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public static PinHistory[] findByCompanyId_PrevAndNext(long pinHistoryIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(pinHistoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the pin histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of pin histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pin histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the pin history in the entity cache if it is enabled.
     *
     * @param pinHistory the pin history
     */
    public static void cacheResult(PinHistory pinHistory)
    {
        getPersistence().cacheResult(pinHistory);
    }


    /**
     * Caches the pin histories in the entity cache if it is enabled.
     *
     * @param pinHistories the pin histories
     */
    public static void cacheResult(List<PinHistory> pinHistories)
    {
        getPersistence().cacheResult(pinHistories);
    }


    /**
     * Creates a new pin history with the primary key. Does not add the pin history to the
     * database.
     *
     * @param pinHistoryIndex the primary key for the new pin history
     * @return the new pin history
     */
    public static PinHistory create(long pinHistoryIndex)
    {
        return getPersistence().create(pinHistoryIndex);
    }


    /**
     * Removes the pin history with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history that was removed
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public static PinHistory remove(long pinHistoryIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().remove(pinHistoryIndex);
    }


    public static PinHistory updateImpl(PinHistory pinHistory)
    {
        return getPersistence().updateImpl(pinHistory);
    }


    /**
     * Returns the pin history with the primary key or throws a
     * <code>NoSuchPinHistoryException</code> if it could not be found.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public static PinHistory findByPrimaryKey(long pinHistoryIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException
    {
        return getPersistence().findByPrimaryKey(pinHistoryIndex);
    }


    /**
     * Returns the pin history with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history, or <code>null</code> if a pin history with the primary key
     *         could not be found
     */
    public static PinHistory fetchByPrimaryKey(long pinHistoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(pinHistoryIndex);
    }


    /**
     * Returns all the pin histories.
     *
     * @return the pin histories
     */
    public static List<PinHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of pin histories
     */
    public static List<PinHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pin histories
     */
    public static List<PinHistory> findAll(int start, int end, OrderByComparator<PinHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pin histories
     */
    public static List<PinHistory> findAll(int start, int end, OrderByComparator<PinHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the pin histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of pin histories.
     *
     * @return the number of pin histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PinHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PinHistoryPersistence, PinHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PinHistoryPersistence.class);
        ServiceTracker<PinHistoryPersistence, PinHistoryPersistence> serviceTracker = new ServiceTracker<PinHistoryPersistence, PinHistoryPersistence>(
                bundle.getBundleContext(), PinHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}