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

import com.alepo.se.crm.pc.model.LocationPlanMapping;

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
 * The persistence utility for the location plan mapping service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.LocationPlanMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMappingPersistence
 * @generated
 */
public class LocationPlanMappingUtil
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
    public static void clearCache(LocationPlanMapping locationPlanMapping)
    {
        getPersistence().clearCache(locationPlanMapping);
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
    public static Map<Serializable, LocationPlanMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<LocationPlanMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<LocationPlanMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<LocationPlanMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static LocationPlanMapping update(LocationPlanMapping locationPlanMapping)
    {
        return getPersistence().update(locationPlanMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static LocationPlanMapping update(LocationPlanMapping locationPlanMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(locationPlanMapping, serviceContext);
    }


    /**
     * Returns all the location plan mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching location plan mappings
     */
    public static List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId)
    {
        return getPersistence().findByPlanLocations(planIndex, companyId);
    }


    /**
     * Returns a range of all the location plan mappings where planIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of matching location plan mappings
     */
    public static List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanLocations(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the location plan mappings where planIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching location plan mappings
     */
    public static List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().findByPlanLocations(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the location plan mappings where planIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching location plan mappings
     */
    public static List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanLocations(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    public static LocationPlanMapping findByPlanLocations_First(long planIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByPlanLocations_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping, or <code>null</code> if a
     *         matching location plan mapping could not be found
     */
    public static LocationPlanMapping fetchByPlanLocations_First(long planIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().fetchByPlanLocations_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    public static LocationPlanMapping findByPlanLocations_Last(long planIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByPlanLocations_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping, or <code>null</code> if a matching
     *         location plan mapping could not be found
     */
    public static LocationPlanMapping fetchByPlanLocations_Last(long planIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().fetchByPlanLocations_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the location plan mappings before and after the current location plan
     * mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param locationPlanMappingIndex the primary key of the current location plan
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    public static LocationPlanMapping[] findByPlanLocations_PrevAndNext(long locationPlanMappingIndex, long planIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByPlanLocations_PrevAndNext(locationPlanMappingIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the location plan mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public static void removeByPlanLocations(long planIndex, long companyId)
    {
        getPersistence().removeByPlanLocations(planIndex, companyId);
    }


    /**
     * Returns the number of location plan mappings where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching location plan mappings
     */
    public static int countByPlanLocations(long planIndex, long companyId)
    {
        return getPersistence().countByPlanLocations(planIndex, companyId);
    }


    /**
     * Returns all the location plan mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching location plan mappings
     */
    public static List<LocationPlanMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the location plan mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of matching location plan mappings
     */
    public static List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the location plan mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching location plan mappings
     */
    public static List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the location plan mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching location plan mappings
     */
    public static List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    public static LocationPlanMapping findByCompanyId_First(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping, or <code>null</code> if a
     *         matching location plan mapping could not be found
     */
    public static LocationPlanMapping fetchByCompanyId_First(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    public static LocationPlanMapping findByCompanyId_Last(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping, or <code>null</code> if a matching
     *         location plan mapping could not be found
     */
    public static LocationPlanMapping fetchByCompanyId_Last(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the location plan mappings before and after the current location plan
     * mapping in the ordered set where companyId = &#63;.
     *
     * @param locationPlanMappingIndex the primary key of the current location plan
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    public static LocationPlanMapping[] findByCompanyId_PrevAndNext(long locationPlanMappingIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(locationPlanMappingIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the location plan mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of location plan mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching location plan mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the location plan mapping in the entity cache if it is enabled.
     *
     * @param locationPlanMapping the location plan mapping
     */
    public static void cacheResult(LocationPlanMapping locationPlanMapping)
    {
        getPersistence().cacheResult(locationPlanMapping);
    }


    /**
     * Caches the location plan mappings in the entity cache if it is enabled.
     *
     * @param locationPlanMappings the location plan mappings
     */
    public static void cacheResult(List<LocationPlanMapping> locationPlanMappings)
    {
        getPersistence().cacheResult(locationPlanMappings);
    }


    /**
     * Creates a new location plan mapping with the primary key. Does not add the location
     * plan mapping to the database.
     *
     * @param locationPlanMappingIndex the primary key for the new location plan mapping
     * @return the new location plan mapping
     */
    public static LocationPlanMapping create(long locationPlanMappingIndex)
    {
        return getPersistence().create(locationPlanMappingIndex);
    }


    /**
     * Removes the location plan mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping that was removed
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    public static LocationPlanMapping remove(long locationPlanMappingIndex) throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().remove(locationPlanMappingIndex);
    }


    public static LocationPlanMapping updateImpl(LocationPlanMapping locationPlanMapping)
    {
        return getPersistence().updateImpl(locationPlanMapping);
    }


    /**
     * Returns the location plan mapping with the primary key or throws a
     * <code>NoSuchLocationPlanMappingException</code> if it could not be found.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    public static LocationPlanMapping findByPrimaryKey(long locationPlanMappingIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException
    {
        return getPersistence().findByPrimaryKey(locationPlanMappingIndex);
    }


    /**
     * Returns the location plan mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping, or <code>null</code> if a location plan mapping
     *         with the primary key could not be found
     */
    public static LocationPlanMapping fetchByPrimaryKey(long locationPlanMappingIndex)
    {
        return getPersistence().fetchByPrimaryKey(locationPlanMappingIndex);
    }


    /**
     * Returns all the location plan mappings.
     *
     * @return the location plan mappings
     */
    public static List<LocationPlanMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of location plan mappings
     */
    public static List<LocationPlanMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of location plan mappings
     */
    public static List<LocationPlanMapping> findAll(int start, int end, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of location plan mappings
     */
    public static List<LocationPlanMapping> findAll(int start, int end, OrderByComparator<LocationPlanMapping> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the location plan mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of location plan mappings.
     *
     * @return the number of location plan mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static LocationPlanMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<LocationPlanMappingPersistence, LocationPlanMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(LocationPlanMappingPersistence.class);
        ServiceTracker<LocationPlanMappingPersistence, LocationPlanMappingPersistence> serviceTracker = new ServiceTracker<LocationPlanMappingPersistence, LocationPlanMappingPersistence>(
                bundle.getBundleContext(), LocationPlanMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}