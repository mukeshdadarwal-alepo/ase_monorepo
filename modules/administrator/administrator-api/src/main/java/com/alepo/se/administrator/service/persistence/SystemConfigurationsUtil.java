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

import com.alepo.se.administrator.model.SystemConfigurations;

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
 * The persistence utility for the system configurations service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.SystemConfigurationsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsPersistence
 * @generated
 */
public class SystemConfigurationsUtil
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
    public static void clearCache(SystemConfigurations systemConfigurations)
    {
        getPersistence().clearCache(systemConfigurations);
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
    public static Map<Serializable, SystemConfigurations> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SystemConfigurations> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SystemConfigurations> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SystemConfigurations> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SystemConfigurations update(SystemConfigurations systemConfigurations)
    {
        return getPersistence().update(systemConfigurations);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SystemConfigurations update(SystemConfigurations systemConfigurations, ServiceContext serviceContext)
    {
        return getPersistence().update(systemConfigurations, serviceContext);
    }


    /**
     * Returns all the system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @return the matching system configurationses
     */
    public static List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId)
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, companyId);
    }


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
    public static List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId, int start,
            int end)
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, companyId, start, end);
    }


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
    public static List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId, int start,
            int end, OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<SystemConfigurations> findByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId, int start,
            int end, OrderByComparator<SystemConfigurations> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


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
    public static SystemConfigurations findByConfigGroupAndSubSystemIndex_First(String configGroup, long subSystemIndex, long companyId,
            OrderByComparator<SystemConfigurations> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex_First(configGroup, subSystemIndex, companyId, orderByComparator);
    }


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
    public static SystemConfigurations fetchByConfigGroupAndSubSystemIndex_First(String configGroup, long subSystemIndex, long companyId,
            OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().fetchByConfigGroupAndSubSystemIndex_First(configGroup, subSystemIndex, companyId, orderByComparator);
    }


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
    public static SystemConfigurations findByConfigGroupAndSubSystemIndex_Last(String configGroup, long subSystemIndex, long companyId,
            OrderByComparator<SystemConfigurations> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex_Last(configGroup, subSystemIndex, companyId, orderByComparator);
    }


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
    public static SystemConfigurations fetchByConfigGroupAndSubSystemIndex_Last(String configGroup, long subSystemIndex, long companyId,
            OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().fetchByConfigGroupAndSubSystemIndex_Last(configGroup, subSystemIndex, companyId, orderByComparator);
    }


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
    public static SystemConfigurations[] findByConfigGroupAndSubSystemIndex_PrevAndNext(SystemConfigurationsPK systemConfigurationsPK,
            String configGroup, long subSystemIndex, long companyId, OrderByComparator<SystemConfigurations> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByConfigGroupAndSubSystemIndex_PrevAndNext(systemConfigurationsPK, configGroup, subSystemIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63; from the database.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     */
    public static void removeByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId)
    {
        getPersistence().removeByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, companyId);
    }


    /**
     * Returns the number of system configurationses where configGroup = &#63; and
     * subSystemIndex = &#63; and companyId = &#63;.
     *
     * @param configGroup the config group
     * @param subSystemIndex the sub system index
     * @param companyId the company ID
     * @return the number of matching system configurationses
     */
    public static int countByConfigGroupAndSubSystemIndex(String configGroup, long subSystemIndex, long companyId)
    {
        return getPersistence().countByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, companyId);
    }


    /**
     * Returns all the system configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching system configurationses
     */
    public static List<SystemConfigurations> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<SystemConfigurations> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<SystemConfigurations> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<SystemConfigurations> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SystemConfigurations> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SystemConfigurations findByCompanyId_First(long companyId, OrderByComparator<SystemConfigurations> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first system configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system configurations, or <code>null</code> if a
     *         matching system configurations could not be found
     */
    public static SystemConfigurations fetchByCompanyId_First(long companyId, OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static SystemConfigurations findByCompanyId_Last(long companyId, OrderByComparator<SystemConfigurations> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last system configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system configurations, or <code>null</code> if a matching
     *         system configurations could not be found
     */
    public static SystemConfigurations fetchByCompanyId_Last(long companyId, OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static SystemConfigurations[] findByCompanyId_PrevAndNext(SystemConfigurationsPK systemConfigurationsPK, long companyId,
            OrderByComparator<SystemConfigurations> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(systemConfigurationsPK, companyId, orderByComparator);
    }


    /**
     * Removes all the system configurationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of system configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching system configurationses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the system configurations in the entity cache if it is enabled.
     *
     * @param systemConfigurations the system configurations
     */
    public static void cacheResult(SystemConfigurations systemConfigurations)
    {
        getPersistence().cacheResult(systemConfigurations);
    }


    /**
     * Caches the system configurationses in the entity cache if it is enabled.
     *
     * @param systemConfigurationses the system configurationses
     */
    public static void cacheResult(List<SystemConfigurations> systemConfigurationses)
    {
        getPersistence().cacheResult(systemConfigurationses);
    }


    /**
     * Creates a new system configurations with the primary key. Does not add the system
     * configurations to the database.
     *
     * @param systemConfigurationsPK the primary key for the new system configurations
     * @return the new system configurations
     */
    public static SystemConfigurations create(SystemConfigurationsPK systemConfigurationsPK)
    {
        return getPersistence().create(systemConfigurationsPK);
    }


    /**
     * Removes the system configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations that was removed
     * @throws NoSuchSystemConfigurationsException if a system configurations with the
     *             primary key could not be found
     */
    public static SystemConfigurations remove(SystemConfigurationsPK systemConfigurationsPK)
            throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().remove(systemConfigurationsPK);
    }


    public static SystemConfigurations updateImpl(SystemConfigurations systemConfigurations)
    {
        return getPersistence().updateImpl(systemConfigurations);
    }


    /**
     * Returns the system configurations with the primary key or throws a
     * <code>NoSuchSystemConfigurationsException</code> if it could not be found.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations
     * @throws NoSuchSystemConfigurationsException if a system configurations with the
     *             primary key could not be found
     */
    public static SystemConfigurations findByPrimaryKey(SystemConfigurationsPK systemConfigurationsPK)
            throws com.alepo.se.administrator.exception.NoSuchSystemConfigurationsException
    {
        return getPersistence().findByPrimaryKey(systemConfigurationsPK);
    }


    /**
     * Returns the system configurations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param systemConfigurationsPK the primary key of the system configurations
     * @return the system configurations, or <code>null</code> if a system configurations
     *         with the primary key could not be found
     */
    public static SystemConfigurations fetchByPrimaryKey(SystemConfigurationsPK systemConfigurationsPK)
    {
        return getPersistence().fetchByPrimaryKey(systemConfigurationsPK);
    }


    /**
     * Returns all the system configurationses.
     *
     * @return the system configurationses
     */
    public static List<SystemConfigurations> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<SystemConfigurations> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<SystemConfigurations> findAll(int start, int end, OrderByComparator<SystemConfigurations> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<SystemConfigurations> findAll(int start, int end, OrderByComparator<SystemConfigurations> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the system configurationses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of system configurationses.
     *
     * @return the number of system configurationses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static SystemConfigurationsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SystemConfigurationsPersistence, SystemConfigurationsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SystemConfigurationsPersistence.class);
        ServiceTracker<SystemConfigurationsPersistence, SystemConfigurationsPersistence> serviceTracker = new ServiceTracker<SystemConfigurationsPersistence, SystemConfigurationsPersistence>(
                bundle.getBundleContext(), SystemConfigurationsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}