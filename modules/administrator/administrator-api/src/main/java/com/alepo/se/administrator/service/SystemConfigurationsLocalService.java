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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.*;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for SystemConfigurations. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SystemConfigurationsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.SystemConfigurationsLocalServiceImpl<
     * /code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the system configurations local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SystemConfigurationsLocalServiceUtil} if injection and service tracking are not
     * available.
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
    @Indexable(type = IndexableType.REINDEX)
    public SystemConfigurations addSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException;


    /**
     * Clears the cache of system configurations. This method is intended to be used when
     * system configurations have been updated and the cache needs to be refreshed to
     * reflect the new settings.
     *
     * @AIGeneratedComment.
     */
    public void clearCache();


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new system configurations with the primary key. Does not add the system
     * configurations to the database.
     *
     * @param systemConfigurationsPK the primary key for the new system configurations
     * @return the new system configurations
     */
    @Transactional(enabled = false)
    public SystemConfigurations createSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public SystemConfigurations deleteSystemConfigurations(SystemConfigurations systemConfigurations);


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
    @Indexable(type = IndexableType.DELETE)
    public SystemConfigurations deleteSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemConfigurations fetchSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK);


    /**
     * Retrieves the value associated with the specified key from the system
     * configurations. If the key does not exist, a SystemException is thrown.
     *
     * @param key The key for which the value is to be retrieved.
     * @return The value associated with the key.
     * @throws SystemException If the key does not exist or an error occurs while
     *             retrieving the configuration. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String get(String key) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String get(String key, String defaultValue) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> getConfiguration(String subSystemId, String configGroup) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> getConfiguration(String subSystemId, String configGroup, String tags_input) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Returns the system configurations with the primary key.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations
     * @throws PortalException if a system configurations with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemConfigurations getSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SystemConfigurations> getSystemConfigurationses(int start, int end);


    /**
     * Returns the number of system configurationses.
     *
     * @return the number of system configurationses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSystemConfigurationsesCount();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getSystemConfigurationValue(String subSystemId, String configGroup, String configKey) throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public SystemConfigurations updateSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException;


    /**
     * Updates the global tags used by the system with the provided tags string. This
     * method can be used to set system-wide tags that may be used for filtering or
     * categorization purposes across various system components.
     *
     * @param tags A string containing the tags to be updated in the system.
     * @throws SystemException If an error occurs during the update
     *             process. @AIGeneratedComment.
     */
    public void updateSystemGlobalTags(String tags) throws SystemException;
}