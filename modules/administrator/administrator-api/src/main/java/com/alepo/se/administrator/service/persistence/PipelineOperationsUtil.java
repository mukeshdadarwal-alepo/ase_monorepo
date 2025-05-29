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

import com.alepo.se.administrator.model.PipelineOperations;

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
 * The persistence utility for the pipeline operations service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.PipelineOperationsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperationsPersistence
 * @generated
 */
public class PipelineOperationsUtil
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
    public static void clearCache(PipelineOperations pipelineOperations)
    {
        getPersistence().clearCache(pipelineOperations);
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
    public static Map<Serializable, PipelineOperations> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PipelineOperations> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PipelineOperations> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PipelineOperations> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PipelineOperations> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PipelineOperations update(PipelineOperations pipelineOperations)
    {
        return getPersistence().update(pipelineOperations);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PipelineOperations update(PipelineOperations pipelineOperations, ServiceContext serviceContext)
    {
        return getPersistence().update(pipelineOperations, serviceContext);
    }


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
    public static PipelineOperations findByOperationName(String operationName, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().findByOperationName(operationName, companyId);
    }


    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public static PipelineOperations fetchByOperationName(String operationName, long companyId)
    {
        return getPersistence().fetchByOperationName(operationName, companyId);
    }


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
    public static PipelineOperations fetchByOperationName(String operationName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByOperationName(operationName, companyId, useFinderCache);
    }


    /**
     * Removes the pipeline operations where operationName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the pipeline operations that was removed
     */
    public static PipelineOperations removeByOperationName(String operationName, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().removeByOperationName(operationName, companyId);
    }


    /**
     * Returns the number of pipeline operationses where operationName = &#63; and
     * companyId = &#63;.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the number of matching pipeline operationses
     */
    public static int countByOperationName(String operationName, long companyId)
    {
        return getPersistence().countByOperationName(operationName, companyId);
    }


    /**
     * Returns all the pipeline operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline operationses
     */
    public static List<PipelineOperations> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<PipelineOperations> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<PipelineOperations> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PipelineOperations> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<PipelineOperations> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PipelineOperations> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static PipelineOperations findByCompanyId_First(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public static PipelineOperations fetchByCompanyId_First(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static PipelineOperations findByCompanyId_Last(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    public static PipelineOperations fetchByCompanyId_Last(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static PipelineOperations[] findByCompanyId_PrevAndNext(long operationIndex, long companyId,
            OrderByComparator<PipelineOperations> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(operationIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the pipeline operationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of pipeline operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline operationses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the pipeline operations in the entity cache if it is enabled.
     *
     * @param pipelineOperations the pipeline operations
     */
    public static void cacheResult(PipelineOperations pipelineOperations)
    {
        getPersistence().cacheResult(pipelineOperations);
    }


    /**
     * Caches the pipeline operationses in the entity cache if it is enabled.
     *
     * @param pipelineOperationses the pipeline operationses
     */
    public static void cacheResult(List<PipelineOperations> pipelineOperationses)
    {
        getPersistence().cacheResult(pipelineOperationses);
    }


    /**
     * Creates a new pipeline operations with the primary key. Does not add the pipeline
     * operations to the database.
     *
     * @param operationIndex the primary key for the new pipeline operations
     * @return the new pipeline operations
     */
    public static PipelineOperations create(long operationIndex)
    {
        return getPersistence().create(operationIndex);
    }


    /**
     * Removes the pipeline operations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations that was removed
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    public static PipelineOperations remove(long operationIndex) throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().remove(operationIndex);
    }


    public static PipelineOperations updateImpl(PipelineOperations pipelineOperations)
    {
        return getPersistence().updateImpl(pipelineOperations);
    }


    /**
     * Returns the pipeline operations with the primary key or throws a
     * <code>NoSuchPipelineOperationsException</code> if it could not be found.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    public static PipelineOperations findByPrimaryKey(long operationIndex)
            throws com.alepo.se.administrator.exception.NoSuchPipelineOperationsException
    {
        return getPersistence().findByPrimaryKey(operationIndex);
    }


    /**
     * Returns the pipeline operations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations, or <code>null</code> if a pipeline operations with
     *         the primary key could not be found
     */
    public static PipelineOperations fetchByPrimaryKey(long operationIndex)
    {
        return getPersistence().fetchByPrimaryKey(operationIndex);
    }


    /**
     * Returns all the pipeline operationses.
     *
     * @return the pipeline operationses
     */
    public static List<PipelineOperations> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<PipelineOperations> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<PipelineOperations> findAll(int start, int end, OrderByComparator<PipelineOperations> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<PipelineOperations> findAll(int start, int end, OrderByComparator<PipelineOperations> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the pipeline operationses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of pipeline operationses.
     *
     * @return the number of pipeline operationses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PipelineOperationsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PipelineOperationsPersistence, PipelineOperationsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PipelineOperationsPersistence.class);
        ServiceTracker<PipelineOperationsPersistence, PipelineOperationsPersistence> serviceTracker = new ServiceTracker<PipelineOperationsPersistence, PipelineOperationsPersistence>(
                bundle.getBundleContext(), PipelineOperationsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}