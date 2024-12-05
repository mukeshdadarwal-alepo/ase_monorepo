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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException;
import com.alepo.se.crm.provisioning.model.ExternalTransactionLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the external transaction log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ExternalTransactionLogUtil
 * @generated
 */
@ProviderType
public interface ExternalTransactionLogPersistence extends BasePersistence<ExternalTransactionLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ExternalTransactionLogUtil} to access the external transaction log persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the external transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the external transaction logs where companyId = &#63;.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of matching external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the external transaction logs where companyId =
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator);


    /**
     * Returns an ordered range of all the external transaction logs where companyId =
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching external transaction log
     * @throws NoSuchExternalTransactionLogException if a matching external transaction
     *             log could not be found
     */
    public ExternalTransactionLog findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator) throws NoSuchExternalTransactionLogException;


    /**
     * Returns the first external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching external transaction log, or <code>null</code> if a
     *         matching external transaction log could not be found
     */
    public ExternalTransactionLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator);


    /**
     * Returns the last external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching external transaction log
     * @throws NoSuchExternalTransactionLogException if a matching external transaction
     *             log could not be found
     */
    public ExternalTransactionLog findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator) throws NoSuchExternalTransactionLogException;


    /**
     * Returns the last external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching external transaction log, or <code>null</code> if a
     *         matching external transaction log could not be found
     */
    public ExternalTransactionLog fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator);


    /**
     * Returns the external transaction logs before and after the current external
     * transaction log in the ordered set where companyId = &#63;.
     *
     * @param transactionLogIndex the primary key of the current external transaction log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    public ExternalTransactionLog[] findByCompanyId_PrevAndNext(int transactionLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator) throws NoSuchExternalTransactionLogException;


    /**
     * Removes all the external transaction logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of external transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching external transaction logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the external transaction log in the entity cache if it is enabled.
     *
     * @param externalTransactionLog the external transaction log
     */
    public void cacheResult(ExternalTransactionLog externalTransactionLog);


    /**
     * Caches the external transaction logs in the entity cache if it is enabled.
     *
     * @param externalTransactionLogs the external transaction logs
     */
    public void cacheResult(java.util.List<ExternalTransactionLog> externalTransactionLogs);


    /**
     * Creates a new external transaction log with the primary key. Does not add the
     * external transaction log to the database.
     *
     * @param transactionLogIndex the primary key for the new external transaction log
     * @return the new external transaction log
     */
    public ExternalTransactionLog create(int transactionLogIndex);


    /**
     * Removes the external transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log that was removed
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    public ExternalTransactionLog remove(int transactionLogIndex) throws NoSuchExternalTransactionLogException;


    public ExternalTransactionLog updateImpl(ExternalTransactionLog externalTransactionLog);


    /**
     * Returns the external transaction log with the primary key or throws a
     * <code>NoSuchExternalTransactionLogException</code> if it could not be found.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    public ExternalTransactionLog findByPrimaryKey(int transactionLogIndex) throws NoSuchExternalTransactionLogException;


    /**
     * Returns the external transaction log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log, or <code>null</code> if a external
     *         transaction log with the primary key could not be found
     */
    public ExternalTransactionLog fetchByPrimaryKey(int transactionLogIndex);


    /**
     * Returns all the external transaction logs.
     *
     * @return the external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findAll();


    /**
     * Returns a range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator);


    /**
     * Returns an ordered range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of external transaction logs
     */
    public java.util.List<ExternalTransactionLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExternalTransactionLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the external transaction logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of external transaction logs.
     *
     * @return the number of external transaction logs
     */
    public int countAll();
}