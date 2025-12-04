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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.LocationMapping;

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
 * The persistence utility for the location mapping service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.LocationMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationMappingPersistence
 * @generated
 */
public class LocationMappingUtil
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
    public static void clearCache(LocationMapping locationMapping)
    {
        getPersistence().clearCache(locationMapping);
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
    public static Map<Serializable, LocationMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<LocationMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<LocationMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<LocationMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<LocationMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static LocationMapping update(LocationMapping locationMapping)
    {
        return getPersistence().update(locationMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static LocationMapping update(LocationMapping locationMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(locationMapping, serviceContext);
    }


    /**
     * Returns all the location mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching location mappings
     */
    public static List<LocationMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the location mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @return the range of matching location mappings
     */
    public static List<LocationMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the location mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching location mappings
     */
    public static List<LocationMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<LocationMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the location mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching location mappings
     */
    public static List<LocationMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<LocationMapping> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first location mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location mapping
     * @throws NoSuchLocationMappingException if a matching location mapping could not be
     *             found
     */
    public static LocationMapping findByCompanyId_First(long companyId, OrderByComparator<LocationMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchLocationMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first location mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location mapping, or <code>null</code> if a matching
     *         location mapping could not be found
     */
    public static LocationMapping fetchByCompanyId_First(long companyId, OrderByComparator<LocationMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last location mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location mapping
     * @throws NoSuchLocationMappingException if a matching location mapping could not be
     *             found
     */
    public static LocationMapping findByCompanyId_Last(long companyId, OrderByComparator<LocationMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchLocationMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last location mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location mapping, or <code>null</code> if a matching
     *         location mapping could not be found
     */
    public static LocationMapping fetchByCompanyId_Last(long companyId, OrderByComparator<LocationMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the location mappings before and after the current location mapping in the
     * ordered set where companyId = &#63;.
     *
     * @param locationMappingIndex the primary key of the current location mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next location mapping
     * @throws NoSuchLocationMappingException if a location mapping with the primary key
     *             could not be found
     */
    public static LocationMapping[] findByCompanyId_PrevAndNext(long locationMappingIndex, long companyId,
            OrderByComparator<LocationMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchLocationMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(locationMappingIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the location mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of location mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching location mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the location mapping in the entity cache if it is enabled.
     *
     * @param locationMapping the location mapping
     */
    public static void cacheResult(LocationMapping locationMapping)
    {
        getPersistence().cacheResult(locationMapping);
    }


    /**
     * Caches the location mappings in the entity cache if it is enabled.
     *
     * @param locationMappings the location mappings
     */
    public static void cacheResult(List<LocationMapping> locationMappings)
    {
        getPersistence().cacheResult(locationMappings);
    }


    /**
     * Creates a new location mapping with the primary key. Does not add the location
     * mapping to the database.
     *
     * @param locationMappingIndex the primary key for the new location mapping
     * @return the new location mapping
     */
    public static LocationMapping create(long locationMappingIndex)
    {
        return getPersistence().create(locationMappingIndex);
    }


    /**
     * Removes the location mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping that was removed
     * @throws NoSuchLocationMappingException if a location mapping with the primary key
     *             could not be found
     */
    public static LocationMapping remove(long locationMappingIndex) throws com.alepo.se.crm.pc.exception.NoSuchLocationMappingException
    {
        return getPersistence().remove(locationMappingIndex);
    }


    public static LocationMapping updateImpl(LocationMapping locationMapping)
    {
        return getPersistence().updateImpl(locationMapping);
    }


    /**
     * Returns the location mapping with the primary key or throws a
     * <code>NoSuchLocationMappingException</code> if it could not be found.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping
     * @throws NoSuchLocationMappingException if a location mapping with the primary key
     *             could not be found
     */
    public static LocationMapping findByPrimaryKey(long locationMappingIndex) throws com.alepo.se.crm.pc.exception.NoSuchLocationMappingException
    {
        return getPersistence().findByPrimaryKey(locationMappingIndex);
    }


    /**
     * Returns the location mapping with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping, or <code>null</code> if a location mapping with the
     *         primary key could not be found
     */
    public static LocationMapping fetchByPrimaryKey(long locationMappingIndex)
    {
        return getPersistence().fetchByPrimaryKey(locationMappingIndex);
    }


    /**
     * Returns all the location mappings.
     *
     * @return the location mappings
     */
    public static List<LocationMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the location mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @return the range of location mappings
     */
    public static List<LocationMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the location mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of location mappings
     */
    public static List<LocationMapping> findAll(int start, int end, OrderByComparator<LocationMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the location mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of location mappings
     */
    public static List<LocationMapping> findAll(int start, int end, OrderByComparator<LocationMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the location mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of location mappings.
     *
     * @return the number of location mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static LocationMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<LocationMappingPersistence, LocationMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(LocationMappingPersistence.class);
        ServiceTracker<LocationMappingPersistence, LocationMappingPersistence> serviceTracker = new ServiceTracker<LocationMappingPersistence, LocationMappingPersistence>(
                bundle.getBundleContext(), LocationMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}