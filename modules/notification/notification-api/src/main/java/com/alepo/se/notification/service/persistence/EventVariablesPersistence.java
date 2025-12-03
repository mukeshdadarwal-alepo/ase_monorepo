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

import com.alepo.se.notification.exception.NoSuchEventVariablesException;
import com.alepo.se.notification.model.EventVariables;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the event variables service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventVariablesUtil
 * @generated
 */
@ProviderType
public interface EventVariablesPersistence extends BasePersistence<EventVariables>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * EventVariablesUtil} to access the event variables persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the event variableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching event variableses
     */
    public java.util.List<EventVariables> findByCompanyId(long companyId);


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
    public java.util.List<EventVariables> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<EventVariables> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator);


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
    public java.util.List<EventVariables> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator, boolean useFinderCache);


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
    public EventVariables findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator)
            throws NoSuchEventVariablesException;


    /**
     * Returns the first event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event variables, or <code>null</code> if a matching
     *         event variables could not be found
     */
    public EventVariables fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator);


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
    public EventVariables findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator)
            throws NoSuchEventVariablesException;


    /**
     * Returns the last event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event variables, or <code>null</code> if a matching event
     *         variables could not be found
     */
    public EventVariables fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator);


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
    public EventVariables[] findByCompanyId_PrevAndNext(String variableName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator) throws NoSuchEventVariablesException;


    /**
     * Removes all the event variableses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of event variableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching event variableses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the event variables in the entity cache if it is enabled.
     *
     * @param eventVariables the event variables
     */
    public void cacheResult(EventVariables eventVariables);


    /**
     * Caches the event variableses in the entity cache if it is enabled.
     *
     * @param eventVariableses the event variableses
     */
    public void cacheResult(java.util.List<EventVariables> eventVariableses);


    /**
     * Creates a new event variables with the primary key. Does not add the event
     * variables to the database.
     *
     * @param variableName the primary key for the new event variables
     * @return the new event variables
     */
    public EventVariables create(String variableName);


    /**
     * Removes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables that was removed
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    public EventVariables remove(String variableName) throws NoSuchEventVariablesException;


    public EventVariables updateImpl(EventVariables eventVariables);


    /**
     * Returns the event variables with the primary key or throws a
     * <code>NoSuchEventVariablesException</code> if it could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    public EventVariables findByPrimaryKey(String variableName) throws NoSuchEventVariablesException;


    /**
     * Returns the event variables with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables, or <code>null</code> if a event variables with the
     *         primary key could not be found
     */
    public EventVariables fetchByPrimaryKey(String variableName);


    /**
     * Returns all the event variableses.
     *
     * @return the event variableses
     */
    public java.util.List<EventVariables> findAll();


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
    public java.util.List<EventVariables> findAll(int start, int end);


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
    public java.util.List<EventVariables> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator);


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
    public java.util.List<EventVariables> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EventVariables> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the event variableses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of event variableses.
     *
     * @return the number of event variableses
     */
    public int countAll();
}