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
 * Provides a wrapper for {@link RateReferenceTablesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RateReferenceTablesLocalService
 * @generated
 */
public class RateReferenceTablesLocalServiceWrapper implements RateReferenceTablesLocalService, ServiceWrapper<RateReferenceTablesLocalService>
{

    public RateReferenceTablesLocalServiceWrapper(RateReferenceTablesLocalService rateReferenceTablesLocalService)
    {
        _rateReferenceTablesLocalService = rateReferenceTablesLocalService;
    }


    /**
     * Adds the rate reference tables to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RateReferenceTablesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rateReferenceTables the rate reference tables
     * @return the rate reference tables that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables addRateReferenceTables(com.alepo.se.crm.rc.model.RateReferenceTables rateReferenceTables)
    {
        return _rateReferenceTablesLocalService.addRateReferenceTables(rateReferenceTables);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rateReferenceTablesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new rate reference tables with the primary key. Does not add the rate
     * reference tables to the database.
     *
     * @param rateReferenceTableIndex the primary key for the new rate reference tables
     * @return the new rate reference tables
     */
    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables createRateReferenceTables(long rateReferenceTableIndex)
    {
        return _rateReferenceTablesLocalService.createRateReferenceTables(rateReferenceTableIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rateReferenceTablesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the rate reference tables with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RateReferenceTablesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables that was removed
     * @throws PortalException if a rate reference tables with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables deleteRateReferenceTables(long rateReferenceTableIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rateReferenceTablesLocalService.deleteRateReferenceTables(rateReferenceTableIndex);
    }


    /**
     * Deletes the rate reference tables from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RateReferenceTablesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rateReferenceTables the rate reference tables
     * @return the rate reference tables that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables deleteRateReferenceTables(com.alepo.se.crm.rc.model.RateReferenceTables rateReferenceTables)
    {
        return _rateReferenceTablesLocalService.deleteRateReferenceTables(rateReferenceTables);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _rateReferenceTablesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _rateReferenceTablesLocalService.dynamicQuery();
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
        return _rateReferenceTablesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.RateReferenceTablesModelImpl</code>.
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
        return _rateReferenceTablesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.RateReferenceTablesModelImpl</code>.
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
        return _rateReferenceTablesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _rateReferenceTablesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _rateReferenceTablesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables fetchRateReferenceTables(long rateReferenceTableIndex)
    {
        return _rateReferenceTablesLocalService.fetchRateReferenceTables(rateReferenceTableIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _rateReferenceTablesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _rateReferenceTablesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _rateReferenceTablesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rateReferenceTablesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the rate reference tables with the primary key.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables
     * @throws PortalException if a rate reference tables with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables getRateReferenceTables(long rateReferenceTableIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rateReferenceTablesLocalService.getRateReferenceTables(rateReferenceTableIndex);
    }


    /**
     * Returns a range of all the rate reference tableses.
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
     * <code>com.alepo.se.crm.rc.model.impl.RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @return the range of rate reference tableses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.RateReferenceTables> getRateReferenceTableses(int start, int end)
    {
        return _rateReferenceTablesLocalService.getRateReferenceTableses(start, end);
    }


    /**
     * Returns the number of rate reference tableses.
     *
     * @return the number of rate reference tableses
     */
    @Override
    public int getRateReferenceTablesesCount()
    {
        return _rateReferenceTablesLocalService.getRateReferenceTablesesCount();
    }


    /**
     * Updates the rate reference tables in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RateReferenceTablesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rateReferenceTables the rate reference tables
     * @return the rate reference tables that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.RateReferenceTables updateRateReferenceTables(com.alepo.se.crm.rc.model.RateReferenceTables rateReferenceTables)
    {
        return _rateReferenceTablesLocalService.updateRateReferenceTables(rateReferenceTables);
    }


    @Override
    public RateReferenceTablesLocalService getWrappedService()
    {
        return _rateReferenceTablesLocalService;
    }


    @Override
    public void setWrappedService(RateReferenceTablesLocalService rateReferenceTablesLocalService)
    {
        _rateReferenceTablesLocalService = rateReferenceTablesLocalService;
    }

    private RateReferenceTablesLocalService _rateReferenceTablesLocalService;
}