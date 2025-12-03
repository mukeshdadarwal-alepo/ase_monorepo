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
 * Provides a wrapper for {@link ConfigurationsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationsLocalService
 * @generated
 */
public class ConfigurationsLocalServiceWrapper implements ConfigurationsLocalService, ServiceWrapper<ConfigurationsLocalService>
{

    public ConfigurationsLocalServiceWrapper(ConfigurationsLocalService configurationsLocalService)
    {
        _configurationsLocalService = configurationsLocalService;
    }


    /**
     * Adds the configurations to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configurations the configurations
     * @return the configurations that was added
     */
    @Override
    public com.alepo.se.config.management.model.Configurations addConfigurations(com.alepo.se.config.management.model.Configurations configurations)
    {
        return _configurationsLocalService.addConfigurations(configurations);
    }


    /**
     * Creates a new configurations with the primary key. Does not add the configurations
     * to the database.
     *
     * @param configId the primary key for the new configurations
     * @return the new configurations
     */
    @Override
    public com.alepo.se.config.management.model.Configurations createConfigurations(long configId)
    {
        return _configurationsLocalService.createConfigurations(configId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the configurations from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configurations the configurations
     * @return the configurations that was removed
     */
    @Override
    public com.alepo.se.config.management.model.Configurations deleteConfigurations(
            com.alepo.se.config.management.model.Configurations configurations)
    {
        return _configurationsLocalService.deleteConfigurations(configurations);
    }


    /**
     * Deletes the configurations with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configId the primary key of the configurations
     * @return the configurations that was removed
     * @throws PortalException if a configurations with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.Configurations deleteConfigurations(long configId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationsLocalService.deleteConfigurations(configId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _configurationsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _configurationsLocalService.dynamicQuery();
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
        return _configurationsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.ConfigurationsModelImpl</code>.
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
        return _configurationsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.ConfigurationsModelImpl</code>.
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
        return _configurationsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _configurationsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _configurationsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.Configurations fetchConfigurations(long configId)
    {
        return _configurationsLocalService.fetchConfigurations(configId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _configurationsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the configurations with the primary key.
     *
     * @param configId the primary key of the configurations
     * @return the configurations
     * @throws PortalException if a configurations with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.Configurations getConfigurations(long configId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationsLocalService.getConfigurations(configId);
    }


    /**
     * Returns a range of all the configurationses.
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
     * <code>com.alepo.se.config.management.model.impl.ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @return the range of configurationses
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.Configurations> getConfigurationses(int start, int end)
    {
        return _configurationsLocalService.getConfigurationses(start, end);
    }


    /**
     * Returns the number of configurationses.
     *
     * @return the number of configurationses
     */
    @Override
    public int getConfigurationsesCount()
    {
        return _configurationsLocalService.getConfigurationsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _configurationsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _configurationsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _configurationsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the configurations in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfigurationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configurations the configurations
     * @return the configurations that was updated
     */
    @Override
    public com.alepo.se.config.management.model.Configurations updateConfigurations(
            com.alepo.se.config.management.model.Configurations configurations)
    {
        return _configurationsLocalService.updateConfigurations(configurations);
    }


    @Override
    public ConfigurationsLocalService getWrappedService()
    {
        return _configurationsLocalService;
    }


    @Override
    public void setWrappedService(ConfigurationsLocalService configurationsLocalService)
    {
        _configurationsLocalService = configurationsLocalService;
    }

    private ConfigurationsLocalService _configurationsLocalService;
}