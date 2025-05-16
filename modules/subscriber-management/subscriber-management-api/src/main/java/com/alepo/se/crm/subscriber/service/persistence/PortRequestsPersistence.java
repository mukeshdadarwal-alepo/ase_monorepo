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

import com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException;
import com.alepo.se.crm.subscriber.model.PortRequests;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the port requests service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortRequestsUtil
 * @generated
 */
@ProviderType
public interface PortRequestsPersistence extends BasePersistence<PortRequests>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PortRequestsUtil} to access the port requests persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the port requests where numberToPort = &#63; or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param numberToPort the number to port
     * @return the matching port requests
     * @throws NoSuchPortRequestsException if a matching port requests could not be found
     */
    public PortRequests findByNumberToPort(String numberToPort) throws NoSuchPortRequestsException;


    /**
     * Returns the port requests where numberToPort = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param numberToPort the number to port
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public PortRequests fetchByNumberToPort(String numberToPort);


    /**
     * Returns the port requests where numberToPort = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param numberToPort the number to port
     * @param useFinderCache whether to use the finder cache
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public PortRequests fetchByNumberToPort(String numberToPort, boolean useFinderCache);


    /**
     * Removes the port requests where numberToPort = &#63; from the database.
     *
     * @param numberToPort the number to port
     * @return the port requests that was removed
     */
    public PortRequests removeByNumberToPort(String numberToPort) throws NoSuchPortRequestsException;


    /**
     * Returns the number of port requestses where numberToPort = &#63;.
     *
     * @param numberToPort the number to port
     * @return the number of matching port requestses
     */
    public int countByNumberToPort(String numberToPort);


    /**
     * Returns the port requests where subscriberId = &#63; or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param subscriberId the subscriber ID
     * @return the matching port requests
     * @throws NoSuchPortRequestsException if a matching port requests could not be found
     */
    public PortRequests findBySubscriberId(String subscriberId) throws NoSuchPortRequestsException;


    /**
     * Returns the port requests where subscriberId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public PortRequests fetchBySubscriberId(String subscriberId);


    /**
     * Returns the port requests where subscriberId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    public PortRequests fetchBySubscriberId(String subscriberId, boolean useFinderCache);


    /**
     * Removes the port requests where subscriberId = &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     * @return the port requests that was removed
     */
    public PortRequests removeBySubscriberId(String subscriberId) throws NoSuchPortRequestsException;


    /**
     * Returns the number of port requestses where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @return the number of matching port requestses
     */
    public int countBySubscriberId(String subscriberId);


    /**
     * Caches the port requests in the entity cache if it is enabled.
     *
     * @param portRequests the port requests
     */
    public void cacheResult(PortRequests portRequests);


    /**
     * Caches the port requestses in the entity cache if it is enabled.
     *
     * @param portRequestses the port requestses
     */
    public void cacheResult(java.util.List<PortRequests> portRequestses);


    /**
     * Creates a new port requests with the primary key. Does not add the port requests to
     * the database.
     *
     * @param portRequestId the primary key for the new port requests
     * @return the new port requests
     */
    public PortRequests create(long portRequestId);


    /**
     * Removes the port requests with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests that was removed
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    public PortRequests remove(long portRequestId) throws NoSuchPortRequestsException;


    public PortRequests updateImpl(PortRequests portRequests);


    /**
     * Returns the port requests with the primary key or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    public PortRequests findByPrimaryKey(long portRequestId) throws NoSuchPortRequestsException;


    /**
     * Returns the port requests with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests, or <code>null</code> if a port requests with the primary
     *         key could not be found
     */
    public PortRequests fetchByPrimaryKey(long portRequestId);


    /**
     * Returns all the port requestses.
     *
     * @return the port requestses
     */
    public java.util.List<PortRequests> findAll();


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
    public java.util.List<PortRequests> findAll(int start, int end);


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
    public java.util.List<PortRequests> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<PortRequests> orderByComparator);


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
    public java.util.List<PortRequests> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<PortRequests> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the port requestses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of port requestses.
     *
     * @return the number of port requestses
     */
    public int countAll();
}