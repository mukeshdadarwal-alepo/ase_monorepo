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

import com.alepo.se.administrator.exception.NoSuchOperationsErrorHistoryException;
import com.alepo.se.administrator.model.OperationsErrorHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the operations error history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsErrorHistoryUtil
 * @generated
 */
@ProviderType
public interface OperationsErrorHistoryPersistence extends BasePersistence<OperationsErrorHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * OperationsErrorHistoryUtil} to access the operations error history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the operations error histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations error histories
     */
    public java.util.List<OperationsErrorHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the operations error histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @return the range of matching operations error histories
     */
    public java.util.List<OperationsErrorHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the operations error histories where companyId =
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
     * include the default ORDER BY logic from
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations error histories
     */
    public java.util.List<OperationsErrorHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator);


    /**
     * Returns an ordered range of all the operations error histories where companyId =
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
     * include the default ORDER BY logic from
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations error histories
     */
    public java.util.List<OperationsErrorHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations error history
     * @throws NoSuchOperationsErrorHistoryException if a matching operations error
     *             history could not be found
     */
    public OperationsErrorHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator) throws NoSuchOperationsErrorHistoryException;


    /**
     * Returns the first operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations error history, or <code>null</code> if a
     *         matching operations error history could not be found
     */
    public OperationsErrorHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator);


    /**
     * Returns the last operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations error history
     * @throws NoSuchOperationsErrorHistoryException if a matching operations error
     *             history could not be found
     */
    public OperationsErrorHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator) throws NoSuchOperationsErrorHistoryException;


    /**
     * Returns the last operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations error history, or <code>null</code> if a
     *         matching operations error history could not be found
     */
    public OperationsErrorHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator);


    /**
     * Returns the operations error histories before and after the current operations
     * error history in the ordered set where companyId = &#63;.
     *
     * @param eventLogIndex the primary key of the current operations error history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations error history
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    public OperationsErrorHistory[] findByCompanyId_PrevAndNext(long eventLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator) throws NoSuchOperationsErrorHistoryException;


    /**
     * Removes all the operations error histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of operations error histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations error histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the operations error history in the entity cache if it is enabled.
     *
     * @param operationsErrorHistory the operations error history
     */
    public void cacheResult(OperationsErrorHistory operationsErrorHistory);


    /**
     * Caches the operations error histories in the entity cache if it is enabled.
     *
     * @param operationsErrorHistories the operations error histories
     */
    public void cacheResult(java.util.List<OperationsErrorHistory> operationsErrorHistories);


    /**
     * Creates a new operations error history with the primary key. Does not add the
     * operations error history to the database.
     *
     * @param eventLogIndex the primary key for the new operations error history
     * @return the new operations error history
     */
    public OperationsErrorHistory create(long eventLogIndex);


    /**
     * Removes the operations error history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history that was removed
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    public OperationsErrorHistory remove(long eventLogIndex) throws NoSuchOperationsErrorHistoryException;


    public OperationsErrorHistory updateImpl(OperationsErrorHistory operationsErrorHistory);


    /**
     * Returns the operations error history with the primary key or throws a
     * <code>NoSuchOperationsErrorHistoryException</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    public OperationsErrorHistory findByPrimaryKey(long eventLogIndex) throws NoSuchOperationsErrorHistoryException;


    /**
     * Returns the operations error history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history, or <code>null</code> if a operations error
     *         history with the primary key could not be found
     */
    public OperationsErrorHistory fetchByPrimaryKey(long eventLogIndex);


    /**
     * Returns all the operations error histories.
     *
     * @return the operations error histories
     */
    public java.util.List<OperationsErrorHistory> findAll();


    /**
     * Returns a range of all the operations error histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @return the range of operations error histories
     */
    public java.util.List<OperationsErrorHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the operations error histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operations error histories
     */
    public java.util.List<OperationsErrorHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator);


    /**
     * Returns an ordered range of all the operations error histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operations error histories
     */
    public java.util.List<OperationsErrorHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsErrorHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the operations error histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of operations error histories.
     *
     * @return the number of operations error histories
     */
    public int countAll();
}