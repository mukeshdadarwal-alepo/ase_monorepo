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

import com.alepo.se.crm.inventory.model.InventoryRepository;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the inventory repository service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.InventoryRepositoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryPersistence
 * @generated
 */
public class InventoryRepositoryUtil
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
    public static void clearCache(InventoryRepository inventoryRepository)
    {
        getPersistence().clearCache(inventoryRepository);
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
    public static Map<Serializable, InventoryRepository> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InventoryRepository> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InventoryRepository> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InventoryRepository> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InventoryRepository update(InventoryRepository inventoryRepository)
    {
        return getPersistence().update(inventoryRepository);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InventoryRepository update(InventoryRepository inventoryRepository, ServiceContext serviceContext)
    {
        return getPersistence().update(inventoryRepository, serviceContext);
    }


    /**
     * Returns all the inventory repositories where userIndex = &#63; and status = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventory(long userIndex, int status, long companyId)
    {
        return getPersistence().findByUserInventory(userIndex, status, companyId);
    }


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventory(long userIndex, int status, long companyId, int start, int end)
    {
        return getPersistence().findByUserInventory(userIndex, status, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventory(long userIndex, int status, long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findByUserInventory(userIndex, status, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventory(long userIndex, int status, long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserInventory(userIndex, status, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByUserInventory_First(long userIndex, int status, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByUserInventory_First(userIndex, status, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByUserInventory_First(long userIndex, int status, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByUserInventory_First(userIndex, status, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByUserInventory_Last(long userIndex, int status, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByUserInventory_Last(userIndex, status, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByUserInventory_Last(long userIndex, int status, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByUserInventory_Last(userIndex, status, companyId, orderByComparator);
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and status = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository[] findByUserInventory_PrevAndNext(long inventoryRepositoryIndex, long userIndex, int status, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByUserInventory_PrevAndNext(inventoryRepositoryIndex, userIndex, status, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory repositories where userIndex = &#63; and status = &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     */
    public static void removeByUserInventory(long userIndex, int status, long companyId)
    {
        getPersistence().removeByUserInventory(userIndex, status, companyId);
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and status =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByUserInventory(long userIndex, int status, long companyId)
    {
        return getPersistence().countByUserInventory(userIndex, status, companyId);
    }


    /**
     * Returns all the inventory repositories where location = &#63; and companyId =
     * &#63;.
     *
     * @param location the location
     * @param companyId the company ID
     * @return the matching inventory repositories
     */
    public static List<InventoryRepository> findByAffiliateInventories(String location, long companyId)
    {
        return getPersistence().findByAffiliateInventories(location, companyId);
    }


    /**
     * Returns a range of all the inventory repositories where location = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param location the location
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public static List<InventoryRepository> findByAffiliateInventories(String location, long companyId, int start, int end)
    {
        return getPersistence().findByAffiliateInventories(location, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories where location = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param location the location
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByAffiliateInventories(String location, long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findByAffiliateInventories(location, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories where location = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param location the location
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByAffiliateInventories(String location, long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAffiliateInventories(location, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory repository in the ordered set where location = &#63;
     * and companyId = &#63;.
     *
     * @param location the location
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByAffiliateInventories_First(String location, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByAffiliateInventories_First(location, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory repository in the ordered set where location = &#63;
     * and companyId = &#63;.
     *
     * @param location the location
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByAffiliateInventories_First(String location, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByAffiliateInventories_First(location, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where location = &#63; and
     * companyId = &#63;.
     *
     * @param location the location
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByAffiliateInventories_Last(String location, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByAffiliateInventories_Last(location, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where location = &#63; and
     * companyId = &#63;.
     *
     * @param location the location
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByAffiliateInventories_Last(String location, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByAffiliateInventories_Last(location, companyId, orderByComparator);
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where location = &#63; and companyId = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param location the location
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository[] findByAffiliateInventories_PrevAndNext(long inventoryRepositoryIndex, String location, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByAffiliateInventories_PrevAndNext(inventoryRepositoryIndex, location, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory repositories where location = &#63; and companyId = &#63;
     * from the database.
     *
     * @param location the location
     * @param companyId the company ID
     */
    public static void removeByAffiliateInventories(String location, long companyId)
    {
        getPersistence().removeByAffiliateInventories(location, companyId);
    }


    /**
     * Returns the number of inventory repositories where location = &#63; and companyId =
     * &#63;.
     *
     * @param location the location
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByAffiliateInventories(String location, long companyId)
    {
        return getPersistence().countByAffiliateInventories(location, companyId);
    }


    /**
     * Returns all the inventory repositories where userIndex = &#63; and dateOfUse &ne;
     * &#63; and status = &#63; and inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId)
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, companyId);
    }


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId, int start, int end)
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId, int start, int end, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId, int start, int end, OrderByComparator<InventoryRepository> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByUserInventoryByInventoryTypeIndex_First(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId, OrderByComparator<InventoryRepository> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex_First(userIndex, dateOfUse, status, inventoryTypeIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByUserInventoryByInventoryTypeIndex_First(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByUserInventoryByInventoryTypeIndex_First(userIndex, dateOfUse, status, inventoryTypeIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByUserInventoryByInventoryTypeIndex_Last(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            long companyId, OrderByComparator<InventoryRepository> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex_Last(userIndex, dateOfUse, status, inventoryTypeIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByUserInventoryByInventoryTypeIndex_Last(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, long companyId, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByUserInventoryByInventoryTypeIndex_Last(userIndex, dateOfUse, status, inventoryTypeIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and dateOfUse &ne; &#63; and
     * status = &#63; and inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository[] findByUserInventoryByInventoryTypeIndex_PrevAndNext(long inventoryRepositoryIndex, long userIndex,
            Date dateOfUse, int status, int inventoryTypeIndex, long companyId, OrderByComparator<InventoryRepository> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByUserInventoryByInventoryTypeIndex_PrevAndNext(inventoryRepositoryIndex, userIndex, dateOfUse, status,
                inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory repositories where userIndex = &#63; and dateOfUse &ne;
     * &#63; and status = &#63; and inventoryTypeIndex = &#63; and companyId = &#63; from
     * the database.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     */
    public static void removeByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex, long companyId)
    {
        getPersistence().removeByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and dateOfUse
     * &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex, long companyId)
    {
        return getPersistence().countByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, companyId);
    }


    /**
     * Returns all the inventory repositories where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory repositories
     */
    public static List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, long companyId)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId);
    }


    /**
     * Returns a range of all the inventory repositories where inventoryTypeIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public static List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories where inventoryTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories where inventoryTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory repository in the ordered set where inventoryTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByInventoryType_First(int inventoryTypeIndex, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByInventoryType_First(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory repository in the ordered set where inventoryTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByInventoryType_First(int inventoryTypeIndex, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByInventoryType_First(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByInventoryType_Last(int inventoryTypeIndex, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByInventoryType_Last(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByInventoryType_Last(int inventoryTypeIndex, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByInventoryType_Last(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where inventoryTypeIndex = &#63; and companyId =
     * &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository[] findByInventoryType_PrevAndNext(long inventoryRepositoryIndex, int inventoryTypeIndex, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByInventoryType_PrevAndNext(inventoryRepositoryIndex, inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory repositories where inventoryTypeIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     */
    public static void removeByInventoryType(int inventoryTypeIndex, long companyId)
    {
        getPersistence().removeByInventoryType(inventoryTypeIndex, companyId);
    }


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByInventoryType(int inventoryTypeIndex, long companyId)
    {
        return getPersistence().countByInventoryType(inventoryTypeIndex, companyId);
    }


    /**
     * Returns the inventory repository where inventoryItem = &#63; and companyId = &#63;
     * or throws a <code>NoSuchInventoryRepositoryException</code> if it could not be
     * found.
     *
     * @param inventoryItem the inventory item
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByInventoryItem(String inventoryItem, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByInventoryItem(inventoryItem, companyId);
    }


    /**
     * Returns the inventory repository where inventoryItem = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryItem the inventory item
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByInventoryItem(String inventoryItem, long companyId)
    {
        return getPersistence().fetchByInventoryItem(inventoryItem, companyId);
    }


    /**
     * Returns the inventory repository where inventoryItem = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param inventoryItem the inventory item
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByInventoryItem(String inventoryItem, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByInventoryItem(inventoryItem, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where inventoryItem = &#63; and companyId = &#63;
     * from the database.
     *
     * @param inventoryItem the inventory item
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeByInventoryItem(String inventoryItem, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeByInventoryItem(inventoryItem, companyId);
    }


    /**
     * Returns the number of inventory repositories where inventoryItem = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryItem the inventory item
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByInventoryItem(String inventoryItem, long companyId)
    {
        return getPersistence().countByInventoryItem(inventoryItem, companyId);
    }


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySubscriberAndInventory(userIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, long companyId)
    {
        return getPersistence().fetchBySubscriberAndInventory(userIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberAndInventory(userIndex, inventoryTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeBySubscriberAndInventory(userIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, long companyId)
    {
        return getPersistence().countBySubscriberAndInventory(userIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status,
            long companyId) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status, companyId);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status,
            long companyId)
    {
        return getPersistence().fetchByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status, companyId);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; and companyId = &#63; from the
     * database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status,
            long companyId) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status, companyId);
    }


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * serialNumber = &#63; and location = &#63; and status = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status, long companyId)
    {
        return getPersistence().countByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status, companyId);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByRandomAvailableInventory(inventoryTypeIndex, location, status, companyId);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, long companyId)
    {
        return getPersistence().fetchByRandomAvailableInventory(inventoryTypeIndex, location, status, companyId);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByRandomAvailableInventory(inventoryTypeIndex, location, status, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; and companyId = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeByRandomAvailableInventory(inventoryTypeIndex, location, status, companyId);
    }


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * location = &#63; and status = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, long companyId)
    {
        return getPersistence().countByRandomAvailableInventory(inventoryTypeIndex, location, status, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and companyId = &#63; or throws a <code>NoSuchInventoryRepositoryException</code>
     * if it could not be found.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySerialNumberAndLocation(String serialNumber, String location, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySerialNumberAndLocation(serialNumber, location, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberAndLocation(String serialNumber, String location, long companyId)
    {
        return getPersistence().fetchBySerialNumberAndLocation(serialNumber, location, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberAndLocation(String serialNumber, String location, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySerialNumberAndLocation(serialNumber, location, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and location = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeBySerialNumberAndLocation(String serialNumber, String location, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeBySerialNumberAndLocation(serialNumber, location, companyId);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * location = &#63; and companyId = &#63;.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySerialNumberAndLocation(String serialNumber, String location, long companyId)
    {
        return getPersistence().countBySerialNumberAndLocation(serialNumber, location, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; and
     * companyId = &#63; or throws a <code>NoSuchInventoryRepositoryException</code> if it
     * could not be found.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySerialNumberAndStatus(String serialNumber, int status, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySerialNumberAndStatus(serialNumber, status, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberAndStatus(String serialNumber, int status, long companyId)
    {
        return getPersistence().fetchBySerialNumberAndStatus(serialNumber, status, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberAndStatus(String serialNumber, int status, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySerialNumberAndStatus(serialNumber, status, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and status = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeBySerialNumberAndStatus(String serialNumber, int status, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeBySerialNumberAndStatus(serialNumber, status, companyId);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and status
     * = &#63; and companyId = &#63;.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySerialNumberAndStatus(String serialNumber, int status, long companyId)
    {
        return getPersistence().countBySerialNumberAndStatus(serialNumber, status, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and companyId = &#63;
     * or throws a <code>NoSuchInventoryRepositoryException</code> if it could not be
     * found.
     *
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySerialNumber(String serialNumber, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySerialNumber(serialNumber, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumber(String serialNumber, long companyId)
    {
        return getPersistence().fetchBySerialNumber(serialNumber, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumber(String serialNumber, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySerialNumber(serialNumber, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and companyId = &#63;
     * from the database.
     *
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeBySerialNumber(String serialNumber, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeBySerialNumber(serialNumber, companyId);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * companyId = &#63;.
     *
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySerialNumber(String serialNumber, long companyId)
    {
        return getPersistence().countBySerialNumber(serialNumber, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * and companyId = &#63; or throws a <code>NoSuchInventoryRepositoryException</code>
     * if it could not be found.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySerialNumberAndSubscriberIndex(serialNumber, userIndex, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, long companyId)
    {
        return getPersistence().fetchBySerialNumberAndSubscriberIndex(serialNumber, userIndex, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchBySerialNumberAndSubscriberIndex(serialNumber, userIndex, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeBySerialNumberAndSubscriberIndex(serialNumber, userIndex, companyId);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, long companyId)
    {
        return getPersistence().countBySerialNumberAndSubscriberIndex(serialNumber, userIndex, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex,
            long companyId) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex,
            long companyId)
    {
        return getPersistence().fetchBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex, companyId);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex, companyId, useFinderCache);
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the inventory repository that was removed
     */
    public static InventoryRepository removeBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex,
            long companyId) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().removeBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex, companyId);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * location = &#63; and userIndex = &#63; and companyId = &#63;.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex, long companyId)
    {
        return getPersistence().countBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex, companyId);
    }


    /**
     * Returns all the inventory repositories where userIndex = &#63; and reservedCapacity
     * &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @return the matching inventory repositories
     */
    public static List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, long companyId)
    {
        return getPersistence().findBySubscriberReservedInventories(userIndex, reservedCapacity, companyId);
    }


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public static List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, long companyId, int start,
            int end)
    {
        return getPersistence().findBySubscriberReservedInventories(userIndex, reservedCapacity, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, long companyId, int start,
            int end, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findBySubscriberReservedInventories(userIndex, reservedCapacity, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, long companyId, int start,
            int end, OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberReservedInventories(userIndex, reservedCapacity, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySubscriberReservedInventories_First(long userIndex, int reservedCapacity, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySubscriberReservedInventories_First(userIndex, reservedCapacity, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySubscriberReservedInventories_First(long userIndex, int reservedCapacity, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchBySubscriberReservedInventories_First(userIndex, reservedCapacity, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findBySubscriberReservedInventories_Last(long userIndex, int reservedCapacity, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySubscriberReservedInventories_Last(userIndex, reservedCapacity, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchBySubscriberReservedInventories_Last(long userIndex, int reservedCapacity, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchBySubscriberReservedInventories_Last(userIndex, reservedCapacity, companyId, orderByComparator);
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and reservedCapacity &ge;
     * &#63; and companyId = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository[] findBySubscriberReservedInventories_PrevAndNext(long inventoryRepositoryIndex, long userIndex,
            int reservedCapacity, long companyId, OrderByComparator<InventoryRepository> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findBySubscriberReservedInventories_PrevAndNext(inventoryRepositoryIndex, userIndex, reservedCapacity, companyId,
                orderByComparator);
    }


    /**
     * Removes all the inventory repositories where userIndex = &#63; and reservedCapacity
     * &ge; &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     */
    public static void removeBySubscriberReservedInventories(long userIndex, int reservedCapacity, long companyId)
    {
        getPersistence().removeBySubscriberReservedInventories(userIndex, reservedCapacity, companyId);
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and
     * reservedCapacity &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countBySubscriberReservedInventories(long userIndex, int reservedCapacity, long companyId)
    {
        return getPersistence().countBySubscriberReservedInventories(userIndex, reservedCapacity, companyId);
    }


    /**
     * Returns all the inventory repositories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory repositories
     */
    public static List<InventoryRepository> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the inventory repositories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public static List<InventoryRepository> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public static List<InventoryRepository> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory repository in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByCompanyId_First(long companyId, OrderByComparator<InventoryRepository> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first inventory repository in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByCompanyId_First(long companyId, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public static InventoryRepository findByCompanyId_Last(long companyId, OrderByComparator<InventoryRepository> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory repository in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public static InventoryRepository fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where companyId = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository[] findByCompanyId_PrevAndNext(long inventoryRepositoryIndex, long companyId,
            OrderByComparator<InventoryRepository> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(inventoryRepositoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory repositories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of inventory repositories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory repositories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the inventory repository in the entity cache if it is enabled.
     *
     * @param inventoryRepository the inventory repository
     */
    public static void cacheResult(InventoryRepository inventoryRepository)
    {
        getPersistence().cacheResult(inventoryRepository);
    }


    /**
     * Caches the inventory repositories in the entity cache if it is enabled.
     *
     * @param inventoryRepositories the inventory repositories
     */
    public static void cacheResult(List<InventoryRepository> inventoryRepositories)
    {
        getPersistence().cacheResult(inventoryRepositories);
    }


    /**
     * Creates a new inventory repository with the primary key. Does not add the inventory
     * repository to the database.
     *
     * @param inventoryRepositoryIndex the primary key for the new inventory repository
     * @return the new inventory repository
     */
    public static InventoryRepository create(long inventoryRepositoryIndex)
    {
        return getPersistence().create(inventoryRepositoryIndex);
    }


    /**
     * Removes the inventory repository with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository that was removed
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository remove(long inventoryRepositoryIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().remove(inventoryRepositoryIndex);
    }


    public static InventoryRepository updateImpl(InventoryRepository inventoryRepository)
    {
        return getPersistence().updateImpl(inventoryRepository);
    }


    /**
     * Returns the inventory repository with the primary key or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public static InventoryRepository findByPrimaryKey(long inventoryRepositoryIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException
    {
        return getPersistence().findByPrimaryKey(inventoryRepositoryIndex);
    }


    /**
     * Returns the inventory repository with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository, or <code>null</code> if a inventory repository
     *         with the primary key could not be found
     */
    public static InventoryRepository fetchByPrimaryKey(long inventoryRepositoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(inventoryRepositoryIndex);
    }


    /**
     * Returns all the inventory repositories.
     *
     * @return the inventory repositories
     */
    public static List<InventoryRepository> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the inventory repositories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of inventory repositories
     */
    public static List<InventoryRepository> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the inventory repositories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory repositories
     */
    public static List<InventoryRepository> findAll(int start, int end, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory repositories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory repositories
     */
    public static List<InventoryRepository> findAll(int start, int end, OrderByComparator<InventoryRepository> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the inventory repositories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of inventory repositories.
     *
     * @return the number of inventory repositories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InventoryRepositoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InventoryRepositoryPersistence, InventoryRepositoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InventoryRepositoryPersistence.class);
        ServiceTracker<InventoryRepositoryPersistence, InventoryRepositoryPersistence> serviceTracker = new ServiceTracker<InventoryRepositoryPersistence, InventoryRepositoryPersistence>(
                bundle.getBundleContext(), InventoryRepositoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}