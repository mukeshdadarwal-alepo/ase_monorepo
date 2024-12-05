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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchSystemActionHistoryException;
import com.alepo.se.crm.billing.model.SystemActionHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the system action history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemActionHistoryUtil
 * @generated
 */
@ProviderType
public interface SystemActionHistoryPersistence extends BasePersistence<SystemActionHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SystemActionHistoryUtil} to access the system action history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the system action histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching system action histories
     */
    public java.util.List<SystemActionHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the system action histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @return the range of matching system action histories
     */
    public java.util.List<SystemActionHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the system action histories where companyId =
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
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching system action histories
     */
    public java.util.List<SystemActionHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator);


    /**
     * Returns an ordered range of all the system action histories where companyId =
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
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching system action histories
     */
    public java.util.List<SystemActionHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system action history
     * @throws NoSuchSystemActionHistoryException if a matching system action history
     *             could not be found
     */
    public SystemActionHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator) throws NoSuchSystemActionHistoryException;


    /**
     * Returns the first system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system action history, or <code>null</code> if a
     *         matching system action history could not be found
     */
    public SystemActionHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator);


    /**
     * Returns the last system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system action history
     * @throws NoSuchSystemActionHistoryException if a matching system action history
     *             could not be found
     */
    public SystemActionHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator) throws NoSuchSystemActionHistoryException;


    /**
     * Returns the last system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system action history, or <code>null</code> if a matching
     *         system action history could not be found
     */
    public SystemActionHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator);


    /**
     * Returns the system action histories before and after the current system action
     * history in the ordered set where companyId = &#63;.
     *
     * @param actionType the primary key of the current system action history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next system action history
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    public SystemActionHistory[] findByCompanyId_PrevAndNext(int actionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator) throws NoSuchSystemActionHistoryException;


    /**
     * Removes all the system action histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of system action histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching system action histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the system action history in the entity cache if it is enabled.
     *
     * @param systemActionHistory the system action history
     */
    public void cacheResult(SystemActionHistory systemActionHistory);


    /**
     * Caches the system action histories in the entity cache if it is enabled.
     *
     * @param systemActionHistories the system action histories
     */
    public void cacheResult(java.util.List<SystemActionHistory> systemActionHistories);


    /**
     * Creates a new system action history with the primary key. Does not add the system
     * action history to the database.
     *
     * @param actionType the primary key for the new system action history
     * @return the new system action history
     */
    public SystemActionHistory create(int actionType);


    /**
     * Removes the system action history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history that was removed
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    public SystemActionHistory remove(int actionType) throws NoSuchSystemActionHistoryException;


    public SystemActionHistory updateImpl(SystemActionHistory systemActionHistory);


    /**
     * Returns the system action history with the primary key or throws a
     * <code>NoSuchSystemActionHistoryException</code> if it could not be found.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    public SystemActionHistory findByPrimaryKey(int actionType) throws NoSuchSystemActionHistoryException;


    /**
     * Returns the system action history with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history, or <code>null</code> if a system action history
     *         with the primary key could not be found
     */
    public SystemActionHistory fetchByPrimaryKey(int actionType);


    /**
     * Returns all the system action histories.
     *
     * @return the system action histories
     */
    public java.util.List<SystemActionHistory> findAll();


    /**
     * Returns a range of all the system action histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @return the range of system action histories
     */
    public java.util.List<SystemActionHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the system action histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of system action histories
     */
    public java.util.List<SystemActionHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator);


    /**
     * Returns an ordered range of all the system action histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of system action histories
     */
    public java.util.List<SystemActionHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemActionHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the system action histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of system action histories.
     *
     * @return the number of system action histories
     */
    public int countAll();
}