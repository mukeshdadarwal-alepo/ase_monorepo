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

import com.alepo.se.crm.pc.exception.NoSuchProductLocationException;
import com.alepo.se.crm.pc.model.ProductLocation;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the product location service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProductLocationUtil
 * @generated
 */
@ProviderType
public interface ProductLocationPersistence extends BasePersistence<ProductLocation>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProductLocationUtil} to access the product location persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the product locations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching product locations
     */
    public java.util.List<ProductLocation> findByCompanyId(long companyId);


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
    public java.util.List<ProductLocation> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<ProductLocation> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator);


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
    public java.util.List<ProductLocation> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator, boolean useFinderCache);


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
    public ProductLocation findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator)
            throws NoSuchProductLocationException;


    /**
     * Returns the first product location in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching product location, or <code>null</code> if a matching
     *         product location could not be found
     */
    public ProductLocation fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator);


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
    public ProductLocation findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator)
            throws NoSuchProductLocationException;


    /**
     * Returns the last product location in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching product location, or <code>null</code> if a matching
     *         product location could not be found
     */
    public ProductLocation fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator);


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
    public ProductLocation[] findByCompanyId_PrevAndNext(long productlocationindex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator) throws NoSuchProductLocationException;


    /**
     * Removes all the product locations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of product locations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching product locations
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the product location in the entity cache if it is enabled.
     *
     * @param productLocation the product location
     */
    public void cacheResult(ProductLocation productLocation);


    /**
     * Caches the product locations in the entity cache if it is enabled.
     *
     * @param productLocations the product locations
     */
    public void cacheResult(java.util.List<ProductLocation> productLocations);


    /**
     * Creates a new product location with the primary key. Does not add the product
     * location to the database.
     *
     * @param productlocationindex the primary key for the new product location
     * @return the new product location
     */
    public ProductLocation create(long productlocationindex);


    /**
     * Removes the product location with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location that was removed
     * @throws NoSuchProductLocationException if a product location with the primary key
     *             could not be found
     */
    public ProductLocation remove(long productlocationindex) throws NoSuchProductLocationException;


    public ProductLocation updateImpl(ProductLocation productLocation);


    /**
     * Returns the product location with the primary key or throws a
     * <code>NoSuchProductLocationException</code> if it could not be found.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location
     * @throws NoSuchProductLocationException if a product location with the primary key
     *             could not be found
     */
    public ProductLocation findByPrimaryKey(long productlocationindex) throws NoSuchProductLocationException;


    /**
     * Returns the product location with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location, or <code>null</code> if a product location with the
     *         primary key could not be found
     */
    public ProductLocation fetchByPrimaryKey(long productlocationindex);


    /**
     * Returns all the product locations.
     *
     * @return the product locations
     */
    public java.util.List<ProductLocation> findAll();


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
    public java.util.List<ProductLocation> findAll(int start, int end);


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
    public java.util.List<ProductLocation> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator);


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
    public java.util.List<ProductLocation> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProductLocation> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the product locations from the database.
     */
    public void removeAll();


    /**
     * Returns the number of product locations.
     *
     * @return the number of product locations
     */
    public int countAll();
}