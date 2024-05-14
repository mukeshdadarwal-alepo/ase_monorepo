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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.RateReferenceTables;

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
 * The persistence utility for the rate reference tables service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.RateReferenceTablesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RateReferenceTablesPersistence
 * @generated
 */
public class RateReferenceTablesUtil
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
    public static void clearCache(RateReferenceTables rateReferenceTables)
    {
        getPersistence().clearCache(rateReferenceTables);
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
    public static Map<Serializable, RateReferenceTables> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RateReferenceTables> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RateReferenceTables> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RateReferenceTables> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RateReferenceTables> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RateReferenceTables update(RateReferenceTables rateReferenceTables)
    {
        return getPersistence().update(rateReferenceTables);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RateReferenceTables update(RateReferenceTables rateReferenceTables, ServiceContext serviceContext)
    {
        return getPersistence().update(rateReferenceTables, serviceContext);
    }


    /**
     * Caches the rate reference tables in the entity cache if it is enabled.
     *
     * @param rateReferenceTables the rate reference tables
     */
    public static void cacheResult(RateReferenceTables rateReferenceTables)
    {
        getPersistence().cacheResult(rateReferenceTables);
    }


    /**
     * Caches the rate reference tableses in the entity cache if it is enabled.
     *
     * @param rateReferenceTableses the rate reference tableses
     */
    public static void cacheResult(List<RateReferenceTables> rateReferenceTableses)
    {
        getPersistence().cacheResult(rateReferenceTableses);
    }


    /**
     * Creates a new rate reference tables with the primary key. Does not add the rate
     * reference tables to the database.
     *
     * @param rateReferenceTableIndex the primary key for the new rate reference tables
     * @return the new rate reference tables
     */
    public static RateReferenceTables create(long rateReferenceTableIndex)
    {
        return getPersistence().create(rateReferenceTableIndex);
    }


    /**
     * Removes the rate reference tables with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables that was removed
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    public static RateReferenceTables remove(long rateReferenceTableIndex) throws com.alepo.se.crm.rc.exception.NoSuchRateReferenceTablesException
    {
        return getPersistence().remove(rateReferenceTableIndex);
    }


    public static RateReferenceTables updateImpl(RateReferenceTables rateReferenceTables)
    {
        return getPersistence().updateImpl(rateReferenceTables);
    }


    /**
     * Returns the rate reference tables with the primary key or throws a
     * <code>NoSuchRateReferenceTablesException</code> if it could not be found.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    public static RateReferenceTables findByPrimaryKey(long rateReferenceTableIndex)
            throws com.alepo.se.crm.rc.exception.NoSuchRateReferenceTablesException
    {
        return getPersistence().findByPrimaryKey(rateReferenceTableIndex);
    }


    /**
     * Returns the rate reference tables with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables, or <code>null</code> if a rate reference tables
     *         with the primary key could not be found
     */
    public static RateReferenceTables fetchByPrimaryKey(long rateReferenceTableIndex)
    {
        return getPersistence().fetchByPrimaryKey(rateReferenceTableIndex);
    }


    /**
     * Returns all the rate reference tableses.
     *
     * @return the rate reference tableses
     */
    public static List<RateReferenceTables> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @return the range of rate reference tableses
     */
    public static List<RateReferenceTables> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate reference tableses
     */
    public static List<RateReferenceTables> findAll(int start, int end, OrderByComparator<RateReferenceTables> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate reference tableses
     */
    public static List<RateReferenceTables> findAll(int start, int end, OrderByComparator<RateReferenceTables> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the rate reference tableses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of rate reference tableses.
     *
     * @return the number of rate reference tableses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RateReferenceTablesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RateReferenceTablesPersistence, RateReferenceTablesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RateReferenceTablesPersistence.class);
        ServiceTracker<RateReferenceTablesPersistence, RateReferenceTablesPersistence> serviceTracker = new ServiceTracker<RateReferenceTablesPersistence, RateReferenceTablesPersistence>(
                bundle.getBundleContext(), RateReferenceTablesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}