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

import com.alepo.se.administrator.model.SystemConfigurations;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for SystemConfigurations. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.SystemConfigurationsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsLocalService
 * @generated
 */
public class SystemConfigurationsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.SystemConfigurationsLocalServiceImpl<
     * /code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static SystemConfigurations addSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        return getService().addSystemConfigurations(systemConfigurations);
    }


    /**
     * Clears the cache of system configurations. This method is intended to be used when
     * system configurations have been updated and the cache needs to be refreshed to
     * reflect the new settings.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache()
    {
        getService().clearCache();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new system configurations with the primary key. Does not add the system
     * configurations to the database.
     *
     * @param systemConfigurationsPK the primary key for the new system configurations
     * @return the new system configurations
     */
    public static SystemConfigurations createSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK)
    {
        return getService().createSystemConfigurations(systemConfigurationsPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static SystemConfigurations deleteSystemConfigurations(SystemConfigurations systemConfigurations)
    {
        return getService().deleteSystemConfigurations(systemConfigurations);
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
    public static SystemConfigurations deleteSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK) throws PortalException
    {
        return getService().deleteSystemConfigurations(systemConfigurationsPK);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static SystemConfigurations fetchSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK)
    {
        return getService().fetchSystemConfigurations(systemConfigurationsPK);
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
    public static String get(String key) throws SystemException
    {
        return getService().get(key);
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
    public static String get(String key, String defaultValue) throws SystemException
    {
        return getService().get(key, defaultValue);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static Map<String, String> getConfiguration(String subSystemId, String configGroup) throws SystemException
    {
        return getService().getConfiguration(subSystemId, configGroup);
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
    public static Map<String, String> getConfiguration(String subSystemId, String configGroup, String tags_input) throws SystemException
    {
        return getService().getConfiguration(subSystemId, configGroup, tags_input);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the system configurations with the primary key.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations
     * @throws PortalException if a system configurations with the primary key could not
     *             be found
     */
    public static SystemConfigurations getSystemConfigurations(
            com.alepo.se.administrator.service.persistence.SystemConfigurationsPK systemConfigurationsPK) throws PortalException
    {
        return getService().getSystemConfigurations(systemConfigurationsPK);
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
    public static List<SystemConfigurations> getSystemConfigurationses(int start, int end)
    {
        return getService().getSystemConfigurationses(start, end);
    }


    /**
     * Returns the number of system configurationses.
     *
     * @return the number of system configurationses
     */
    public static int getSystemConfigurationsesCount()
    {
        return getService().getSystemConfigurationsesCount();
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
    public static String getSystemConfigurationValue(String subSystemId, String configGroup, String configKey) throws SystemException
    {
        return getService().getSystemConfigurationValue(subSystemId, configGroup, configKey);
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
    public static SystemConfigurations updateSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        return getService().updateSystemConfigurations(systemConfigurations);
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
    public static void updateSystemGlobalTags(String tags) throws SystemException
    {
        getService().updateSystemGlobalTags(tags);
    }


    public static SystemConfigurationsLocalService getService()
    {
        return _service;
    }

    private static volatile SystemConfigurationsLocalService _service;
}