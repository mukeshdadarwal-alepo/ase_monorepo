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

import com.alepo.se.administrator.model.OperationsEvent;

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
 * The persistence utility for the operations event service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.OperationsEventPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsEventPersistence
 * @generated
 */
public class OperationsEventUtil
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
    public static void clearCache(OperationsEvent operationsEvent)
    {
        getPersistence().clearCache(operationsEvent);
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
    public static Map<Serializable, OperationsEvent> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<OperationsEvent> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<OperationsEvent> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<OperationsEvent> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<OperationsEvent> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static OperationsEvent update(OperationsEvent operationsEvent)
    {
        return getPersistence().update(operationsEvent);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static OperationsEvent update(OperationsEvent operationsEvent, ServiceContext serviceContext)
    {
        return getPersistence().update(operationsEvent, serviceContext);
    }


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
    public static OperationsEvent findByCommandName(String commandName, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().findByCommandName(commandName, companyId);
    }


    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public static OperationsEvent fetchByCommandName(String commandName, long companyId)
    {
        return getPersistence().fetchByCommandName(commandName, companyId);
    }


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
    public static OperationsEvent fetchByCommandName(String commandName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByCommandName(commandName, companyId, useFinderCache);
    }


    /**
     * Removes the operations event where commandName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the operations event that was removed
     */
    public static OperationsEvent removeByCommandName(String commandName, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().removeByCommandName(commandName, companyId);
    }


    /**
     * Returns the number of operations events where commandName = &#63; and companyId =
     * &#63;.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the number of matching operations events
     */
    public static int countByCommandName(String commandName, long companyId)
    {
        return getPersistence().countByCommandName(commandName, companyId);
    }


    /**
     * Returns all the operations events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations events
     */
    public static List<OperationsEvent> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<OperationsEvent> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<OperationsEvent> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsEvent> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<OperationsEvent> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsEvent> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static OperationsEvent findByCompanyId_First(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public static OperationsEvent fetchByCompanyId_First(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static OperationsEvent findByCompanyId_Last(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    public static OperationsEvent fetchByCompanyId_Last(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static OperationsEvent[] findByCompanyId_PrevAndNext(long operationsEventIndex, long companyId,
            OrderByComparator<OperationsEvent> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().findByCompanyId_PrevAndNext(operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the operations events where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of operations events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations events
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the operations event in the entity cache if it is enabled.
     *
     * @param operationsEvent the operations event
     */
    public static void cacheResult(OperationsEvent operationsEvent)
    {
        getPersistence().cacheResult(operationsEvent);
    }


    /**
     * Caches the operations events in the entity cache if it is enabled.
     *
     * @param operationsEvents the operations events
     */
    public static void cacheResult(List<OperationsEvent> operationsEvents)
    {
        getPersistence().cacheResult(operationsEvents);
    }


    /**
     * Creates a new operations event with the primary key. Does not add the operations
     * event to the database.
     *
     * @param operationsEventIndex the primary key for the new operations event
     * @return the new operations event
     */
    public static OperationsEvent create(long operationsEventIndex)
    {
        return getPersistence().create(operationsEventIndex);
    }


    /**
     * Removes the operations event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event that was removed
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    public static OperationsEvent remove(long operationsEventIndex) throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().remove(operationsEventIndex);
    }


    public static OperationsEvent updateImpl(OperationsEvent operationsEvent)
    {
        return getPersistence().updateImpl(operationsEvent);
    }


    /**
     * Returns the operations event with the primary key or throws a
     * <code>NoSuchOperationsEventException</code> if it could not be found.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    public static OperationsEvent findByPrimaryKey(long operationsEventIndex)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException
    {
        return getPersistence().findByPrimaryKey(operationsEventIndex);
    }


    /**
     * Returns the operations event with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event, or <code>null</code> if a operations event with the
     *         primary key could not be found
     */
    public static OperationsEvent fetchByPrimaryKey(long operationsEventIndex)
    {
        return getPersistence().fetchByPrimaryKey(operationsEventIndex);
    }


    /**
     * Returns all the operations events.
     *
     * @return the operations events
     */
    public static List<OperationsEvent> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<OperationsEvent> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<OperationsEvent> findAll(int start, int end, OrderByComparator<OperationsEvent> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<OperationsEvent> findAll(int start, int end, OrderByComparator<OperationsEvent> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the operations events from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of operations events.
     *
     * @return the number of operations events
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static OperationsEventPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<OperationsEventPersistence, OperationsEventPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(OperationsEventPersistence.class);
        ServiceTracker<OperationsEventPersistence, OperationsEventPersistence> serviceTracker = new ServiceTracker<OperationsEventPersistence, OperationsEventPersistence>(
                bundle.getBundleContext(), OperationsEventPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}