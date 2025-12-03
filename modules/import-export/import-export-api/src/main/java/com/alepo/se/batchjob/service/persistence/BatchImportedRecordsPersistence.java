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

import com.alepo.se.batchjob.exception.NoSuchBatchImportedRecordsException;
import com.alepo.se.batchjob.model.BatchImportedRecords;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the batch imported records service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportedRecordsUtil
 * @generated
 */
@ProviderType
public interface BatchImportedRecordsPersistence extends BasePersistence<BatchImportedRecords>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BatchImportedRecordsUtil} to access the batch imported records persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the batch imported recordses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findByCompanyId(long companyId);


    /**
     * Returns a range of all the batch imported recordses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @return the range of matching batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the batch imported recordses where companyId =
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
     * include the default ORDER BY logic from <code>BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator);


    /**
     * Returns an ordered range of all the batch imported recordses where companyId =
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
     * include the default ORDER BY logic from <code>BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first batch imported records in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch imported records
     * @throws NoSuchBatchImportedRecordsException if a matching batch imported records
     *             could not be found
     */
    public BatchImportedRecords findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator) throws NoSuchBatchImportedRecordsException;


    /**
     * Returns the first batch imported records in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch imported records, or <code>null</code> if a
     *         matching batch imported records could not be found
     */
    public BatchImportedRecords fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator);


    /**
     * Returns the last batch imported records in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch imported records
     * @throws NoSuchBatchImportedRecordsException if a matching batch imported records
     *             could not be found
     */
    public BatchImportedRecords findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator) throws NoSuchBatchImportedRecordsException;


    /**
     * Returns the last batch imported records in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch imported records, or <code>null</code> if a
     *         matching batch imported records could not be found
     */
    public BatchImportedRecords fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator);


    /**
     * Returns the batch imported recordses before and after the current batch imported
     * records in the ordered set where companyId = &#63;.
     *
     * @param recordIndex the primary key of the current batch imported records
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next batch imported records
     * @throws NoSuchBatchImportedRecordsException if a batch imported records with the
     *             primary key could not be found
     */
    public BatchImportedRecords[] findByCompanyId_PrevAndNext(long recordIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator) throws NoSuchBatchImportedRecordsException;


    /**
     * Removes all the batch imported recordses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of batch imported recordses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch imported recordses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the batch imported records in the entity cache if it is enabled.
     *
     * @param batchImportedRecords the batch imported records
     */
    public void cacheResult(BatchImportedRecords batchImportedRecords);


    /**
     * Caches the batch imported recordses in the entity cache if it is enabled.
     *
     * @param batchImportedRecordses the batch imported recordses
     */
    public void cacheResult(java.util.List<BatchImportedRecords> batchImportedRecordses);


    /**
     * Creates a new batch imported records with the primary key. Does not add the batch
     * imported records to the database.
     *
     * @param recordIndex the primary key for the new batch imported records
     * @return the new batch imported records
     */
    public BatchImportedRecords create(long recordIndex);


    /**
     * Removes the batch imported records with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records that was removed
     * @throws NoSuchBatchImportedRecordsException if a batch imported records with the
     *             primary key could not be found
     */
    public BatchImportedRecords remove(long recordIndex) throws NoSuchBatchImportedRecordsException;


    public BatchImportedRecords updateImpl(BatchImportedRecords batchImportedRecords);


    /**
     * Returns the batch imported records with the primary key or throws a
     * <code>NoSuchBatchImportedRecordsException</code> if it could not be found.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records
     * @throws NoSuchBatchImportedRecordsException if a batch imported records with the
     *             primary key could not be found
     */
    public BatchImportedRecords findByPrimaryKey(long recordIndex) throws NoSuchBatchImportedRecordsException;


    /**
     * Returns the batch imported records with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records, or <code>null</code> if a batch imported
     *         records with the primary key could not be found
     */
    public BatchImportedRecords fetchByPrimaryKey(long recordIndex);


    /**
     * Returns all the batch imported recordses.
     *
     * @return the batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findAll();


    /**
     * Returns a range of all the batch imported recordses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @return the range of batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findAll(int start, int end);


    /**
     * Returns an ordered range of all the batch imported recordses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator);


    /**
     * Returns an ordered range of all the batch imported recordses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of batch imported recordses
     */
    public java.util.List<BatchImportedRecords> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BatchImportedRecords> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the batch imported recordses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of batch imported recordses.
     *
     * @return the number of batch imported recordses
     */
    public int countAll();
}