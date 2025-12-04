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
package com.alepo.se.crm.pc.service;

import com.alepo.se.crm.pc.model.LocationPlanMapping;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for LocationPlanMapping. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.LocationPlanMappingLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMappingLocalService
 * @generated
 */
public class LocationPlanMappingLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.LocationPlanMappingLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */

    /**
     * Adds the location plan mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMapping the location plan mapping
     * @return the location plan mapping that was added
     */
    public static LocationPlanMapping addLocationPlanMapping(LocationPlanMapping locationPlanMapping)
    {
        return getService().addLocationPlanMapping(locationPlanMapping);
    }


    /**
     * Creates a new location plan mapping with the primary key. Does not add the location
     * plan mapping to the database.
     *
     * @param locationPlanMappingIndex the primary key for the new location plan mapping
     * @return the new location plan mapping
     */
    public static LocationPlanMapping createLocationPlanMapping(long locationPlanMappingIndex)
    {
        return getService().createLocationPlanMapping(locationPlanMappingIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates mappings between a plan and multiple locations. The locations parameter
     * contains location indexes separated by commas.
     *
     * @param planIndex The index of the plan for which mappings are to be created.
     * @param locations A comma-separated string of location indexes to be mapped to the
     *            plan.
     * @throws SystemException if there is an error while creating the
     *             mappings. @AIGeneratedComment.
     */
    public static void createPlanLocationMapping(long planIndex, String locations) throws SystemException
    {
        getService().createPlanLocationMapping(planIndex, locations);
    }


    /**
     * Deletes the location plan mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMapping the location plan mapping
     * @return the location plan mapping that was removed
     */
    public static LocationPlanMapping deleteLocationPlanMapping(LocationPlanMapping locationPlanMapping)
    {
        return getService().deleteLocationPlanMapping(locationPlanMapping);
    }


    /**
     * Deletes the location plan mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping that was removed
     * @throws PortalException if a location plan mapping with the primary key could not
     *             be found
     */
    public static LocationPlanMapping deleteLocationPlanMapping(long locationPlanMappingIndex) throws PortalException
    {
        return getService().deleteLocationPlanMapping(locationPlanMappingIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static LocationPlanMapping fetchLocationPlanMapping(long locationPlanMappingIndex)
    {
        return getService().fetchLocationPlanMapping(locationPlanMappingIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the location plan mapping with the primary key.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws PortalException if a location plan mapping with the primary key could not
     *             be found
     */
    public static LocationPlanMapping getLocationPlanMapping(long locationPlanMappingIndex) throws PortalException
    {
        return getService().getLocationPlanMapping(locationPlanMappingIndex);
    }


    /**
     * Returns a range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of location plan mappings
     */
    public static List<LocationPlanMapping> getLocationPlanMappings(int start, int end)
    {
        return getService().getLocationPlanMappings(start, end);
    }


    /**
     * Returns the number of location plan mappings.
     *
     * @return the number of location plan mappings
     */
    public static int getLocationPlanMappingsCount()
    {
        return getService().getLocationPlanMappingsCount();
    }


    /**
     * Retrieves a list of location identifiers associated with a given plan index.
     *
     * @param planIndex The index of the plan for which to retrieve location identifiers.
     * @return A list of location identifiers.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    public static List<Long> getLocations(long planIndex) throws SystemException
    {
        return getService().getLocations(planIndex);
    }


    /**
     * Gets location indices for a plan (optimized for company).
     *
     * @param planIndex The plan index
     * @return List of location indices
     */
    public static List<Long> getLocationsByPlanIndex(long planIndex)
    {
        return getService().getLocationsByPlanIndex(planIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Fetches a list of LocationPlanMapping objects for a specific plan index. Each
     * object represents a mapping between a plan and a location.
     *
     * @param planIndex The plan index used to retrieve the mappings.
     * @return A list of LocationPlanMapping objects.
     * @throws SystemException if there is an error during the data retrieval
     *             process. @AIGeneratedComment.
     */
    public static List<LocationPlanMapping> getPlanLocationList(long planIndex) throws SystemException
    {
        return getService().getPlanLocationList(planIndex);
    }


    /**
     * Gets plan location mappings for a plan (optimized for company).
     *
     * @param planIndex The plan index
     * @return List of LocationPlanMapping objects
     */
    public static List<LocationPlanMapping> getPlanLocationMappings(long planIndex)
    {
        return getService().getPlanLocationMappings(planIndex);
    }


    /**
     * Removes all mappings between locations and a specific plan indexed by planIndex.
     *
     * @param planIndex The index of the plan for which mappings should be removed.
     * @throws SystemException if there is an error while removing the
     *             mappings. @AIGeneratedComment.
     */
    public static void removePlanLocationMapping(long planIndex) throws SystemException
    {
        getService().removePlanLocationMapping(planIndex);
    }


    /**
     * Updates the location plan mapping in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMapping the location plan mapping
     * @return the location plan mapping that was updated
     */
    public static LocationPlanMapping updateLocationPlanMapping(LocationPlanMapping locationPlanMapping)
    {
        return getService().updateLocationPlanMapping(locationPlanMapping);
    }


    public static LocationPlanMappingLocalService getService()
    {
        return _service;
    }

    private static volatile LocationPlanMappingLocalService _service;
}