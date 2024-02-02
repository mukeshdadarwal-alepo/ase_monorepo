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

package com.alepo.se.crm.inventory.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link CustomInventoryQueryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomInventoryQueryLocalService
 * @generated
 */
public class CustomInventoryQueryLocalServiceWrapper
	implements CustomInventoryQueryLocalService,
			   ServiceWrapper<CustomInventoryQueryLocalService> {

	public CustomInventoryQueryLocalServiceWrapper(
		CustomInventoryQueryLocalService customInventoryQueryLocalService) {

		_customInventoryQueryLocalService = customInventoryQueryLocalService;
	}

	/**
	 * Adds the custom inventory query to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomInventoryQueryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param customInventoryQuery the custom inventory query
	 * @return the custom inventory query that was added
	 */
	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
		addCustomInventoryQuery(
			com.alepo.se.crm.inventory.model.CustomInventoryQuery
				customInventoryQuery) {

		return _customInventoryQueryLocalService.addCustomInventoryQuery(
			customInventoryQuery);
	}

	/**
	 * Creates a new custom inventory query with the primary key. Does not add the custom inventory query to the database.
	 *
	 * @param queryId the primary key for the new custom inventory query
	 * @return the new custom inventory query
	 */
	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
		createCustomInventoryQuery(long queryId) {

		return _customInventoryQueryLocalService.createCustomInventoryQuery(
			queryId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customInventoryQueryLocalService.createPersistedModel(
			primaryKeyObj);
	}

	/**
	 * Deletes the custom inventory query from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomInventoryQueryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param customInventoryQuery the custom inventory query
	 * @return the custom inventory query that was removed
	 */
	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
		deleteCustomInventoryQuery(
			com.alepo.se.crm.inventory.model.CustomInventoryQuery
				customInventoryQuery) {

		return _customInventoryQueryLocalService.deleteCustomInventoryQuery(
			customInventoryQuery);
	}

	/**
	 * Deletes the custom inventory query with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomInventoryQueryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param queryId the primary key of the custom inventory query
	 * @return the custom inventory query that was removed
	 * @throws PortalException if a custom inventory query with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
			deleteCustomInventoryQuery(long queryId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customInventoryQueryLocalService.deleteCustomInventoryQuery(
			queryId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customInventoryQueryLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _customInventoryQueryLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _customInventoryQueryLocalService.dynamicQuery();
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

		return _customInventoryQueryLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.inventory.model.impl.CustomInventoryQueryModelImpl</code>.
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

		return _customInventoryQueryLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.inventory.model.impl.CustomInventoryQueryModelImpl</code>.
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

		return _customInventoryQueryLocalService.dynamicQuery(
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

		return _customInventoryQueryLocalService.dynamicQueryCount(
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

		return _customInventoryQueryLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
		fetchCustomInventoryQuery(long queryId) {

		return _customInventoryQueryLocalService.fetchCustomInventoryQuery(
			queryId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _customInventoryQueryLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns a range of all the custom inventory queries.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.inventory.model.impl.CustomInventoryQueryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of custom inventory queries
	 * @param end the upper bound of the range of custom inventory queries (not inclusive)
	 * @return the range of custom inventory queries
	 */
	@Override
	public java.util.List<com.alepo.se.crm.inventory.model.CustomInventoryQuery>
		getCustomInventoryQueries(int start, int end) {

		return _customInventoryQueryLocalService.getCustomInventoryQueries(
			start, end);
	}

	/**
	 * Returns the number of custom inventory queries.
	 *
	 * @return the number of custom inventory queries
	 */
	@Override
	public int getCustomInventoryQueriesCount() {
		return _customInventoryQueryLocalService.
			getCustomInventoryQueriesCount();
	}

	/**
	 * Returns the custom inventory query with the primary key.
	 *
	 * @param queryId the primary key of the custom inventory query
	 * @return the custom inventory query
	 * @throws PortalException if a custom inventory query with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
			getCustomInventoryQuery(long queryId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customInventoryQueryLocalService.getCustomInventoryQuery(
			queryId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _customInventoryQueryLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _customInventoryQueryLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customInventoryQueryLocalService.getPersistedModel(
			primaryKeyObj);
	}

	@Override
	public java.util.List<Object> queryResultSet(
		String customQuery, String[] filters,
		java.util.Map<String, Class<?>> entityMap,
		java.util.Map<String, Object> filterClause, int startCount,
		int maxCount) {

		return _customInventoryQueryLocalService.queryResultSet(
			customQuery, filters, entityMap, filterClause, startCount,
			maxCount);
	}

	/**
	 * Updates the custom inventory query in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomInventoryQueryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param customInventoryQuery the custom inventory query
	 * @return the custom inventory query that was updated
	 */
	@Override
	public com.alepo.se.crm.inventory.model.CustomInventoryQuery
		updateCustomInventoryQuery(
			com.alepo.se.crm.inventory.model.CustomInventoryQuery
				customInventoryQuery) {

		return _customInventoryQueryLocalService.updateCustomInventoryQuery(
			customInventoryQuery);
	}

	@Override
	public CustomInventoryQueryLocalService getWrappedService() {
		return _customInventoryQueryLocalService;
	}

	@Override
	public void setWrappedService(
		CustomInventoryQueryLocalService customInventoryQueryLocalService) {

		_customInventoryQueryLocalService = customInventoryQueryLocalService;
	}

	private CustomInventoryQueryLocalService _customInventoryQueryLocalService;

}