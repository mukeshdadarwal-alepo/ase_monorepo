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

import com.alepo.se.administrator.model.PipelineBeanShells;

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
 * The persistence utility for the pipeline bean shells service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.PipelineBeanShellsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineBeanShellsPersistence
 * @generated
 */
public class PipelineBeanShellsUtil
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
    public static void clearCache(PipelineBeanShells pipelineBeanShells)
    {
        getPersistence().clearCache(pipelineBeanShells);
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
    public static Map<Serializable, PipelineBeanShells> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PipelineBeanShells> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PipelineBeanShells> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PipelineBeanShells> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PipelineBeanShells> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PipelineBeanShells update(PipelineBeanShells pipelineBeanShells)
    {
        return getPersistence().update(pipelineBeanShells);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PipelineBeanShells update(PipelineBeanShells pipelineBeanShells, ServiceContext serviceContext)
    {
        return getPersistence().update(pipelineBeanShells, serviceContext);
    }


    /**
     * Returns all the pipeline bean shellses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline bean shellses
     */
    public static List<PipelineBeanShells> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the pipeline bean shellses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @return the range of matching pipeline bean shellses
     */
    public static List<PipelineBeanShells> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the pipeline bean shellses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pipeline bean shellses
     */
    public static List<PipelineBeanShells> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PipelineBeanShells> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pipeline bean shellses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pipeline bean shellses
     */
    public static List<PipelineBeanShells> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PipelineBeanShells> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a matching pipeline bean shells could
     *             not be found
     */
    public static PipelineBeanShells findByCompanyId_First(long companyId, OrderByComparator<PipelineBeanShells> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline bean shells, or <code>null</code> if a matching
     *         pipeline bean shells could not be found
     */
    public static PipelineBeanShells fetchByCompanyId_First(long companyId, OrderByComparator<PipelineBeanShells> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a matching pipeline bean shells could
     *             not be found
     */
    public static PipelineBeanShells findByCompanyId_Last(long companyId, OrderByComparator<PipelineBeanShells> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline bean shells, or <code>null</code> if a matching
     *         pipeline bean shells could not be found
     */
    public static PipelineBeanShells fetchByCompanyId_Last(long companyId, OrderByComparator<PipelineBeanShells> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the pipeline bean shellses before and after the current pipeline bean
     * shells in the ordered set where companyId = &#63;.
     *
     * @param processorIndex the primary key of the current pipeline bean shells
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    public static PipelineBeanShells[] findByCompanyId_PrevAndNext(long processorIndex, long companyId,
            OrderByComparator<PipelineBeanShells> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(processorIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the pipeline bean shellses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of pipeline bean shellses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline bean shellses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the pipeline bean shells in the entity cache if it is enabled.
     *
     * @param pipelineBeanShells the pipeline bean shells
     */
    public static void cacheResult(PipelineBeanShells pipelineBeanShells)
    {
        getPersistence().cacheResult(pipelineBeanShells);
    }


    /**
     * Caches the pipeline bean shellses in the entity cache if it is enabled.
     *
     * @param pipelineBeanShellses the pipeline bean shellses
     */
    public static void cacheResult(List<PipelineBeanShells> pipelineBeanShellses)
    {
        getPersistence().cacheResult(pipelineBeanShellses);
    }


    /**
     * Creates a new pipeline bean shells with the primary key. Does not add the pipeline
     * bean shells to the database.
     *
     * @param processorIndex the primary key for the new pipeline bean shells
     * @return the new pipeline bean shells
     */
    public static PipelineBeanShells create(long processorIndex)
    {
        return getPersistence().create(processorIndex);
    }


    /**
     * Removes the pipeline bean shells with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells that was removed
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    public static PipelineBeanShells remove(long processorIndex) throws com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException
    {
        return getPersistence().remove(processorIndex);
    }


    public static PipelineBeanShells updateImpl(PipelineBeanShells pipelineBeanShells)
    {
        return getPersistence().updateImpl(pipelineBeanShells);
    }


    /**
     * Returns the pipeline bean shells with the primary key or throws a
     * <code>NoSuchPipelineBeanShellsException</code> if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    public static PipelineBeanShells findByPrimaryKey(long processorIndex)
            throws com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException
    {
        return getPersistence().findByPrimaryKey(processorIndex);
    }


    /**
     * Returns the pipeline bean shells with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells, or <code>null</code> if a pipeline bean shells
     *         with the primary key could not be found
     */
    public static PipelineBeanShells fetchByPrimaryKey(long processorIndex)
    {
        return getPersistence().fetchByPrimaryKey(processorIndex);
    }


    /**
     * Returns all the pipeline bean shellses.
     *
     * @return the pipeline bean shellses
     */
    public static List<PipelineBeanShells> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @return the range of pipeline bean shellses
     */
    public static List<PipelineBeanShells> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline bean shellses
     */
    public static List<PipelineBeanShells> findAll(int start, int end, OrderByComparator<PipelineBeanShells> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline bean shellses
     */
    public static List<PipelineBeanShells> findAll(int start, int end, OrderByComparator<PipelineBeanShells> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the pipeline bean shellses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of pipeline bean shellses.
     *
     * @return the number of pipeline bean shellses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PipelineBeanShellsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PipelineBeanShellsPersistence, PipelineBeanShellsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PipelineBeanShellsPersistence.class);
        ServiceTracker<PipelineBeanShellsPersistence, PipelineBeanShellsPersistence> serviceTracker = new ServiceTracker<PipelineBeanShellsPersistence, PipelineBeanShellsPersistence>(
                bundle.getBundleContext(), PipelineBeanShellsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}