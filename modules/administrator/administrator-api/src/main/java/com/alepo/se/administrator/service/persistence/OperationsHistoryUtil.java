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

import com.alepo.se.administrator.model.OperationsHistory;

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
 * The persistence utility for the operations history service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.OperationsHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistoryPersistence
 * @generated
 */
public class OperationsHistoryUtil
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
    public static void clearCache(OperationsHistory operationsHistory)
    {
        getPersistence().clearCache(operationsHistory);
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
    public static Map<Serializable, OperationsHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<OperationsHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<OperationsHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<OperationsHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static OperationsHistory update(OperationsHistory operationsHistory)
    {
        return getPersistence().update(operationsHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static OperationsHistory update(OperationsHistory operationsHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(operationsHistory, serviceContext);
    }


    /**
     * Returns all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the matching operations histories
     */
    public static List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId)
    {
        return getPersistence().findByUserAndEventIndex(userIndex, operationsEventIndex, companyId);
    }


    /**
     * Returns a range of all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of matching operations histories
     */
    public static List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end)
    {
        return getPersistence().findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the operations histories where userIndex = &#63;
     * and operationsEventIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations histories
     */
    public static List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the operations histories where userIndex = &#63;
     * and operationsEventIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations histories
     */
    public static List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    public static OperationsHistory findByUserAndEventIndex_First(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByUserAndEventIndex_First(userIndex, operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    public static OperationsHistory fetchByUserAndEventIndex_First(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().fetchByUserAndEventIndex_First(userIndex, operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    public static OperationsHistory findByUserAndEventIndex_Last(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByUserAndEventIndex_Last(userIndex, operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    public static OperationsHistory fetchByUserAndEventIndex_Last(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().fetchByUserAndEventIndex_Last(userIndex, operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the operations histories before and after the current operations history in
     * the ordered set where userIndex = &#63; and operationsEventIndex = &#63; and
     * companyId = &#63;.
     *
     * @param eventLogIndex the primary key of the current operations history
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    public static OperationsHistory[] findByUserAndEventIndex_PrevAndNext(long eventLogIndex, long userIndex, long operationsEventIndex,
            long companyId, OrderByComparator<OperationsHistory> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByUserAndEventIndex_PrevAndNext(eventLogIndex, userIndex, operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     */
    public static void removeByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId)
    {
        getPersistence().removeByUserAndEventIndex(userIndex, operationsEventIndex, companyId);
    }


    /**
     * Returns the number of operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the number of matching operations histories
     */
    public static int countByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId)
    {
        return getPersistence().countByUserAndEventIndex(userIndex, operationsEventIndex, companyId);
    }


    /**
     * Returns all the operations histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations histories
     */
    public static List<OperationsHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the operations histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of matching operations histories
     */
    public static List<OperationsHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the operations histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations histories
     */
    public static List<OperationsHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the operations histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations histories
     */
    public static List<OperationsHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    public static OperationsHistory findByCompanyId_First(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    public static OperationsHistory fetchByCompanyId_First(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    public static OperationsHistory findByCompanyId_Last(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    public static OperationsHistory fetchByCompanyId_Last(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the operations histories before and after the current operations history in
     * the ordered set where companyId = &#63;.
     *
     * @param eventLogIndex the primary key of the current operations history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    public static OperationsHistory[] findByCompanyId_PrevAndNext(long eventLogIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(eventLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the operations histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of operations histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the operations history in the entity cache if it is enabled.
     *
     * @param operationsHistory the operations history
     */
    public static void cacheResult(OperationsHistory operationsHistory)
    {
        getPersistence().cacheResult(operationsHistory);
    }


    /**
     * Caches the operations histories in the entity cache if it is enabled.
     *
     * @param operationsHistories the operations histories
     */
    public static void cacheResult(List<OperationsHistory> operationsHistories)
    {
        getPersistence().cacheResult(operationsHistories);
    }


    /**
     * Creates a new operations history with the primary key. Does not add the operations
     * history to the database.
     *
     * @param eventLogIndex the primary key for the new operations history
     * @return the new operations history
     */
    public static OperationsHistory create(long eventLogIndex)
    {
        return getPersistence().create(eventLogIndex);
    }


    /**
     * Removes the operations history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history that was removed
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    public static OperationsHistory remove(long eventLogIndex) throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().remove(eventLogIndex);
    }


    public static OperationsHistory updateImpl(OperationsHistory operationsHistory)
    {
        return getPersistence().updateImpl(operationsHistory);
    }


    /**
     * Returns the operations history with the primary key or throws a
     * <code>NoSuchOperationsHistoryException</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    public static OperationsHistory findByPrimaryKey(long eventLogIndex) throws com.alepo.se.administrator.exception.NoSuchOperationsHistoryException
    {
        return getPersistence().findByPrimaryKey(eventLogIndex);
    }


    /**
     * Returns the operations history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history, or <code>null</code> if a operations history with
     *         the primary key could not be found
     */
    public static OperationsHistory fetchByPrimaryKey(long eventLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(eventLogIndex);
    }


    /**
     * Returns all the operations histories.
     *
     * @return the operations histories
     */
    public static List<OperationsHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the operations histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of operations histories
     */
    public static List<OperationsHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the operations histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operations histories
     */
    public static List<OperationsHistory> findAll(int start, int end, OrderByComparator<OperationsHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the operations histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operations histories
     */
    public static List<OperationsHistory> findAll(int start, int end, OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the operations histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of operations histories.
     *
     * @return the number of operations histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static OperationsHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<OperationsHistoryPersistence, OperationsHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(OperationsHistoryPersistence.class);
        ServiceTracker<OperationsHistoryPersistence, OperationsHistoryPersistence> serviceTracker = new ServiceTracker<OperationsHistoryPersistence, OperationsHistoryPersistence>(
                bundle.getBundleContext(), OperationsHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}