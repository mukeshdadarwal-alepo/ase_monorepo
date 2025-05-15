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

import com.alepo.se.administrator.model.PipelineProcessors;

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
 * The persistence utility for the pipeline processors service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.PipelineProcessorsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineProcessorsPersistence
 * @generated
 */
public class PipelineProcessorsUtil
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
    public static void clearCache(PipelineProcessors pipelineProcessors)
    {
        getPersistence().clearCache(pipelineProcessors);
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
    public static Map<Serializable, PipelineProcessors> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PipelineProcessors> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PipelineProcessors> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PipelineProcessors> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PipelineProcessors> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PipelineProcessors update(PipelineProcessors pipelineProcessors)
    {
        return getPersistence().update(pipelineProcessors);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PipelineProcessors update(PipelineProcessors pipelineProcessors, ServiceContext serviceContext)
    {
        return getPersistence().update(pipelineProcessors, serviceContext);
    }


    /**
     * Returns all the pipeline processorses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline processorses
     */
    public static List<PipelineProcessors> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the pipeline processorses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @return the range of matching pipeline processorses
     */
    public static List<PipelineProcessors> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the pipeline processorses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pipeline processorses
     */
    public static List<PipelineProcessors> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PipelineProcessors> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pipeline processorses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pipeline processorses
     */
    public static List<PipelineProcessors> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PipelineProcessors> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline processors
     * @throws NoSuchPipelineProcessorsException if a matching pipeline processors could
     *             not be found
     */
    public static PipelineProcessors findByCompanyId_First(long companyId, OrderByComparator<PipelineProcessors> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchPipelineProcessorsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline processors, or <code>null</code> if a matching
     *         pipeline processors could not be found
     */
    public static PipelineProcessors fetchByCompanyId_First(long companyId, OrderByComparator<PipelineProcessors> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline processors
     * @throws NoSuchPipelineProcessorsException if a matching pipeline processors could
     *             not be found
     */
    public static PipelineProcessors findByCompanyId_Last(long companyId, OrderByComparator<PipelineProcessors> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchPipelineProcessorsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline processors, or <code>null</code> if a matching
     *         pipeline processors could not be found
     */
    public static PipelineProcessors fetchByCompanyId_Last(long companyId, OrderByComparator<PipelineProcessors> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the pipeline processorses before and after the current pipeline processors
     * in the ordered set where companyId = &#63;.
     *
     * @param processorIndex the primary key of the current pipeline processors
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pipeline processors
     * @throws NoSuchPipelineProcessorsException if a pipeline processors with the primary
     *             key could not be found
     */
    public static PipelineProcessors[] findByCompanyId_PrevAndNext(long processorIndex, long companyId,
            OrderByComparator<PipelineProcessors> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchPipelineProcessorsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(processorIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the pipeline processorses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of pipeline processorses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline processorses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the pipeline processors in the entity cache if it is enabled.
     *
     * @param pipelineProcessors the pipeline processors
     */
    public static void cacheResult(PipelineProcessors pipelineProcessors)
    {
        getPersistence().cacheResult(pipelineProcessors);
    }


    /**
     * Caches the pipeline processorses in the entity cache if it is enabled.
     *
     * @param pipelineProcessorses the pipeline processorses
     */
    public static void cacheResult(List<PipelineProcessors> pipelineProcessorses)
    {
        getPersistence().cacheResult(pipelineProcessorses);
    }


    /**
     * Creates a new pipeline processors with the primary key. Does not add the pipeline
     * processors to the database.
     *
     * @param processorIndex the primary key for the new pipeline processors
     * @return the new pipeline processors
     */
    public static PipelineProcessors create(long processorIndex)
    {
        return getPersistence().create(processorIndex);
    }


    /**
     * Removes the pipeline processors with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors that was removed
     * @throws NoSuchPipelineProcessorsException if a pipeline processors with the primary
     *             key could not be found
     */
    public static PipelineProcessors remove(long processorIndex) throws com.alepo.se.administrator.exception.NoSuchPipelineProcessorsException
    {
        return getPersistence().remove(processorIndex);
    }


    public static PipelineProcessors updateImpl(PipelineProcessors pipelineProcessors)
    {
        return getPersistence().updateImpl(pipelineProcessors);
    }


    /**
     * Returns the pipeline processors with the primary key or throws a
     * <code>NoSuchPipelineProcessorsException</code> if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors
     * @throws NoSuchPipelineProcessorsException if a pipeline processors with the primary
     *             key could not be found
     */
    public static PipelineProcessors findByPrimaryKey(long processorIndex)
            throws com.alepo.se.administrator.exception.NoSuchPipelineProcessorsException
    {
        return getPersistence().findByPrimaryKey(processorIndex);
    }


    /**
     * Returns the pipeline processors with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors, or <code>null</code> if a pipeline processors with
     *         the primary key could not be found
     */
    public static PipelineProcessors fetchByPrimaryKey(long processorIndex)
    {
        return getPersistence().fetchByPrimaryKey(processorIndex);
    }


    /**
     * Returns all the pipeline processorses.
     *
     * @return the pipeline processorses
     */
    public static List<PipelineProcessors> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the pipeline processorses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @return the range of pipeline processorses
     */
    public static List<PipelineProcessors> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the pipeline processorses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline processorses
     */
    public static List<PipelineProcessors> findAll(int start, int end, OrderByComparator<PipelineProcessors> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pipeline processorses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline processorses
     */
    public static List<PipelineProcessors> findAll(int start, int end, OrderByComparator<PipelineProcessors> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the pipeline processorses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of pipeline processorses.
     *
     * @return the number of pipeline processorses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PipelineProcessorsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PipelineProcessorsPersistence, PipelineProcessorsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PipelineProcessorsPersistence.class);
        ServiceTracker<PipelineProcessorsPersistence, PipelineProcessorsPersistence> serviceTracker = new ServiceTracker<PipelineProcessorsPersistence, PipelineProcessorsPersistence>(
                bundle.getBundleContext(), PipelineProcessorsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}