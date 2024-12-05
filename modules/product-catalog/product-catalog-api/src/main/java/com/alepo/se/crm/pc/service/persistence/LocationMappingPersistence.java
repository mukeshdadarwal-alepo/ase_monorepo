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

import com.alepo.se.crm.pc.exception.NoSuchLocationMappingException;
import com.alepo.se.crm.pc.model.LocationMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the location mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationMappingUtil
 * @generated
 */
@ProviderType
public interface LocationMappingPersistence extends BasePersistence<LocationMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * LocationMappingUtil} to access the location mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the location mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching location mappings
     */
    public java.util.List<LocationMapping> findByCompanyId(long companyId);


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
    public java.util.List<LocationMapping> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<LocationMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator);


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
    public java.util.List<LocationMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator, boolean useFinderCache);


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
    public LocationMapping findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator)
            throws NoSuchLocationMappingException;


    /**
     * Returns the first location mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location mapping, or <code>null</code> if a matching
     *         location mapping could not be found
     */
    public LocationMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator);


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
    public LocationMapping findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator)
            throws NoSuchLocationMappingException;


    /**
     * Returns the last location mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location mapping, or <code>null</code> if a matching
     *         location mapping could not be found
     */
    public LocationMapping fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator);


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
    public LocationMapping[] findByCompanyId_PrevAndNext(long locationMappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator) throws NoSuchLocationMappingException;


    /**
     * Removes all the location mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of location mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching location mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the location mapping in the entity cache if it is enabled.
     *
     * @param locationMapping the location mapping
     */
    public void cacheResult(LocationMapping locationMapping);


    /**
     * Caches the location mappings in the entity cache if it is enabled.
     *
     * @param locationMappings the location mappings
     */
    public void cacheResult(java.util.List<LocationMapping> locationMappings);


    /**
     * Creates a new location mapping with the primary key. Does not add the location
     * mapping to the database.
     *
     * @param locationMappingIndex the primary key for the new location mapping
     * @return the new location mapping
     */
    public LocationMapping create(long locationMappingIndex);


    /**
     * Removes the location mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping that was removed
     * @throws NoSuchLocationMappingException if a location mapping with the primary key
     *             could not be found
     */
    public LocationMapping remove(long locationMappingIndex) throws NoSuchLocationMappingException;


    public LocationMapping updateImpl(LocationMapping locationMapping);


    /**
     * Returns the location mapping with the primary key or throws a
     * <code>NoSuchLocationMappingException</code> if it could not be found.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping
     * @throws NoSuchLocationMappingException if a location mapping with the primary key
     *             could not be found
     */
    public LocationMapping findByPrimaryKey(long locationMappingIndex) throws NoSuchLocationMappingException;


    /**
     * Returns the location mapping with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping, or <code>null</code> if a location mapping with the
     *         primary key could not be found
     */
    public LocationMapping fetchByPrimaryKey(long locationMappingIndex);


    /**
     * Returns all the location mappings.
     *
     * @return the location mappings
     */
    public java.util.List<LocationMapping> findAll();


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
    public java.util.List<LocationMapping> findAll(int start, int end);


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
    public java.util.List<LocationMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator);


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
    public java.util.List<LocationMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the location mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of location mappings.
     *
     * @return the number of location mappings
     */
    public int countAll();
}