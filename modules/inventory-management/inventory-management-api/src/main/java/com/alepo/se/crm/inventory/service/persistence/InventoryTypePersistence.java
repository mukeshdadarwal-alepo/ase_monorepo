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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryType;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the inventory type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeUtil
 * @generated
 */
@ProviderType
public interface InventoryTypePersistence extends BasePersistence<InventoryType>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InventoryTypeUtil} to access the inventory type persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the inventory type where inventoryTypeName = &#63; or throws a
     * <code>NoSuchInventoryTypeException</code> if it could not be found.
     *
     * @param inventoryTypeName the inventory type name
     * @return the matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByInventoryTypeName(String inventoryTypeName) throws NoSuchInventoryTypeException;


    /**
     * Returns the inventory type where inventoryTypeName = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeName the inventory type name
     * @return the matching inventory type, or <code>null</code> if a matching inventory
     *         type could not be found
     */
    public InventoryType fetchByInventoryTypeName(String inventoryTypeName);


    /**
     * Returns the inventory type where inventoryTypeName = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param inventoryTypeName the inventory type name
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory type, or <code>null</code> if a matching inventory
     *         type could not be found
     */
    public InventoryType fetchByInventoryTypeName(String inventoryTypeName, boolean useFinderCache);


    /**
     * Removes the inventory type where inventoryTypeName = &#63; from the database.
     *
     * @param inventoryTypeName the inventory type name
     * @return the inventory type that was removed
     */
    public InventoryType removeByInventoryTypeName(String inventoryTypeName) throws NoSuchInventoryTypeException;


    /**
     * Returns the number of inventory types where inventoryTypeName = &#63;.
     *
     * @param inventoryTypeName the inventory type name
     * @return the number of matching inventory types
     */
    public int countByInventoryTypeName(String inventoryTypeName);


    /**
     * Returns all the inventory types where category = &#63; and subcategory = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @return the matching inventory types
     */
    public java.util.List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory);


    /**
     * Returns a range of all the inventory types where category = &#63; and subcategory =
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
     * @param subcategory the subcategory
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public java.util.List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, int start, int end);


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
     * subcategory = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
     * subcategory = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * subcategory = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByCategoryAndSubcategory_First(Integer category, Integer subcategory,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * subcategory = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByCategoryAndSubcategory_First(Integer category, Integer subcategory,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * subcategory = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByCategoryAndSubcategory_Last(Integer category, Integer subcategory,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * subcategory = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByCategoryAndSubcategory_Last(Integer category, Integer subcategory,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where category = &#63; and subcategory = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param category the category
     * @param subcategory the subcategory
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType[] findByCategoryAndSubcategory_PrevAndNext(long inventoryTypeIndex, Integer category, Integer subcategory,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Removes all the inventory types where category = &#63; and subcategory = &#63; from
     * the database.
     *
     * @param category the category
     * @param subcategory the subcategory
     */
    public void removeByCategoryAndSubcategory(Integer category, Integer subcategory);


    /**
     * Returns the number of inventory types where category = &#63; and subcategory =
     * &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @return the number of matching inventory types
     */
    public int countByCategoryAndSubcategory(Integer category, Integer subcategory);


    /**
     * Returns all the inventory types where category = &#63;.
     *
     * @param category the category
     * @return the matching inventory types
     */
    public java.util.List<InventoryType> findByCategory(Integer category);


    /**
     * Returns a range of all the inventory types where category = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public java.util.List<InventoryType> findByCategory(Integer category, int start, int end);


    /**
     * Returns an ordered range of all the inventory types where category = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByCategory(Integer category, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns an ordered range of all the inventory types where category = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByCategory(Integer category, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory type in the ordered set where category = &#63;.
     *
     * @param category the category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByCategory_First(Integer category, com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException;


    /**
     * Returns the first inventory type in the ordered set where category = &#63;.
     *
     * @param category the category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByCategory_First(Integer category, com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the last inventory type in the ordered set where category = &#63;.
     *
     * @param category the category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByCategory_Last(Integer category, com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException;


    /**
     * Returns the last inventory type in the ordered set where category = &#63;.
     *
     * @param category the category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByCategory_Last(Integer category, com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where category = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param category the category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType[] findByCategory_PrevAndNext(long inventoryTypeIndex, Integer category,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Removes all the inventory types where category = &#63; from the database.
     *
     * @param category the category
     */
    public void removeByCategory(Integer category);


    /**
     * Returns the number of inventory types where category = &#63;.
     *
     * @param category the category
     * @return the number of matching inventory types
     */
    public int countByCategory(Integer category);


    /**
     * Returns all the inventory types where isSaleable = &#63;.
     *
     * @param isSaleable the is saleable
     * @return the matching inventory types
     */
    public java.util.List<InventoryType> findByIsSaleable(boolean isSaleable);


    /**
     * Returns a range of all the inventory types where isSaleable = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public java.util.List<InventoryType> findByIsSaleable(boolean isSaleable, int start, int end);


    /**
     * Returns an ordered range of all the inventory types where isSaleable = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByIsSaleable(boolean isSaleable, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns an ordered range of all the inventory types where isSaleable = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByIsSaleable(boolean isSaleable, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory type in the ordered set where isSaleable = &#63;.
     *
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByIsSaleable_First(boolean isSaleable, com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException;


    /**
     * Returns the first inventory type in the ordered set where isSaleable = &#63;.
     *
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByIsSaleable_First(boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the last inventory type in the ordered set where isSaleable = &#63;.
     *
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByIsSaleable_Last(boolean isSaleable, com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException;


    /**
     * Returns the last inventory type in the ordered set where isSaleable = &#63;.
     *
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByIsSaleable_Last(boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where isSaleable = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType[] findByIsSaleable_PrevAndNext(long inventoryTypeIndex, boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Removes all the inventory types where isSaleable = &#63; from the database.
     *
     * @param isSaleable the is saleable
     */
    public void removeByIsSaleable(boolean isSaleable);


    /**
     * Returns the number of inventory types where isSaleable = &#63;.
     *
     * @param isSaleable the is saleable
     * @return the number of matching inventory types
     */
    public int countByIsSaleable(boolean isSaleable);


    /**
     * Returns all the inventory types where saleableTag = &#63; and isSaleable = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @return the matching inventory types
     */
    public java.util.List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable);


    /**
     * Returns a range of all the inventory types where saleableTag = &#63; and isSaleable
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
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public java.util.List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, int start, int end);


    /**
     * Returns an ordered range of all the inventory types where saleableTag = &#63; and
     * isSaleable = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns an ordered range of all the inventory types where saleableTag = &#63; and
     * isSaleable = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findBySaleableTag_First(String saleableTag, boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Returns the first inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchBySaleableTag_First(String saleableTag, boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the last inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findBySaleableTag_Last(String saleableTag, boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Returns the last inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchBySaleableTag_Last(String saleableTag, boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where saleableTag = &#63; and isSaleable = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType[] findBySaleableTag_PrevAndNext(long inventoryTypeIndex, String saleableTag, boolean isSaleable,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Removes all the inventory types where saleableTag = &#63; and isSaleable = &#63;
     * from the database.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     */
    public void removeBySaleableTag(String saleableTag, boolean isSaleable);


    /**
     * Returns the number of inventory types where saleableTag = &#63; and isSaleable =
     * &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @return the number of matching inventory types
     */
    public int countBySaleableTag(String saleableTag, boolean isSaleable);


    /**
     * Returns all the inventory types where isAutoAccept = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @return the matching inventory types
     */
    public java.util.List<InventoryType> findByisAutoAccept(boolean isAutoAccept);


    /**
     * Returns a range of all the inventory types where isAutoAccept = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    public java.util.List<InventoryType> findByisAutoAccept(boolean isAutoAccept, int start, int end);


    /**
     * Returns an ordered range of all the inventory types where isAutoAccept = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByisAutoAccept(boolean isAutoAccept, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns an ordered range of all the inventory types where isAutoAccept = &#63;.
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
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    public java.util.List<InventoryType> findByisAutoAccept(boolean isAutoAccept, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory type in the ordered set where isAutoAccept = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByisAutoAccept_First(boolean isAutoAccept,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Returns the first inventory type in the ordered set where isAutoAccept = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByisAutoAccept_First(boolean isAutoAccept,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the last inventory type in the ordered set where isAutoAccept = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    public InventoryType findByisAutoAccept_Last(boolean isAutoAccept,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Returns the last inventory type in the ordered set where isAutoAccept = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    public InventoryType fetchByisAutoAccept_Last(boolean isAutoAccept,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where isAutoAccept = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param isAutoAccept the is auto accept
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType[] findByisAutoAccept_PrevAndNext(long inventoryTypeIndex, boolean isAutoAccept,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException;


    /**
     * Removes all the inventory types where isAutoAccept = &#63; from the database.
     *
     * @param isAutoAccept the is auto accept
     */
    public void removeByisAutoAccept(boolean isAutoAccept);


    /**
     * Returns the number of inventory types where isAutoAccept = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @return the number of matching inventory types
     */
    public int countByisAutoAccept(boolean isAutoAccept);


    /**
     * Caches the inventory type in the entity cache if it is enabled.
     *
     * @param inventoryType the inventory type
     */
    public void cacheResult(InventoryType inventoryType);


    /**
     * Caches the inventory types in the entity cache if it is enabled.
     *
     * @param inventoryTypes the inventory types
     */
    public void cacheResult(java.util.List<InventoryType> inventoryTypes);


    /**
     * Creates a new inventory type with the primary key. Does not add the inventory type
     * to the database.
     *
     * @param inventoryTypeIndex the primary key for the new inventory type
     * @return the new inventory type
     */
    public InventoryType create(long inventoryTypeIndex);


    /**
     * Removes the inventory type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type that was removed
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType remove(long inventoryTypeIndex) throws NoSuchInventoryTypeException;


    public InventoryType updateImpl(InventoryType inventoryType);


    /**
     * Returns the inventory type with the primary key or throws a
     * <code>NoSuchInventoryTypeException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    public InventoryType findByPrimaryKey(long inventoryTypeIndex) throws NoSuchInventoryTypeException;


    /**
     * Returns the inventory type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type, or <code>null</code> if a inventory type with the
     *         primary key could not be found
     */
    public InventoryType fetchByPrimaryKey(long inventoryTypeIndex);


    /**
     * Returns all the inventory types.
     *
     * @return the inventory types
     */
    public java.util.List<InventoryType> findAll();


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
    public java.util.List<InventoryType> findAll(int start, int end);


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
    public java.util.List<InventoryType> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator);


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
    public java.util.List<InventoryType> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the inventory types from the database.
     */
    public void removeAll();


    /**
     * Returns the number of inventory types.
     *
     * @return the number of inventory types
     */
    public int countAll();
}