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

import com.alepo.se.administrator.exception.NoSuchActionLogException;
import com.alepo.se.administrator.model.ActionLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the action log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ActionLogUtil
 * @generated
 */
@ProviderType
public interface ActionLogPersistence extends BasePersistence<ActionLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link ActionLogUtil}
     * to access the action log persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the action logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching action logs
     */
    public java.util.List<ActionLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the action logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ActionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @return the range of matching action logs
     */
    public java.util.List<ActionLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the action logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ActionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching action logs
     */
    public java.util.List<ActionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator);


    /**
     * Returns an ordered range of all the action logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ActionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching action logs
     */
    public java.util.List<ActionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first action log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching action log
     * @throws NoSuchActionLogException if a matching action log could not be found
     */
    public ActionLog findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator)
            throws NoSuchActionLogException;


    /**
     * Returns the first action log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching action log, or <code>null</code> if a matching action
     *         log could not be found
     */
    public ActionLog fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator);


    /**
     * Returns the last action log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching action log
     * @throws NoSuchActionLogException if a matching action log could not be found
     */
    public ActionLog findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator)
            throws NoSuchActionLogException;


    /**
     * Returns the last action log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching action log, or <code>null</code> if a matching action log
     *         could not be found
     */
    public ActionLog fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator);


    /**
     * Returns the action logs before and after the current action log in the ordered set
     * where companyId = &#63;.
     *
     * @param actionLogIndex the primary key of the current action log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next action log
     * @throws NoSuchActionLogException if a action log with the primary key could not be
     *             found
     */
    public ActionLog[] findByCompanyId_PrevAndNext(long actionLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator) throws NoSuchActionLogException;


    /**
     * Removes all the action logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of action logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching action logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the action log in the entity cache if it is enabled.
     *
     * @param actionLog the action log
     */
    public void cacheResult(ActionLog actionLog);


    /**
     * Caches the action logs in the entity cache if it is enabled.
     *
     * @param actionLogs the action logs
     */
    public void cacheResult(java.util.List<ActionLog> actionLogs);


    /**
     * Creates a new action log with the primary key. Does not add the action log to the
     * database.
     *
     * @param actionLogIndex the primary key for the new action log
     * @return the new action log
     */
    public ActionLog create(long actionLogIndex);


    /**
     * Removes the action log with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param actionLogIndex the primary key of the action log
     * @return the action log that was removed
     * @throws NoSuchActionLogException if a action log with the primary key could not be
     *             found
     */
    public ActionLog remove(long actionLogIndex) throws NoSuchActionLogException;


    public ActionLog updateImpl(ActionLog actionLog);


    /**
     * Returns the action log with the primary key or throws a
     * <code>NoSuchActionLogException</code> if it could not be found.
     *
     * @param actionLogIndex the primary key of the action log
     * @return the action log
     * @throws NoSuchActionLogException if a action log with the primary key could not be
     *             found
     */
    public ActionLog findByPrimaryKey(long actionLogIndex) throws NoSuchActionLogException;


    /**
     * Returns the action log with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param actionLogIndex the primary key of the action log
     * @return the action log, or <code>null</code> if a action log with the primary key
     *         could not be found
     */
    public ActionLog fetchByPrimaryKey(long actionLogIndex);


    /**
     * Returns all the action logs.
     *
     * @return the action logs
     */
    public java.util.List<ActionLog> findAll();


    /**
     * Returns a range of all the action logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ActionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @return the range of action logs
     */
    public java.util.List<ActionLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the action logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ActionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of action logs
     */
    public java.util.List<ActionLog> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator);


    /**
     * Returns an ordered range of all the action logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ActionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of action logs
     */
    public java.util.List<ActionLog> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ActionLog> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the action logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of action logs.
     *
     * @return the number of action logs
     */
    public int countAll();
}