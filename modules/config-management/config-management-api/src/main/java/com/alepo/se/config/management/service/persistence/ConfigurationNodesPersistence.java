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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.exception.NoSuchConfigurationNodesException;
import com.alepo.se.config.management.model.ConfigurationNodes;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the configuration nodes service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationNodesUtil
 * @generated
 */
@ProviderType
public interface ConfigurationNodesPersistence extends BasePersistence<ConfigurationNodes>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ConfigurationNodesUtil} to access the configuration nodes persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the configuration nodeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findByCompanyId(long companyId);


    /**
     * Returns a range of all the configuration nodeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @return the range of matching configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the configuration nodeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator);


    /**
     * Returns an ordered range of all the configuration nodeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configuration nodes
     * @throws NoSuchConfigurationNodesException if a matching configuration nodes could
     *             not be found
     */
    public ConfigurationNodes findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator) throws NoSuchConfigurationNodesException;


    /**
     * Returns the first configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configuration nodes, or <code>null</code> if a matching
     *         configuration nodes could not be found
     */
    public ConfigurationNodes fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator);


    /**
     * Returns the last configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configuration nodes
     * @throws NoSuchConfigurationNodesException if a matching configuration nodes could
     *             not be found
     */
    public ConfigurationNodes findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator) throws NoSuchConfigurationNodesException;


    /**
     * Returns the last configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configuration nodes, or <code>null</code> if a matching
     *         configuration nodes could not be found
     */
    public ConfigurationNodes fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator);


    /**
     * Returns the configuration nodeses before and after the current configuration nodes
     * in the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current configuration nodes
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next configuration nodes
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    public ConfigurationNodes[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator) throws NoSuchConfigurationNodesException;


    /**
     * Removes all the configuration nodeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of configuration nodeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching configuration nodeses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the configuration nodes in the entity cache if it is enabled.
     *
     * @param configurationNodes the configuration nodes
     */
    public void cacheResult(ConfigurationNodes configurationNodes);


    /**
     * Caches the configuration nodeses in the entity cache if it is enabled.
     *
     * @param configurationNodeses the configuration nodeses
     */
    public void cacheResult(java.util.List<ConfigurationNodes> configurationNodeses);


    /**
     * Creates a new configuration nodes with the primary key. Does not add the
     * configuration nodes to the database.
     *
     * @param recId the primary key for the new configuration nodes
     * @return the new configuration nodes
     */
    public ConfigurationNodes create(long recId);


    /**
     * Removes the configuration nodes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes that was removed
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    public ConfigurationNodes remove(long recId) throws NoSuchConfigurationNodesException;


    public ConfigurationNodes updateImpl(ConfigurationNodes configurationNodes);


    /**
     * Returns the configuration nodes with the primary key or throws a
     * <code>NoSuchConfigurationNodesException</code> if it could not be found.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    public ConfigurationNodes findByPrimaryKey(long recId) throws NoSuchConfigurationNodesException;


    /**
     * Returns the configuration nodes with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes, or <code>null</code> if a configuration nodes with
     *         the primary key could not be found
     */
    public ConfigurationNodes fetchByPrimaryKey(long recId);


    /**
     * Returns all the configuration nodeses.
     *
     * @return the configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findAll();


    /**
     * Returns a range of all the configuration nodeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @return the range of configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findAll(int start, int end);


    /**
     * Returns an ordered range of all the configuration nodeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator);


    /**
     * Returns an ordered range of all the configuration nodeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of configuration nodeses
     */
    public java.util.List<ConfigurationNodes> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfigurationNodes> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the configuration nodeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of configuration nodeses.
     *
     * @return the number of configuration nodeses
     */
    public int countAll();
}