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
 * Provides a wrapper for {@link ServiceAllowanceLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowanceLocalService
 * @generated
 */
public class ServiceAllowanceLocalServiceWrapper
	implements ServiceAllowanceLocalService,
			   ServiceWrapper<ServiceAllowanceLocalService> {

	public ServiceAllowanceLocalServiceWrapper(
		ServiceAllowanceLocalService serviceAllowanceLocalService) {

		_serviceAllowanceLocalService = serviceAllowanceLocalService;
	}

	/**
	 * Adds the service allowance to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceAllowance the service allowance
	 * @return the service allowance that was added
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance addServiceAllowance(
		com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance) {

		return _serviceAllowanceLocalService.addServiceAllowance(
			serviceAllowance);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceAllowanceLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Creates a new service allowance with the primary key. Does not add the service allowance to the database.
	 *
	 * @param ServiceAllowanceIndex the primary key for the new service allowance
	 * @return the new service allowance
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance createServiceAllowance(
		long ServiceAllowanceIndex) {

		return _serviceAllowanceLocalService.createServiceAllowance(
			ServiceAllowanceIndex);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceAllowanceLocalService.deletePersistedModel(
			persistedModel);
	}

	/**
	 * Deletes the service allowance with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param ServiceAllowanceIndex the primary key of the service allowance
	 * @return the service allowance that was removed
	 * @throws PortalException if a service allowance with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance deleteServiceAllowance(
			long ServiceAllowanceIndex)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceAllowanceLocalService.deleteServiceAllowance(
			ServiceAllowanceIndex);
	}

	/**
	 * Deletes the service allowance from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceAllowance the service allowance
	 * @return the service allowance that was removed
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance deleteServiceAllowance(
		com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance) {

		return _serviceAllowanceLocalService.deleteServiceAllowance(
			serviceAllowance);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _serviceAllowanceLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _serviceAllowanceLocalService.dynamicQuery();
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

		return _serviceAllowanceLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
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

		return _serviceAllowanceLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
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

		return _serviceAllowanceLocalService.dynamicQuery(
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

		return _serviceAllowanceLocalService.dynamicQueryCount(dynamicQuery);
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

		return _serviceAllowanceLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance fetchServiceAllowance(
		long ServiceAllowanceIndex) {

		return _serviceAllowanceLocalService.fetchServiceAllowance(
			ServiceAllowanceIndex);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _serviceAllowanceLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _serviceAllowanceLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _serviceAllowanceLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceAllowanceLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the service allowance with the primary key.
	 *
	 * @param ServiceAllowanceIndex the primary key of the service allowance
	 * @return the service allowance
	 * @throws PortalException if a service allowance with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance getServiceAllowance(
			long ServiceAllowanceIndex)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _serviceAllowanceLocalService.getServiceAllowance(
			ServiceAllowanceIndex);
	}

	/**
	 * Returns a range of all the service allowances.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of service allowances
	 * @param end the upper bound of the range of service allowances (not inclusive)
	 * @return the range of service allowances
	 */
	@Override
	public java.util.List<com.alepo.se.crm.pc.model.ServiceAllowance>
		getServiceAllowances(int start, int end) {

		return _serviceAllowanceLocalService.getServiceAllowances(start, end);
	}

	/**
	 * Returns the number of service allowances.
	 *
	 * @return the number of service allowances
	 */
	@Override
	public int getServiceAllowancesCount() {
		return _serviceAllowanceLocalService.getServiceAllowancesCount();
	}

	/**
	 * Updates the service allowance in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param serviceAllowance the service allowance
	 * @return the service allowance that was updated
	 */
	@Override
	public com.alepo.se.crm.pc.model.ServiceAllowance updateServiceAllowance(
		com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance) {

		return _serviceAllowanceLocalService.updateServiceAllowance(
			serviceAllowance);
	}

	@Override
	public ServiceAllowanceLocalService getWrappedService() {
		return _serviceAllowanceLocalService;
	}

	@Override
	public void setWrappedService(
		ServiceAllowanceLocalService serviceAllowanceLocalService) {

		_serviceAllowanceLocalService = serviceAllowanceLocalService;
	}

	private ServiceAllowanceLocalService _serviceAllowanceLocalService;

}