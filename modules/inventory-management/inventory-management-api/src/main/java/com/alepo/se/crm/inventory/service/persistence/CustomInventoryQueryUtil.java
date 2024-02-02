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

package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.model.CustomInventoryQuery;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the custom inventory query service. This utility wraps <code>com.alepo.se.crm.inventory.service.persistence.impl.CustomInventoryQueryPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomInventoryQueryPersistence
 * @generated
 */
public class CustomInventoryQueryUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(CustomInventoryQuery customInventoryQuery) {
		getPersistence().clearCache(customInventoryQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, CustomInventoryQuery> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<CustomInventoryQuery> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<CustomInventoryQuery> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<CustomInventoryQuery> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<CustomInventoryQuery> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static CustomInventoryQuery update(
		CustomInventoryQuery customInventoryQuery) {

		return getPersistence().update(customInventoryQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static CustomInventoryQuery update(
		CustomInventoryQuery customInventoryQuery,
		ServiceContext serviceContext) {

		return getPersistence().update(customInventoryQuery, serviceContext);
	}

	/**
	 * Caches the custom inventory query in the entity cache if it is enabled.
	 *
	 * @param customInventoryQuery the custom inventory query
	 */
	public static void cacheResult(CustomInventoryQuery customInventoryQuery) {
		getPersistence().cacheResult(customInventoryQuery);
	}

	/**
	 * Caches the custom inventory queries in the entity cache if it is enabled.
	 *
	 * @param customInventoryQueries the custom inventory queries
	 */
	public static void cacheResult(
		List<CustomInventoryQuery> customInventoryQueries) {

		getPersistence().cacheResult(customInventoryQueries);
	}

	/**
	 * Creates a new custom inventory query with the primary key. Does not add the custom inventory query to the database.
	 *
	 * @param queryId the primary key for the new custom inventory query
	 * @return the new custom inventory query
	 */
	public static CustomInventoryQuery create(long queryId) {
		return getPersistence().create(queryId);
	}

	/**
	 * Removes the custom inventory query with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param queryId the primary key of the custom inventory query
	 * @return the custom inventory query that was removed
	 * @throws NoSuchCustomInventoryQueryException if a custom inventory query with the primary key could not be found
	 */
	public static CustomInventoryQuery remove(long queryId)
		throws com.alepo.se.crm.inventory.exception.
			NoSuchCustomInventoryQueryException {

		return getPersistence().remove(queryId);
	}

	public static CustomInventoryQuery updateImpl(
		CustomInventoryQuery customInventoryQuery) {

		return getPersistence().updateImpl(customInventoryQuery);
	}

	/**
	 * Returns the custom inventory query with the primary key or throws a <code>NoSuchCustomInventoryQueryException</code> if it could not be found.
	 *
	 * @param queryId the primary key of the custom inventory query
	 * @return the custom inventory query
	 * @throws NoSuchCustomInventoryQueryException if a custom inventory query with the primary key could not be found
	 */
	public static CustomInventoryQuery findByPrimaryKey(long queryId)
		throws com.alepo.se.crm.inventory.exception.
			NoSuchCustomInventoryQueryException {

		return getPersistence().findByPrimaryKey(queryId);
	}

	/**
	 * Returns the custom inventory query with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param queryId the primary key of the custom inventory query
	 * @return the custom inventory query, or <code>null</code> if a custom inventory query with the primary key could not be found
	 */
	public static CustomInventoryQuery fetchByPrimaryKey(long queryId) {
		return getPersistence().fetchByPrimaryKey(queryId);
	}

	/**
	 * Returns all the custom inventory queries.
	 *
	 * @return the custom inventory queries
	 */
	public static List<CustomInventoryQuery> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the custom inventory queries.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomInventoryQueryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of custom inventory queries
	 * @param end the upper bound of the range of custom inventory queries (not inclusive)
	 * @return the range of custom inventory queries
	 */
	public static List<CustomInventoryQuery> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the custom inventory queries.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomInventoryQueryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of custom inventory queries
	 * @param end the upper bound of the range of custom inventory queries (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of custom inventory queries
	 */
	public static List<CustomInventoryQuery> findAll(
		int start, int end,
		OrderByComparator<CustomInventoryQuery> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the custom inventory queries.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomInventoryQueryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of custom inventory queries
	 * @param end the upper bound of the range of custom inventory queries (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of custom inventory queries
	 */
	public static List<CustomInventoryQuery> findAll(
		int start, int end,
		OrderByComparator<CustomInventoryQuery> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the custom inventory queries from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of custom inventory queries.
	 *
	 * @return the number of custom inventory queries
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static CustomInventoryQueryPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<CustomInventoryQueryPersistence, CustomInventoryQueryPersistence>
			_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(
			CustomInventoryQueryPersistence.class);

		ServiceTracker
			<CustomInventoryQueryPersistence, CustomInventoryQueryPersistence>
				serviceTracker =
					new ServiceTracker
						<CustomInventoryQueryPersistence,
						 CustomInventoryQueryPersistence>(
							 bundle.getBundleContext(),
							 CustomInventoryQueryPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}