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

import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;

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
 * The persistence utility for the services transactions update history service. This
 * utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.ServicesTransactionsUpdateHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistoryPersistence
 * @generated
 */
public class ServicesTransactionsUpdateHistoryUtil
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
    public static void clearCache(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        getPersistence().clearCache(servicesTransactionsUpdateHistory);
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
    public static Map<Serializable, ServicesTransactionsUpdateHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServicesTransactionsUpdateHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServicesTransactionsUpdateHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServicesTransactionsUpdateHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServicesTransactionsUpdateHistory update(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return getPersistence().update(servicesTransactionsUpdateHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServicesTransactionsUpdateHistory update(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory,
            ServiceContext serviceContext)
    {
        return getPersistence().update(servicesTransactionsUpdateHistory, serviceContext);
    }


    /**
     * Returns all the services transactions update histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the services transactions update histories where companyId =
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
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @return the range of matching services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the services transactions update histories where
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactions update histories where
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a matching services
     *             transactions update history could not be found
     */
    public static ServicesTransactionsUpdateHistory findByCompanyId_First(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions update history, or
     *         <code>null</code> if a matching services transactions update history could
     *         not be found
     */
    public static ServicesTransactionsUpdateHistory fetchByCompanyId_First(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a matching services
     *             transactions update history could not be found
     */
    public static ServicesTransactionsUpdateHistory findByCompanyId_Last(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions update history, or
     *         <code>null</code> if a matching services transactions update history could
     *         not be found
     */
    public static ServicesTransactionsUpdateHistory fetchByCompanyId_Last(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the services transactions update histories before and after the current
     * services transactions update history in the ordered set where companyId = &#63;.
     *
     * @param historyIndex the primary key of the current services transactions update
     *            history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    public static ServicesTransactionsUpdateHistory[] findByCompanyId_PrevAndNext(long historyIndex, long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(historyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the services transactions update histories where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of services transactions update histories where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching services transactions update histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the services transactions update history in the entity cache if it is
     * enabled.
     *
     * @param servicesTransactionsUpdateHistory the services transactions update history
     */
    public static void cacheResult(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        getPersistence().cacheResult(servicesTransactionsUpdateHistory);
    }


    /**
     * Caches the services transactions update histories in the entity cache if it is
     * enabled.
     *
     * @param servicesTransactionsUpdateHistories the services transactions update
     *            histories
     */
    public static void cacheResult(List<ServicesTransactionsUpdateHistory> servicesTransactionsUpdateHistories)
    {
        getPersistence().cacheResult(servicesTransactionsUpdateHistories);
    }


    /**
     * Creates a new services transactions update history with the primary key. Does not
     * add the services transactions update history to the database.
     *
     * @param historyIndex the primary key for the new services transactions update
     *            history
     * @return the new services transactions update history
     */
    public static ServicesTransactionsUpdateHistory create(long historyIndex)
    {
        return getPersistence().create(historyIndex);
    }


    /**
     * Removes the services transactions update history with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history that was removed
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    public static ServicesTransactionsUpdateHistory remove(long historyIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException
    {
        return getPersistence().remove(historyIndex);
    }


    public static ServicesTransactionsUpdateHistory updateImpl(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return getPersistence().updateImpl(servicesTransactionsUpdateHistory);
    }


    /**
     * Returns the services transactions update history with the primary key or throws a
     * <code>NoSuchServicesTransactionsUpdateHistoryException</code> if it could not be
     * found.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    public static ServicesTransactionsUpdateHistory findByPrimaryKey(long historyIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException
    {
        return getPersistence().findByPrimaryKey(historyIndex);
    }


    /**
     * Returns the services transactions update history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history, or <code>null</code> if a
     *         services transactions update history with the primary key could not be
     *         found
     */
    public static ServicesTransactionsUpdateHistory fetchByPrimaryKey(long historyIndex)
    {
        return getPersistence().fetchByPrimaryKey(historyIndex);
    }


    /**
     * Returns all the services transactions update histories.
     *
     * @return the services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the services transactions update histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @return the range of services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the services transactions update histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findAll(int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactions update histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of services transactions update histories
     */
    public static List<ServicesTransactionsUpdateHistory> findAll(int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the services transactions update histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of services transactions update histories.
     *
     * @return the number of services transactions update histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServicesTransactionsUpdateHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServicesTransactionsUpdateHistoryPersistence, ServicesTransactionsUpdateHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServicesTransactionsUpdateHistoryPersistence.class);
        ServiceTracker<ServicesTransactionsUpdateHistoryPersistence, ServicesTransactionsUpdateHistoryPersistence> serviceTracker = new ServiceTracker<ServicesTransactionsUpdateHistoryPersistence, ServicesTransactionsUpdateHistoryPersistence>(
                bundle.getBundleContext(), ServicesTransactionsUpdateHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}