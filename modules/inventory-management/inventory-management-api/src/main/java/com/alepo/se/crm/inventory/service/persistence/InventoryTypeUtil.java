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

import com.alepo.se.crm.inventory.model.InventoryType;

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
 * The persistence utility for the inventory type service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.InventoryTypePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypePersistence
 * @generated
 */
public class InventoryTypeUtil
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
    public static void clearCache(InventoryType inventoryType)
    {
        getPersistence().clearCache(inventoryType);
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
    public static Map<Serializable, InventoryType> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InventoryType> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InventoryType> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InventoryType> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InventoryType update(InventoryType inventoryType)
    {
        return getPersistence().update(inventoryType);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InventoryType update(InventoryType inventoryType, ServiceContext serviceContext)
    {
        return getPersistence().update(inventoryType, serviceContext);
    }


    /**
     * Returns the inventory type where inventoryTypeName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchInventoryTypeException</code> if it could not be found.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByInventoryTypeName(String inventoryTypeName, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByInventoryTypeName(inventoryTypeName, companyId);
    }


    /**
     * Returns the inventory type where inventoryTypeName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the matching inventory type, or <code>null</code> if a matching inventory
     *         type could not be found
     */
    public static InventoryType fetchByInventoryTypeName(String inventoryTypeName, long companyId)
    {
        return getPersistence().fetchByInventoryTypeName(inventoryTypeName, companyId);
    }


    /**
     * Returns the inventory type where inventoryTypeName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory type, or <code>null</code> if a matching inventory
     *         type could not be found
     */
    public static InventoryType fetchByInventoryTypeName(String inventoryTypeName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByInventoryTypeName(inventoryTypeName, companyId, useFinderCache);
    }


    /**
     * Removes the inventory type where inventoryTypeName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the inventory type that was removed
     */
    public static InventoryType removeByInventoryTypeName(String inventoryTypeName, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().removeByInventoryTypeName(inventoryTypeName, companyId);
    }


    /**
     * Returns the number of inventory types where inventoryTypeName = &#63; and companyId
     * = &#63;.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countByInventoryTypeName(String inventoryTypeName, long companyId)
    {
        return getPersistence().countByInventoryTypeName(inventoryTypeName, companyId);
    }


    /**
     * Returns all the inventory types where category = &#63; and subcategory = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @return the matching inventory types
     */
    public static List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId)
    {
        return getPersistence().findByCategoryAndSubcategory(category, subcategory, companyId);
    }


    /**
     * Returns a range of all the inventory types where category = &#63; and subcategory =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public static List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId, int start, int end)
    {
        return getPersistence().findByCategoryAndSubcategory(category, subcategory, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findByCategoryAndSubcategory(category, subcategory, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCategoryAndSubcategory(category, subcategory, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByCategoryAndSubcategory_First(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCategoryAndSubcategory_First(category, subcategory, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByCategoryAndSubcategory_First(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByCategoryAndSubcategory_First(category, subcategory, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByCategoryAndSubcategory_Last(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCategoryAndSubcategory_Last(category, subcategory, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByCategoryAndSubcategory_Last(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByCategoryAndSubcategory_Last(category, subcategory, companyId, orderByComparator);
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where category = &#63; and subcategory = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType[] findByCategoryAndSubcategory_PrevAndNext(long inventoryTypeIndex, Integer category, Integer subcategory,
            long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCategoryAndSubcategory_PrevAndNext(inventoryTypeIndex, category, subcategory, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory types where category = &#63; and subcategory = &#63; and
     * companyId = &#63; from the database.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     */
    public static void removeByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId)
    {
        getPersistence().removeByCategoryAndSubcategory(category, subcategory, companyId);
    }


    /**
     * Returns the number of inventory types where category = &#63; and subcategory =
     * &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId)
    {
        return getPersistence().countByCategoryAndSubcategory(category, subcategory, companyId);
    }


    /**
     * Returns all the inventory types where category = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @return the matching inventory types
     */
    public static List<InventoryType> findByCategory(Integer category, long companyId)
    {
        return getPersistence().findByCategory(category, companyId);
    }


    /**
     * Returns a range of all the inventory types where category = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public static List<InventoryType> findByCategory(Integer category, long companyId, int start, int end)
    {
        return getPersistence().findByCategory(category, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByCategory(Integer category, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findByCategory(category, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByCategory(Integer category, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCategory(category, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByCategory_First(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCategory_First(category, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByCategory_First(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByCategory_First(category, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByCategory_Last(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCategory_Last(category, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByCategory_Last(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByCategory_Last(category, companyId, orderByComparator);
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where category = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType[] findByCategory_PrevAndNext(long inventoryTypeIndex, Integer category, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCategory_PrevAndNext(inventoryTypeIndex, category, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory types where category = &#63; and companyId = &#63; from
     * the database.
     *
     * @param category the category
     * @param companyId the company ID
     */
    public static void removeByCategory(Integer category, long companyId)
    {
        getPersistence().removeByCategory(category, companyId);
    }


    /**
     * Returns the number of inventory types where category = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countByCategory(Integer category, long companyId)
    {
        return getPersistence().countByCategory(category, companyId);
    }


    /**
     * Returns all the inventory types where isSaleable = &#63; and companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the matching inventory types
     */
    public static List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId)
    {
        return getPersistence().findByIsSaleable(isSaleable, companyId);
    }


    /**
     * Returns a range of all the inventory types where isSaleable = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public static List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId, int start, int end)
    {
        return getPersistence().findByIsSaleable(isSaleable, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory types where isSaleable = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findByIsSaleable(isSaleable, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types where isSaleable = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByIsSaleable(isSaleable, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByIsSaleable_First(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByIsSaleable_First(isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByIsSaleable_First(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByIsSaleable_First(isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByIsSaleable_Last(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByIsSaleable_Last(isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByIsSaleable_Last(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByIsSaleable_Last(isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where isSaleable = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType[] findByIsSaleable_PrevAndNext(long inventoryTypeIndex, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByIsSaleable_PrevAndNext(inventoryTypeIndex, isSaleable, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory types where isSaleable = &#63; and companyId = &#63; from
     * the database.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     */
    public static void removeByIsSaleable(boolean isSaleable, long companyId)
    {
        getPersistence().removeByIsSaleable(isSaleable, companyId);
    }


    /**
     * Returns the number of inventory types where isSaleable = &#63; and companyId =
     * &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countByIsSaleable(boolean isSaleable, long companyId)
    {
        return getPersistence().countByIsSaleable(isSaleable, companyId);
    }


    /**
     * Returns all the inventory types where saleableTag = &#63; and isSaleable = &#63;
     * and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the matching inventory types
     */
    public static List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId)
    {
        return getPersistence().findBySaleableTag(saleableTag, isSaleable, companyId);
    }


    /**
     * Returns a range of all the inventory types where saleableTag = &#63; and isSaleable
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public static List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId, int start, int end)
    {
        return getPersistence().findBySaleableTag(saleableTag, isSaleable, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory types where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findBySaleableTag(saleableTag, isSaleable, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySaleableTag(saleableTag, isSaleable, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findBySaleableTag_First(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findBySaleableTag_First(saleableTag, isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchBySaleableTag_First(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchBySaleableTag_First(saleableTag, isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findBySaleableTag_Last(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findBySaleableTag_Last(saleableTag, isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchBySaleableTag_Last(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchBySaleableTag_Last(saleableTag, isSaleable, companyId, orderByComparator);
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where saleableTag = &#63; and isSaleable = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType[] findBySaleableTag_PrevAndNext(long inventoryTypeIndex, String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findBySaleableTag_PrevAndNext(inventoryTypeIndex, saleableTag, isSaleable, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory types where saleableTag = &#63; and isSaleable = &#63;
     * and companyId = &#63; from the database.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     */
    public static void removeBySaleableTag(String saleableTag, boolean isSaleable, long companyId)
    {
        getPersistence().removeBySaleableTag(saleableTag, isSaleable, companyId);
    }


    /**
     * Returns the number of inventory types where saleableTag = &#63; and isSaleable =
     * &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countBySaleableTag(String saleableTag, boolean isSaleable, long companyId)
    {
        return getPersistence().countBySaleableTag(saleableTag, isSaleable, companyId);
    }


    /**
     * Returns all the inventory types where isAutoAccept = &#63; and companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @return the matching inventory types
     */
    public static List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId)
    {
        return getPersistence().findByisAutoAccept(isAutoAccept, companyId);
    }


    /**
     * Returns a range of all the inventory types where isAutoAccept = &#63; and companyId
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public static List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId, int start, int end)
    {
        return getPersistence().findByisAutoAccept(isAutoAccept, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory types where isAutoAccept = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findByisAutoAccept(isAutoAccept, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types where isAutoAccept = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByisAutoAccept(isAutoAccept, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByisAutoAccept_First(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByisAutoAccept_First(isAutoAccept, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByisAutoAccept_First(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByisAutoAccept_First(isAutoAccept, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByisAutoAccept_Last(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByisAutoAccept_Last(isAutoAccept, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByisAutoAccept_Last(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByisAutoAccept_Last(isAutoAccept, companyId, orderByComparator);
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where isAutoAccept = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType[] findByisAutoAccept_PrevAndNext(long inventoryTypeIndex, boolean isAutoAccept, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByisAutoAccept_PrevAndNext(inventoryTypeIndex, isAutoAccept, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory types where isAutoAccept = &#63; and companyId = &#63;
     * from the database.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     */
    public static void removeByisAutoAccept(boolean isAutoAccept, long companyId)
    {
        getPersistence().removeByisAutoAccept(isAutoAccept, companyId);
    }


    /**
     * Returns the number of inventory types where isAutoAccept = &#63; and companyId =
     * &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countByisAutoAccept(boolean isAutoAccept, long companyId)
    {
        return getPersistence().countByisAutoAccept(isAutoAccept, companyId);
    }


    /**
     * Returns all the inventory types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory types
     */
    public static List<InventoryType> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the inventory types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public static List<InventoryType> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByCompanyId(long companyId, int start, int end, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public static List<InventoryType> findByCompanyId(long companyId, int start, int end, OrderByComparator<InventoryType> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByCompanyId_First(long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByCompanyId_First(long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public static InventoryType findByCompanyId_Last(long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public static InventoryType fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType[] findByCompanyId_PrevAndNext(long inventoryTypeIndex, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory types where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of inventory types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the inventory type in the entity cache if it is enabled.
     *
     * @param inventoryType the inventory type
     */
    public static void cacheResult(InventoryType inventoryType)
    {
        getPersistence().cacheResult(inventoryType);
    }


    /**
     * Caches the inventory types in the entity cache if it is enabled.
     *
     * @param inventoryTypes the inventory types
     */
    public static void cacheResult(List<InventoryType> inventoryTypes)
    {
        getPersistence().cacheResult(inventoryTypes);
    }


    /**
     * Creates a new inventory type with the primary key. Does not add the inventory type
     * to the database.
     *
     * @param inventoryTypeIndex the primary key for the new inventory type
     * @return the new inventory type
     */
    public static InventoryType create(long inventoryTypeIndex)
    {
        return getPersistence().create(inventoryTypeIndex);
    }


    /**
     * Removes the inventory type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type that was removed
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType remove(long inventoryTypeIndex) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().remove(inventoryTypeIndex);
    }


    public static InventoryType updateImpl(InventoryType inventoryType)
    {
        return getPersistence().updateImpl(inventoryType);
    }


    /**
     * Returns the inventory type with the primary key or throws a
     * <code>NoSuchInventoryTypeException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public static InventoryType findByPrimaryKey(long inventoryTypeIndex) throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException
    {
        return getPersistence().findByPrimaryKey(inventoryTypeIndex);
    }


    /**
     * Returns the inventory type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type, or <code>null</code> if a inventory type with the
     *         primary key could not be found
     */
    public static InventoryType fetchByPrimaryKey(long inventoryTypeIndex)
    {
        return getPersistence().fetchByPrimaryKey(inventoryTypeIndex);
    }


    /**
     * Returns all the inventory types.
     *
     * @return the inventory types
     */
    public static List<InventoryType> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the inventory types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of inventory types
     */
    public static List<InventoryType> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the inventory types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory types
     */
    public static List<InventoryType> findAll(int start, int end, OrderByComparator<InventoryType> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory types
     */
    public static List<InventoryType> findAll(int start, int end, OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the inventory types from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of inventory types.
     *
     * @return the number of inventory types
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InventoryTypePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InventoryTypePersistence, InventoryTypePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InventoryTypePersistence.class);
        ServiceTracker<InventoryTypePersistence, InventoryTypePersistence> serviceTracker = new ServiceTracker<InventoryTypePersistence, InventoryTypePersistence>(
                bundle.getBundleContext(), InventoryTypePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}