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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link LocationPlanMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMappingLocalService
 * @generated
 */
public class LocationPlanMappingLocalServiceWrapper implements LocationPlanMappingLocalService, ServiceWrapper<LocationPlanMappingLocalService>
{

    public LocationPlanMappingLocalServiceWrapper(LocationPlanMappingLocalService locationPlanMappingLocalService)
    {
        _locationPlanMappingLocalService = locationPlanMappingLocalService;
    }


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
    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping addLocationPlanMapping(com.alepo.se.crm.pc.model.LocationPlanMapping locationPlanMapping)
    {
        return _locationPlanMappingLocalService.addLocationPlanMapping(locationPlanMapping);
    }


    /**
     * Creates a new location plan mapping with the primary key. Does not add the location
     * plan mapping to the database.
     *
     * @param locationPlanMappingIndex the primary key for the new location plan mapping
     * @return the new location plan mapping
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping createLocationPlanMapping(long locationPlanMappingIndex)
    {
        return _locationPlanMappingLocalService.createLocationPlanMapping(locationPlanMappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationPlanMappingLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public void createPlanLocationMapping(long planIndex, String locations) throws com.liferay.portal.kernel.exception.SystemException
    {
        _locationPlanMappingLocalService.createPlanLocationMapping(planIndex, locations);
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
    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping deleteLocationPlanMapping(com.alepo.se.crm.pc.model.LocationPlanMapping locationPlanMapping)
    {
        return _locationPlanMappingLocalService.deleteLocationPlanMapping(locationPlanMapping);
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
    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping deleteLocationPlanMapping(long locationPlanMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationPlanMappingLocalService.deleteLocationPlanMapping(locationPlanMappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationPlanMappingLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _locationPlanMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _locationPlanMappingLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _locationPlanMappingLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _locationPlanMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _locationPlanMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _locationPlanMappingLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _locationPlanMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping fetchLocationPlanMapping(long locationPlanMappingIndex)
    {
        return _locationPlanMappingLocalService.fetchLocationPlanMapping(locationPlanMappingIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _locationPlanMappingLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _locationPlanMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the location plan mapping with the primary key.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws PortalException if a location plan mapping with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping getLocationPlanMapping(long locationPlanMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationPlanMappingLocalService.getLocationPlanMapping(locationPlanMappingIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.LocationPlanMapping> getLocationPlanMappings(int start, int end)
    {
        return _locationPlanMappingLocalService.getLocationPlanMappings(start, end);
    }


    /**
     * Returns the number of location plan mappings.
     *
     * @return the number of location plan mappings
     */
    @Override
    public int getLocationPlanMappingsCount()
    {
        return _locationPlanMappingLocalService.getLocationPlanMappingsCount();
    }


    /**
     * Retrieves a list of location identifiers associated with a given plan index.
     *
     * @param planIndex The index of the plan for which to retrieve location identifiers.
     * @return A list of location identifiers.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Long> getLocations(long planIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _locationPlanMappingLocalService.getLocations(planIndex);
    }


    /**
     * Gets location indices for a plan (optimized for company).
     *
     * @param planIndex The plan index
     * @return List of location indices
     */
    @Override
    public java.util.List<Long> getLocationsByPlanIndex(long planIndex)
    {
        return _locationPlanMappingLocalService.getLocationsByPlanIndex(planIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _locationPlanMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationPlanMappingLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.LocationPlanMapping> getPlanLocationList(long planIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _locationPlanMappingLocalService.getPlanLocationList(planIndex);
    }


    /**
     * Gets plan location mappings for a plan (optimized for company).
     *
     * @param planIndex The plan index
     * @return List of LocationPlanMapping objects
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.LocationPlanMapping> getPlanLocationMappings(long planIndex)
    {
        return _locationPlanMappingLocalService.getPlanLocationMappings(planIndex);
    }


    /**
     * Removes all mappings between locations and a specific plan indexed by planIndex.
     *
     * @param planIndex The index of the plan for which mappings should be removed.
     * @throws SystemException if there is an error while removing the
     *             mappings. @AIGeneratedComment.
     */
    @Override
    public void removePlanLocationMapping(long planIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _locationPlanMappingLocalService.removePlanLocationMapping(planIndex);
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
    @Override
    public com.alepo.se.crm.pc.model.LocationPlanMapping updateLocationPlanMapping(com.alepo.se.crm.pc.model.LocationPlanMapping locationPlanMapping)
    {
        return _locationPlanMappingLocalService.updateLocationPlanMapping(locationPlanMapping);
    }


    @Override
    public LocationPlanMappingLocalService getWrappedService()
    {
        return _locationPlanMappingLocalService;
    }


    @Override
    public void setWrappedService(LocationPlanMappingLocalService locationPlanMappingLocalService)
    {
        _locationPlanMappingLocalService = locationPlanMappingLocalService;
    }

    private LocationPlanMappingLocalService _locationPlanMappingLocalService;
}