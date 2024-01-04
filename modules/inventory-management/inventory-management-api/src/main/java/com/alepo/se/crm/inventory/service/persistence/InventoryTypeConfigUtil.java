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
 * The persistence utility for the inventory type config service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.InventoryTypeConfigPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfigPersistence
 * @generated
 */
public class InventoryTypeConfigUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(InventoryTypeConfig inventoryTypeConfig)
    {
        getPersistence().clearCache(inventoryTypeConfig);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, InventoryTypeConfig> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InventoryTypeConfig> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InventoryTypeConfig> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InventoryTypeConfig> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InventoryTypeConfig> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InventoryTypeConfig update(InventoryTypeConfig inventoryTypeConfig)
    {
        return getPersistence().update(inventoryTypeConfig);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InventoryTypeConfig update(InventoryTypeConfig inventoryTypeConfig, ServiceContext serviceContext)
    {
        return getPersistence().update(inventoryTypeConfig, serviceContext);
    }


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; or throws a
     * <code>NoSuchInventoryTypeConfigException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    public static InventoryTypeConfig findByinventoryTypeIndex(long inventoryTypeIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeConfigException
    {
        return getPersistence().findByinventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    public static InventoryTypeConfig fetchByinventoryTypeIndex(long inventoryTypeIndex)
    {
        return getPersistence().fetchByinventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    public static InventoryTypeConfig fetchByinventoryTypeIndex(long inventoryTypeIndex, boolean useFinderCache)
    {
        return getPersistence().fetchByinventoryTypeIndex(inventoryTypeIndex, useFinderCache);
    }


    /**
     * Removes the inventory type config where inventoryTypeIndex = &#63; from the
     * database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the inventory type config that was removed
     */
    public static InventoryTypeConfig removeByinventoryTypeIndex(long inventoryTypeIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeConfigException
    {
        return getPersistence().removeByinventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Returns the number of inventory type configs where inventoryTypeIndex = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory type configs
     */
    public static int countByinventoryTypeIndex(long inventoryTypeIndex)
    {
        return getPersistence().countByinventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Caches the inventory type config in the entity cache if it is enabled.
     *
     * @param inventoryTypeConfig the inventory type config
     */
    public static void cacheResult(InventoryTypeConfig inventoryTypeConfig)
    {
        getPersistence().cacheResult(inventoryTypeConfig);
    }


    /**
     * Caches the inventory type configs in the entity cache if it is enabled.
     *
     * @param inventoryTypeConfigs the inventory type configs
     */
    public static void cacheResult(List<InventoryTypeConfig> inventoryTypeConfigs)
    {
        getPersistence().cacheResult(inventoryTypeConfigs);
    }


    /**
     * Creates a new inventory type config with the primary key. Does not add the
     * inventory type config to the database.
     *
     * @param configIndex the primary key for the new inventory type config
     * @return the new inventory type config
     */
    public static InventoryTypeConfig create(long configIndex)
    {
        return getPersistence().create(configIndex);
    }


    /**
     * Removes the inventory type config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config that was removed
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    public static InventoryTypeConfig remove(long configIndex) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeConfigException
    {
        return getPersistence().remove(configIndex);
    }


    public static InventoryTypeConfig updateImpl(InventoryTypeConfig inventoryTypeConfig)
    {
        return getPersistence().updateImpl(inventoryTypeConfig);
    }


    /**
     * Returns the inventory type config with the primary key or throws a
     * <code>NoSuchInventoryTypeConfigException</code> if it could not be found.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    public static InventoryTypeConfig findByPrimaryKey(long configIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeConfigException
    {
        return getPersistence().findByPrimaryKey(configIndex);
    }


    /**
     * Returns the inventory type config with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config, or <code>null</code> if a inventory type config
     *         with the primary key could not be found
     */
    public static InventoryTypeConfig fetchByPrimaryKey(long configIndex)
    {
        return getPersistence().fetchByPrimaryKey(configIndex);
    }


    /**
     * Returns all the inventory type configs.
     *
     * @return the inventory type configs
     */
    public static List<InventoryTypeConfig> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<InventoryTypeConfig> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<InventoryTypeConfig> findAll(int start, int end, OrderByComparator<InventoryTypeConfig> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<InventoryTypeConfig> findAll(int start, int end, OrderByComparator<InventoryTypeConfig> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the inventory type configs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of inventory type configs.
     *
     * @return the number of inventory type configs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InventoryTypeConfigPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InventoryTypeConfigPersistence, InventoryTypeConfigPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InventoryTypeConfigPersistence.class);
        ServiceTracker<InventoryTypeConfigPersistence, InventoryTypeConfigPersistence> serviceTracker = new ServiceTracker<InventoryTypeConfigPersistence, InventoryTypeConfigPersistence>(
                bundle.getBundleContext(), InventoryTypeConfigPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}