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

import com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException;
import com.alepo.se.batchjob.model.BatchImportFiles;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the batch import files service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportFilesUtil
 * @generated
 */
@ProviderType
public interface BatchImportFilesPersistence extends BasePersistence<BatchImportFiles>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BatchImportFilesUtil} to access the batch import files persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the batch import fileses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch import fileses
     */
    public java.util.List<BatchImportFiles> findByCompanyId(long companyId);


    /**
     * Returns a range of all the batch import fileses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @return the range of matching batch import fileses
     */
    public java.util.List<BatchImportFiles> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the batch import fileses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching batch import fileses
     */
    public java.util.List<BatchImportFiles> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator);


    /**
     * Returns an ordered range of all the batch import fileses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching batch import fileses
     */
    public java.util.List<BatchImportFiles> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import files
     * @throws NoSuchBatchImportFilesException if a matching batch import files could not
     *             be found
     */
    public BatchImportFiles findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator) throws NoSuchBatchImportFilesException;


    /**
     * Returns the first batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import files, or <code>null</code> if a matching
     *         batch import files could not be found
     */
    public BatchImportFiles fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator);


    /**
     * Returns the last batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import files
     * @throws NoSuchBatchImportFilesException if a matching batch import files could not
     *             be found
     */
    public BatchImportFiles findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator)
            throws NoSuchBatchImportFilesException;


    /**
     * Returns the last batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import files, or <code>null</code> if a matching
     *         batch import files could not be found
     */
    public BatchImportFiles fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator);


    /**
     * Returns the batch import fileses before and after the current batch import files in
     * the ordered set where companyId = &#63;.
     *
     * @param batchImportLogIndex the primary key of the current batch import files
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next batch import files
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    public BatchImportFiles[] findByCompanyId_PrevAndNext(long batchImportLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator) throws NoSuchBatchImportFilesException;


    /**
     * Removes all the batch import fileses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of batch import fileses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch import fileses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the batch import files in the entity cache if it is enabled.
     *
     * @param batchImportFiles the batch import files
     */
    public void cacheResult(BatchImportFiles batchImportFiles);


    /**
     * Caches the batch import fileses in the entity cache if it is enabled.
     *
     * @param batchImportFileses the batch import fileses
     */
    public void cacheResult(java.util.List<BatchImportFiles> batchImportFileses);


    /**
     * Creates a new batch import files with the primary key. Does not add the batch
     * import files to the database.
     *
     * @param batchImportLogIndex the primary key for the new batch import files
     * @return the new batch import files
     */
    public BatchImportFiles create(long batchImportLogIndex);


    /**
     * Removes the batch import files with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files that was removed
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    public BatchImportFiles remove(long batchImportLogIndex) throws NoSuchBatchImportFilesException;


    public BatchImportFiles updateImpl(BatchImportFiles batchImportFiles);


    /**
     * Returns the batch import files with the primary key or throws a
     * <code>NoSuchBatchImportFilesException</code> if it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    public BatchImportFiles findByPrimaryKey(long batchImportLogIndex) throws NoSuchBatchImportFilesException;


    /**
     * Returns the batch import files with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files, or <code>null</code> if a batch import files with
     *         the primary key could not be found
     */
    public BatchImportFiles fetchByPrimaryKey(long batchImportLogIndex);


    /**
     * Returns all the batch import fileses.
     *
     * @return the batch import fileses
     */
    public java.util.List<BatchImportFiles> findAll();


    /**
     * Returns a range of all the batch import fileses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @return the range of batch import fileses
     */
    public java.util.List<BatchImportFiles> findAll(int start, int end);


    /**
     * Returns an ordered range of all the batch import fileses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of batch import fileses
     */
    public java.util.List<BatchImportFiles> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator);


    /**
     * Returns an ordered range of all the batch import fileses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of batch import fileses
     */
    public java.util.List<BatchImportFiles> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportFiles> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the batch import fileses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of batch import fileses.
     *
     * @return the number of batch import fileses
     */
    public int countAll();
}