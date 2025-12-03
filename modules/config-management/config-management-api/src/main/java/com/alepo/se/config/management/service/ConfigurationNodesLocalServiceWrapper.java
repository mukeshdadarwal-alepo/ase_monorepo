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
package com.alepo.se.config.management.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ConfigurationNodesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationNodesLocalService
 * @generated
 */
public class ConfigurationNodesLocalServiceWrapper implements ConfigurationNodesLocalService, ServiceWrapper<ConfigurationNodesLocalService>
{

    public ConfigurationNodesLocalServiceWrapper(ConfigurationNodesLocalService configurationNodesLocalService)
    {
        _configurationNodesLocalService = configurationNodesLocalService;
    }


    /**
     * Adds the configuration nodes to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationNodesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configurationNodes the configuration nodes
     * @return the configuration nodes that was added
     */
    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes addConfigurationNodes(
            com.alepo.se.config.management.model.ConfigurationNodes configurationNodes)
    {
        return _configurationNodesLocalService.addConfigurationNodes(configurationNodes);
    }


    /**
     * Creates a new configuration nodes with the primary key. Does not add the
     * configuration nodes to the database.
     *
     * @param recId the primary key for the new configuration nodes
     * @return the new configuration nodes
     */
    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes createConfigurationNodes(long recId)
    {
        return _configurationNodesLocalService.createConfigurationNodes(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationNodesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the configuration nodes from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationNodesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configurationNodes the configuration nodes
     * @return the configuration nodes that was removed
     */
    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes deleteConfigurationNodes(
            com.alepo.se.config.management.model.ConfigurationNodes configurationNodes)
    {
        return _configurationNodesLocalService.deleteConfigurationNodes(configurationNodes);
    }


    /**
     * Deletes the configuration nodes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationNodesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes that was removed
     * @throws PortalException if a configuration nodes with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes deleteConfigurationNodes(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationNodesLocalService.deleteConfigurationNodes(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationNodesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _configurationNodesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _configurationNodesLocalService.dynamicQuery();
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
        return _configurationNodesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.ConfigurationNodesModelImpl</code>.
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
        return _configurationNodesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.ConfigurationNodesModelImpl</code>.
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
        return _configurationNodesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _configurationNodesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _configurationNodesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes fetchConfigurationNodes(long recId)
    {
        return _configurationNodesLocalService.fetchConfigurationNodes(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _configurationNodesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the configuration nodes with the primary key.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes
     * @throws PortalException if a configuration nodes with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes getConfigurationNodes(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationNodesLocalService.getConfigurationNodes(recId);
    }


    /**
     * Returns a range of all the configuration nodeses.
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
     * <code>com.alepo.se.config.management.model.impl.ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @return the range of configuration nodeses
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.ConfigurationNodes> getConfigurationNodeses(int start, int end)
    {
        return _configurationNodesLocalService.getConfigurationNodeses(start, end);
    }


    /**
     * Returns the number of configuration nodeses.
     *
     * @return the number of configuration nodeses
     */
    @Override
    public int getConfigurationNodesesCount()
    {
        return _configurationNodesLocalService.getConfigurationNodesesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _configurationNodesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _configurationNodesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationNodesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the configuration nodes in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationNodesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configurationNodes the configuration nodes
     * @return the configuration nodes that was updated
     */
    @Override
    public com.alepo.se.config.management.model.ConfigurationNodes updateConfigurationNodes(
            com.alepo.se.config.management.model.ConfigurationNodes configurationNodes)
    {
        return _configurationNodesLocalService.updateConfigurationNodes(configurationNodes);
    }


    @Override
    public ConfigurationNodesLocalService getWrappedService()
    {
        return _configurationNodesLocalService;
    }


    @Override
    public void setWrappedService(ConfigurationNodesLocalService configurationNodesLocalService)
    {
        _configurationNodesLocalService = configurationNodesLocalService;
    }

    private ConfigurationNodesLocalService _configurationNodesLocalService;
}