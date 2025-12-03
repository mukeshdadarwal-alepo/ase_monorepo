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

import com.alepo.se.crm.inventory.model.InventoryRepositoryHistory;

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
 * The persistence utility for the inventory repository history service. This utility
 * wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.InventoryRepositoryHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryHistoryPersistence
 * @generated
 */
public class InventoryRepositoryHistoryUtil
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
    public static void clearCache(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        getPersistence().clearCache(inventoryRepositoryHistory);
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
    public static Map<Serializable, InventoryRepositoryHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InventoryRepositoryHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InventoryRepositoryHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InventoryRepositoryHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InventoryRepositoryHistory update(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        return getPersistence().update(inventoryRepositoryHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InventoryRepositoryHistory update(InventoryRepositoryHistory inventoryRepositoryHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(inventoryRepositoryHistory, serviceContext);
    }


    /**
     * Returns all the inventory repository histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the inventory repository histories where companyId = &#63;.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @return the range of matching inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repository histories where companyId
     * = &#63;.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repository histories where companyId
     * = &#63;.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a matching inventory
     *             repository history could not be found
     */
    public static InventoryRepositoryHistory findByCompanyId_First(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository history, or <code>null</code> if a
     *         matching inventory repository history could not be found
     */
    public static InventoryRepositoryHistory fetchByCompanyId_First(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a matching inventory
     *             repository history could not be found
     */
    public static InventoryRepositoryHistory findByCompanyId_Last(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository history, or <code>null</code> if a
     *         matching inventory repository history could not be found
     */
    public static InventoryRepositoryHistory fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the inventory repository histories before and after the current inventory
     * repository history in the ordered set where companyId = &#63;.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the current inventory
     *            repository history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    public static InventoryRepositoryHistory[] findByCompanyId_PrevAndNext(long inventoryRepositoryHistoryIndex, long companyId,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(inventoryRepositoryHistoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory repository histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of inventory repository histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory repository histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the inventory repository history in the entity cache if it is enabled.
     *
     * @param inventoryRepositoryHistory the inventory repository history
     */
    public static void cacheResult(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        getPersistence().cacheResult(inventoryRepositoryHistory);
    }


    /**
     * Caches the inventory repository histories in the entity cache if it is enabled.
     *
     * @param inventoryRepositoryHistories the inventory repository histories
     */
    public static void cacheResult(List<InventoryRepositoryHistory> inventoryRepositoryHistories)
    {
        getPersistence().cacheResult(inventoryRepositoryHistories);
    }


    /**
     * Creates a new inventory repository history with the primary key. Does not add the
     * inventory repository history to the database.
     *
     * @param inventoryRepositoryHistoryIndex the primary key for the new inventory
     *            repository history
     * @return the new inventory repository history
     */
    public static InventoryRepositoryHistory create(long inventoryRepositoryHistoryIndex)
    {
        return getPersistence().create(inventoryRepositoryHistoryIndex);
    }


    /**
     * Removes the inventory repository history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history that was removed
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    public static InventoryRepositoryHistory remove(long inventoryRepositoryHistoryIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException
    {
        return getPersistence().remove(inventoryRepositoryHistoryIndex);
    }


    public static InventoryRepositoryHistory updateImpl(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        return getPersistence().updateImpl(inventoryRepositoryHistory);
    }


    /**
     * Returns the inventory repository history with the primary key or throws a
     * <code>NoSuchInventoryRepositoryHistoryException</code> if it could not be found.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    public static InventoryRepositoryHistory findByPrimaryKey(long inventoryRepositoryHistoryIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException
    {
        return getPersistence().findByPrimaryKey(inventoryRepositoryHistoryIndex);
    }


    /**
     * Returns the inventory repository history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history, or <code>null</code> if a inventory
     *         repository history with the primary key could not be found
     */
    public static InventoryRepositoryHistory fetchByPrimaryKey(long inventoryRepositoryHistoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(inventoryRepositoryHistoryIndex);
    }


    /**
     * Returns all the inventory repository histories.
     *
     * @return the inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the inventory repository histories.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @return the range of inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the inventory repository histories.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findAll(int start, int end, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repository histories.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory repository histories
     */
    public static List<InventoryRepositoryHistory> findAll(int start, int end, OrderByComparator<InventoryRepositoryHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the inventory repository histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of inventory repository histories.
     *
     * @return the number of inventory repository histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InventoryRepositoryHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InventoryRepositoryHistoryPersistence, InventoryRepositoryHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InventoryRepositoryHistoryPersistence.class);
        ServiceTracker<InventoryRepositoryHistoryPersistence, InventoryRepositoryHistoryPersistence> serviceTracker = new ServiceTracker<InventoryRepositoryHistoryPersistence, InventoryRepositoryHistoryPersistence>(
                bundle.getBundleContext(), InventoryRepositoryHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}