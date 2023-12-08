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

package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link ServiceOptionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsLocalService
 * @generated
 */
public class ServiceOptionsLocalServiceWrapper
	implements ServiceOptionsLocalService,
			   ServiceWrapper<ServiceOptionsLocalService> {

	public ServiceOptionsLocalServiceWrapper(
		ServiceOptionsLocalService serviceOptionsLocalService) {

		_serviceOptionsLocalService = serviceOptionsLocalService;
	}

	/**
	 * Adds the service options to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceOptions the service options
	 * @return the service options that was added
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions addServiceOptions(
		com.alepo.se.crm.pc.model.ServiceOptions serviceOptions) {

		return _serviceOptionsLocalService.addServiceOptions(serviceOptions);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceOptionsLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new service options with the primary key. Does not add the service options to the database.
	 *
	 * @param serviceOptionIndex the primary key for the new service options
	 * @return the new service options
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions createServiceOptions(
		long serviceOptionIndex) {

		return _serviceOptionsLocalService.createServiceOptions(
			serviceOptionIndex);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceOptionsLocalService.deletePersistedModel(persistedModel);
	}

	/**
	 * Deletes the service options with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceOptionIndex the primary key of the service options
	 * @return the service options that was removed
	 * @throws PortalException if a service options with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions deleteServiceOptions(
			long serviceOptionIndex)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceOptionsLocalService.deleteServiceOptions(
			serviceOptionIndex);
	}

	/**
	 * Deletes the service options from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceOptions the service options
	 * @return the service options that was removed
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions deleteServiceOptions(
		com.alepo.se.crm.pc.model.ServiceOptions serviceOptions) {

		return _serviceOptionsLocalService.deleteServiceOptions(serviceOptions);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _serviceOptionsLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _serviceOptionsLocalService.dynamicQuery();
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

		return _serviceOptionsLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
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

		return _serviceOptionsLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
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

		return _serviceOptionsLocalService.dynamicQuery(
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

		return _serviceOptionsLocalService.dynamicQueryCount(dynamicQuery);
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

		return _serviceOptionsLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions fetchServiceOptions(
		long serviceOptionIndex) {

		return _serviceOptionsLocalService.fetchServiceOptions(
			serviceOptionIndex);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _serviceOptionsLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _serviceOptionsLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _serviceOptionsLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceOptionsLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the service options with the primary key.
	 *
	 * @param serviceOptionIndex the primary key of the service options
	 * @return the service options
	 * @throws PortalException if a service options with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions getServiceOptions(
			long serviceOptionIndex)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceOptionsLocalService.getServiceOptions(
			serviceOptionIndex);
	}

	/**
	 * Returns a range of all the service optionses.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of service optionses
	 * @param end the upper bound of the range of service optionses (not inclusive)
	 * @return the range of service optionses
	 */
	@Override
	public java.util.List<com.alepo.se.crm.pc.model.ServiceOptions>
		getServiceOptionses(int start, int end) {

		return _serviceOptionsLocalService.getServiceOptionses(start, end);
	}

	/**
	 * Returns the number of service optionses.
	 *
	 * @return the number of service optionses
	 */
	@Override
	public int getServiceOptionsesCount() {
		return _serviceOptionsLocalService.getServiceOptionsesCount();
	}

	/**
	 * Updates the service options in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceOptions the service options
	 * @return the service options that was updated
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceOptions updateServiceOptions(
		com.alepo.se.crm.pc.model.ServiceOptions serviceOptions) {

		return _serviceOptionsLocalService.updateServiceOptions(serviceOptions);
	}

	@Override
	public ServiceOptionsLocalService getWrappedService() {
		return _serviceOptionsLocalService;
	}

	@Override
	public void setWrappedService(
		ServiceOptionsLocalService serviceOptionsLocalService) {

		_serviceOptionsLocalService = serviceOptionsLocalService;
	}

	private ServiceOptionsLocalService _serviceOptionsLocalService;

}