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

import com.alepo.se.notification.exception.NoSuchEventException;
import com.alepo.se.notification.model.Event;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the event service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventUtil
 * @generated
 */
@ProviderType
public interface EventPersistence extends BasePersistence<Event>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link EventUtil} to
     * access the event persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the events where eventname = &#63; and companyId = &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @return the matching events
     */
    public java.util.List<Event> findByEventNameAndCompanyId(String eventname, long companyId);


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
    public java.util.List<Event> findByEventNameAndCompanyId(String eventname, long companyId, int start, int end);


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
    public java.util.List<Event> findByEventNameAndCompanyId(String eventname, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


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
    public java.util.List<Event> findByEventNameAndCompanyId(String eventname, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator, boolean useFinderCache);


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
    public Event findByEventNameAndCompanyId_First(String eventname, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator) throws NoSuchEventException;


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
    public Event fetchByEventNameAndCompanyId_First(String eventname, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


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
    public Event findByEventNameAndCompanyId_Last(String eventname, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator) throws NoSuchEventException;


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
    public Event fetchByEventNameAndCompanyId_Last(String eventname, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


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
    public Event[] findByEventNameAndCompanyId_PrevAndNext(long eventIndex, String eventname, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator) throws NoSuchEventException;


    /**
     * Removes all the events where eventname = &#63; and companyId = &#63; from the
     * database.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     */
    public void removeByEventNameAndCompanyId(String eventname, long companyId);


    /**
     * Returns the number of events where eventname = &#63; and companyId = &#63;.
     *
     * @param eventname the eventname
     * @param companyId the company ID
     * @return the number of matching events
     */
    public int countByEventNameAndCompanyId(String eventname, long companyId);


    /**
     * Returns all the events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching events
     */
    public java.util.List<Event> findByCompanyId(long companyId);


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
    public java.util.List<Event> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<Event> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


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
    public java.util.List<Event> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event
     * @throws NoSuchEventException if a matching event could not be found
     */
    public Event findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator)
            throws NoSuchEventException;


    /**
     * Returns the first event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event, or <code>null</code> if a matching event could
     *         not be found
     */
    public Event fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


    /**
     * Returns the last event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event
     * @throws NoSuchEventException if a matching event could not be found
     */
    public Event findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator)
            throws NoSuchEventException;


    /**
     * Returns the last event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event, or <code>null</code> if a matching event could not
     *         be found
     */
    public Event fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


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
    public Event[] findByCompanyId_PrevAndNext(long eventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator) throws NoSuchEventException;


    /**
     * Removes all the events where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching events
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the event in the entity cache if it is enabled.
     *
     * @param event the event
     */
    public void cacheResult(Event event);


    /**
     * Caches the events in the entity cache if it is enabled.
     *
     * @param events the events
     */
    public void cacheResult(java.util.List<Event> events);


    /**
     * Creates a new event with the primary key. Does not add the event to the database.
     *
     * @param eventIndex the primary key for the new event
     * @return the new event
     */
    public Event create(long eventIndex);


    /**
     * Removes the event with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param eventIndex the primary key of the event
     * @return the event that was removed
     * @throws NoSuchEventException if a event with the primary key could not be found
     */
    public Event remove(long eventIndex) throws NoSuchEventException;


    public Event updateImpl(Event event);


    /**
     * Returns the event with the primary key or throws a
     * <code>NoSuchEventException</code> if it could not be found.
     *
     * @param eventIndex the primary key of the event
     * @return the event
     * @throws NoSuchEventException if a event with the primary key could not be found
     */
    public Event findByPrimaryKey(long eventIndex) throws NoSuchEventException;


    /**
     * Returns the event with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param eventIndex the primary key of the event
     * @return the event, or <code>null</code> if a event with the primary key could not
     *         be found
     */
    public Event fetchByPrimaryKey(long eventIndex);


    /**
     * Returns all the events.
     *
     * @return the events
     */
    public java.util.List<Event> findAll();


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
    public java.util.List<Event> findAll(int start, int end);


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
    public java.util.List<Event> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator);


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
    public java.util.List<Event> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Event> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the events from the database.
     */
    public void removeAll();


    /**
     * Returns the number of events.
     *
     * @return the number of events
     */
    public int countAll();
}