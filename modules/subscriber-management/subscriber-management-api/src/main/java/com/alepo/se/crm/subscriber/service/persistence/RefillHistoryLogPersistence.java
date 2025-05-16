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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException;
import com.alepo.se.crm.subscriber.model.RefillHistoryLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the refill history log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryLogUtil
 * @generated
 */
@ProviderType
public interface RefillHistoryLogPersistence extends BasePersistence<RefillHistoryLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RefillHistoryLogUtil} to access the refill history log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the refill history logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching refill history logs
     */
    public java.util.List<RefillHistoryLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of matching refill history logs
     */
    public java.util.List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching refill history logs
     */
    public java.util.List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator);


    /**
     * Returns an ordered range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching refill history logs
     */
    public java.util.List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history log
     * @throws NoSuchRefillHistoryLogException if a matching refill history log could not
     *             be found
     */
    public RefillHistoryLog findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator) throws NoSuchRefillHistoryLogException;


    /**
     * Returns the first refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history log, or <code>null</code> if a matching
     *         refill history log could not be found
     */
    public RefillHistoryLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator);


    /**
     * Returns the last refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history log
     * @throws NoSuchRefillHistoryLogException if a matching refill history log could not
     *             be found
     */
    public RefillHistoryLog findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator)
            throws NoSuchRefillHistoryLogException;


    /**
     * Returns the last refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history log, or <code>null</code> if a matching
     *         refill history log could not be found
     */
    public RefillHistoryLog fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator);


    /**
     * Returns the refill history logs before and after the current refill history log in
     * the ordered set where companyId = &#63;.
     *
     * @param refillhistoryindex the primary key of the current refill history log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    public RefillHistoryLog[] findByCompanyId_PrevAndNext(long refillhistoryindex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator) throws NoSuchRefillHistoryLogException;


    /**
     * Removes all the refill history logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of refill history logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching refill history logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the refill history log in the entity cache if it is enabled.
     *
     * @param refillHistoryLog the refill history log
     */
    public void cacheResult(RefillHistoryLog refillHistoryLog);


    /**
     * Caches the refill history logs in the entity cache if it is enabled.
     *
     * @param refillHistoryLogs the refill history logs
     */
    public void cacheResult(java.util.List<RefillHistoryLog> refillHistoryLogs);


    /**
     * Creates a new refill history log with the primary key. Does not add the refill
     * history log to the database.
     *
     * @param refillhistoryindex the primary key for the new refill history log
     * @return the new refill history log
     */
    public RefillHistoryLog create(long refillhistoryindex);


    /**
     * Removes the refill history log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log that was removed
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    public RefillHistoryLog remove(long refillhistoryindex) throws NoSuchRefillHistoryLogException;


    public RefillHistoryLog updateImpl(RefillHistoryLog refillHistoryLog);


    /**
     * Returns the refill history log with the primary key or throws a
     * <code>NoSuchRefillHistoryLogException</code> if it could not be found.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    public RefillHistoryLog findByPrimaryKey(long refillhistoryindex) throws NoSuchRefillHistoryLogException;


    /**
     * Returns the refill history log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log, or <code>null</code> if a refill history log with
     *         the primary key could not be found
     */
    public RefillHistoryLog fetchByPrimaryKey(long refillhistoryindex);


    /**
     * Returns all the refill history logs.
     *
     * @return the refill history logs
     */
    public java.util.List<RefillHistoryLog> findAll();


    /**
     * Returns a range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of refill history logs
     */
    public java.util.List<RefillHistoryLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of refill history logs
     */
    public java.util.List<RefillHistoryLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator);


    /**
     * Returns an ordered range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of refill history logs
     */
    public java.util.List<RefillHistoryLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the refill history logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of refill history logs.
     *
     * @return the number of refill history logs
     */
    public int countAll();
}