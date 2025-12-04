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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.model.InventoryRepository;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the inventory repository service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryUtil
 * @generated
 */
@ProviderType
public interface InventoryRepositoryPersistence extends BasePersistence<InventoryRepository>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InventoryRepositoryUtil} to access the inventory repository persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the inventory repositories where userIndex = &#63; and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @return the matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventory(long userIndex, int status);


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * status = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventory(long userIndex, int status, int start, int end);


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and status = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventory(long userIndex, int status, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and status = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventory(long userIndex, int status, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByUserInventory_First(long userIndex, int status,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByUserInventory_First(long userIndex, int status,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByUserInventory_Last(long userIndex, int status,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByUserInventory_Last(long userIndex, int status,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and status = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository[] findByUserInventory_PrevAndNext(long inventoryRepositoryIndex, long userIndex, int status,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Removes all the inventory repositories where userIndex = &#63; and status = &#63;
     * from the database.
     *
     * @param userIndex the user index
     * @param status the status
     */
    public void removeByUserInventory(long userIndex, int status);


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and status =
     * &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @return the number of matching inventory repositories
     */
    public int countByUserInventory(long userIndex, int status);


    /**
     * Returns all the inventory repositories where location = &#63;.
     *
     * @param location the location
     * @return the matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByAffiliateInventories(String location);


    /**
     * Returns a range of all the inventory repositories where location = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByAffiliateInventories(String location, int start, int end);


    /**
     * Returns an ordered range of all the inventory repositories where location = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByAffiliateInventories(String location, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns an ordered range of all the inventory repositories where location = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByAffiliateInventories(String location, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByAffiliateInventories_First(String location,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the first inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByAffiliateInventories_First(String location,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the last inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByAffiliateInventories_Last(String location,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the last inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByAffiliateInventories_Last(String location,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where location = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository[] findByAffiliateInventories_PrevAndNext(long inventoryRepositoryIndex, String location,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Removes all the inventory repositories where location = &#63; from the database.
     *
     * @param location the location
     */
    public void removeByAffiliateInventories(String location);


    /**
     * Returns the number of inventory repositories where location = &#63;.
     *
     * @param location the location
     * @return the number of matching inventory repositories
     */
    public int countByAffiliateInventories(String location);


    /**
     * Returns all the inventory repositories where userIndex = &#63; and dateOfUse &ne;
     * &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex);


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, int start, int end);


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status,
            int inventoryTypeIndex, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByUserInventoryByInventoryTypeIndex_First(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByUserInventoryByInventoryTypeIndex_First(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByUserInventoryByInventoryTypeIndex_Last(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByUserInventoryByInventoryTypeIndex_Last(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and dateOfUse &ne; &#63; and
     * status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository[] findByUserInventoryByInventoryTypeIndex_PrevAndNext(long inventoryRepositoryIndex, long userIndex, Date dateOfUse,
            int status, int inventoryTypeIndex, com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException;


    /**
     * Removes all the inventory repositories where userIndex = &#63; and dateOfUse &ne;
     * &#63; and status = &#63; and inventoryTypeIndex = &#63; from the database.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     */
    public void removeByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex);


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and dateOfUse
     * &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory repositories
     */
    public int countByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex);


    /**
     * Returns all the inventory repositories where inventoryTypeIndex = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByInventoryType(int inventoryTypeIndex);


    /**
     * Returns a range of all the inventory repositories where inventoryTypeIndex = &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, int start, int end);


    /**
     * Returns an ordered range of all the inventory repositories where inventoryTypeIndex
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns an ordered range of all the inventory repositories where inventoryTypeIndex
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory repository in the ordered set where inventoryTypeIndex
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByInventoryType_First(int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the first inventory repository in the ordered set where inventoryTypeIndex
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByInventoryType_First(int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the last inventory repository in the ordered set where inventoryTypeIndex =
     * &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByInventoryType_Last(int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the last inventory repository in the ordered set where inventoryTypeIndex =
     * &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByInventoryType_Last(int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where inventoryTypeIndex = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository[] findByInventoryType_PrevAndNext(long inventoryRepositoryIndex, int inventoryTypeIndex,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Removes all the inventory repositories where inventoryTypeIndex = &#63; from the
     * database.
     *
     * @param inventoryTypeIndex the inventory type index
     */
    public void removeByInventoryType(int inventoryTypeIndex);


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory repositories
     */
    public int countByInventoryType(int inventoryTypeIndex);


    /**
     * Returns the inventory repository where inventoryItem = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryItem the inventory item
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByInventoryItem(String inventoryItem) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where inventoryItem = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryItem the inventory item
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByInventoryItem(String inventoryItem);


    /**
     * Returns the inventory repository where inventoryItem = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param inventoryItem the inventory item
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByInventoryItem(String inventoryItem, boolean useFinderCache);


    /**
     * Removes the inventory repository where inventoryItem = &#63; from the database.
     *
     * @param inventoryItem the inventory item
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeByInventoryItem(String inventoryItem) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where inventoryItem = &#63;.
     *
     * @param inventoryItem the inventory item
     * @return the number of matching inventory repositories
     */
    public int countByInventoryItem(String inventoryItem);


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; or throws a <code>NoSuchInventoryRepositoryException</code> if it could not
     * be found.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySubscriberAndInventory(long userIndex, int inventoryTypeIndex) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySubscriberAndInventory(long userIndex, int inventoryTypeIndex);


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, boolean useFinderCache);


    /**
     * Removes the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeBySubscriberAndInventory(long userIndex, int inventoryTypeIndex) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and
     * inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory repositories
     */
    public int countBySubscriberAndInventory(long userIndex, int inventoryTypeIndex);


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status)
            throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status);


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status,
            boolean useFinderCache);


    /**
     * Removes the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status)
            throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * serialNumber = &#63; and location = &#63; and status = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the number of matching inventory repositories
     */
    public int countByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status);


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findByRandomAvailableInventory(int inventoryTypeIndex, String location, int status)
            throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByRandomAvailableInventory(int inventoryTypeIndex, String location, int status);


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, boolean useFinderCache);


    /**
     * Removes the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeByRandomAvailableInventory(int inventoryTypeIndex, String location, int status)
            throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * location = &#63; and status = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the number of matching inventory repositories
     */
    public int countByRandomAvailableInventory(int inventoryTypeIndex, String location, int status);


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63; or
     * throws a <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySerialNumberAndLocation(String serialNumber, String location) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberAndLocation(String serialNumber, String location);


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberAndLocation(String serialNumber, String location, boolean useFinderCache);


    /**
     * Removes the inventory repository where serialNumber = &#63; and location = &#63;
     * from the database.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeBySerialNumberAndLocation(String serialNumber, String location) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * location = &#63;.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the number of matching inventory repositories
     */
    public int countBySerialNumberAndLocation(String serialNumber, String location);


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; or
     * throws a <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySerialNumberAndStatus(String serialNumber, int status) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberAndStatus(String serialNumber, int status);


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberAndStatus(String serialNumber, int status, boolean useFinderCache);


    /**
     * Removes the inventory repository where serialNumber = &#63; and status = &#63; from
     * the database.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeBySerialNumberAndStatus(String serialNumber, int status) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and status
     * = &#63;.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the number of matching inventory repositories
     */
    public int countBySerialNumberAndStatus(String serialNumber, int status);


    /**
     * Returns the inventory repository where serialNumber = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySerialNumber(String serialNumber) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where serialNumber = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumber(String serialNumber);


    /**
     * Returns the inventory repository where serialNumber = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumber(String serialNumber, boolean useFinderCache);


    /**
     * Removes the inventory repository where serialNumber = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeBySerialNumber(String serialNumber) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where serialNumber = &#63;.
     *
     * @param serialNumber the serial number
     * @return the number of matching inventory repositories
     */
    public int countBySerialNumber(String serialNumber);


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * or throws a <code>NoSuchInventoryRepositoryException</code> if it could not be
     * found.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex);


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, boolean useFinderCache);


    /**
     * Removes the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * from the database.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * userIndex = &#63;.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the number of matching inventory repositories
     */
    public int countBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex);


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; or throws a <code>NoSuchInventoryRepositoryException</code>
     * if it could not be found.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex)
            throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex);


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex,
            boolean useFinderCache);


    /**
     * Removes the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the inventory repository that was removed
     */
    public InventoryRepository removeBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex)
            throws NoSuchInventoryRepositoryException;


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * location = &#63; and userIndex = &#63;.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the number of matching inventory repositories
     */
    public int countBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex);


    /**
     * Returns all the inventory repositories where userIndex = &#63; and reservedCapacity
     * &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @return the matching inventory repositories
     */
    public java.util.List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity);


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * reservedCapacity &ge; &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, int start, int end);


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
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
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    public java.util.List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySubscriberReservedInventories_First(long userIndex, int reservedCapacity,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySubscriberReservedInventories_First(long userIndex, int reservedCapacity,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    public InventoryRepository findBySubscriberReservedInventories_Last(long userIndex, int reservedCapacity,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    public InventoryRepository fetchBySubscriberReservedInventories_Last(long userIndex, int reservedCapacity,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and reservedCapacity &ge;
     * &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository[] findBySubscriberReservedInventories_PrevAndNext(long inventoryRepositoryIndex, long userIndex, int reservedCapacity,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException;


    /**
     * Removes all the inventory repositories where userIndex = &#63; and reservedCapacity
     * &ge; &#63; from the database.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     */
    public void removeBySubscriberReservedInventories(long userIndex, int reservedCapacity);


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and
     * reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @return the number of matching inventory repositories
     */
    public int countBySubscriberReservedInventories(long userIndex, int reservedCapacity);


    /**
     * Caches the inventory repository in the entity cache if it is enabled.
     *
     * @param inventoryRepository the inventory repository
     */
    public void cacheResult(InventoryRepository inventoryRepository);


    /**
     * Caches the inventory repositories in the entity cache if it is enabled.
     *
     * @param inventoryRepositories the inventory repositories
     */
    public void cacheResult(java.util.List<InventoryRepository> inventoryRepositories);


    /**
     * Creates a new inventory repository with the primary key. Does not add the inventory
     * repository to the database.
     *
     * @param inventoryRepositoryIndex the primary key for the new inventory repository
     * @return the new inventory repository
     */
    public InventoryRepository create(long inventoryRepositoryIndex);


    /**
     * Removes the inventory repository with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository that was removed
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository remove(long inventoryRepositoryIndex) throws NoSuchInventoryRepositoryException;


    public InventoryRepository updateImpl(InventoryRepository inventoryRepository);


    /**
     * Returns the inventory repository with the primary key or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    public InventoryRepository findByPrimaryKey(long inventoryRepositoryIndex) throws NoSuchInventoryRepositoryException;


    /**
     * Returns the inventory repository with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository, or <code>null</code> if a inventory repository
     *         with the primary key could not be found
     */
    public InventoryRepository fetchByPrimaryKey(long inventoryRepositoryIndex);


    /**
     * Returns all the inventory repositories.
     *
     * @return the inventory repositories
     */
    public java.util.List<InventoryRepository> findAll();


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
    public java.util.List<InventoryRepository> findAll(int start, int end);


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
    public java.util.List<InventoryRepository> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator);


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
    public java.util.List<InventoryRepository> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the inventory repositories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of inventory repositories.
     *
     * @return the number of inventory repositories
     */
    public int countAll();
}