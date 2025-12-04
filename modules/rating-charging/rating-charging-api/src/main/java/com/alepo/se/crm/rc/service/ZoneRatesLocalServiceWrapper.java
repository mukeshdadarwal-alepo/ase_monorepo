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
 * Provides a wrapper for {@link ZoneRatesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRatesLocalService
 * @generated
 */
public class ZoneRatesLocalServiceWrapper implements ServiceWrapper<ZoneRatesLocalService>, ZoneRatesLocalService
{

    public ZoneRatesLocalServiceWrapper(ZoneRatesLocalService zoneRatesLocalService)
    {
        _zoneRatesLocalService = zoneRatesLocalService;
    }


    /**
     * Adds the zone rates to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRates the zone rates
     * @return the zone rates that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRates addZoneRates(com.alepo.se.crm.rc.model.ZoneRates zoneRates)
    {
        return _zoneRatesLocalService.addZoneRates(zoneRates);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRatesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new zone rates with the primary key. Does not add the zone rates to the
     * database.
     *
     * @param zoneRatesPK the primary key for the new zone rates
     * @return the new zone rates
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRates createZoneRates(com.alepo.se.crm.rc.service.persistence.ZoneRatesPK zoneRatesPK)
    {
        return _zoneRatesLocalService.createZoneRates(zoneRatesPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRatesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the zone rates from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRates the zone rates
     * @return the zone rates that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRates deleteZoneRates(com.alepo.se.crm.rc.model.ZoneRates zoneRates)
    {
        return _zoneRatesLocalService.deleteZoneRates(zoneRates);
    }


    /**
     * Deletes the zone rates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates that was removed
     * @throws PortalException if a zone rates with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRates deleteZoneRates(com.alepo.se.crm.rc.service.persistence.ZoneRatesPK zoneRatesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRatesLocalService.deleteZoneRates(zoneRatesPK);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _zoneRatesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _zoneRatesLocalService.dynamicQuery();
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
        return _zoneRatesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.ZoneRatesModelImpl</code>.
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
        return _zoneRatesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.ZoneRatesModelImpl</code>.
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
        return _zoneRatesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _zoneRatesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _zoneRatesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.ZoneRates fetchZoneRates(com.alepo.se.crm.rc.service.persistence.ZoneRatesPK zoneRatesPK)
    {
        return _zoneRatesLocalService.fetchZoneRates(zoneRatesPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _zoneRatesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _zoneRatesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _zoneRatesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRatesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the zone rates with the primary key.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates
     * @throws PortalException if a zone rates with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRates getZoneRates(com.alepo.se.crm.rc.service.persistence.ZoneRatesPK zoneRatesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _zoneRatesLocalService.getZoneRates(zoneRatesPK);
    }


    /**
     * Returns a range of all the zone rateses.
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
     * <code>com.alepo.se.crm.rc.model.impl.ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of zone rateses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.ZoneRates> getZoneRateses(int start, int end)
    {
        return _zoneRatesLocalService.getZoneRateses(start, end);
    }


    /**
     * Returns the number of zone rateses.
     *
     * @return the number of zone rateses
     */
    @Override
    public int getZoneRatesesCount()
    {
        return _zoneRatesLocalService.getZoneRatesesCount();
    }


    /**
     * Updates the zone rates in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ZoneRatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param zoneRates the zone rates
     * @return the zone rates that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.ZoneRates updateZoneRates(com.alepo.se.crm.rc.model.ZoneRates zoneRates)
    {
        return _zoneRatesLocalService.updateZoneRates(zoneRates);
    }


    @Override
    public ZoneRatesLocalService getWrappedService()
    {
        return _zoneRatesLocalService;
    }


    @Override
    public void setWrappedService(ZoneRatesLocalService zoneRatesLocalService)
    {
        _zoneRatesLocalService = zoneRatesLocalService;
    }

    private ZoneRatesLocalService _zoneRatesLocalService;
}