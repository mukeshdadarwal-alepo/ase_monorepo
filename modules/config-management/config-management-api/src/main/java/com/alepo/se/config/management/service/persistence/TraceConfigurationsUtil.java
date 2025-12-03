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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.model.TraceConfigurations;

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
 * The persistence utility for the trace configurations service. This utility wraps
 * <code>com.alepo.se.config.management.service.persistence.impl.TraceConfigurationsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TraceConfigurationsPersistence
 * @generated
 */
public class TraceConfigurationsUtil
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
    public static void clearCache(TraceConfigurations traceConfigurations)
    {
        getPersistence().clearCache(traceConfigurations);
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
    public static Map<Serializable, TraceConfigurations> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TraceConfigurations> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TraceConfigurations> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TraceConfigurations> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TraceConfigurations update(TraceConfigurations traceConfigurations)
    {
        return getPersistence().update(traceConfigurations);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TraceConfigurations update(TraceConfigurations traceConfigurations, ServiceContext serviceContext)
    {
        return getPersistence().update(traceConfigurations, serviceContext);
    }


    /**
     * Returns all the trace configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trace configurationses
     */
    public static List<TraceConfigurations> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of matching trace configurationses
     */
    public static List<TraceConfigurations> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trace configurationses
     */
    public static List<TraceConfigurations> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trace configurationses
     */
    public static List<TraceConfigurations> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TraceConfigurations> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trace configurations
     * @throws NoSuchTraceConfigurationsException if a matching trace configurations could
     *             not be found
     */
    public static TraceConfigurations findByCompanyId_First(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trace configurations, or <code>null</code> if a matching
     *         trace configurations could not be found
     */
    public static TraceConfigurations fetchByCompanyId_First(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trace configurations
     * @throws NoSuchTraceConfigurationsException if a matching trace configurations could
     *             not be found
     */
    public static TraceConfigurations findByCompanyId_Last(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trace configurations, or <code>null</code> if a matching
     *         trace configurations could not be found
     */
    public static TraceConfigurations fetchByCompanyId_Last(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the trace configurationses before and after the current trace
     * configurations in the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current trace configurations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    public static TraceConfigurations[] findByCompanyId_PrevAndNext(long recId, long companyId,
            OrderByComparator<TraceConfigurations> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recId, companyId, orderByComparator);
    }


    /**
     * Removes all the trace configurationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of trace configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trace configurationses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the trace configurations in the entity cache if it is enabled.
     *
     * @param traceConfigurations the trace configurations
     */
    public static void cacheResult(TraceConfigurations traceConfigurations)
    {
        getPersistence().cacheResult(traceConfigurations);
    }


    /**
     * Caches the trace configurationses in the entity cache if it is enabled.
     *
     * @param traceConfigurationses the trace configurationses
     */
    public static void cacheResult(List<TraceConfigurations> traceConfigurationses)
    {
        getPersistence().cacheResult(traceConfigurationses);
    }


    /**
     * Creates a new trace configurations with the primary key. Does not add the trace
     * configurations to the database.
     *
     * @param recId the primary key for the new trace configurations
     * @return the new trace configurations
     */
    public static TraceConfigurations create(long recId)
    {
        return getPersistence().create(recId);
    }


    /**
     * Removes the trace configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations that was removed
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    public static TraceConfigurations remove(long recId) throws com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException
    {
        return getPersistence().remove(recId);
    }


    public static TraceConfigurations updateImpl(TraceConfigurations traceConfigurations)
    {
        return getPersistence().updateImpl(traceConfigurations);
    }


    /**
     * Returns the trace configurations with the primary key or throws a
     * <code>NoSuchTraceConfigurationsException</code> if it could not be found.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    public static TraceConfigurations findByPrimaryKey(long recId) throws com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException
    {
        return getPersistence().findByPrimaryKey(recId);
    }


    /**
     * Returns the trace configurations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations, or <code>null</code> if a trace configurations
     *         with the primary key could not be found
     */
    public static TraceConfigurations fetchByPrimaryKey(long recId)
    {
        return getPersistence().fetchByPrimaryKey(recId);
    }


    /**
     * Returns all the trace configurationses.
     *
     * @return the trace configurationses
     */
    public static List<TraceConfigurations> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of trace configurationses
     */
    public static List<TraceConfigurations> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trace configurationses
     */
    public static List<TraceConfigurations> findAll(int start, int end, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trace configurationses
     */
    public static List<TraceConfigurations> findAll(int start, int end, OrderByComparator<TraceConfigurations> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the trace configurationses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of trace configurationses.
     *
     * @return the number of trace configurationses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TraceConfigurationsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TraceConfigurationsPersistence, TraceConfigurationsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TraceConfigurationsPersistence.class);
        ServiceTracker<TraceConfigurationsPersistence, TraceConfigurationsPersistence> serviceTracker = new ServiceTracker<TraceConfigurationsPersistence, TraceConfigurationsPersistence>(
                bundle.getBundleContext(), TraceConfigurationsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}