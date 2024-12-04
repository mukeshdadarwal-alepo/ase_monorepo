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
package com.alepo.se.extension.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PortletFieldsTableLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsTableLocalService
 * @generated
 */
public class PortletFieldsTableLocalServiceWrapper implements PortletFieldsTableLocalService, ServiceWrapper<PortletFieldsTableLocalService>
{

    public PortletFieldsTableLocalServiceWrapper(PortletFieldsTableLocalService portletFieldsTableLocalService)
    {
        _portletFieldsTableLocalService = portletFieldsTableLocalService;
    }


    /**
     * Adds the portlet fields table to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsTableLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portletFieldsTable the portlet fields table
     * @return the portlet fields table that was added
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsTable addPortletFieldsTable(com.alepo.se.extension.model.PortletFieldsTable portletFieldsTable)
    {
        return _portletFieldsTableLocalService.addPortletFieldsTable(portletFieldsTable);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsTableLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new portlet fields table with the primary key. Does not add the portlet
     * fields table to the database.
     *
     * @param id the primary key for the new portlet fields table
     * @return the new portlet fields table
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsTable createPortletFieldsTable(long id)
    {
        return _portletFieldsTableLocalService.createPortletFieldsTable(id);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsTableLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the portlet fields table with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsTableLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table that was removed
     * @throws PortalException if a portlet fields table with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsTable deletePortletFieldsTable(long id)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsTableLocalService.deletePortletFieldsTable(id);
    }


    /**
     * Deletes the portlet fields table from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsTableLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portletFieldsTable the portlet fields table
     * @return the portlet fields table that was removed
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsTable deletePortletFieldsTable(
            com.alepo.se.extension.model.PortletFieldsTable portletFieldsTable)
    {
        return _portletFieldsTableLocalService.deletePortletFieldsTable(portletFieldsTable);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _portletFieldsTableLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _portletFieldsTableLocalService.dynamicQuery();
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
        return _portletFieldsTableLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.PortletFieldsTableModelImpl</code>.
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
        return _portletFieldsTableLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.PortletFieldsTableModelImpl</code>.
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
        return _portletFieldsTableLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _portletFieldsTableLocalService.dynamicQueryCount(dynamicQuery);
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
        return _portletFieldsTableLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.PortletFieldsTable fetchPortletFieldsTable(long id)
    {
        return _portletFieldsTableLocalService.fetchPortletFieldsTable(id);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _portletFieldsTableLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of PortletFieldsTable entries associated with the specified
     * portlet name. This method is used to fetch all the field configurations for a given
     * portlet. If no entries are found, an empty list is returned.
     *
     * @param portletName The name of the portlet to retrieve the fields configuration.
     * @return A list of PortletFieldsTable objects corresponding to the portlet name
     *         provided.
     * @throws SystemException If there is an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.PortletFieldsTable> getByPortletName(String portletName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _portletFieldsTableLocalService.getByPortletName(portletName);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _portletFieldsTableLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _portletFieldsTableLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsTableLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the portlet fields table with the primary key.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table
     * @throws PortalException if a portlet fields table with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsTable getPortletFieldsTable(long id) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsTableLocalService.getPortletFieldsTable(id);
    }


    /**
     * Returns a range of all the portlet fields tables.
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
     * <code>com.alepo.se.extension.model.impl.PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of portlet fields tables
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.PortletFieldsTable> getPortletFieldsTables(int start, int end)
    {
        return _portletFieldsTableLocalService.getPortletFieldsTables(start, end);
    }


    /**
     * Returns the number of portlet fields tables.
     *
     * @return the number of portlet fields tables
     */
    @Override
    public int getPortletFieldsTablesCount()
    {
        return _portletFieldsTableLocalService.getPortletFieldsTablesCount();
    }


    /**
     * Updates the portlet fields table in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsTableLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portletFieldsTable the portlet fields table
     * @return the portlet fields table that was updated
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsTable updatePortletFieldsTable(
            com.alepo.se.extension.model.PortletFieldsTable portletFieldsTable)
    {
        return _portletFieldsTableLocalService.updatePortletFieldsTable(portletFieldsTable);
    }


    @Override
    public PortletFieldsTableLocalService getWrappedService()
    {
        return _portletFieldsTableLocalService;
    }


    @Override
    public void setWrappedService(PortletFieldsTableLocalService portletFieldsTableLocalService)
    {
        _portletFieldsTableLocalService = portletFieldsTableLocalService;
    }

    private PortletFieldsTableLocalService _portletFieldsTableLocalService;
}