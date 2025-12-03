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

import com.alepo.se.batchjob.model.BatchImportedRecords;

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
 * The persistence utility for the batch imported records service. This utility wraps
 * <code>com.alepo.se.batchjob.service.persistence.impl.BatchImportedRecordsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportedRecordsPersistence
 * @generated
 */
public class BatchImportedRecordsUtil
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
    public static void clearCache(BatchImportedRecords batchImportedRecords)
    {
        getPersistence().clearCache(batchImportedRecords);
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
    public static Map<Serializable, BatchImportedRecords> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BatchImportedRecords> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BatchImportedRecords> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BatchImportedRecords> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BatchImportedRecords> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BatchImportedRecords update(BatchImportedRecords batchImportedRecords)
    {
        return getPersistence().update(batchImportedRecords);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BatchImportedRecords update(BatchImportedRecords batchImportedRecords, ServiceContext serviceContext)
    {
        return getPersistence().update(batchImportedRecords, serviceContext);
    }


    /**
     * Returns all the batch imported recordses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch imported recordses
     */
    public static List<BatchImportedRecords> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<BatchImportedRecords> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<BatchImportedRecords> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<BatchImportedRecords> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<BatchImportedRecords> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<BatchImportedRecords> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static BatchImportedRecords findByCompanyId_First(long companyId, OrderByComparator<BatchImportedRecords> orderByComparator)
            throws com.alepo.se.batchjob.exception.NoSuchBatchImportedRecordsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static BatchImportedRecords fetchByCompanyId_First(long companyId, OrderByComparator<BatchImportedRecords> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static BatchImportedRecords findByCompanyId_Last(long companyId, OrderByComparator<BatchImportedRecords> orderByComparator)
            throws com.alepo.se.batchjob.exception.NoSuchBatchImportedRecordsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last batch imported records in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch imported records, or <code>null</code> if a
     *         matching batch imported records could not be found
     */
    public static BatchImportedRecords fetchByCompanyId_Last(long companyId, OrderByComparator<BatchImportedRecords> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static BatchImportedRecords[] findByCompanyId_PrevAndNext(long recordIndex, long companyId,
            OrderByComparator<BatchImportedRecords> orderByComparator) throws com.alepo.se.batchjob.exception.NoSuchBatchImportedRecordsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recordIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the batch imported recordses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of batch imported recordses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch imported recordses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the batch imported records in the entity cache if it is enabled.
     *
     * @param batchImportedRecords the batch imported records
     */
    public static void cacheResult(BatchImportedRecords batchImportedRecords)
    {
        getPersistence().cacheResult(batchImportedRecords);
    }


    /**
     * Caches the batch imported recordses in the entity cache if it is enabled.
     *
     * @param batchImportedRecordses the batch imported recordses
     */
    public static void cacheResult(List<BatchImportedRecords> batchImportedRecordses)
    {
        getPersistence().cacheResult(batchImportedRecordses);
    }


    /**
     * Creates a new batch imported records with the primary key. Does not add the batch
     * imported records to the database.
     *
     * @param recordIndex the primary key for the new batch imported records
     * @return the new batch imported records
     */
    public static BatchImportedRecords create(long recordIndex)
    {
        return getPersistence().create(recordIndex);
    }


    /**
     * Removes the batch imported records with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records that was removed
     * @throws NoSuchBatchImportedRecordsException if a batch imported records with the
     *             primary key could not be found
     */
    public static BatchImportedRecords remove(long recordIndex) throws com.alepo.se.batchjob.exception.NoSuchBatchImportedRecordsException
    {
        return getPersistence().remove(recordIndex);
    }


    public static BatchImportedRecords updateImpl(BatchImportedRecords batchImportedRecords)
    {
        return getPersistence().updateImpl(batchImportedRecords);
    }


    /**
     * Returns the batch imported records with the primary key or throws a
     * <code>NoSuchBatchImportedRecordsException</code> if it could not be found.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records
     * @throws NoSuchBatchImportedRecordsException if a batch imported records with the
     *             primary key could not be found
     */
    public static BatchImportedRecords findByPrimaryKey(long recordIndex) throws com.alepo.se.batchjob.exception.NoSuchBatchImportedRecordsException
    {
        return getPersistence().findByPrimaryKey(recordIndex);
    }


    /**
     * Returns the batch imported records with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records, or <code>null</code> if a batch imported
     *         records with the primary key could not be found
     */
    public static BatchImportedRecords fetchByPrimaryKey(long recordIndex)
    {
        return getPersistence().fetchByPrimaryKey(recordIndex);
    }


    /**
     * Returns all the batch imported recordses.
     *
     * @return the batch imported recordses
     */
    public static List<BatchImportedRecords> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<BatchImportedRecords> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<BatchImportedRecords> findAll(int start, int end, OrderByComparator<BatchImportedRecords> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<BatchImportedRecords> findAll(int start, int end, OrderByComparator<BatchImportedRecords> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the batch imported recordses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of batch imported recordses.
     *
     * @return the number of batch imported recordses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BatchImportedRecordsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BatchImportedRecordsPersistence, BatchImportedRecordsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BatchImportedRecordsPersistence.class);
        ServiceTracker<BatchImportedRecordsPersistence, BatchImportedRecordsPersistence> serviceTracker = new ServiceTracker<BatchImportedRecordsPersistence, BatchImportedRecordsPersistence>(
                bundle.getBundleContext(), BatchImportedRecordsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}