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

import com.alepo.se.administrator.exception.NoSuchPipelineOperationsException;
import com.alepo.se.administrator.model.PipelineOperations;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the pipeline operations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperationsUtil
 * @generated
 */
@ProviderType
public interface PipelineOperationsPersistence extends BasePersistence<PipelineOperations>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PipelineOperationsUtil} to access the pipeline operations persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchPipelineOperationsException</code> if it could not be
     * found.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the matching pipeline operations
     * @throws NoSuchPipelineOperationsException if a matching pipeline operations could
     *             not be found
     */
    public PipelineOperations findByOperationName(String operationName, long companyId) throws NoSuchPipelineOperationsException;


    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public PipelineOperations fetchByOperationName(String operationName, long companyId);


    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public PipelineOperations fetchByOperationName(String operationName, long companyId, boolean useFinderCache);


    /**
     * Removes the pipeline operations where operationName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the pipeline operations that was removed
     */
    public PipelineOperations removeByOperationName(String operationName, long companyId) throws NoSuchPipelineOperationsException;


    /**
     * Returns the number of pipeline operationses where operationName = &#63; and
     * companyId = &#63;.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the number of matching pipeline operationses
     */
    public int countByOperationName(String operationName, long companyId);


    /**
     * Returns all the pipeline operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline operationses
     */
    public java.util.List<PipelineOperations> findByCompanyId(long companyId);


    /**
     * Returns a range of all the pipeline operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @return the range of matching pipeline operationses
     */
    public java.util.List<PipelineOperations> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the pipeline operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pipeline operationses
     */
    public java.util.List<PipelineOperations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator);


    /**
     * Returns an ordered range of all the pipeline operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pipeline operationses
     */
    public java.util.List<PipelineOperations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline operations
     * @throws NoSuchPipelineOperationsException if a matching pipeline operations could
     *             not be found
     */
    public PipelineOperations findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator) throws NoSuchPipelineOperationsException;


    /**
     * Returns the first pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public PipelineOperations fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator);


    /**
     * Returns the last pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline operations
     * @throws NoSuchPipelineOperationsException if a matching pipeline operations could
     *             not be found
     */
    public PipelineOperations findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator) throws NoSuchPipelineOperationsException;


    /**
     * Returns the last pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public PipelineOperations fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator);


    /**
     * Returns the pipeline operationses before and after the current pipeline operations
     * in the ordered set where companyId = &#63;.
     *
     * @param operationIndex the primary key of the current pipeline operations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pipeline operations
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    public PipelineOperations[] findByCompanyId_PrevAndNext(long operationIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator) throws NoSuchPipelineOperationsException;


    /**
     * Removes all the pipeline operationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of pipeline operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline operationses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the pipeline operations in the entity cache if it is enabled.
     *
     * @param pipelineOperations the pipeline operations
     */
    public void cacheResult(PipelineOperations pipelineOperations);


    /**
     * Caches the pipeline operationses in the entity cache if it is enabled.
     *
     * @param pipelineOperationses the pipeline operationses
     */
    public void cacheResult(java.util.List<PipelineOperations> pipelineOperationses);


    /**
     * Creates a new pipeline operations with the primary key. Does not add the pipeline
     * operations to the database.
     *
     * @param operationIndex the primary key for the new pipeline operations
     * @return the new pipeline operations
     */
    public PipelineOperations create(long operationIndex);


    /**
     * Removes the pipeline operations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations that was removed
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    public PipelineOperations remove(long operationIndex) throws NoSuchPipelineOperationsException;


    public PipelineOperations updateImpl(PipelineOperations pipelineOperations);


    /**
     * Returns the pipeline operations with the primary key or throws a
     * <code>NoSuchPipelineOperationsException</code> if it could not be found.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    public PipelineOperations findByPrimaryKey(long operationIndex) throws NoSuchPipelineOperationsException;


    /**
     * Returns the pipeline operations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations, or <code>null</code> if a pipeline operations with
     *         the primary key could not be found
     */
    public PipelineOperations fetchByPrimaryKey(long operationIndex);


    /**
     * Returns all the pipeline operationses.
     *
     * @return the pipeline operationses
     */
    public java.util.List<PipelineOperations> findAll();


    /**
     * Returns a range of all the pipeline operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @return the range of pipeline operationses
     */
    public java.util.List<PipelineOperations> findAll(int start, int end);


    /**
     * Returns an ordered range of all the pipeline operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline operationses
     */
    public java.util.List<PipelineOperations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator);


    /**
     * Returns an ordered range of all the pipeline operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline operationses
     */
    public java.util.List<PipelineOperations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineOperations> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the pipeline operationses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of pipeline operationses.
     *
     * @return the number of pipeline operationses
     */
    public int countAll();
}