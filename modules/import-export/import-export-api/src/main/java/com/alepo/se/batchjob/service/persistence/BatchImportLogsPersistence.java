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
package com.alepo.se.batchjob.service.persistence;

import com.alepo.se.batchjob.exception.NoSuchBatchImportLogsException;
import com.alepo.se.batchjob.model.BatchImportLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the batch import logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportLogsUtil
 * @generated
 */
@ProviderType
public interface BatchImportLogsPersistence extends BasePersistence<BatchImportLogs>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BatchImportLogsUtil} to access the batch import logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the batch import logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch import logses
     */
    public java.util.List<BatchImportLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the batch import logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @return the range of matching batch import logses
     */
    public java.util.List<BatchImportLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the batch import logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching batch import logses
     */
    public java.util.List<BatchImportLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator);


    /**
     * Returns an ordered range of all the batch import logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching batch import logses
     */
    public java.util.List<BatchImportLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import logs
     * @throws NoSuchBatchImportLogsException if a matching batch import logs could not be
     *             found
     */
    public BatchImportLogs findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator)
            throws NoSuchBatchImportLogsException;


    /**
     * Returns the first batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import logs, or <code>null</code> if a matching
     *         batch import logs could not be found
     */
    public BatchImportLogs fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator);


    /**
     * Returns the last batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import logs
     * @throws NoSuchBatchImportLogsException if a matching batch import logs could not be
     *             found
     */
    public BatchImportLogs findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator)
            throws NoSuchBatchImportLogsException;


    /**
     * Returns the last batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import logs, or <code>null</code> if a matching
     *         batch import logs could not be found
     */
    public BatchImportLogs fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator);


    /**
     * Returns the batch import logses before and after the current batch import logs in
     * the ordered set where companyId = &#63;.
     *
     * @param batchImportLogIndex the primary key of the current batch import logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next batch import logs
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    public BatchImportLogs[] findByCompanyId_PrevAndNext(long batchImportLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator) throws NoSuchBatchImportLogsException;


    /**
     * Removes all the batch import logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of batch import logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch import logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the batch import logs in the entity cache if it is enabled.
     *
     * @param batchImportLogs the batch import logs
     */
    public void cacheResult(BatchImportLogs batchImportLogs);


    /**
     * Caches the batch import logses in the entity cache if it is enabled.
     *
     * @param batchImportLogses the batch import logses
     */
    public void cacheResult(java.util.List<BatchImportLogs> batchImportLogses);


    /**
     * Creates a new batch import logs with the primary key. Does not add the batch import
     * logs to the database.
     *
     * @param batchImportLogIndex the primary key for the new batch import logs
     * @return the new batch import logs
     */
    public BatchImportLogs create(long batchImportLogIndex);


    /**
     * Removes the batch import logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param batchImportLogIndex the primary key of the batch import logs
     * @return the batch import logs that was removed
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    public BatchImportLogs remove(long batchImportLogIndex) throws NoSuchBatchImportLogsException;


    public BatchImportLogs updateImpl(BatchImportLogs batchImportLogs);


    /**
     * Returns the batch import logs with the primary key or throws a
     * <code>NoSuchBatchImportLogsException</code> if it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import logs
     * @return the batch import logs
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    public BatchImportLogs findByPrimaryKey(long batchImportLogIndex) throws NoSuchBatchImportLogsException;


    /**
     * Returns the batch import logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import logs
     * @return the batch import logs, or <code>null</code> if a batch import logs with the
     *         primary key could not be found
     */
    public BatchImportLogs fetchByPrimaryKey(long batchImportLogIndex);


    /**
     * Returns all the batch import logses.
     *
     * @return the batch import logses
     */
    public java.util.List<BatchImportLogs> findAll();


    /**
     * Returns a range of all the batch import logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @return the range of batch import logses
     */
    public java.util.List<BatchImportLogs> findAll(int start, int end);


    /**
     * Returns an ordered range of all the batch import logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of batch import logses
     */
    public java.util.List<BatchImportLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator);


    /**
     * Returns an ordered range of all the batch import logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of batch import logses
     */
    public java.util.List<BatchImportLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportLogs> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the batch import logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of batch import logses.
     *
     * @return the number of batch import logses
     */
    public int countAll();
}