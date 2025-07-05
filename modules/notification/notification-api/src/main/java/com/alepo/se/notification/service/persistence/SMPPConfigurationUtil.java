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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.model.SMPPConfiguration;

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
 * The persistence utility for the smpp configuration service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.SMPPConfigurationPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMPPConfigurationPersistence
 * @generated
 */
public class SMPPConfigurationUtil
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
    public static void clearCache(SMPPConfiguration smppConfiguration)
    {
        getPersistence().clearCache(smppConfiguration);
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
    public static Map<Serializable, SMPPConfiguration> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SMPPConfiguration> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SMPPConfiguration> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SMPPConfiguration> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SMPPConfiguration update(SMPPConfiguration smppConfiguration)
    {
        return getPersistence().update(smppConfiguration);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SMPPConfiguration update(SMPPConfiguration smppConfiguration, ServiceContext serviceContext)
    {
        return getPersistence().update(smppConfiguration, serviceContext);
    }


    /**
     * Returns all the smpp configurations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching smpp configurations
     */
    public static List<SMPPConfiguration> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of matching smpp configurations
     */
    public static List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smpp configurations
     */
    public static List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smpp configurations
     */
    public static List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    public static SMPPConfiguration findByCompanyId_First(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smpp configuration, or <code>null</code> if a matching
     *         smpp configuration could not be found
     */
    public static SMPPConfiguration fetchByCompanyId_First(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    public static SMPPConfiguration findByCompanyId_Last(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smpp configuration, or <code>null</code> if a matching
     *         smpp configuration could not be found
     */
    public static SMPPConfiguration fetchByCompanyId_Last(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the smpp configurations before and after the current smpp configuration in
     * the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current smpp configuration
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    public static SMPPConfiguration[] findByCompanyId_PrevAndNext(int recId, long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recId, companyId, orderByComparator);
    }


    /**
     * Removes all the smpp configurations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of smpp configurations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching smpp configurations
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or throws
     * a <code>NoSuchSMPPConfigurationException</code> if it could not be found.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    public static SMPPConfiguration findByRecIdAndCompanyId(int recId, long companyId)
            throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().findByRecIdAndCompanyId(recId, companyId);
    }


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the matching smpp configuration, or <code>null</code> if a matching smpp
     *         configuration could not be found
     */
    public static SMPPConfiguration fetchByRecIdAndCompanyId(int recId, long companyId)
    {
        return getPersistence().fetchByRecIdAndCompanyId(recId, companyId);
    }


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching smpp configuration, or <code>null</code> if a matching smpp
     *         configuration could not be found
     */
    public static SMPPConfiguration fetchByRecIdAndCompanyId(int recId, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByRecIdAndCompanyId(recId, companyId, useFinderCache);
    }


    /**
     * Removes the smpp configuration where recId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the smpp configuration that was removed
     */
    public static SMPPConfiguration removeByRecIdAndCompanyId(int recId, long companyId)
            throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().removeByRecIdAndCompanyId(recId, companyId);
    }


    /**
     * Returns the number of smpp configurations where recId = &#63; and companyId =
     * &#63;.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the number of matching smpp configurations
     */
    public static int countByRecIdAndCompanyId(int recId, long companyId)
    {
        return getPersistence().countByRecIdAndCompanyId(recId, companyId);
    }


    /**
     * Caches the smpp configuration in the entity cache if it is enabled.
     *
     * @param smppConfiguration the smpp configuration
     */
    public static void cacheResult(SMPPConfiguration smppConfiguration)
    {
        getPersistence().cacheResult(smppConfiguration);
    }


    /**
     * Caches the smpp configurations in the entity cache if it is enabled.
     *
     * @param smppConfigurations the smpp configurations
     */
    public static void cacheResult(List<SMPPConfiguration> smppConfigurations)
    {
        getPersistence().cacheResult(smppConfigurations);
    }


    /**
     * Creates a new smpp configuration with the primary key. Does not add the smpp
     * configuration to the database.
     *
     * @param recId the primary key for the new smpp configuration
     * @return the new smpp configuration
     */
    public static SMPPConfiguration create(int recId)
    {
        return getPersistence().create(recId);
    }


    /**
     * Removes the smpp configuration with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration that was removed
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    public static SMPPConfiguration remove(int recId) throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().remove(recId);
    }


    public static SMPPConfiguration updateImpl(SMPPConfiguration smppConfiguration)
    {
        return getPersistence().updateImpl(smppConfiguration);
    }


    /**
     * Returns the smpp configuration with the primary key or throws a
     * <code>NoSuchSMPPConfigurationException</code> if it could not be found.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    public static SMPPConfiguration findByPrimaryKey(int recId) throws com.alepo.se.notification.exception.NoSuchSMPPConfigurationException
    {
        return getPersistence().findByPrimaryKey(recId);
    }


    /**
     * Returns the smpp configuration with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration, or <code>null</code> if a smpp configuration with
     *         the primary key could not be found
     */
    public static SMPPConfiguration fetchByPrimaryKey(int recId)
    {
        return getPersistence().fetchByPrimaryKey(recId);
    }


    /**
     * Returns all the smpp configurations.
     *
     * @return the smpp configurations
     */
    public static List<SMPPConfiguration> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of smpp configurations
     */
    public static List<SMPPConfiguration> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of smpp configurations
     */
    public static List<SMPPConfiguration> findAll(int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of smpp configurations
     */
    public static List<SMPPConfiguration> findAll(int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the smpp configurations from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of smpp configurations.
     *
     * @return the number of smpp configurations
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SMPPConfigurationPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SMPPConfigurationPersistence, SMPPConfigurationPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SMPPConfigurationPersistence.class);
        ServiceTracker<SMPPConfigurationPersistence, SMPPConfigurationPersistence> serviceTracker = new ServiceTracker<SMPPConfigurationPersistence, SMPPConfigurationPersistence>(
                bundle.getBundleContext(), SMPPConfigurationPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}