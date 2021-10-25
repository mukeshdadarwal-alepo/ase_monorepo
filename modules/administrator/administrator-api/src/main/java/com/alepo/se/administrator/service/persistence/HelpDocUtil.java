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

package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.HelpDoc;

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
 * The persistence utility for the help doc service. This utility wraps <code>com.alepo.se.administrator.service.persistence.impl.HelpDocPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocPersistence
 * @generated
 */
public class HelpDocUtil {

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
	public static void clearCache(HelpDoc helpDoc) {
		getPersistence().clearCache(helpDoc);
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
	public static Map<Serializable, HelpDoc> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<HelpDoc> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<HelpDoc> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<HelpDoc> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<HelpDoc> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static HelpDoc update(HelpDoc helpDoc) {
		return getPersistence().update(helpDoc);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static HelpDoc update(
		HelpDoc helpDoc, ServiceContext serviceContext) {

		return getPersistence().update(helpDoc, serviceContext);
	}

	/**
	 * Returns the help doc where pointer = &#63; or throws a <code>NoSuchHelpDocException</code> if it could not be found.
	 *
	 * @param pointer the pointer
	 * @return the matching help doc
	 * @throws NoSuchHelpDocException if a matching help doc could not be found
	 */
	public static HelpDoc findBypointer(String pointer)
		throws com.alepo.se.administrator.exception.NoSuchHelpDocException {

		return getPersistence().findBypointer(pointer);
	}

	/**
	 * Returns the help doc where pointer = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param pointer the pointer
	 * @return the matching help doc, or <code>null</code> if a matching help doc could not be found
	 */
	public static HelpDoc fetchBypointer(String pointer) {
		return getPersistence().fetchBypointer(pointer);
	}

	/**
	 * Returns the help doc where pointer = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param pointer the pointer
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching help doc, or <code>null</code> if a matching help doc could not be found
	 */
	public static HelpDoc fetchBypointer(
		String pointer, boolean useFinderCache) {

		return getPersistence().fetchBypointer(pointer, useFinderCache);
	}

	/**
	 * Removes the help doc where pointer = &#63; from the database.
	 *
	 * @param pointer the pointer
	 * @return the help doc that was removed
	 */
	public static HelpDoc removeBypointer(String pointer)
		throws com.alepo.se.administrator.exception.NoSuchHelpDocException {

		return getPersistence().removeBypointer(pointer);
	}

	/**
	 * Returns the number of help docs where pointer = &#63;.
	 *
	 * @param pointer the pointer
	 * @return the number of matching help docs
	 */
	public static int countBypointer(String pointer) {
		return getPersistence().countBypointer(pointer);
	}

	/**
	 * Caches the help doc in the entity cache if it is enabled.
	 *
	 * @param helpDoc the help doc
	 */
	public static void cacheResult(HelpDoc helpDoc) {
		getPersistence().cacheResult(helpDoc);
	}

	/**
	 * Caches the help docs in the entity cache if it is enabled.
	 *
	 * @param helpDocs the help docs
	 */
	public static void cacheResult(List<HelpDoc> helpDocs) {
		getPersistence().cacheResult(helpDocs);
	}

	/**
	 * Creates a new help doc with the primary key. Does not add the help doc to the database.
	 *
	 * @param helpDocId the primary key for the new help doc
	 * @return the new help doc
	 */
	public static HelpDoc create(long helpDocId) {
		return getPersistence().create(helpDocId);
	}

	/**
	 * Removes the help doc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc that was removed
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	public static HelpDoc remove(long helpDocId)
		throws com.alepo.se.administrator.exception.NoSuchHelpDocException {

		return getPersistence().remove(helpDocId);
	}

	public static HelpDoc updateImpl(HelpDoc helpDoc) {
		return getPersistence().updateImpl(helpDoc);
	}

	/**
	 * Returns the help doc with the primary key or throws a <code>NoSuchHelpDocException</code> if it could not be found.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	public static HelpDoc findByPrimaryKey(long helpDocId)
		throws com.alepo.se.administrator.exception.NoSuchHelpDocException {

		return getPersistence().findByPrimaryKey(helpDocId);
	}

	/**
	 * Returns the help doc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc, or <code>null</code> if a help doc with the primary key could not be found
	 */
	public static HelpDoc fetchByPrimaryKey(long helpDocId) {
		return getPersistence().fetchByPrimaryKey(helpDocId);
	}

	/**
	 * Returns all the help docs.
	 *
	 * @return the help docs
	 */
	public static List<HelpDoc> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @return the range of help docs
	 */
	public static List<HelpDoc> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of help docs
	 */
	public static List<HelpDoc> findAll(
		int start, int end, OrderByComparator<HelpDoc> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of help docs
	 */
	public static List<HelpDoc> findAll(
		int start, int end, OrderByComparator<HelpDoc> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the help docs from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of help docs.
	 *
	 * @return the number of help docs
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static HelpDocPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker<HelpDocPersistence, HelpDocPersistence>
		_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(HelpDocPersistence.class);

		ServiceTracker<HelpDocPersistence, HelpDocPersistence> serviceTracker =
			new ServiceTracker<HelpDocPersistence, HelpDocPersistence>(
				bundle.getBundleContext(), HelpDocPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}