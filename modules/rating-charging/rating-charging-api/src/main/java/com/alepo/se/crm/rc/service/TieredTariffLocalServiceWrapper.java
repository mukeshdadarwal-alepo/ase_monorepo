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
 * Provides a wrapper for {@link TieredTariffLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffLocalService
 * @generated
 */
public class TieredTariffLocalServiceWrapper implements ServiceWrapper<TieredTariffLocalService>, TieredTariffLocalService
{

    public TieredTariffLocalServiceWrapper(TieredTariffLocalService tieredTariffLocalService)
    {
        _tieredTariffLocalService = tieredTariffLocalService;
    }


    /**
     * Adds the tiered tariff to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariff the tiered tariff
     * @return the tiered tariff that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariff addTieredTariff(com.alepo.se.crm.rc.model.TieredTariff tieredTariff)
    {
        return _tieredTariffLocalService.addTieredTariff(tieredTariff);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tiered tariff with the primary key. Does not add the tiered tariff to
     * the database.
     *
     * @param tieredTariffIndex the primary key for the new tiered tariff
     * @return the new tiered tariff
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariff createTieredTariff(long tieredTariffIndex)
    {
        return _tieredTariffLocalService.createTieredTariff(tieredTariffIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tiered tariff with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff that was removed
     * @throws PortalException if a tiered tariff with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariff deleteTieredTariff(long tieredTariffIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffLocalService.deleteTieredTariff(tieredTariffIndex);
    }


    /**
     * Deletes the tiered tariff from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariff the tiered tariff
     * @return the tiered tariff that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariff deleteTieredTariff(com.alepo.se.crm.rc.model.TieredTariff tieredTariff)
    {
        return _tieredTariffLocalService.deleteTieredTariff(tieredTariff);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _tieredTariffLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _tieredTariffLocalService.dynamicQuery();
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
        return _tieredTariffLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffModelImpl</code>.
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
        return _tieredTariffLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffModelImpl</code>.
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
        return _tieredTariffLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _tieredTariffLocalService.dynamicQueryCount(dynamicQuery);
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
        return _tieredTariffLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.TieredTariff fetchTieredTariff(long tieredTariffIndex)
    {
        return _tieredTariffLocalService.fetchTieredTariff(tieredTariffIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _tieredTariffLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _tieredTariffLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _tieredTariffLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the tiered tariff with the primary key.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff
     * @throws PortalException if a tiered tariff with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariff getTieredTariff(long tieredTariffIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffLocalService.getTieredTariff(tieredTariffIndex);
    }


    /**
     * Returns a range of all the tiered tariffs.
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of tiered tariffs
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.TieredTariff> getTieredTariffs(int start, int end)
    {
        return _tieredTariffLocalService.getTieredTariffs(start, end);
    }


    /**
     * Returns the number of tiered tariffs.
     *
     * @return the number of tiered tariffs
     */
    @Override
    public int getTieredTariffsCount()
    {
        return _tieredTariffLocalService.getTieredTariffsCount();
    }


    /**
     * Updates the tiered tariff in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariff the tiered tariff
     * @return the tiered tariff that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariff updateTieredTariff(com.alepo.se.crm.rc.model.TieredTariff tieredTariff)
    {
        return _tieredTariffLocalService.updateTieredTariff(tieredTariff);
    }


    @Override
    public TieredTariffLocalService getWrappedService()
    {
        return _tieredTariffLocalService;
    }


    @Override
    public void setWrappedService(TieredTariffLocalService tieredTariffLocalService)
    {
        _tieredTariffLocalService = tieredTariffLocalService;
    }

    private TieredTariffLocalService _tieredTariffLocalService;
}