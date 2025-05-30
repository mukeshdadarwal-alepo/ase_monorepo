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

import com.alepo.se.crm.subscriber.model.ServiceStatusHistory;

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
 * The persistence utility for the service status history service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.ServiceStatusHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceStatusHistoryPersistence
 * @generated
 */
public class ServiceStatusHistoryUtil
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
    public static void clearCache(ServiceStatusHistory serviceStatusHistory)
    {
        getPersistence().clearCache(serviceStatusHistory);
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
    public static Map<Serializable, ServiceStatusHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceStatusHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceStatusHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceStatusHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceStatusHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceStatusHistory update(ServiceStatusHistory serviceStatusHistory)
    {
        return getPersistence().update(serviceStatusHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceStatusHistory update(ServiceStatusHistory serviceStatusHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceStatusHistory, serviceContext);
    }


    /**
     * Returns the service status history where subscriberIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchServiceStatusHistoryException</code> if it could not
     * be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching service status history
     * @throws NoSuchServiceStatusHistoryException if a matching service status history
     *             could not be found
     */
    public static ServiceStatusHistory findBygetServiceStatusHistorybySubscriber(long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().findBygetServiceStatusHistorybySubscriber(subscriberIndex, companyId);
    }


    /**
     * Returns the service status history where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching service status history, or <code>null</code> if a matching
     *         service status history could not be found
     */
    public static ServiceStatusHistory fetchBygetServiceStatusHistorybySubscriber(long subscriberIndex, long companyId)
    {
        return getPersistence().fetchBygetServiceStatusHistorybySubscriber(subscriberIndex, companyId);
    }


    /**
     * Returns the service status history where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service status history, or <code>null</code> if a matching
     *         service status history could not be found
     */
    public static ServiceStatusHistory fetchBygetServiceStatusHistorybySubscriber(long subscriberIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBygetServiceStatusHistorybySubscriber(subscriberIndex, companyId, useFinderCache);
    }


    /**
     * Removes the service status history where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the service status history that was removed
     */
    public static ServiceStatusHistory removeBygetServiceStatusHistorybySubscriber(long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().removeBygetServiceStatusHistorybySubscriber(subscriberIndex, companyId);
    }


    /**
     * Returns the number of service status histories where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching service status histories
     */
    public static int countBygetServiceStatusHistorybySubscriber(long subscriberIndex, long companyId)
    {
        return getPersistence().countBygetServiceStatusHistorybySubscriber(subscriberIndex, companyId);
    }


    /**
     * Returns all the service status histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service status histories
     */
    public static List<ServiceStatusHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the service status histories where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @return the range of matching service status histories
     */
    public static List<ServiceStatusHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service status histories where companyId =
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
     * include the default ORDER BY logic from <code>ServiceStatusHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service status histories
     */
    public static List<ServiceStatusHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceStatusHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service status histories where companyId =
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
     * include the default ORDER BY logic from <code>ServiceStatusHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service status histories
     */
    public static List<ServiceStatusHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceStatusHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service status history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service status history
     * @throws NoSuchServiceStatusHistoryException if a matching service status history
     *             could not be found
     */
    public static ServiceStatusHistory findByCompanyId_First(long companyId, OrderByComparator<ServiceStatusHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first service status history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service status history, or <code>null</code> if a
     *         matching service status history could not be found
     */
    public static ServiceStatusHistory fetchByCompanyId_First(long companyId, OrderByComparator<ServiceStatusHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last service status history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service status history
     * @throws NoSuchServiceStatusHistoryException if a matching service status history
     *             could not be found
     */
    public static ServiceStatusHistory findByCompanyId_Last(long companyId, OrderByComparator<ServiceStatusHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last service status history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service status history, or <code>null</code> if a
     *         matching service status history could not be found
     */
    public static ServiceStatusHistory fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceStatusHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the service status histories before and after the current service status
     * history in the ordered set where companyId = &#63;.
     *
     * @param serviceStatusHistoryIndex the primary key of the current service status
     *            history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service status history
     * @throws NoSuchServiceStatusHistoryException if a service status history with the
     *             primary key could not be found
     */
    public static ServiceStatusHistory[] findByCompanyId_PrevAndNext(long serviceStatusHistoryIndex, long companyId,
            OrderByComparator<ServiceStatusHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(serviceStatusHistoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service status histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of service status histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service status histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the service status history in the entity cache if it is enabled.
     *
     * @param serviceStatusHistory the service status history
     */
    public static void cacheResult(ServiceStatusHistory serviceStatusHistory)
    {
        getPersistence().cacheResult(serviceStatusHistory);
    }


    /**
     * Caches the service status histories in the entity cache if it is enabled.
     *
     * @param serviceStatusHistories the service status histories
     */
    public static void cacheResult(List<ServiceStatusHistory> serviceStatusHistories)
    {
        getPersistence().cacheResult(serviceStatusHistories);
    }


    /**
     * Creates a new service status history with the primary key. Does not add the service
     * status history to the database.
     *
     * @param serviceStatusHistoryIndex the primary key for the new service status history
     * @return the new service status history
     */
    public static ServiceStatusHistory create(long serviceStatusHistoryIndex)
    {
        return getPersistence().create(serviceStatusHistoryIndex);
    }


    /**
     * Removes the service status history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history that was removed
     * @throws NoSuchServiceStatusHistoryException if a service status history with the
     *             primary key could not be found
     */
    public static ServiceStatusHistory remove(long serviceStatusHistoryIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().remove(serviceStatusHistoryIndex);
    }


    public static ServiceStatusHistory updateImpl(ServiceStatusHistory serviceStatusHistory)
    {
        return getPersistence().updateImpl(serviceStatusHistory);
    }


    /**
     * Returns the service status history with the primary key or throws a
     * <code>NoSuchServiceStatusHistoryException</code> if it could not be found.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history
     * @throws NoSuchServiceStatusHistoryException if a service status history with the
     *             primary key could not be found
     */
    public static ServiceStatusHistory findByPrimaryKey(long serviceStatusHistoryIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceStatusHistoryException
    {
        return getPersistence().findByPrimaryKey(serviceStatusHistoryIndex);
    }


    /**
     * Returns the service status history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history, or <code>null</code> if a service status
     *         history with the primary key could not be found
     */
    public static ServiceStatusHistory fetchByPrimaryKey(long serviceStatusHistoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceStatusHistoryIndex);
    }


    /**
     * Returns all the service status histories.
     *
     * @return the service status histories
     */
    public static List<ServiceStatusHistory> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<ServiceStatusHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<ServiceStatusHistory> findAll(int start, int end, OrderByComparator<ServiceStatusHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<ServiceStatusHistory> findAll(int start, int end, OrderByComparator<ServiceStatusHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service status histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service status histories.
     *
     * @return the number of service status histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceStatusHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceStatusHistoryPersistence, ServiceStatusHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceStatusHistoryPersistence.class);
        ServiceTracker<ServiceStatusHistoryPersistence, ServiceStatusHistoryPersistence> serviceTracker = new ServiceTracker<ServiceStatusHistoryPersistence, ServiceStatusHistoryPersistence>(
                bundle.getBundleContext(), ServiceStatusHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}