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
 * Provides a wrapper for {@link LocationMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see LocationMappingLocalService
 * @generated
 */
public class LocationMappingLocalServiceWrapper implements LocationMappingLocalService, ServiceWrapper<LocationMappingLocalService>
{

    public LocationMappingLocalServiceWrapper(LocationMappingLocalService locationMappingLocalService)
    {
        _locationMappingLocalService = locationMappingLocalService;
    }


    /**
     * Adds the location mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationMapping the location mapping
     * @return the location mapping that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationMapping addLocationMapping(com.alepo.se.crm.pc.model.LocationMapping locationMapping)
    {
        return _locationMappingLocalService.addLocationMapping(locationMapping);
    }


    /**
     * Creates a new location mapping with the primary key. Does not add the location
     * mapping to the database.
     *
     * @param locationMappingIndex the primary key for the new location mapping
     * @return the new location mapping
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationMapping createLocationMapping(long locationMappingIndex)
    {
        return _locationMappingLocalService.createLocationMapping(locationMappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationMappingLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the location mapping from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationMapping the location mapping
     * @return the location mapping that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationMapping deleteLocationMapping(com.alepo.se.crm.pc.model.LocationMapping locationMapping)
    {
        return _locationMappingLocalService.deleteLocationMapping(locationMapping);
    }


    /**
     * Deletes the location mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping that was removed
     * @throws PortalException if a location mapping with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationMapping deleteLocationMapping(long locationMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationMappingLocalService.deleteLocationMapping(locationMappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationMappingLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _locationMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _locationMappingLocalService.dynamicQuery();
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
        return _locationMappingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.LocationMappingModelImpl</code>.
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
        return _locationMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.LocationMappingModelImpl</code>.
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
        return _locationMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _locationMappingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _locationMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.LocationMapping fetchLocationMapping(long locationMappingIndex)
    {
        return _locationMappingLocalService.fetchLocationMapping(locationMappingIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _locationMappingLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _locationMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the location mapping with the primary key.
     *
     * @param locationMappingIndex the primary key of the location mapping
     * @return the location mapping
     * @throws PortalException if a location mapping with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationMapping getLocationMapping(long locationMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationMappingLocalService.getLocationMapping(locationMappingIndex);
    }


    /**
     * Returns a range of all the location mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.LocationMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location mappings
     * @param end the upper bound of the range of location mappings (not inclusive)
     * @return the range of location mappings
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.LocationMapping> getLocationMappings(int start, int end)
    {
        return _locationMappingLocalService.getLocationMappings(start, end);
    }


    /**
     * Returns the number of location mappings.
     *
     * @return the number of location mappings
     */
    @Override
    public int getLocationMappingsCount()
    {
        return _locationMappingLocalService.getLocationMappingsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _locationMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _locationMappingLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the location mapping in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationMapping the location mapping
     * @return the location mapping that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.LocationMapping updateLocationMapping(com.alepo.se.crm.pc.model.LocationMapping locationMapping)
    {
        return _locationMappingLocalService.updateLocationMapping(locationMapping);
    }


    @Override
    public LocationMappingLocalService getWrappedService()
    {
        return _locationMappingLocalService;
    }


    @Override
    public void setWrappedService(LocationMappingLocalService locationMappingLocalService)
    {
        _locationMappingLocalService = locationMappingLocalService;
    }

    private LocationMappingLocalService _locationMappingLocalService;
}