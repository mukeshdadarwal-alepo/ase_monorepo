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

import com.alepo.se.administrator.model.OperationLimits;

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
 * The persistence utility for the operation limits service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.OperationLimitsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimitsPersistence
 * @generated
 */
public class OperationLimitsUtil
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
    public static void clearCache(OperationLimits operationLimits)
    {
        getPersistence().clearCache(operationLimits);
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
    public static Map<Serializable, OperationLimits> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<OperationLimits> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<OperationLimits> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<OperationLimits> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static OperationLimits update(OperationLimits operationLimits)
    {
        return getPersistence().update(operationLimits);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static OperationLimits update(OperationLimits operationLimits, ServiceContext serviceContext)
    {
        return getPersistence().update(operationLimits, serviceContext);
    }


    /**
     * Returns all the operation limitses where operationsEventIndex = &#63; and companyId
     * = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the matching operation limitses
     */
    public static List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId)
    {
        return getPersistence().findByOperationsEvent(operationsEventIndex, companyId);
    }


    /**
     * Returns a range of all the operation limitses where operationsEventIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of matching operation limitses
     */
    public static List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end)
    {
        return getPersistence().findByOperationsEvent(operationsEventIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the operation limitses where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operation limitses
     */
    public static List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().findByOperationsEvent(operationsEventIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the operation limitses where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operation limitses
     */
    public static List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByOperationsEvent(operationsEventIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    public static OperationLimits findByOperationsEvent_First(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByOperationsEvent_First(operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    public static OperationLimits fetchByOperationsEvent_First(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().fetchByOperationsEvent_First(operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    public static OperationLimits findByOperationsEvent_Last(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByOperationsEvent_Last(operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    public static OperationLimits fetchByOperationsEvent_Last(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().fetchByOperationsEvent_Last(operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Returns the operation limitses before and after the current operation limits in the
     * ordered set where operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param operationLimitIndex the primary key of the current operation limits
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    public static OperationLimits[] findByOperationsEvent_PrevAndNext(long operationLimitIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByOperationsEvent_PrevAndNext(operationLimitIndex, operationsEventIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the operation limitses where operationsEventIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     */
    public static void removeByOperationsEvent(long operationsEventIndex, long companyId)
    {
        getPersistence().removeByOperationsEvent(operationsEventIndex, companyId);
    }


    /**
     * Returns the number of operation limitses where operationsEventIndex = &#63; and
     * companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the number of matching operation limitses
     */
    public static int countByOperationsEvent(long operationsEventIndex, long companyId)
    {
        return getPersistence().countByOperationsEvent(operationsEventIndex, companyId);
    }


    /**
     * Returns all the operation limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operation limitses
     */
    public static List<OperationLimits> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the operation limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of matching operation limitses
     */
    public static List<OperationLimits> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the operation limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operation limitses
     */
    public static List<OperationLimits> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the operation limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operation limitses
     */
    public static List<OperationLimits> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationLimits> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    public static OperationLimits findByCompanyId_First(long companyId, OrderByComparator<OperationLimits> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    public static OperationLimits fetchByCompanyId_First(long companyId, OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    public static OperationLimits findByCompanyId_Last(long companyId, OrderByComparator<OperationLimits> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    public static OperationLimits fetchByCompanyId_Last(long companyId, OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the operation limitses before and after the current operation limits in the
     * ordered set where companyId = &#63;.
     *
     * @param operationLimitIndex the primary key of the current operation limits
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    public static OperationLimits[] findByCompanyId_PrevAndNext(long operationLimitIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(operationLimitIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the operation limitses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of operation limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operation limitses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the operation limits in the entity cache if it is enabled.
     *
     * @param operationLimits the operation limits
     */
    public static void cacheResult(OperationLimits operationLimits)
    {
        getPersistence().cacheResult(operationLimits);
    }


    /**
     * Caches the operation limitses in the entity cache if it is enabled.
     *
     * @param operationLimitses the operation limitses
     */
    public static void cacheResult(List<OperationLimits> operationLimitses)
    {
        getPersistence().cacheResult(operationLimitses);
    }


    /**
     * Creates a new operation limits with the primary key. Does not add the operation
     * limits to the database.
     *
     * @param operationLimitIndex the primary key for the new operation limits
     * @return the new operation limits
     */
    public static OperationLimits create(long operationLimitIndex)
    {
        return getPersistence().create(operationLimitIndex);
    }


    /**
     * Removes the operation limits with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits that was removed
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    public static OperationLimits remove(long operationLimitIndex) throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().remove(operationLimitIndex);
    }


    public static OperationLimits updateImpl(OperationLimits operationLimits)
    {
        return getPersistence().updateImpl(operationLimits);
    }


    /**
     * Returns the operation limits with the primary key or throws a
     * <code>NoSuchOperationLimitsException</code> if it could not be found.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    public static OperationLimits findByPrimaryKey(long operationLimitIndex)
            throws com.alepo.se.administrator.exception.NoSuchOperationLimitsException
    {
        return getPersistence().findByPrimaryKey(operationLimitIndex);
    }


    /**
     * Returns the operation limits with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits, or <code>null</code> if a operation limits with the
     *         primary key could not be found
     */
    public static OperationLimits fetchByPrimaryKey(long operationLimitIndex)
    {
        return getPersistence().fetchByPrimaryKey(operationLimitIndex);
    }


    /**
     * Returns all the operation limitses.
     *
     * @return the operation limitses
     */
    public static List<OperationLimits> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the operation limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of operation limitses
     */
    public static List<OperationLimits> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the operation limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operation limitses
     */
    public static List<OperationLimits> findAll(int start, int end, OrderByComparator<OperationLimits> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the operation limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operation limitses
     */
    public static List<OperationLimits> findAll(int start, int end, OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the operation limitses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of operation limitses.
     *
     * @return the number of operation limitses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static OperationLimitsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<OperationLimitsPersistence, OperationLimitsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(OperationLimitsPersistence.class);
        ServiceTracker<OperationLimitsPersistence, OperationLimitsPersistence> serviceTracker = new ServiceTracker<OperationLimitsPersistence, OperationLimitsPersistence>(
                bundle.getBundleContext(), OperationLimitsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}