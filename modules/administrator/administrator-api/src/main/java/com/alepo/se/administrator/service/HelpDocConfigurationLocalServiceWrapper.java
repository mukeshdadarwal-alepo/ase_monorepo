/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link HelpDocConfigurationLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocConfigurationLocalService
 * @generated
 */
public class HelpDocConfigurationLocalServiceWrapper
	implements HelpDocConfigurationLocalService,
			   ServiceWrapper<HelpDocConfigurationLocalService> {

	public HelpDocConfigurationLocalServiceWrapper(
		HelpDocConfigurationLocalService helpDocConfigurationLocalService) {

		_helpDocConfigurationLocalService = helpDocConfigurationLocalService;
	}

	/**
	 * Adds the help doc configuration to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocConfigurationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDocConfiguration the help doc configuration
	 * @return the help doc configuration that was added
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
		addHelpDocConfiguration(
			com.alepo.se.administrator.model.HelpDocConfiguration
				helpDocConfiguration) {

		return _helpDocConfigurationLocalService.addHelpDocConfiguration(
			helpDocConfiguration);
	}

	/**
	 * Creates a new help doc configuration with the primary key. Does not add the help doc configuration to the database.
	 *
	 * @param helpDocConfigurationId the primary key for the new help doc configuration
	 * @return the new help doc configuration
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
		createHelpDocConfiguration(long helpDocConfigurationId) {

		return _helpDocConfigurationLocalService.createHelpDocConfiguration(
			helpDocConfigurationId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocConfigurationLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the help doc configuration from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocConfigurationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDocConfiguration the help doc configuration
	 * @return the help doc configuration that was removed
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
		deleteHelpDocConfiguration(
			com.alepo.se.administrator.model.HelpDocConfiguration
				helpDocConfiguration) {

		return _helpDocConfigurationLocalService.deleteHelpDocConfiguration(
			helpDocConfiguration);
	}

	/**
	 * Deletes the help doc configuration with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocConfigurationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration that was removed
	 * @throws PortalException if a help doc configuration with the primary key could not be found
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
			deleteHelpDocConfiguration(long helpDocConfigurationId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocConfigurationLocalService.deleteHelpDocConfiguration(
			helpDocConfigurationId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocConfigurationLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _helpDocConfigurationLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _helpDocConfigurationLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _helpDocConfigurationLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.administrator.model.impl.HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _helpDocConfigurationLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.administrator.model.impl.HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _helpDocConfigurationLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _helpDocConfigurationLocalService.dynamicQueryCount(
			dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _helpDocConfigurationLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
		fetchHelpDocConfiguration(long helpDocConfigurationId) {

		return _helpDocConfigurationLocalService.fetchHelpDocConfiguration(
			helpDocConfigurationId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _helpDocConfigurationLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the help doc configuration with the primary key.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration
	 * @throws PortalException if a help doc configuration with the primary key could not be found
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
			getHelpDocConfiguration(long helpDocConfigurationId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocConfigurationLocalService.getHelpDocConfiguration(
			helpDocConfigurationId);
	}

	/**
	 * Returns a range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.administrator.model.impl.HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @return the range of help doc configurations
	 */
	@Override
	public java.util.List<com.alepo.se.administrator.model.HelpDocConfiguration>
		getHelpDocConfigurations(int start, int end) {

		return _helpDocConfigurationLocalService.getHelpDocConfigurations(
			start, end);
	}

	/**
	 * Returns the number of help doc configurations.
	 *
	 * @return the number of help doc configurations
	 */
	@Override
	public int getHelpDocConfigurationsCount() {
		return _helpDocConfigurationLocalService.
			getHelpDocConfigurationsCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _helpDocConfigurationLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _helpDocConfigurationLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocConfigurationLocalService.getPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Updates the help doc configuration in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocConfigurationLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDocConfiguration the help doc configuration
	 * @return the help doc configuration that was updated
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDocConfiguration
		updateHelpDocConfiguration(
			com.alepo.se.administrator.model.HelpDocConfiguration
				helpDocConfiguration) {

		return _helpDocConfigurationLocalService.updateHelpDocConfiguration(
			helpDocConfiguration);
	}

	@Override
	public HelpDocConfigurationLocalService getWrappedService() {
		return _helpDocConfigurationLocalService;
	}

	@Override
	public void setWrappedService(
		HelpDocConfigurationLocalService helpDocConfigurationLocalService) {

		_helpDocConfigurationLocalService = helpDocConfigurationLocalService;
	}

	private HelpDocConfigurationLocalService _helpDocConfigurationLocalService;

}