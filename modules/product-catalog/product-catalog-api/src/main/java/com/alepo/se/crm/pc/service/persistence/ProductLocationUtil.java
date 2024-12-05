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

import com.alepo.se.crm.pc.model.ProductLocation;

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
 * The persistence utility for the product location service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ProductLocationPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProductLocationPersistence
 * @generated
 */
public class ProductLocationUtil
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
    public static void clearCache(ProductLocation productLocation)
    {
        getPersistence().clearCache(productLocation);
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
    public static Map<Serializable, ProductLocation> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProductLocation> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProductLocation> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProductLocation> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProductLocation> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProductLocation update(ProductLocation productLocation)
    {
        return getPersistence().update(productLocation);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProductLocation update(ProductLocation productLocation, ServiceContext serviceContext)
    {
        return getPersistence().update(productLocation, serviceContext);
    }


    /**
     * Returns all the product locations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching product locations
     */
    public static List<ProductLocation> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the product locations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProductLocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @return the range of matching product locations
     */
    public static List<ProductLocation> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the product locations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProductLocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching product locations
     */
    public static List<ProductLocation> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProductLocation> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the product locations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProductLocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching product locations
     */
    public static List<ProductLocation> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProductLocation> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first product location in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching product location
     * @throws NoSuchProductLocationException if a matching product location could not be
     *             found
     */
    public static ProductLocation findByCompanyId_First(long companyId, OrderByComparator<ProductLocation> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchProductLocationException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first product location in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching product location, or <code>null</code> if a matching
     *         product location could not be found
     */
    public static ProductLocation fetchByCompanyId_First(long companyId, OrderByComparator<ProductLocation> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last product location in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching product location
     * @throws NoSuchProductLocationException if a matching product location could not be
     *             found
     */
    public static ProductLocation findByCompanyId_Last(long companyId, OrderByComparator<ProductLocation> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchProductLocationException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last product location in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching product location, or <code>null</code> if a matching
     *         product location could not be found
     */
    public static ProductLocation fetchByCompanyId_Last(long companyId, OrderByComparator<ProductLocation> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the product locations before and after the current product location in the
     * ordered set where companyId = &#63;.
     *
     * @param productlocationindex the primary key of the current product location
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next product location
     * @throws NoSuchProductLocationException if a product location with the primary key
     *             could not be found
     */
    public static ProductLocation[] findByCompanyId_PrevAndNext(long productlocationindex, long companyId,
            OrderByComparator<ProductLocation> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchProductLocationException
    {
        return getPersistence().findByCompanyId_PrevAndNext(productlocationindex, companyId, orderByComparator);
    }


    /**
     * Removes all the product locations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of product locations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching product locations
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the product location in the entity cache if it is enabled.
     *
     * @param productLocation the product location
     */
    public static void cacheResult(ProductLocation productLocation)
    {
        getPersistence().cacheResult(productLocation);
    }


    /**
     * Caches the product locations in the entity cache if it is enabled.
     *
     * @param productLocations the product locations
     */
    public static void cacheResult(List<ProductLocation> productLocations)
    {
        getPersistence().cacheResult(productLocations);
    }


    /**
     * Creates a new product location with the primary key. Does not add the product
     * location to the database.
     *
     * @param productlocationindex the primary key for the new product location
     * @return the new product location
     */
    public static ProductLocation create(long productlocationindex)
    {
        return getPersistence().create(productlocationindex);
    }


    /**
     * Removes the product location with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location that was removed
     * @throws NoSuchProductLocationException if a product location with the primary key
     *             could not be found
     */
    public static ProductLocation remove(long productlocationindex) throws com.alepo.se.crm.pc.exception.NoSuchProductLocationException
    {
        return getPersistence().remove(productlocationindex);
    }


    public static ProductLocation updateImpl(ProductLocation productLocation)
    {
        return getPersistence().updateImpl(productLocation);
    }


    /**
     * Returns the product location with the primary key or throws a
     * <code>NoSuchProductLocationException</code> if it could not be found.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location
     * @throws NoSuchProductLocationException if a product location with the primary key
     *             could not be found
     */
    public static ProductLocation findByPrimaryKey(long productlocationindex) throws com.alepo.se.crm.pc.exception.NoSuchProductLocationException
    {
        return getPersistence().findByPrimaryKey(productlocationindex);
    }


    /**
     * Returns the product location with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location, or <code>null</code> if a product location with the
     *         primary key could not be found
     */
    public static ProductLocation fetchByPrimaryKey(long productlocationindex)
    {
        return getPersistence().fetchByPrimaryKey(productlocationindex);
    }


    /**
     * Returns all the product locations.
     *
     * @return the product locations
     */
    public static List<ProductLocation> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the product locations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProductLocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @return the range of product locations
     */
    public static List<ProductLocation> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the product locations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProductLocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of product locations
     */
    public static List<ProductLocation> findAll(int start, int end, OrderByComparator<ProductLocation> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the product locations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProductLocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of product locations
     */
    public static List<ProductLocation> findAll(int start, int end, OrderByComparator<ProductLocation> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the product locations from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of product locations.
     *
     * @return the number of product locations
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProductLocationPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProductLocationPersistence, ProductLocationPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProductLocationPersistence.class);
        ServiceTracker<ProductLocationPersistence, ProductLocationPersistence> serviceTracker = new ServiceTracker<ProductLocationPersistence, ProductLocationPersistence>(
                bundle.getBundleContext(), ProductLocationPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}