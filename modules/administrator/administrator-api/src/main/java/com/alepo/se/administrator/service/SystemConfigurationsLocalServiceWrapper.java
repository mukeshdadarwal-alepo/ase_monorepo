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
 * Provides a wrapper for {@link SystemConfigurationsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsLocalService
 * @generated
 */
public class SystemConfigurationsLocalServiceWrapper implements ServiceWrapper<SystemConfigurationsLocalService>, SystemConfigurationsLocalService
{

    public SystemConfigurationsLocalServiceWrapper(SystemConfigurationsLocalService systemConfigurationsLocalService)
    {
        _systemConfigurationsLocalService = systemConfigurationsLocalService;
    }


    /**
     * Adds the system configurations to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemConfigurations the system configurations
     * @return the system configurations that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.administrator.model.SystemConfigurations addSystemConfigurations(
            com.alepo.se.administrator.model.SystemConfigurations systemConfigurations) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.addSystemConfigurations(systemConfigurations);
    }


    /**
     * Clears the cache of system configurations. This method is intended to be used when
     * system configurations have been updated and the cache needs to be refreshed to
     * reflect the new settings.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void clearCache()
    {
        _systemConfigurationsLocalService.clearCache();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemConfigurationsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new system configurations with the primary key. Does not add the system
     * configurations to the database.
     *
     * @param systemConfigurationsPK the primary key for the new system configurations
     * @return the new system configurations
     */
    @Override
    public com.alepo.se.administrator.model.SystemConfigurations createSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK)
    {
        return _systemConfigurationsLocalService.createSystemConfigurations(systemConfigurationsPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemConfigurationsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the system configurations from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemConfigurations the system configurations
     * @return the system configurations that was removed
     */
    @Override
    public com.alepo.se.administrator.model.SystemConfigurations deleteSystemConfigurations(
            com.alepo.se.administrator.model.SystemConfigurations systemConfigurations)
    {
        return _systemConfigurationsLocalService.deleteSystemConfigurations(systemConfigurations);
    }


    /**
     * Deletes the system configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations that was removed
     * @throws PortalException if a system configurations with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.administrator.model.SystemConfigurations deleteSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemConfigurationsLocalService.deleteSystemConfigurations(systemConfigurationsPK);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _systemConfigurationsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _systemConfigurationsLocalService.dynamicQuery();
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
        return _systemConfigurationsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.SystemConfigurationsModelImpl</code>.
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
        return _systemConfigurationsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.SystemConfigurationsModelImpl</code>.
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
        return _systemConfigurationsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _systemConfigurationsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _systemConfigurationsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.SystemConfigurations fetchSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK)
    {
        return _systemConfigurationsLocalService.fetchSystemConfigurations(systemConfigurationsPK);
    }


    /**
     * Retrieves the value associated with the specified key from the system
     * configurations. If the key does not exist, a SystemException is thrown.
     *
     * @param key The key for which the value is to be retrieved.
     * @return The value associated with the key.
     * @throws SystemException If the key does not exist or an error occurs while
     *             retrieving the configuration. @AIGeneratedComment.
     */
    @Override
    public String get(String key) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.get(key);
    }


    /**
     * Retrieves the value associated with the specified key from the system
     * configurations. If the key is not found, the provided default value is returned
     * instead.
     *
     * @param key The key for which the value is to be retrieved.
     * @param defaultValue The default value to return if the key is not found.
     * @return The value associated with the key, or the default value if the key is not
     *         present.
     * @throws SystemException If an error occurs while retrieving the
     *             configuration. @AIGeneratedComment.
     */
    @Override
    public String get(String key, String defaultValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.get(key, defaultValue);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _systemConfigurationsLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a map of configuration key-value pairs for a given subsystem ID and
     * configuration group. This method is used to fetch all configurations within a
     * specified scope without any tag-based filtering.
     *
     * @param subSystemId The identifier for the subsystem whose configurations are to be
     *            retrieved.
     * @param configGroup The configuration group within the subsystem.
     * @return A map containing all configurations within the specified group and
     *         subsystem.
     * @throws SystemException If an error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, String> getConfiguration(String subSystemId, String configGroup)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.getConfiguration(subSystemId, configGroup);
    }


    /**
     * Retrieves a map of configuration key-value pairs for a given subsystem ID and
     * configuration group, filtered by specified tags. This method allows for fetching
     * configurations that match certain criteria, making it easier to manage
     * configurations that are tagged for specific purposes or environments.
     *
     * @param subSystemId The identifier for the subsystem whose configurations are to be
     *            retrieved.
     * @param configGroup The configuration group within the subsystem.
     * @param tags_input The tags used to filter the configurations.
     * @return A map containing the filtered configurations.
     * @throws SystemException If an error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, String> getConfiguration(String subSystemId, String configGroup, String tags_input)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.getConfiguration(subSystemId, configGroup, tags_input);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _systemConfigurationsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _systemConfigurationsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemConfigurationsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the system configurations with the primary key.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations
     * @throws PortalException if a system configurations with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.administrator.model.SystemConfigurations getSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemConfigurationsLocalService.getSystemConfigurations(systemConfigurationsPK);
    }


    /**
     * Returns a range of all the system configurationses.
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
     * <code>com.alepo.se.administrator.model.impl.SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @return the range of system configurationses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.SystemConfigurations> getSystemConfigurationses(int start, int end)
    {
        return _systemConfigurationsLocalService.getSystemConfigurationses(start, end);
    }


    /**
     * Returns the number of system configurationses.
     *
     * @return the number of system configurationses
     */
    @Override
    public int getSystemConfigurationsesCount()
    {
        return _systemConfigurationsLocalService.getSystemConfigurationsesCount();
    }


    /**
     * Retrieves a specific configuration value identified by the subsystem ID,
     * configuration group, and configuration key. This method is typically used to fetch
     * fine-grained configuration settings that are scoped within a particular subsystem
     * and group.
     *
     * @param subSystemId The identifier for the subsystem.
     * @param configGroup The configuration group within the subsystem.
     * @param configKey The key for the specific configuration value to retrieve.
     * @return The configuration value as a string.
     * @throws SystemException If an error occurs during retrieval or if the configuration
     *             cannot be found. @AIGeneratedComment.
     */
    @Override
    public String getSystemConfigurationValue(String subSystemId, String configGroup, String configKey)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.getSystemConfigurationValue(subSystemId, configGroup, configKey);
    }


    /**
     * Updates the system configurations in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemConfigurations the system configurations
     * @return the system configurations that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.administrator.model.SystemConfigurations updateSystemConfigurations(
            com.alepo.se.administrator.model.SystemConfigurations systemConfigurations) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemConfigurationsLocalService.updateSystemConfigurations(systemConfigurations);
    }


    /**
     * Updates the global tags used by the system with the provided tags string. This
     * method can be used to set system-wide tags that may be used for filtering or
     * categorization purposes across various system components.
     *
     * @param tags A string containing the tags to be updated in the system.
     * @throws SystemException If an error occurs during the update
     *             process. @AIGeneratedComment.
     */
    @Override
    public void updateSystemGlobalTags(String tags) throws com.liferay.portal.kernel.exception.SystemException
    {
        _systemConfigurationsLocalService.updateSystemGlobalTags(tags);
    }


    @Override
    public SystemConfigurationsLocalService getWrappedService()
    {
        return _systemConfigurationsLocalService;
    }


    @Override
    public void setWrappedService(SystemConfigurationsLocalService systemConfigurationsLocalService)
    {
        _systemConfigurationsLocalService = systemConfigurationsLocalService;
    }

    private SystemConfigurationsLocalService _systemConfigurationsLocalService;
}