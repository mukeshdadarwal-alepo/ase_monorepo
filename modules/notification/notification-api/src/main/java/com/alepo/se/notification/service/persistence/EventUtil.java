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

import com.alepo.se.notification.model.Event;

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
 * The persistence utility for the event service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.EventPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventPersistence
 * @generated
 */
public class EventUtil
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
    public static void clearCache(Event event)
    {
        getPersistence().clearCache(event);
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
    public static Map<Serializable, Event> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Event> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Event> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Event> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Event update(Event event)
    {
        return getPersistence().update(event);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Event update(Event event, ServiceContext serviceContext)
    {
        return getPersistence().update(event, serviceContext);
    }


    /**
     * Returns all the events where eventname = &#63; and companyId = &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @return the matching events
     */
    public static List<Event> findByEventNameAndCompanyId(String eventname, long companyId)
    {
        return getPersistence().findByEventNameAndCompanyId(eventname, companyId);
    }


    /**
     * Returns a range of all the events where eventname = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @return the range of matching events
     */
    public static List<Event> findByEventNameAndCompanyId(String eventname, long companyId, int start, int end)
    {
        return getPersistence().findByEventNameAndCompanyId(eventname, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the events where eventname = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching events
     */
    public static List<Event> findByEventNameAndCompanyId(String eventname, long companyId, int start, int end,
            OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().findByEventNameAndCompanyId(eventname, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the events where eventname = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching events
     */
    public static List<Event> findByEventNameAndCompanyId(String eventname, long companyId, int start, int end,
            OrderByComparator<Event> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEventNameAndCompanyId(eventname, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first event in the ordered set where eventname = &#63; and companyId =
     * &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event
     * @throws NoSuchEventException if a matching event could not be found
     */
    public static Event findByEventNameAndCompanyId_First(String eventname, long companyId, OrderByComparator<Event> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByEventNameAndCompanyId_First(eventname, companyId, orderByComparator);
    }


    /**
     * Returns the first event in the ordered set where eventname = &#63; and companyId =
     * &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event, or <code>null</code> if a matching event could
     *         not be found
     */
    public static Event fetchByEventNameAndCompanyId_First(String eventname, long companyId, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().fetchByEventNameAndCompanyId_First(eventname, companyId, orderByComparator);
    }


    /**
     * Returns the last event in the ordered set where eventname = &#63; and companyId =
     * &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event
     * @throws NoSuchEventException if a matching event could not be found
     */
    public static Event findByEventNameAndCompanyId_Last(String eventname, long companyId, OrderByComparator<Event> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByEventNameAndCompanyId_Last(eventname, companyId, orderByComparator);
    }


    /**
     * Returns the last event in the ordered set where eventname = &#63; and companyId =
     * &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event, or <code>null</code> if a matching event could not
     *         be found
     */
    public static Event fetchByEventNameAndCompanyId_Last(String eventname, long companyId, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().fetchByEventNameAndCompanyId_Last(eventname, companyId, orderByComparator);
    }


    /**
     * Returns the events before and after the current event in the ordered set where
     * eventname = &#63; and companyId = &#63;.
     *
     * @param eventIndex the primary key of the current event
     * @param eventname the eventname
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next event
     * @throws NoSuchEventException if a event with the primary key could not be found
     */
    public static Event[] findByEventNameAndCompanyId_PrevAndNext(long eventIndex, String eventname, long companyId,
            OrderByComparator<Event> orderByComparator) throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByEventNameAndCompanyId_PrevAndNext(eventIndex, eventname, companyId, orderByComparator);
    }


    /**
     * Removes all the events where eventname = &#63; and companyId = &#63; from the
     * database.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     */
    public static void removeByEventNameAndCompanyId(String eventname, long companyId)
    {
        getPersistence().removeByEventNameAndCompanyId(eventname, companyId);
    }


    /**
     * Returns the number of events where eventname = &#63; and companyId = &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @return the number of matching events
     */
    public static int countByEventNameAndCompanyId(String eventname, long companyId)
    {
        return getPersistence().countByEventNameAndCompanyId(eventname, companyId);
    }


    /**
     * Returns all the events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching events
     */
    public static List<Event> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @return the range of matching events
     */
    public static List<Event> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching events
     */
    public static List<Event> findByCompanyId(long companyId, int start, int end, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching events
     */
    public static List<Event> findByCompanyId(long companyId, int start, int end, OrderByComparator<Event> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event
     * @throws NoSuchEventException if a matching event could not be found
     */
    public static Event findByCompanyId_First(long companyId, OrderByComparator<Event> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event, or <code>null</code> if a matching event could
     *         not be found
     */
    public static Event fetchByCompanyId_First(long companyId, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event
     * @throws NoSuchEventException if a matching event could not be found
     */
    public static Event findByCompanyId_Last(long companyId, OrderByComparator<Event> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event, or <code>null</code> if a matching event could not
     *         be found
     */
    public static Event fetchByCompanyId_Last(long companyId, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the events before and after the current event in the ordered set where
     * companyId = &#63;.
     *
     * @param eventIndex the primary key of the current event
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next event
     * @throws NoSuchEventException if a event with the primary key could not be found
     */
    public static Event[] findByCompanyId_PrevAndNext(long eventIndex, long companyId, OrderByComparator<Event> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByCompanyId_PrevAndNext(eventIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the events where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching events
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the event in the entity cache if it is enabled.
     *
     * @param event the event
     */
    public static void cacheResult(Event event)
    {
        getPersistence().cacheResult(event);
    }


    /**
     * Caches the events in the entity cache if it is enabled.
     *
     * @param events the events
     */
    public static void cacheResult(List<Event> events)
    {
        getPersistence().cacheResult(events);
    }


    /**
     * Creates a new event with the primary key. Does not add the event to the database.
     *
     * @param eventIndex the primary key for the new event
     * @return the new event
     */
    public static Event create(long eventIndex)
    {
        return getPersistence().create(eventIndex);
    }


    /**
     * Removes the event with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param eventIndex the primary key of the event
     * @return the event that was removed
     * @throws NoSuchEventException if a event with the primary key could not be found
     */
    public static Event remove(long eventIndex) throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().remove(eventIndex);
    }


    public static Event updateImpl(Event event)
    {
        return getPersistence().updateImpl(event);
    }


    /**
     * Returns the event with the primary key or throws a
     * <code>NoSuchEventException</code> if it could not be found.
     *
     * @param eventIndex the primary key of the event
     * @return the event
     * @throws NoSuchEventException if a event with the primary key could not be found
     */
    public static Event findByPrimaryKey(long eventIndex) throws com.alepo.se.notification.exception.NoSuchEventException
    {
        return getPersistence().findByPrimaryKey(eventIndex);
    }


    /**
     * Returns the event with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param eventIndex the primary key of the event
     * @return the event, or <code>null</code> if a event with the primary key could not
     *         be found
     */
    public static Event fetchByPrimaryKey(long eventIndex)
    {
        return getPersistence().fetchByPrimaryKey(eventIndex);
    }


    /**
     * Returns all the events.
     *
     * @return the events
     */
    public static List<Event> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @return the range of events
     */
    public static List<Event> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of events
     */
    public static List<Event> findAll(int start, int end, OrderByComparator<Event> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of events
     * @param end the upper bound of the range of events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of events
     */
    public static List<Event> findAll(int start, int end, OrderByComparator<Event> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the events from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of events.
     *
     * @return the number of events
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EventPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EventPersistence, EventPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EventPersistence.class);
        ServiceTracker<EventPersistence, EventPersistence> serviceTracker = new ServiceTracker<EventPersistence, EventPersistence>(
                bundle.getBundleContext(), EventPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}