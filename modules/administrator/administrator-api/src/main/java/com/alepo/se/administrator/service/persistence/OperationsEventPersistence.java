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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the operations event service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsEventUtil
 * @generated
 */
@ProviderType
public interface OperationsEventPersistence extends BasePersistence<OperationsEvent>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * OperationsEventUtil} to access the operations event persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchOperationsEventException</code> if it could not be found.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the matching operations event
     * @throws NoSuchOperationsEventException if a matching operations event could not be
     *             found
     */
    public OperationsEvent findByCommandName(String commandName, long companyId) throws NoSuchOperationsEventException;


    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public OperationsEvent fetchByCommandName(String commandName, long companyId);


    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public OperationsEvent fetchByCommandName(String commandName, long companyId, boolean useFinderCache);


    /**
     * Removes the operations event where commandName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the operations event that was removed
     */
    public OperationsEvent removeByCommandName(String commandName, long companyId) throws NoSuchOperationsEventException;


    /**
     * Returns the number of operations events where commandName = &#63; and companyId =
     * &#63;.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the number of matching operations events
     */
    public int countByCommandName(String commandName, long companyId);


    /**
     * Returns all the operations events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations events
     */
    public java.util.List<OperationsEvent> findByCompanyId(long companyId);


    /**
     * Returns a range of all the operations events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @return the range of matching operations events
     */
    public java.util.List<OperationsEvent> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the operations events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations events
     */
    public java.util.List<OperationsEvent> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator);


    /**
     * Returns an ordered range of all the operations events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations events
     */
    public java.util.List<OperationsEvent> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations event
     * @throws NoSuchOperationsEventException if a matching operations event could not be
     *             found
     */
    public OperationsEvent findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator)
            throws NoSuchOperationsEventException;


    /**
     * Returns the first operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public OperationsEvent fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator);


    /**
     * Returns the last operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations event
     * @throws NoSuchOperationsEventException if a matching operations event could not be
     *             found
     */
    public OperationsEvent findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator)
            throws NoSuchOperationsEventException;


    /**
     * Returns the last operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public OperationsEvent fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator);


    /**
     * Returns the operations events before and after the current operations event in the
     * ordered set where companyId = &#63;.
     *
     * @param operationsEventIndex the primary key of the current operations event
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations event
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    public OperationsEvent[] findByCompanyId_PrevAndNext(long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator) throws NoSuchOperationsEventException;


    /**
     * Removes all the operations events where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of operations events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations events
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the operations event in the entity cache if it is enabled.
     *
     * @param operationsEvent the operations event
     */
    public void cacheResult(OperationsEvent operationsEvent);


    /**
     * Caches the operations events in the entity cache if it is enabled.
     *
     * @param operationsEvents the operations events
     */
    public void cacheResult(java.util.List<OperationsEvent> operationsEvents);


    /**
     * Creates a new operations event with the primary key. Does not add the operations
     * event to the database.
     *
     * @param operationsEventIndex the primary key for the new operations event
     * @return the new operations event
     */
    public OperationsEvent create(long operationsEventIndex);


    /**
     * Removes the operations event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event that was removed
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    public OperationsEvent remove(long operationsEventIndex) throws NoSuchOperationsEventException;


    public OperationsEvent updateImpl(OperationsEvent operationsEvent);


    /**
     * Returns the operations event with the primary key or throws a
     * <code>NoSuchOperationsEventException</code> if it could not be found.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    public OperationsEvent findByPrimaryKey(long operationsEventIndex) throws NoSuchOperationsEventException;


    /**
     * Returns the operations event with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event, or <code>null</code> if a operations event with the
     *         primary key could not be found
     */
    public OperationsEvent fetchByPrimaryKey(long operationsEventIndex);


    /**
     * Returns all the operations events.
     *
     * @return the operations events
     */
    public java.util.List<OperationsEvent> findAll();


    /**
     * Returns a range of all the operations events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @return the range of operations events
     */
    public java.util.List<OperationsEvent> findAll(int start, int end);


    /**
     * Returns an ordered range of all the operations events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operations events
     */
    public java.util.List<OperationsEvent> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator);


    /**
     * Returns an ordered range of all the operations events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operations events
     */
    public java.util.List<OperationsEvent> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsEvent> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the operations events from the database.
     */
    public void removeAll();


    /**
     * Returns the number of operations events.
     *
     * @return the number of operations events
     */
    public int countAll();
}