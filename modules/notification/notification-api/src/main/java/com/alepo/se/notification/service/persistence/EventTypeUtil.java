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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.model.EventType;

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
 * The persistence utility for the event type service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.EventTypePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventTypePersistence
 * @generated
 */
public class EventTypeUtil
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
    public static void clearCache(EventType eventType)
    {
        getPersistence().clearCache(eventType);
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
    public static Map<Serializable, EventType> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<EventType> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<EventType> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<EventType> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<EventType> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static EventType update(EventType eventType)
    {
        return getPersistence().update(eventType);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static EventType update(EventType eventType, ServiceContext serviceContext)
    {
        return getPersistence().update(eventType, serviceContext);
    }


    /**
     * Returns all the event types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching event types
     */
    public static List<EventType> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the event types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @return the range of matching event types
     */
    public static List<EventType> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the event types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching event types
     */
    public static List<EventType> findByCompanyId(long companyId, int start, int end, OrderByComparator<EventType> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the event types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching event types
     */
    public static List<EventType> findByCompanyId(long companyId, int start, int end, OrderByComparator<EventType> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event type
     * @throws NoSuchEventTypeException if a matching event type could not be found
     */
    public static EventType findByCompanyId_First(long companyId, OrderByComparator<EventType> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventTypeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event type, or <code>null</code> if a matching event
     *         type could not be found
     */
    public static EventType fetchByCompanyId_First(long companyId, OrderByComparator<EventType> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event type
     * @throws NoSuchEventTypeException if a matching event type could not be found
     */
    public static EventType findByCompanyId_Last(long companyId, OrderByComparator<EventType> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventTypeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event type, or <code>null</code> if a matching event type
     *         could not be found
     */
    public static EventType fetchByCompanyId_Last(long companyId, OrderByComparator<EventType> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the event types before and after the current event type in the ordered set
     * where companyId = &#63;.
     *
     * @param eventtypeid the primary key of the current event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next event type
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    public static EventType[] findByCompanyId_PrevAndNext(int eventtypeid, long companyId, OrderByComparator<EventType> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventTypeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(eventtypeid, companyId, orderByComparator);
    }


    /**
     * Removes all the event types where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of event types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching event types
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the event type in the entity cache if it is enabled.
     *
     * @param eventType the event type
     */
    public static void cacheResult(EventType eventType)
    {
        getPersistence().cacheResult(eventType);
    }


    /**
     * Caches the event types in the entity cache if it is enabled.
     *
     * @param eventTypes the event types
     */
    public static void cacheResult(List<EventType> eventTypes)
    {
        getPersistence().cacheResult(eventTypes);
    }


    /**
     * Creates a new event type with the primary key. Does not add the event type to the
     * database.
     *
     * @param eventtypeid the primary key for the new event type
     * @return the new event type
     */
    public static EventType create(int eventtypeid)
    {
        return getPersistence().create(eventtypeid);
    }


    /**
     * Removes the event type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type that was removed
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    public static EventType remove(int eventtypeid) throws com.alepo.se.notification.exception.NoSuchEventTypeException
    {
        return getPersistence().remove(eventtypeid);
    }


    public static EventType updateImpl(EventType eventType)
    {
        return getPersistence().updateImpl(eventType);
    }


    /**
     * Returns the event type with the primary key or throws a
     * <code>NoSuchEventTypeException</code> if it could not be found.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    public static EventType findByPrimaryKey(int eventtypeid) throws com.alepo.se.notification.exception.NoSuchEventTypeException
    {
        return getPersistence().findByPrimaryKey(eventtypeid);
    }


    /**
     * Returns the event type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type, or <code>null</code> if a event type with the primary key
     *         could not be found
     */
    public static EventType fetchByPrimaryKey(int eventtypeid)
    {
        return getPersistence().fetchByPrimaryKey(eventtypeid);
    }


    /**
     * Returns all the event types.
     *
     * @return the event types
     */
    public static List<EventType> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the event types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @return the range of event types
     */
    public static List<EventType> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the event types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of event types
     */
    public static List<EventType> findAll(int start, int end, OrderByComparator<EventType> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the event types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of event types
     */
    public static List<EventType> findAll(int start, int end, OrderByComparator<EventType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the event types from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of event types.
     *
     * @return the number of event types
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EventTypePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EventTypePersistence, EventTypePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EventTypePersistence.class);
        ServiceTracker<EventTypePersistence, EventTypePersistence> serviceTracker = new ServiceTracker<EventTypePersistence, EventTypePersistence>(
                bundle.getBundleContext(), EventTypePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}