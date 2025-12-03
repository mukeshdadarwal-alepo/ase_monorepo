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

import com.alepo.se.administrator.exception.NoSuchOperationsHistoryException;
import com.alepo.se.administrator.model.OperationsHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the operations history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistoryUtil
 * @generated
 */
@ProviderType
public interface OperationsHistoryPersistence extends BasePersistence<OperationsHistory>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * OperationsHistoryUtil} to access the operations history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the matching operations histories
     */
    public java.util.List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId);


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
    public java.util.List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end);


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
    public java.util.List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public java.util.List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache);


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
    public OperationsHistory findByUserAndEventIndex_First(long userIndex, long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException;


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
    public OperationsHistory fetchByUserAndEventIndex_First(long userIndex, long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public OperationsHistory findByUserAndEventIndex_Last(long userIndex, long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException;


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
    public OperationsHistory fetchByUserAndEventIndex_Last(long userIndex, long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public OperationsHistory[] findByUserAndEventIndex_PrevAndNext(long eventLogIndex, long userIndex, long operationsEventIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException;


    /**
     * Removes all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     */
    public void removeByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId);


    /**
     * Returns the number of operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the number of matching operations histories
     */
    public int countByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId);


    /**
     * Returns all the operations histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations histories
     */
    public java.util.List<OperationsHistory> findByCompanyId(long companyId);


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
    public java.util.List<OperationsHistory> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<OperationsHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public java.util.List<OperationsHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache);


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
    public OperationsHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException;


    /**
     * Returns the first operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    public OperationsHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public OperationsHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException;


    /**
     * Returns the last operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    public OperationsHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public OperationsHistory[] findByCompanyId_PrevAndNext(long eventLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException;


    /**
     * Removes all the operations histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of operations histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the operations history in the entity cache if it is enabled.
     *
     * @param operationsHistory the operations history
     */
    public void cacheResult(OperationsHistory operationsHistory);


    /**
     * Caches the operations histories in the entity cache if it is enabled.
     *
     * @param operationsHistories the operations histories
     */
    public void cacheResult(java.util.List<OperationsHistory> operationsHistories);


    /**
     * Creates a new operations history with the primary key. Does not add the operations
     * history to the database.
     *
     * @param eventLogIndex the primary key for the new operations history
     * @return the new operations history
     */
    public OperationsHistory create(long eventLogIndex);


    /**
     * Removes the operations history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history that was removed
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    public OperationsHistory remove(long eventLogIndex) throws NoSuchOperationsHistoryException;


    public OperationsHistory updateImpl(OperationsHistory operationsHistory);


    /**
     * Returns the operations history with the primary key or throws a
     * <code>NoSuchOperationsHistoryException</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    public OperationsHistory findByPrimaryKey(long eventLogIndex) throws NoSuchOperationsHistoryException;


    /**
     * Returns the operations history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history, or <code>null</code> if a operations history with
     *         the primary key could not be found
     */
    public OperationsHistory fetchByPrimaryKey(long eventLogIndex);


    /**
     * Returns all the operations histories.
     *
     * @return the operations histories
     */
    public java.util.List<OperationsHistory> findAll();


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
    public java.util.List<OperationsHistory> findAll(int start, int end);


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
    public java.util.List<OperationsHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator);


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
    public java.util.List<OperationsHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the operations histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of operations histories.
     *
     * @return the number of operations histories
     */
    public int countAll();
}