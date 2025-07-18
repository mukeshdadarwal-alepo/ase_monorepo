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

import com.alepo.se.administrator.exception.NoSuchOperationLimitsException;
import com.alepo.se.administrator.model.OperationLimits;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the operation limits service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimitsUtil
 * @generated
 */
@ProviderType
public interface OperationLimitsPersistence extends BasePersistence<OperationLimits>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * OperationLimitsUtil} to access the operation limits persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the operation limitses where operationsEventIndex = &#63; and companyId
     * = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the matching operation limitses
     */
    public java.util.List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId);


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
    public java.util.List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end);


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
    public java.util.List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public java.util.List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache);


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
    public OperationLimits findByOperationsEvent_First(long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException;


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
    public OperationLimits fetchByOperationsEvent_First(long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public OperationLimits findByOperationsEvent_Last(long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException;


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
    public OperationLimits fetchByOperationsEvent_Last(long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public OperationLimits[] findByOperationsEvent_PrevAndNext(long operationLimitIndex, long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException;


    /**
     * Removes all the operation limitses where operationsEventIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     */
    public void removeByOperationsEvent(long operationsEventIndex, long companyId);


    /**
     * Returns the number of operation limitses where operationsEventIndex = &#63; and
     * companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the number of matching operation limitses
     */
    public int countByOperationsEvent(long operationsEventIndex, long companyId);


    /**
     * Returns all the operation limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operation limitses
     */
    public java.util.List<OperationLimits> findByCompanyId(long companyId);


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
    public java.util.List<OperationLimits> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<OperationLimits> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public java.util.List<OperationLimits> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache);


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
    public OperationLimits findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator)
            throws NoSuchOperationLimitsException;


    /**
     * Returns the first operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    public OperationLimits fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public OperationLimits findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator)
            throws NoSuchOperationLimitsException;


    /**
     * Returns the last operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    public OperationLimits fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public OperationLimits[] findByCompanyId_PrevAndNext(long operationLimitIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException;


    /**
     * Removes all the operation limitses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of operation limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operation limitses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the operation limits in the entity cache if it is enabled.
     *
     * @param operationLimits the operation limits
     */
    public void cacheResult(OperationLimits operationLimits);


    /**
     * Caches the operation limitses in the entity cache if it is enabled.
     *
     * @param operationLimitses the operation limitses
     */
    public void cacheResult(java.util.List<OperationLimits> operationLimitses);


    /**
     * Creates a new operation limits with the primary key. Does not add the operation
     * limits to the database.
     *
     * @param operationLimitIndex the primary key for the new operation limits
     * @return the new operation limits
     */
    public OperationLimits create(long operationLimitIndex);


    /**
     * Removes the operation limits with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits that was removed
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    public OperationLimits remove(long operationLimitIndex) throws NoSuchOperationLimitsException;


    public OperationLimits updateImpl(OperationLimits operationLimits);


    /**
     * Returns the operation limits with the primary key or throws a
     * <code>NoSuchOperationLimitsException</code> if it could not be found.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    public OperationLimits findByPrimaryKey(long operationLimitIndex) throws NoSuchOperationLimitsException;


    /**
     * Returns the operation limits with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits, or <code>null</code> if a operation limits with the
     *         primary key could not be found
     */
    public OperationLimits fetchByPrimaryKey(long operationLimitIndex);


    /**
     * Returns all the operation limitses.
     *
     * @return the operation limitses
     */
    public java.util.List<OperationLimits> findAll();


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
    public java.util.List<OperationLimits> findAll(int start, int end);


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
    public java.util.List<OperationLimits> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator);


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
    public java.util.List<OperationLimits> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the operation limitses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of operation limitses.
     *
     * @return the number of operation limitses
     */
    public int countAll();
}