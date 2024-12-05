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

import com.alepo.se.config.management.model.ConfigurationNodes;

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
 * The persistence utility for the configuration nodes service. This utility wraps
 * <code>com.alepo.se.config.management.service.persistence.impl.ConfigurationNodesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationNodesPersistence
 * @generated
 */
public class ConfigurationNodesUtil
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
    public static void clearCache(ConfigurationNodes configurationNodes)
    {
        getPersistence().clearCache(configurationNodes);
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
    public static Map<Serializable, ConfigurationNodes> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ConfigurationNodes> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ConfigurationNodes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ConfigurationNodes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ConfigurationNodes update(ConfigurationNodes configurationNodes)
    {
        return getPersistence().update(configurationNodes);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ConfigurationNodes update(ConfigurationNodes configurationNodes, ServiceContext serviceContext)
    {
        return getPersistence().update(configurationNodes, serviceContext);
    }


    /**
     * Returns all the configuration nodeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching configuration nodeses
     */
    public static List<ConfigurationNodes> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ConfigurationNodes> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static ConfigurationNodes findByCompanyId_First(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchConfigurationNodesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configuration nodes, or <code>null</code> if a matching
     *         configuration nodes could not be found
     */
    public static ConfigurationNodes fetchByCompanyId_First(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static ConfigurationNodes findByCompanyId_Last(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchConfigurationNodesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configuration nodes, or <code>null</code> if a matching
     *         configuration nodes could not be found
     */
    public static ConfigurationNodes fetchByCompanyId_Last(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static ConfigurationNodes[] findByCompanyId_PrevAndNext(long recId, long companyId,
            OrderByComparator<ConfigurationNodes> orderByComparator) throws com.alepo.se.config.management.exception.NoSuchConfigurationNodesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recId, companyId, orderByComparator);
    }


    /**
     * Removes all the configuration nodeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of configuration nodeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching configuration nodeses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the configuration nodes in the entity cache if it is enabled.
     *
     * @param configurationNodes the configuration nodes
     */
    public static void cacheResult(ConfigurationNodes configurationNodes)
    {
        getPersistence().cacheResult(configurationNodes);
    }


    /**
     * Caches the configuration nodeses in the entity cache if it is enabled.
     *
     * @param configurationNodeses the configuration nodeses
     */
    public static void cacheResult(List<ConfigurationNodes> configurationNodeses)
    {
        getPersistence().cacheResult(configurationNodeses);
    }


    /**
     * Creates a new configuration nodes with the primary key. Does not add the
     * configuration nodes to the database.
     *
     * @param recId the primary key for the new configuration nodes
     * @return the new configuration nodes
     */
    public static ConfigurationNodes create(long recId)
    {
        return getPersistence().create(recId);
    }


    /**
     * Removes the configuration nodes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes that was removed
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    public static ConfigurationNodes remove(long recId) throws com.alepo.se.config.management.exception.NoSuchConfigurationNodesException
    {
        return getPersistence().remove(recId);
    }


    public static ConfigurationNodes updateImpl(ConfigurationNodes configurationNodes)
    {
        return getPersistence().updateImpl(configurationNodes);
    }


    /**
     * Returns the configuration nodes with the primary key or throws a
     * <code>NoSuchConfigurationNodesException</code> if it could not be found.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    public static ConfigurationNodes findByPrimaryKey(long recId) throws com.alepo.se.config.management.exception.NoSuchConfigurationNodesException
    {
        return getPersistence().findByPrimaryKey(recId);
    }


    /**
     * Returns the configuration nodes with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes, or <code>null</code> if a configuration nodes with
     *         the primary key could not be found
     */
    public static ConfigurationNodes fetchByPrimaryKey(long recId)
    {
        return getPersistence().fetchByPrimaryKey(recId);
    }


    /**
     * Returns all the configuration nodeses.
     *
     * @return the configuration nodeses
     */
    public static List<ConfigurationNodes> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<ConfigurationNodes> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<ConfigurationNodes> findAll(int start, int end, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<ConfigurationNodes> findAll(int start, int end, OrderByComparator<ConfigurationNodes> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the configuration nodeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of configuration nodeses.
     *
     * @return the number of configuration nodeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ConfigurationNodesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ConfigurationNodesPersistence, ConfigurationNodesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ConfigurationNodesPersistence.class);
        ServiceTracker<ConfigurationNodesPersistence, ConfigurationNodesPersistence> serviceTracker = new ServiceTracker<ConfigurationNodesPersistence, ConfigurationNodesPersistence>(
                bundle.getBundleContext(), ConfigurationNodesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}