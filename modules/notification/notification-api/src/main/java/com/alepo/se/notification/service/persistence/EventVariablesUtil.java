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

import com.alepo.se.notification.model.EventVariables;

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
 * The persistence utility for the event variables service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.EventVariablesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventVariablesPersistence
 * @generated
 */
public class EventVariablesUtil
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
    public static void clearCache(EventVariables eventVariables)
    {
        getPersistence().clearCache(eventVariables);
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
    public static Map<Serializable, EventVariables> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<EventVariables> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<EventVariables> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<EventVariables> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<EventVariables> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static EventVariables update(EventVariables eventVariables)
    {
        return getPersistence().update(eventVariables);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static EventVariables update(EventVariables eventVariables, ServiceContext serviceContext)
    {
        return getPersistence().update(eventVariables, serviceContext);
    }


    /**
     * Returns all the event variableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching event variableses
     */
    public static List<EventVariables> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the event variableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @return the range of matching event variableses
     */
    public static List<EventVariables> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the event variableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching event variableses
     */
    public static List<EventVariables> findByCompanyId(long companyId, int start, int end, OrderByComparator<EventVariables> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the event variableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching event variableses
     */
    public static List<EventVariables> findByCompanyId(long companyId, int start, int end, OrderByComparator<EventVariables> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event variables
     * @throws NoSuchEventVariablesException if a matching event variables could not be
     *             found
     */
    public static EventVariables findByCompanyId_First(long companyId, OrderByComparator<EventVariables> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventVariablesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event variables, or <code>null</code> if a matching
     *         event variables could not be found
     */
    public static EventVariables fetchByCompanyId_First(long companyId, OrderByComparator<EventVariables> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event variables
     * @throws NoSuchEventVariablesException if a matching event variables could not be
     *             found
     */
    public static EventVariables findByCompanyId_Last(long companyId, OrderByComparator<EventVariables> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEventVariablesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event variables, or <code>null</code> if a matching event
     *         variables could not be found
     */
    public static EventVariables fetchByCompanyId_Last(long companyId, OrderByComparator<EventVariables> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the event variableses before and after the current event variables in the
     * ordered set where companyId = &#63;.
     *
     * @param variableName the primary key of the current event variables
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    public static EventVariables[] findByCompanyId_PrevAndNext(String variableName, long companyId,
            OrderByComparator<EventVariables> orderByComparator) throws com.alepo.se.notification.exception.NoSuchEventVariablesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(variableName, companyId, orderByComparator);
    }


    /**
     * Removes all the event variableses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of event variableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching event variableses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the event variables in the entity cache if it is enabled.
     *
     * @param eventVariables the event variables
     */
    public static void cacheResult(EventVariables eventVariables)
    {
        getPersistence().cacheResult(eventVariables);
    }


    /**
     * Caches the event variableses in the entity cache if it is enabled.
     *
     * @param eventVariableses the event variableses
     */
    public static void cacheResult(List<EventVariables> eventVariableses)
    {
        getPersistence().cacheResult(eventVariableses);
    }


    /**
     * Creates a new event variables with the primary key. Does not add the event
     * variables to the database.
     *
     * @param variableName the primary key for the new event variables
     * @return the new event variables
     */
    public static EventVariables create(String variableName)
    {
        return getPersistence().create(variableName);
    }


    /**
     * Removes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables that was removed
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    public static EventVariables remove(String variableName) throws com.alepo.se.notification.exception.NoSuchEventVariablesException
    {
        return getPersistence().remove(variableName);
    }


    public static EventVariables updateImpl(EventVariables eventVariables)
    {
        return getPersistence().updateImpl(eventVariables);
    }


    /**
     * Returns the event variables with the primary key or throws a
     * <code>NoSuchEventVariablesException</code> if it could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    public static EventVariables findByPrimaryKey(String variableName) throws com.alepo.se.notification.exception.NoSuchEventVariablesException
    {
        return getPersistence().findByPrimaryKey(variableName);
    }


    /**
     * Returns the event variables with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables, or <code>null</code> if a event variables with the
     *         primary key could not be found
     */
    public static EventVariables fetchByPrimaryKey(String variableName)
    {
        return getPersistence().fetchByPrimaryKey(variableName);
    }


    /**
     * Returns all the event variableses.
     *
     * @return the event variableses
     */
    public static List<EventVariables> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @return the range of event variableses
     */
    public static List<EventVariables> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of event variableses
     */
    public static List<EventVariables> findAll(int start, int end, OrderByComparator<EventVariables> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of event variableses
     */
    public static List<EventVariables> findAll(int start, int end, OrderByComparator<EventVariables> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the event variableses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of event variableses.
     *
     * @return the number of event variableses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EventVariablesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EventVariablesPersistence, EventVariablesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EventVariablesPersistence.class);
        ServiceTracker<EventVariablesPersistence, EventVariablesPersistence> serviceTracker = new ServiceTracker<EventVariablesPersistence, EventVariablesPersistence>(
                bundle.getBundleContext(), EventVariablesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}