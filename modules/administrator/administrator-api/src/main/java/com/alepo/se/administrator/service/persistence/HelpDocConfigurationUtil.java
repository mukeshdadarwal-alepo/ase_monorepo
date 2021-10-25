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

import com.alepo.se.administrator.model.HelpDocConfiguration;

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
 * The persistence utility for the help doc configuration service. This utility wraps <code>com.alepo.se.administrator.service.persistence.impl.HelpDocConfigurationPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocConfigurationPersistence
 * @generated
 */
public class HelpDocConfigurationUtil {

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
	public static void clearCache(HelpDocConfiguration helpDocConfiguration) {
		getPersistence().clearCache(helpDocConfiguration);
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
	public static Map<Serializable, HelpDocConfiguration> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<HelpDocConfiguration> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<HelpDocConfiguration> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<HelpDocConfiguration> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<HelpDocConfiguration> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static HelpDocConfiguration update(
		HelpDocConfiguration helpDocConfiguration) {

		return getPersistence().update(helpDocConfiguration);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static HelpDocConfiguration update(
		HelpDocConfiguration helpDocConfiguration,
		ServiceContext serviceContext) {

		return getPersistence().update(helpDocConfiguration, serviceContext);
	}

	/**
	 * Returns the help doc configuration where pagename = &#63; or throws a <code>NoSuchHelpDocConfigurationException</code> if it could not be found.
	 *
	 * @param pagename the pagename
	 * @return the matching help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a matching help doc configuration could not be found
	 */
	public static HelpDocConfiguration findBypagename(String pagename)
		throws com.alepo.se.administrator.exception.
			NoSuchHelpDocConfigurationException {

		return getPersistence().findBypagename(pagename);
	}

	/**
	 * Returns the help doc configuration where pagename = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param pagename the pagename
	 * @return the matching help doc configuration, or <code>null</code> if a matching help doc configuration could not be found
	 */
	public static HelpDocConfiguration fetchBypagename(String pagename) {
		return getPersistence().fetchBypagename(pagename);
	}

	/**
	 * Returns the help doc configuration where pagename = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param pagename the pagename
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching help doc configuration, or <code>null</code> if a matching help doc configuration could not be found
	 */
	public static HelpDocConfiguration fetchBypagename(
		String pagename, boolean useFinderCache) {

		return getPersistence().fetchBypagename(pagename, useFinderCache);
	}

	/**
	 * Removes the help doc configuration where pagename = &#63; from the database.
	 *
	 * @param pagename the pagename
	 * @return the help doc configuration that was removed
	 */
	public static HelpDocConfiguration removeBypagename(String pagename)
		throws com.alepo.se.administrator.exception.
			NoSuchHelpDocConfigurationException {

		return getPersistence().removeBypagename(pagename);
	}

	/**
	 * Returns the number of help doc configurations where pagename = &#63;.
	 *
	 * @param pagename the pagename
	 * @return the number of matching help doc configurations
	 */
	public static int countBypagename(String pagename) {
		return getPersistence().countBypagename(pagename);
	}

	/**
	 * Caches the help doc configuration in the entity cache if it is enabled.
	 *
	 * @param helpDocConfiguration the help doc configuration
	 */
	public static void cacheResult(HelpDocConfiguration helpDocConfiguration) {
		getPersistence().cacheResult(helpDocConfiguration);
	}

	/**
	 * Caches the help doc configurations in the entity cache if it is enabled.
	 *
	 * @param helpDocConfigurations the help doc configurations
	 */
	public static void cacheResult(
		List<HelpDocConfiguration> helpDocConfigurations) {

		getPersistence().cacheResult(helpDocConfigurations);
	}

	/**
	 * Creates a new help doc configuration with the primary key. Does not add the help doc configuration to the database.
	 *
	 * @param helpDocConfigurationId the primary key for the new help doc configuration
	 * @return the new help doc configuration
	 */
	public static HelpDocConfiguration create(long helpDocConfigurationId) {
		return getPersistence().create(helpDocConfigurationId);
	}

	/**
	 * Removes the help doc configuration with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration that was removed
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	public static HelpDocConfiguration remove(long helpDocConfigurationId)
		throws com.alepo.se.administrator.exception.
			NoSuchHelpDocConfigurationException {

		return getPersistence().remove(helpDocConfigurationId);
	}

	public static HelpDocConfiguration updateImpl(
		HelpDocConfiguration helpDocConfiguration) {

		return getPersistence().updateImpl(helpDocConfiguration);
	}

	/**
	 * Returns the help doc configuration with the primary key or throws a <code>NoSuchHelpDocConfigurationException</code> if it could not be found.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	public static HelpDocConfiguration findByPrimaryKey(
			long helpDocConfigurationId)
		throws com.alepo.se.administrator.exception.
			NoSuchHelpDocConfigurationException {

		return getPersistence().findByPrimaryKey(helpDocConfigurationId);
	}

	/**
	 * Returns the help doc configuration with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration, or <code>null</code> if a help doc configuration with the primary key could not be found
	 */
	public static HelpDocConfiguration fetchByPrimaryKey(
		long helpDocConfigurationId) {

		return getPersistence().fetchByPrimaryKey(helpDocConfigurationId);
	}

	/**
	 * Returns all the help doc configurations.
	 *
	 * @return the help doc configurations
	 */
	public static List<HelpDocConfiguration> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @return the range of help doc configurations
	 */
	public static List<HelpDocConfiguration> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of help doc configurations
	 */
	public static List<HelpDocConfiguration> findAll(
		int start, int end,
		OrderByComparator<HelpDocConfiguration> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of help doc configurations
	 */
	public static List<HelpDocConfiguration> findAll(
		int start, int end,
		OrderByComparator<HelpDocConfiguration> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the help doc configurations from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of help doc configurations.
	 *
	 * @return the number of help doc configurations
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static HelpDocConfigurationPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<HelpDocConfigurationPersistence, HelpDocConfigurationPersistence>
			_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(
			HelpDocConfigurationPersistence.class);

		ServiceTracker
			<HelpDocConfigurationPersistence, HelpDocConfigurationPersistence>
				serviceTracker =
					new ServiceTracker
						<HelpDocConfigurationPersistence,
						 HelpDocConfigurationPersistence>(
							 bundle.getBundleContext(),
							 HelpDocConfigurationPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}