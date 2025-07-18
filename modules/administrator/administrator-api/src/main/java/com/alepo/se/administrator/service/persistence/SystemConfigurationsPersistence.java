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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException;
import com.alepo.se.administrator.model.SystemConfigurations;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the system configurations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsUtil
 * @generated
 */
@ProviderType
public interface SystemConfigurationsPersistence extends BasePersistence<SystemConfigurations>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SystemConfigurationsUtil} to access the system configurations persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @return the matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId);


    /**
     * Returns a range of all the system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @return the range of matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the system configurationses where configGroup =
     * &#63; and subSystemIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns an ordered range of all the system configurationses where configGroup =
     * &#63; and subSystemIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first system configurations in the ordered set where configGroup =
     * &#63; and subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system configurations
     * @throws NoSuchSystemConfigurationsException if a matching system configurations
     *             could not be found
     */
    public SystemConfigurations findByConfigGroupAndSubSystemIndex_First(String configGroup, long subSystemIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator) throws NoSuchSystemConfigurationsException;


    /**
     * Returns the first system configurations in the ordered set where configGroup =
     * &#63; and subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system configurations, or <code>null</code> if a
     *         matching system configurations could not be found
     */
    public SystemConfigurations fetchByConfigGroupAndSubSystemIndex_First(String configGroup, long subSystemIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns the last system configurations in the ordered set where configGroup = &#63;
     * and subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system configurations
     * @throws NoSuchSystemConfigurationsException if a matching system configurations
     *             could not be found
     */
    public SystemConfigurations findByConfigGroupAndSubSystemIndex_Last(String configGroup, long subSystemIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator) throws NoSuchSystemConfigurationsException;


    /**
     * Returns the last system configurations in the ordered set where configGroup = &#63;
     * and subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system configurations, or <code>null</code> if a matching
     *         system configurations could not be found
     */
    public SystemConfigurations fetchByConfigGroupAndSubSystemIndex_Last(String configGroup, long subSystemIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns the system configurationses before and after the current system
     * configurations in the ordered set where configGroup = &#63; and subSystemIndex =
     * &#63; and companyId = &#63;.
     *
     * @param systemConfigurationsPK the primary key of the current system configurations
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next system configurations
     * @throws NoSuchSystemConfigurationsException if a system configurations with the
     *             primary key could not be found
     */
    public SystemConfigurations[] findByConfigGroupAndSubSystemIndex_PrevAndNext(SystemConfigurationsPK systemConfigurationsPK, String configGroup,
            long subSystemIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator)
            throws NoSuchSystemConfigurationsException;


    /**
     * Removes all the system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63; from the database.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     */
    public void removeByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId);


    /**
     * Returns the number of system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @return the number of matching system configurationses
     */
    public int countByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId);


    /**
     * Returns all the system configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByCompanyId(long companyId);


    /**
     * Returns a range of all the system configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @return the range of matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the system configurationses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns an ordered range of all the system configurationses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching system configurationses
     */
    public java.util.List<SystemConfigurations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first system configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system configurations
     * @throws NoSuchSystemConfigurationsException if a matching system configurations
     *             could not be found
     */
    public SystemConfigurations findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator) throws NoSuchSystemConfigurationsException;


    /**
     * Returns the first system configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system configurations, or <code>null</code> if a
     *         matching system configurations could not be found
     */
    public SystemConfigurations fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns the last system configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system configurations
     * @throws NoSuchSystemConfigurationsException if a matching system configurations
     *             could not be found
     */
    public SystemConfigurations findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator) throws NoSuchSystemConfigurationsException;


    /**
     * Returns the last system configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system configurations, or <code>null</code> if a matching
     *         system configurations could not be found
     */
    public SystemConfigurations fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns the system configurationses before and after the current system
     * configurations in the ordered set where companyId = &#63;.
     *
     * @param systemConfigurationsPK the primary key of the current system configurations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next system configurations
     * @throws NoSuchSystemConfigurationsException if a system configurations with the
     *             primary key could not be found
     */
    public SystemConfigurations[] findByCompanyId_PrevAndNext(SystemConfigurationsPK systemConfigurationsPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator) throws NoSuchSystemConfigurationsException;


    /**
     * Removes all the system configurationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of system configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching system configurationses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the system configurations in the entity cache if it is enabled.
     *
     * @param systemConfigurations the system configurations
     */
    public void cacheResult(SystemConfigurations systemConfigurations);


    /**
     * Caches the system configurationses in the entity cache if it is enabled.
     *
     * @param systemConfigurationses the system configurationses
     */
    public void cacheResult(java.util.List<SystemConfigurations> systemConfigurationses);


    /**
     * Creates a new system configurations with the primary key. Does not add the system
     * configurations to the database.
     *
     * @param systemConfigurationsPK the primary key for the new system configurations
     * @return the new system configurations
     */
    public SystemConfigurations create(SystemConfigurationsPK systemConfigurationsPK);


    /**
     * Removes the system configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations that was removed
     * @throws NoSuchSystemConfigurationsException if a system configurations with the
     *             primary key could not be found
     */
    public SystemConfigurations remove(SystemConfigurationsPK systemConfigurationsPK) throws NoSuchSystemConfigurationsException;


    public SystemConfigurations updateImpl(SystemConfigurations systemConfigurations);


    /**
     * Returns the system configurations with the primary key or throws a
     * <code>NoSuchSystemConfigurationsException</code> if it could not be found.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations
     * @throws NoSuchSystemConfigurationsException if a system configurations with the
     *             primary key could not be found
     */
    public SystemConfigurations findByPrimaryKey(SystemConfigurationsPK systemConfigurationsPK) throws NoSuchSystemConfigurationsException;


    /**
     * Returns the system configurations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations, or <code>null</code> if a system configurations
     *         with the primary key could not be found
     */
    public SystemConfigurations fetchByPrimaryKey(SystemConfigurationsPK systemConfigurationsPK);


    /**
     * Returns all the system configurationses.
     *
     * @return the system configurationses
     */
    public java.util.List<SystemConfigurations> findAll();


    /**
     * Returns a range of all the system configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @return the range of system configurationses
     */
    public java.util.List<SystemConfigurations> findAll(int start, int end);


    /**
     * Returns an ordered range of all the system configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of system configurationses
     */
    public java.util.List<SystemConfigurations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator);


    /**
     * Returns an ordered range of all the system configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system configurationses
     * @param end the upper bound of the range of system configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of system configurationses
     */
    public java.util.List<SystemConfigurations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemConfigurations> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the system configurationses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of system configurationses.
     *
     * @return the number of system configurationses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}