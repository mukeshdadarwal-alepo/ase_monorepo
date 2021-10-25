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

package com.alepo.se.extension.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link SystemUserExtendedLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedLocalService
 * @generated
 */
public class SystemUserExtendedLocalServiceWrapper
	implements ServiceWrapper<SystemUserExtendedLocalService>,
			   SystemUserExtendedLocalService {

	public SystemUserExtendedLocalServiceWrapper(
		SystemUserExtendedLocalService systemUserExtendedLocalService) {

		_systemUserExtendedLocalService = systemUserExtendedLocalService;
	}

	/**
	 * Adds the system user extended to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param systemUserExtended the system user extended
	 * @return the system user extended that was added
	 */
	@Override
	public com.alepo.se.extension.model.SystemUserExtended
		addSystemUserExtended(
			com.alepo.se.extension.model.SystemUserExtended
				systemUserExtended) {

		return _systemUserExtendedLocalService.addSystemUserExtended(
			systemUserExtended);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _systemUserExtendedLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Creates a new system user extended with the primary key. Does not add the system user extended to the database.
	 *
	 * @param userId the primary key for the new system user extended
	 * @return the new system user extended
	 */
	@Override
	public com.alepo.se.extension.model.SystemUserExtended
		createSystemUserExtended(long userId) {

		return _systemUserExtendedLocalService.createSystemUserExtended(userId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _systemUserExtendedLocalService.deletePersistedModel(
			persistedModel);
	}

	/**
	 * Deletes the system user extended with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param userId the primary key of the system user extended
	 * @return the system user extended that was removed
	 * @throws PortalException if a system user extended with the primary key could not be found
	 */
	@Override
	public com.alepo.se.extension.model.SystemUserExtended
			deleteSystemUserExtended(long userId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _systemUserExtendedLocalService.deleteSystemUserExtended(userId);
	}

	/**
	 * Deletes the system user extended from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param systemUserExtended the system user extended
	 * @return the system user extended that was removed
	 */
	@Override
	public com.alepo.se.extension.model.SystemUserExtended
		deleteSystemUserExtended(
			com.alepo.se.extension.model.SystemUserExtended
				systemUserExtended) {

		return _systemUserExtendedLocalService.deleteSystemUserExtended(
			systemUserExtended);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _systemUserExtendedLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _systemUserExtendedLocalService.dynamicQuery();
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

		return _systemUserExtendedLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl</code>.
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

		return _systemUserExtendedLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl</code>.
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

		return _systemUserExtendedLocalService.dynamicQuery(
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

		return _systemUserExtendedLocalService.dynamicQueryCount(dynamicQuery);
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

		return _systemUserExtendedLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.extension.model.SystemUserExtended
		fetchSystemUserExtended(long userId) {

		return _systemUserExtendedLocalService.fetchSystemUserExtended(userId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _systemUserExtendedLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _systemUserExtendedLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _systemUserExtendedLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _systemUserExtendedLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the system user extended with the primary key.
	 *
	 * @param userId the primary key of the system user extended
	 * @return the system user extended
	 * @throws PortalException if a system user extended with the primary key could not be found
	 */
	@Override
	public com.alepo.se.extension.model.SystemUserExtended
			getSystemUserExtended(long userId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _systemUserExtendedLocalService.getSystemUserExtended(userId);
	}

	/**
	 * Returns a range of all the system user extendeds.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of system user extendeds
	 * @param end the upper bound of the range of system user extendeds (not inclusive)
	 * @return the range of system user extendeds
	 */
	@Override
	public java.util.List<com.alepo.se.extension.model.SystemUserExtended>
		getSystemUserExtendeds(int start, int end) {

		return _systemUserExtendedLocalService.getSystemUserExtendeds(
			start, end);
	}

	/**
	 * Returns the number of system user extendeds.
	 *
	 * @return the number of system user extendeds
	 */
	@Override
	public int getSystemUserExtendedsCount() {
		return _systemUserExtendedLocalService.getSystemUserExtendedsCount();
	}

	/**
	 * Updates the system user extended in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param systemUserExtended the system user extended
	 * @return the system user extended that was updated
	 */
	@Override
	public com.alepo.se.extension.model.SystemUserExtended
		updateSystemUserExtended(
			com.alepo.se.extension.model.SystemUserExtended
				systemUserExtended) {

		return _systemUserExtendedLocalService.updateSystemUserExtended(
			systemUserExtended);
	}

	@Override
	public SystemUserExtendedLocalService getWrappedService() {
		return _systemUserExtendedLocalService;
	}

	@Override
	public void setWrappedService(
		SystemUserExtendedLocalService systemUserExtendedLocalService) {

		_systemUserExtendedLocalService = systemUserExtendedLocalService;
	}

	private SystemUserExtendedLocalService _systemUserExtendedLocalService;

}