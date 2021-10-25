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

import com.alepo.se.administrator.exception.NoSuchHelpDocConfigurationException;
import com.alepo.se.administrator.model.HelpDocConfiguration;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the help doc configuration service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocConfigurationUtil
 * @generated
 */
@ProviderType
public interface HelpDocConfigurationPersistence
	extends BasePersistence<HelpDocConfiguration> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link HelpDocConfigurationUtil} to access the help doc configuration persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns the help doc configuration where pagename = &#63; or throws a <code>NoSuchHelpDocConfigurationException</code> if it could not be found.
	 *
	 * @param pagename the pagename
	 * @return the matching help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a matching help doc configuration could not be found
	 */
	public HelpDocConfiguration findBypagename(String pagename)
		throws NoSuchHelpDocConfigurationException;

	/**
	 * Returns the help doc configuration where pagename = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param pagename the pagename
	 * @return the matching help doc configuration, or <code>null</code> if a matching help doc configuration could not be found
	 */
	public HelpDocConfiguration fetchBypagename(String pagename);

	/**
	 * Returns the help doc configuration where pagename = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param pagename the pagename
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching help doc configuration, or <code>null</code> if a matching help doc configuration could not be found
	 */
	public HelpDocConfiguration fetchBypagename(
		String pagename, boolean useFinderCache);

	/**
	 * Removes the help doc configuration where pagename = &#63; from the database.
	 *
	 * @param pagename the pagename
	 * @return the help doc configuration that was removed
	 */
	public HelpDocConfiguration removeBypagename(String pagename)
		throws NoSuchHelpDocConfigurationException;

	/**
	 * Returns the number of help doc configurations where pagename = &#63;.
	 *
	 * @param pagename the pagename
	 * @return the number of matching help doc configurations
	 */
	public int countBypagename(String pagename);

	/**
	 * Caches the help doc configuration in the entity cache if it is enabled.
	 *
	 * @param helpDocConfiguration the help doc configuration
	 */
	public void cacheResult(HelpDocConfiguration helpDocConfiguration);

	/**
	 * Caches the help doc configurations in the entity cache if it is enabled.
	 *
	 * @param helpDocConfigurations the help doc configurations
	 */
	public void cacheResult(
		java.util.List<HelpDocConfiguration> helpDocConfigurations);

	/**
	 * Creates a new help doc configuration with the primary key. Does not add the help doc configuration to the database.
	 *
	 * @param helpDocConfigurationId the primary key for the new help doc configuration
	 * @return the new help doc configuration
	 */
	public HelpDocConfiguration create(long helpDocConfigurationId);

	/**
	 * Removes the help doc configuration with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration that was removed
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	public HelpDocConfiguration remove(long helpDocConfigurationId)
		throws NoSuchHelpDocConfigurationException;

	public HelpDocConfiguration updateImpl(
		HelpDocConfiguration helpDocConfiguration);

	/**
	 * Returns the help doc configuration with the primary key or throws a <code>NoSuchHelpDocConfigurationException</code> if it could not be found.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	public HelpDocConfiguration findByPrimaryKey(long helpDocConfigurationId)
		throws NoSuchHelpDocConfigurationException;

	/**
	 * Returns the help doc configuration with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration, or <code>null</code> if a help doc configuration with the primary key could not be found
	 */
	public HelpDocConfiguration fetchByPrimaryKey(long helpDocConfigurationId);

	/**
	 * Returns all the help doc configurations.
	 *
	 * @return the help doc configurations
	 */
	public java.util.List<HelpDocConfiguration> findAll();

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
	public java.util.List<HelpDocConfiguration> findAll(int start, int end);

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
	public java.util.List<HelpDocConfiguration> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<HelpDocConfiguration>
			orderByComparator);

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
	public java.util.List<HelpDocConfiguration> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<HelpDocConfiguration>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the help doc configurations from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of help doc configurations.
	 *
	 * @return the number of help doc configurations
	 */
	public int countAll();

}