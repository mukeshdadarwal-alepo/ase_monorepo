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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link DataTableViewPreferencesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see DataTableViewPreferencesLocalService
 * @generated
 */
public class DataTableViewPreferencesLocalServiceWrapper
        implements
            DataTableViewPreferencesLocalService,
            ServiceWrapper<DataTableViewPreferencesLocalService>
{

    public DataTableViewPreferencesLocalServiceWrapper(DataTableViewPreferencesLocalService dataTableViewPreferencesLocalService)
    {
        _dataTableViewPreferencesLocalService = dataTableViewPreferencesLocalService;
    }


    /**
     * Adds the data table view preferences to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DataTableViewPreferencesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dataTableViewPreferences the data table view preferences
     * @return the data table view preferences that was added
     */
    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences addDataTableViewPreferences(
            com.alepo.se.administrator.model.DataTableViewPreferences dataTableViewPreferences)
    {
        return _dataTableViewPreferencesLocalService.addDataTableViewPreferences(dataTableViewPreferences);
    }


    /**
     * Creates a new data table view preferences with the primary key. Does not add the
     * data table view preferences to the database.
     *
     * @param dataTableViewPreferencesPK the primary key for the new data table view
     *            preferences
     * @return the new data table view preferences
     */
    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences createDataTableViewPreferences(
            com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        return _dataTableViewPreferencesLocalService.createDataTableViewPreferences(dataTableViewPreferencesPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dataTableViewPreferencesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the data table view preferences from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DataTableViewPreferencesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dataTableViewPreferences the data table view preferences
     * @return the data table view preferences that was removed
     */
    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences deleteDataTableViewPreferences(
            com.alepo.se.administrator.model.DataTableViewPreferences dataTableViewPreferences)
    {
        return _dataTableViewPreferencesLocalService.deleteDataTableViewPreferences(dataTableViewPreferences);
    }


    /**
     * Deletes the data table view preferences with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DataTableViewPreferencesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences that was removed
     * @throws PortalException if a data table view preferences with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences deleteDataTableViewPreferences(
            com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK dataTableViewPreferencesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dataTableViewPreferencesLocalService.deleteDataTableViewPreferences(dataTableViewPreferencesPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dataTableViewPreferencesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _dataTableViewPreferencesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _dataTableViewPreferencesLocalService.dynamicQuery();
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
        return _dataTableViewPreferencesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.DataTableViewPreferencesModelImpl</code>.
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
        return _dataTableViewPreferencesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.DataTableViewPreferencesModelImpl</code>.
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
        return _dataTableViewPreferencesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _dataTableViewPreferencesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _dataTableViewPreferencesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences fetchDataTableViewPreferences(
            com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        return _dataTableViewPreferencesLocalService.fetchDataTableViewPreferences(dataTableViewPreferencesPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _dataTableViewPreferencesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the data table view preferences with the primary key.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences
     * @throws PortalException if a data table view preferences with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences getDataTableViewPreferences(
            com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK dataTableViewPreferencesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dataTableViewPreferencesLocalService.getDataTableViewPreferences(dataTableViewPreferencesPK);
    }


    /**
     * Returns a range of all the data table view preferenceses.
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
     * <code>com.alepo.se.administrator.model.impl.DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @return the range of data table view preferenceses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.DataTableViewPreferences> getDataTableViewPreferenceses(int start, int end)
    {
        return _dataTableViewPreferencesLocalService.getDataTableViewPreferenceses(start, end);
    }


    /**
     * Returns the number of data table view preferenceses.
     *
     * @return the number of data table view preferenceses
     */
    @Override
    public int getDataTableViewPreferencesesCount()
    {
        return _dataTableViewPreferencesLocalService.getDataTableViewPreferencesesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _dataTableViewPreferencesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _dataTableViewPreferencesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dataTableViewPreferencesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the data table view preferences in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DataTableViewPreferencesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dataTableViewPreferences the data table view preferences
     * @return the data table view preferences that was updated
     */
    @Override
    public com.alepo.se.administrator.model.DataTableViewPreferences updateDataTableViewPreferences(
            com.alepo.se.administrator.model.DataTableViewPreferences dataTableViewPreferences)
    {
        return _dataTableViewPreferencesLocalService.updateDataTableViewPreferences(dataTableViewPreferences);
    }


    @Override
    public DataTableViewPreferencesLocalService getWrappedService()
    {
        return _dataTableViewPreferencesLocalService;
    }


    @Override
    public void setWrappedService(DataTableViewPreferencesLocalService dataTableViewPreferencesLocalService)
    {
        _dataTableViewPreferencesLocalService = dataTableViewPreferencesLocalService;
    }

    private DataTableViewPreferencesLocalService _dataTableViewPreferencesLocalService;
}