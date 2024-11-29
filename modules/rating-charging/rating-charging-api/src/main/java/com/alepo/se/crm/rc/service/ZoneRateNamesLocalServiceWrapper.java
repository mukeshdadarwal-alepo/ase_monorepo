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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ZoneRateNamesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRateNamesLocalService
 * @generated
 */
public class ZoneRateNamesLocalServiceWrapper implements ServiceWrapper<ZoneRateNamesLocalService>, ZoneRateNamesLocalService
{

    public ZoneRateNamesLocalServiceWrapper(ZoneRateNamesLocalService zoneRateNamesLocalService)
    {
        _zoneRateNamesLocalService = zoneRateNamesLocalService;
    }


    /**
     * Adds the zone rate names to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRateNamesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRateNames the zone rate names
     * @return the zone rate names that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames addZoneRateNames(com.alepo.se.crm.rc.model.ZoneRateNames zoneRateNames)
    {
        return _zoneRateNamesLocalService.addZoneRateNames(zoneRateNames);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRateNamesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new zone rate names with the primary key. Does not add the zone rate
     * names to the database.
     *
     * @param zoneRateID the primary key for the new zone rate names
     * @return the new zone rate names
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames createZoneRateNames(long zoneRateID)
    {
        return _zoneRateNamesLocalService.createZoneRateNames(zoneRateID);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRateNamesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the zone rate names with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRateNamesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names that was removed
     * @throws PortalException if a zone rate names with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames deleteZoneRateNames(long zoneRateID) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRateNamesLocalService.deleteZoneRateNames(zoneRateID);
    }


    /**
     * Deletes the zone rate names from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRateNamesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRateNames the zone rate names
     * @return the zone rate names that was removed
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames deleteZoneRateNames(com.alepo.se.crm.rc.model.ZoneRateNames zoneRateNames)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _zoneRateNamesLocalService.deleteZoneRateNames(zoneRateNames);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _zoneRateNamesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _zoneRateNamesLocalService.dynamicQuery();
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
        return _zoneRateNamesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.ZoneRateNamesModelImpl</code>.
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
        return _zoneRateNamesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.ZoneRateNamesModelImpl</code>.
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
        return _zoneRateNamesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _zoneRateNamesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _zoneRateNamesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames fetchZoneRateNames(long zoneRateID)
    {
        return _zoneRateNamesLocalService.fetchZoneRateNames(zoneRateID);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _zoneRateNamesLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a ZoneRateNames object based on the provided zone rate name.
     *
     * @param zoneRateName The name of the zone rate to retrieve.
     * @return The ZoneRateNames object associated with the given name.
     * @throws NoSuchZoneRateNamesException if no ZoneRateNames is found with the provided
     *             name.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames getByZoneRateName(String zoneRateName)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _zoneRateNamesLocalService.getByZoneRateName(zoneRateName);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _zoneRateNamesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _zoneRateNamesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRateNamesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the zone rate names with the primary key.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names
     * @throws PortalException if a zone rate names with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames getZoneRateNames(long zoneRateID) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRateNamesLocalService.getZoneRateNames(zoneRateID);
    }


    /**
     * Returns a range of all the zone rate nameses.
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
     * <code>com.alepo.se.crm.rc.model.impl.ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of zone rate nameses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.ZoneRateNames> getZoneRateNameses(int start, int end)
    {
        return _zoneRateNamesLocalService.getZoneRateNameses(start, end);
    }


    /**
     * Returns the number of zone rate nameses.
     *
     * @return the number of zone rate nameses
     */
    @Override
    public int getZoneRateNamesesCount()
    {
        return _zoneRateNamesLocalService.getZoneRateNamesesCount();
    }


    /**
     * Updates the zone rate names in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRateNamesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRateNames the zone rate names
     * @return the zone rate names that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRateNames updateZoneRateNames(com.alepo.se.crm.rc.model.ZoneRateNames zoneRateNames)
    {
        return _zoneRateNamesLocalService.updateZoneRateNames(zoneRateNames);
    }


    @Override
    public ZoneRateNamesLocalService getWrappedService()
    {
        return _zoneRateNamesLocalService;
    }


    @Override
    public void setWrappedService(ZoneRateNamesLocalService zoneRateNamesLocalService)
    {
        _zoneRateNamesLocalService = zoneRateNamesLocalService;
    }

    private ZoneRateNamesLocalService _zoneRateNamesLocalService;
}