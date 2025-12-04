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

import com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException;
import com.alepo.se.crm.subscriber.model.ServiceStatusHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service status history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceStatusHistoryUtil
 * @generated
 */
@ProviderType
public interface ServiceStatusHistoryPersistence extends BasePersistence<ServiceStatusHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceStatusHistoryUtil} to access the service status history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the service status history where subscriberIndex = &#63; or throws a
     * <code>NoSuchServiceStatusHistoryException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @return the matching service status history
     * @throws NoSuchServiceStatusHistoryException if a matching service status history
     *             could not be found
     */
    public ServiceStatusHistory findBygetServiceStatusHistorybySubscriber(long subscriberIndex) throws NoSuchServiceStatusHistoryException;


    /**
     * Returns the service status history where subscriberIndex = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @return the matching service status history, or <code>null</code> if a matching
     *         service status history could not be found
     */
    public ServiceStatusHistory fetchBygetServiceStatusHistorybySubscriber(long subscriberIndex);


    /**
     * Returns the service status history where subscriberIndex = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param useFinderCache whether to use the finder cache
     * @return the matching service status history, or <code>null</code> if a matching
     *         service status history could not be found
     */
    public ServiceStatusHistory fetchBygetServiceStatusHistorybySubscriber(long subscriberIndex, boolean useFinderCache);


    /**
     * Removes the service status history where subscriberIndex = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @return the service status history that was removed
     */
    public ServiceStatusHistory removeBygetServiceStatusHistorybySubscriber(long subscriberIndex) throws NoSuchServiceStatusHistoryException;


    /**
     * Returns the number of service status histories where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the number of matching service status histories
     */
    public int countBygetServiceStatusHistorybySubscriber(long subscriberIndex);


    /**
     * Caches the service status history in the entity cache if it is enabled.
     *
     * @param serviceStatusHistory the service status history
     */
    public void cacheResult(ServiceStatusHistory serviceStatusHistory);


    /**
     * Caches the service status histories in the entity cache if it is enabled.
     *
     * @param serviceStatusHistories the service status histories
     */
    public void cacheResult(java.util.List<ServiceStatusHistory> serviceStatusHistories);


    /**
     * Creates a new service status history with the primary key. Does not add the service
     * status history to the database.
     *
     * @param serviceStatusHistoryIndex the primary key for the new service status history
     * @return the new service status history
     */
    public ServiceStatusHistory create(long serviceStatusHistoryIndex);


    /**
     * Removes the service status history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history that was removed
     * @throws NoSuchServiceStatusHistoryException if a service status history with the
     *             primary key could not be found
     */
    public ServiceStatusHistory remove(long serviceStatusHistoryIndex) throws NoSuchServiceStatusHistoryException;


    public ServiceStatusHistory updateImpl(ServiceStatusHistory serviceStatusHistory);


    /**
     * Returns the service status history with the primary key or throws a
     * <code>NoSuchServiceStatusHistoryException</code> if it could not be found.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history
     * @throws NoSuchServiceStatusHistoryException if a service status history with the
     *             primary key could not be found
     */
    public ServiceStatusHistory findByPrimaryKey(long serviceStatusHistoryIndex) throws NoSuchServiceStatusHistoryException;


    /**
     * Returns the service status history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history, or <code>null</code> if a service status
     *         history with the primary key could not be found
     */
    public ServiceStatusHistory fetchByPrimaryKey(long serviceStatusHistoryIndex);


    /**
     * Returns all the service status histories.
     *
     * @return the service status histories
     */
    public java.util.List<ServiceStatusHistory> findAll();


    /**
     * Returns a range of all the service status histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceStatusHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @return the range of service status histories
     */
    public java.util.List<ServiceStatusHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service status histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceStatusHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service status histories
     */
    public java.util.List<ServiceStatusHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceStatusHistory> orderByComparator);


    /**
     * Returns an ordered range of all the service status histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceStatusHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service status histories
     */
    public java.util.List<ServiceStatusHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceStatusHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service status histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service status histories.
     *
     * @return the number of service status histories
     */
    public int countAll();
}