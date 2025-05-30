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

import com.alepo.se.batchjob.model.BatchImportFiles;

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
 * The persistence utility for the batch import files service. This utility wraps
 * <code>com.alepo.se.batchjob.service.persistence.impl.BatchImportFilesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportFilesPersistence
 * @generated
 */
public class BatchImportFilesUtil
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
    public static void clearCache(BatchImportFiles batchImportFiles)
    {
        getPersistence().clearCache(batchImportFiles);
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
    public static Map<Serializable, BatchImportFiles> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BatchImportFiles> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BatchImportFiles> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BatchImportFiles> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BatchImportFiles update(BatchImportFiles batchImportFiles)
    {
        return getPersistence().update(batchImportFiles);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BatchImportFiles update(BatchImportFiles batchImportFiles, ServiceContext serviceContext)
    {
        return getPersistence().update(batchImportFiles, serviceContext);
    }


    /**
     * Returns all the batch import fileses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch import fileses
     */
    public static List<BatchImportFiles> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<BatchImportFiles> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<BatchImportFiles> findByCompanyId(long companyId, int start, int end, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<BatchImportFiles> findByCompanyId(long companyId, int start, int end, OrderByComparator<BatchImportFiles> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static BatchImportFiles findByCompanyId_First(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
            throws com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import files, or <code>null</code> if a matching
     *         batch import files could not be found
     */
    public static BatchImportFiles fetchByCompanyId_First(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static BatchImportFiles findByCompanyId_Last(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
            throws com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import files, or <code>null</code> if a matching
     *         batch import files could not be found
     */
    public static BatchImportFiles fetchByCompanyId_Last(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static BatchImportFiles[] findByCompanyId_PrevAndNext(long batchImportLogIndex, long companyId,
            OrderByComparator<BatchImportFiles> orderByComparator) throws com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(batchImportLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the batch import fileses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of batch import fileses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch import fileses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the batch import files in the entity cache if it is enabled.
     *
     * @param batchImportFiles the batch import files
     */
    public static void cacheResult(BatchImportFiles batchImportFiles)
    {
        getPersistence().cacheResult(batchImportFiles);
    }


    /**
     * Caches the batch import fileses in the entity cache if it is enabled.
     *
     * @param batchImportFileses the batch import fileses
     */
    public static void cacheResult(List<BatchImportFiles> batchImportFileses)
    {
        getPersistence().cacheResult(batchImportFileses);
    }


    /**
     * Creates a new batch import files with the primary key. Does not add the batch
     * import files to the database.
     *
     * @param batchImportLogIndex the primary key for the new batch import files
     * @return the new batch import files
     */
    public static BatchImportFiles create(long batchImportLogIndex)
    {
        return getPersistence().create(batchImportLogIndex);
    }


    /**
     * Removes the batch import files with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files that was removed
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    public static BatchImportFiles remove(long batchImportLogIndex) throws com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException
    {
        return getPersistence().remove(batchImportLogIndex);
    }


    public static BatchImportFiles updateImpl(BatchImportFiles batchImportFiles)
    {
        return getPersistence().updateImpl(batchImportFiles);
    }


    /**
     * Returns the batch import files with the primary key or throws a
     * <code>NoSuchBatchImportFilesException</code> if it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    public static BatchImportFiles findByPrimaryKey(long batchImportLogIndex) throws com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException
    {
        return getPersistence().findByPrimaryKey(batchImportLogIndex);
    }


    /**
     * Returns the batch import files with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files, or <code>null</code> if a batch import files with
     *         the primary key could not be found
     */
    public static BatchImportFiles fetchByPrimaryKey(long batchImportLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(batchImportLogIndex);
    }


    /**
     * Returns all the batch import fileses.
     *
     * @return the batch import fileses
     */
    public static List<BatchImportFiles> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<BatchImportFiles> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<BatchImportFiles> findAll(int start, int end, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<BatchImportFiles> findAll(int start, int end, OrderByComparator<BatchImportFiles> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the batch import fileses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of batch import fileses.
     *
     * @return the number of batch import fileses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BatchImportFilesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BatchImportFilesPersistence, BatchImportFilesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BatchImportFilesPersistence.class);
        ServiceTracker<BatchImportFilesPersistence, BatchImportFilesPersistence> serviceTracker = new ServiceTracker<BatchImportFilesPersistence, BatchImportFilesPersistence>(
                bundle.getBundleContext(), BatchImportFilesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}