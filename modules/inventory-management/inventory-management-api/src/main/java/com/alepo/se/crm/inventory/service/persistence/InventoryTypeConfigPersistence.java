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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeConfigException;
import com.alepo.se.crm.inventory.model.InventoryTypeConfig;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the inventory type config service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfigUtil
 * @generated
 */
@ProviderType
public interface InventoryTypeConfigPersistence extends BasePersistence<InventoryTypeConfig>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InventoryTypeConfigUtil} to access the inventory type config persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchInventoryTypeConfigException</code> if it could not
     * be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    public InventoryTypeConfig findByinventoryTypeIndex(long inventoryTypeIndex, long companyId) throws NoSuchInventoryTypeConfigException;


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    public InventoryTypeConfig fetchByinventoryTypeIndex(long inventoryTypeIndex, long companyId);


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    public InventoryTypeConfig fetchByinventoryTypeIndex(long inventoryTypeIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the inventory type config that was removed
     */
    public InventoryTypeConfig removeByinventoryTypeIndex(long inventoryTypeIndex, long companyId) throws NoSuchInventoryTypeConfigException;


    /**
     * Returns the number of inventory type configs where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory type configs
     */
    public int countByinventoryTypeIndex(long inventoryTypeIndex, long companyId);


    /**
     * Returns all the inventory type configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findByCompanyId(long companyId);


    /**
     * Returns a range of all the inventory type configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @return the range of matching inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the inventory type configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator);


    /**
     * Returns an ordered range of all the inventory type configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    public InventoryTypeConfig findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator) throws NoSuchInventoryTypeConfigException;


    /**
     * Returns the first inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type config, or <code>null</code> if a
     *         matching inventory type config could not be found
     */
    public InventoryTypeConfig fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator);


    /**
     * Returns the last inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    public InventoryTypeConfig findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator) throws NoSuchInventoryTypeConfigException;


    /**
     * Returns the last inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    public InventoryTypeConfig fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator);


    /**
     * Returns the inventory type configs before and after the current inventory type
     * config in the ordered set where companyId = &#63;.
     *
     * @param configIndex the primary key of the current inventory type config
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type config
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    public InventoryTypeConfig[] findByCompanyId_PrevAndNext(long configIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator) throws NoSuchInventoryTypeConfigException;


    /**
     * Removes all the inventory type configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of inventory type configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory type configs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the inventory type config in the entity cache if it is enabled.
     *
     * @param inventoryTypeConfig the inventory type config
     */
    public void cacheResult(InventoryTypeConfig inventoryTypeConfig);


    /**
     * Caches the inventory type configs in the entity cache if it is enabled.
     *
     * @param inventoryTypeConfigs the inventory type configs
     */
    public void cacheResult(java.util.List<InventoryTypeConfig> inventoryTypeConfigs);


    /**
     * Creates a new inventory type config with the primary key. Does not add the
     * inventory type config to the database.
     *
     * @param configIndex the primary key for the new inventory type config
     * @return the new inventory type config
     */
    public InventoryTypeConfig create(long configIndex);


    /**
     * Removes the inventory type config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config that was removed
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    public InventoryTypeConfig remove(long configIndex) throws NoSuchInventoryTypeConfigException;


    public InventoryTypeConfig updateImpl(InventoryTypeConfig inventoryTypeConfig);


    /**
     * Returns the inventory type config with the primary key or throws a
     * <code>NoSuchInventoryTypeConfigException</code> if it could not be found.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    public InventoryTypeConfig findByPrimaryKey(long configIndex) throws NoSuchInventoryTypeConfigException;


    /**
     * Returns the inventory type config with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config, or <code>null</code> if a inventory type config
     *         with the primary key could not be found
     */
    public InventoryTypeConfig fetchByPrimaryKey(long configIndex);


    /**
     * Returns all the inventory type configs.
     *
     * @return the inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findAll();


    /**
     * Returns a range of all the inventory type configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @return the range of inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findAll(int start, int end);


    /**
     * Returns an ordered range of all the inventory type configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator);


    /**
     * Returns an ordered range of all the inventory type configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory type configs
     */
    public java.util.List<InventoryTypeConfig> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryTypeConfig> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the inventory type configs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of inventory type configs.
     *
     * @return the number of inventory type configs
     */
    public int countAll();
}