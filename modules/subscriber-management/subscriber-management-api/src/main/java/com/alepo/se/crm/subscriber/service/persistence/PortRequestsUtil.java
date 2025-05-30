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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.PortRequests;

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
 * The persistence utility for the port requests service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.PortRequestsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortRequestsPersistence
 * @generated
 */
public class PortRequestsUtil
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
    public static void clearCache(PortRequests portRequests)
    {
        getPersistence().clearCache(portRequests);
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
    public static Map<Serializable, PortRequests> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PortRequests> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PortRequests> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PortRequests> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PortRequests> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PortRequests update(PortRequests portRequests)
    {
        return getPersistence().update(portRequests);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PortRequests update(PortRequests portRequests, ServiceContext serviceContext)
    {
        return getPersistence().update(portRequests, serviceContext);
    }


    /**
     * Returns the port requests where numberToPort = &#63; or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param numberToPort the number to port
     * @return the matching port requests
     * @throws NoSuchPortRequestsException if a matching port requests could not be found
     */
    public static PortRequests findByNumberToPort(String numberToPort) throws com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException
    {
        return getPersistence().findByNumberToPort(numberToPort);
    }


    /**
     * Returns the port requests where numberToPort = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param numberToPort the number to port
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public static PortRequests fetchByNumberToPort(String numberToPort)
    {
        return getPersistence().fetchByNumberToPort(numberToPort);
    }


    /**
     * Returns the port requests where numberToPort = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param numberToPort the number to port
     * @param useFinderCache whether to use the finder cache
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public static PortRequests fetchByNumberToPort(String numberToPort, boolean useFinderCache)
    {
        return getPersistence().fetchByNumberToPort(numberToPort, useFinderCache);
    }


    /**
     * Removes the port requests where numberToPort = &#63; from the database.
     *
     * @param numberToPort the number to port
     * @return the port requests that was removed
     */
    public static PortRequests removeByNumberToPort(String numberToPort) throws com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException
    {
        return getPersistence().removeByNumberToPort(numberToPort);
    }


    /**
     * Returns the number of port requestses where numberToPort = &#63;.
     *
     * @param numberToPort the number to port
     * @return the number of matching port requestses
     */
    public static int countByNumberToPort(String numberToPort)
    {
        return getPersistence().countByNumberToPort(numberToPort);
    }


    /**
     * Returns the port requests where subscriberId = &#63; or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param subscriberId the subscriber ID
     * @return the matching port requests
     * @throws NoSuchPortRequestsException if a matching port requests could not be found
     */
    public static PortRequests findBySubscriberId(String subscriberId) throws com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException
    {
        return getPersistence().findBySubscriberId(subscriberId);
    }


    /**
     * Returns the port requests where subscriberId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public static PortRequests fetchBySubscriberId(String subscriberId)
    {
        return getPersistence().fetchBySubscriberId(subscriberId);
    }


    /**
     * Returns the port requests where subscriberId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public static PortRequests fetchBySubscriberId(String subscriberId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberId(subscriberId, useFinderCache);
    }


    /**
     * Removes the port requests where subscriberId = &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     * @return the port requests that was removed
     */
    public static PortRequests removeBySubscriberId(String subscriberId) throws com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException
    {
        return getPersistence().removeBySubscriberId(subscriberId);
    }


    /**
     * Returns the number of port requestses where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @return the number of matching port requestses
     */
    public static int countBySubscriberId(String subscriberId)
    {
        return getPersistence().countBySubscriberId(subscriberId);
    }


    /**
     * Caches the port requests in the entity cache if it is enabled.
     *
     * @param portRequests the port requests
     */
    public static void cacheResult(PortRequests portRequests)
    {
        getPersistence().cacheResult(portRequests);
    }


    /**
     * Caches the port requestses in the entity cache if it is enabled.
     *
     * @param portRequestses the port requestses
     */
    public static void cacheResult(List<PortRequests> portRequestses)
    {
        getPersistence().cacheResult(portRequestses);
    }


    /**
     * Creates a new port requests with the primary key. Does not add the port requests to
     * the database.
     *
     * @param portRequestId the primary key for the new port requests
     * @return the new port requests
     */
    public static PortRequests create(long portRequestId)
    {
        return getPersistence().create(portRequestId);
    }


    /**
     * Removes the port requests with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests that was removed
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    public static PortRequests remove(long portRequestId) throws com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException
    {
        return getPersistence().remove(portRequestId);
    }


    public static PortRequests updateImpl(PortRequests portRequests)
    {
        return getPersistence().updateImpl(portRequests);
    }


    /**
     * Returns the port requests with the primary key or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    public static PortRequests findByPrimaryKey(long portRequestId) throws com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException
    {
        return getPersistence().findByPrimaryKey(portRequestId);
    }


    /**
     * Returns the port requests with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests, or <code>null</code> if a port requests with the primary
     *         key could not be found
     */
    public static PortRequests fetchByPrimaryKey(long portRequestId)
    {
        return getPersistence().fetchByPrimaryKey(portRequestId);
    }


    /**
     * Returns all the port requestses.
     *
     * @return the port requestses
     */
    public static List<PortRequests> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the port requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @return the range of port requestses
     */
    public static List<PortRequests> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the port requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of port requestses
     */
    public static List<PortRequests> findAll(int start, int end, OrderByComparator<PortRequests> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the port requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of port requestses
     */
    public static List<PortRequests> findAll(int start, int end, OrderByComparator<PortRequests> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the port requestses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of port requestses.
     *
     * @return the number of port requestses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PortRequestsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PortRequestsPersistence, PortRequestsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PortRequestsPersistence.class);
        ServiceTracker<PortRequestsPersistence, PortRequestsPersistence> serviceTracker = new ServiceTracker<PortRequestsPersistence, PortRequestsPersistence>(
                bundle.getBundleContext(), PortRequestsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}