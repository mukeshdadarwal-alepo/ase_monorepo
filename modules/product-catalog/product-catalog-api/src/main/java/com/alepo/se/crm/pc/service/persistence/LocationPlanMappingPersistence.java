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

import com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException;
import com.alepo.se.crm.pc.model.LocationPlanMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the location plan mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMappingUtil
 * @generated
 */
@ProviderType
public interface LocationPlanMappingPersistence extends BasePersistence<LocationPlanMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * LocationPlanMappingUtil} to access the location plan mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the location plan mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching location plan mappings
     */
    public java.util.List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId);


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
    public java.util.List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end);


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
    public java.util.List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public java.util.List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache);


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
    public LocationPlanMapping findByPlanLocations_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException;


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
    public LocationPlanMapping fetchByPlanLocations_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public LocationPlanMapping findByPlanLocations_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException;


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
    public LocationPlanMapping fetchByPlanLocations_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public LocationPlanMapping[] findByPlanLocations_PrevAndNext(long locationPlanMappingIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException;


    /**
     * Removes all the location plan mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByPlanLocations(long planIndex, long companyId);


    /**
     * Returns the number of location plan mappings where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching location plan mappings
     */
    public int countByPlanLocations(long planIndex, long companyId);


    /**
     * Returns all the location plan mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching location plan mappings
     */
    public java.util.List<LocationPlanMapping> findByCompanyId(long companyId);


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
    public java.util.List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public java.util.List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache);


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
    public LocationPlanMapping findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException;


    /**
     * Returns the first location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping, or <code>null</code> if a
     *         matching location plan mapping could not be found
     */
    public LocationPlanMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public LocationPlanMapping findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException;


    /**
     * Returns the last location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping, or <code>null</code> if a matching
     *         location plan mapping could not be found
     */
    public LocationPlanMapping fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public LocationPlanMapping[] findByCompanyId_PrevAndNext(long locationPlanMappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException;


    /**
     * Removes all the location plan mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of location plan mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching location plan mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the location plan mapping in the entity cache if it is enabled.
     *
     * @param locationPlanMapping the location plan mapping
     */
    public void cacheResult(LocationPlanMapping locationPlanMapping);


    /**
     * Caches the location plan mappings in the entity cache if it is enabled.
     *
     * @param locationPlanMappings the location plan mappings
     */
    public void cacheResult(java.util.List<LocationPlanMapping> locationPlanMappings);


    /**
     * Creates a new location plan mapping with the primary key. Does not add the location
     * plan mapping to the database.
     *
     * @param locationPlanMappingIndex the primary key for the new location plan mapping
     * @return the new location plan mapping
     */
    public LocationPlanMapping create(long locationPlanMappingIndex);


    /**
     * Removes the location plan mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping that was removed
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    public LocationPlanMapping remove(long locationPlanMappingIndex) throws NoSuchLocationPlanMappingException;


    public LocationPlanMapping updateImpl(LocationPlanMapping locationPlanMapping);


    /**
     * Returns the location plan mapping with the primary key or throws a
     * <code>NoSuchLocationPlanMappingException</code> if it could not be found.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    public LocationPlanMapping findByPrimaryKey(long locationPlanMappingIndex) throws NoSuchLocationPlanMappingException;


    /**
     * Returns the location plan mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping, or <code>null</code> if a location plan mapping
     *         with the primary key could not be found
     */
    public LocationPlanMapping fetchByPrimaryKey(long locationPlanMappingIndex);


    /**
     * Returns all the location plan mappings.
     *
     * @return the location plan mappings
     */
    public java.util.List<LocationPlanMapping> findAll();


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
    public java.util.List<LocationPlanMapping> findAll(int start, int end);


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
    public java.util.List<LocationPlanMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator);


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
    public java.util.List<LocationPlanMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the location plan mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of location plan mappings.
     *
     * @return the number of location plan mappings
     */
    public int countAll();
}