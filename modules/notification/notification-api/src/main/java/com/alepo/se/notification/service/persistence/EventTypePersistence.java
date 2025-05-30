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

import com.alepo.se.notification.exception.NoSuchEventTypeException;
import com.alepo.se.notification.model.EventType;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the event type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventTypeUtil
 * @generated
 */
@ProviderType
public interface EventTypePersistence extends BasePersistence<EventType>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link EventTypeUtil}
     * to access the event type persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the event types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching event types
     */
    public java.util.List<EventType> findByCompanyId(long companyId);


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
    public java.util.List<EventType> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<EventType> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator);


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
    public java.util.List<EventType> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event type
     * @throws NoSuchEventTypeException if a matching event type could not be found
     */
    public EventType findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator)
            throws NoSuchEventTypeException;


    /**
     * Returns the first event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event type, or <code>null</code> if a matching event
     *         type could not be found
     */
    public EventType fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator);


    /**
     * Returns the last event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event type
     * @throws NoSuchEventTypeException if a matching event type could not be found
     */
    public EventType findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator)
            throws NoSuchEventTypeException;


    /**
     * Returns the last event type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event type, or <code>null</code> if a matching event type
     *         could not be found
     */
    public EventType fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator);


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
    public EventType[] findByCompanyId_PrevAndNext(int eventtypeid, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator) throws NoSuchEventTypeException;


    /**
     * Removes all the event types where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of event types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching event types
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the event type in the entity cache if it is enabled.
     *
     * @param eventType the event type
     */
    public void cacheResult(EventType eventType);


    /**
     * Caches the event types in the entity cache if it is enabled.
     *
     * @param eventTypes the event types
     */
    public void cacheResult(java.util.List<EventType> eventTypes);


    /**
     * Creates a new event type with the primary key. Does not add the event type to the
     * database.
     *
     * @param eventtypeid the primary key for the new event type
     * @return the new event type
     */
    public EventType create(int eventtypeid);


    /**
     * Removes the event type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type that was removed
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    public EventType remove(int eventtypeid) throws NoSuchEventTypeException;


    public EventType updateImpl(EventType eventType);


    /**
     * Returns the event type with the primary key or throws a
     * <code>NoSuchEventTypeException</code> if it could not be found.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    public EventType findByPrimaryKey(int eventtypeid) throws NoSuchEventTypeException;


    /**
     * Returns the event type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type, or <code>null</code> if a event type with the primary key
     *         could not be found
     */
    public EventType fetchByPrimaryKey(int eventtypeid);


    /**
     * Returns all the event types.
     *
     * @return the event types
     */
    public java.util.List<EventType> findAll();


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
    public java.util.List<EventType> findAll(int start, int end);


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
    public java.util.List<EventType> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator);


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
    public java.util.List<EventType> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EventType> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the event types from the database.
     */
    public void removeAll();


    /**
     * Returns the number of event types.
     *
     * @return the number of event types
     */
    public int countAll();
}