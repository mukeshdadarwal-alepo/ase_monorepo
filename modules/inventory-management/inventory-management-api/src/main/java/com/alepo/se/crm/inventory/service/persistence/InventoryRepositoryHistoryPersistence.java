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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException;
import com.alepo.se.crm.inventory.model.InventoryRepositoryHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the inventory repository history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryHistoryUtil
 * @generated
 */
@ProviderType
public interface InventoryRepositoryHistoryPersistence extends BasePersistence<InventoryRepositoryHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InventoryRepositoryHistoryUtil} to access the inventory repository history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the inventory repository histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory repository histories
     */
    public java.util.List<InventoryRepositoryHistory> findByCompanyId(long companyId);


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
    public java.util.List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator);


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
    public java.util.List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator, boolean useFinderCache);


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
    public InventoryRepositoryHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws NoSuchInventoryRepositoryHistoryException;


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
    public InventoryRepositoryHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator);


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
    public InventoryRepositoryHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws NoSuchInventoryRepositoryHistoryException;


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
    public InventoryRepositoryHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator);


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
    public InventoryRepositoryHistory[] findByCompanyId_PrevAndNext(long inventoryRepositoryHistoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws NoSuchInventoryRepositoryHistoryException;


    /**
     * Removes all the inventory repository histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of inventory repository histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory repository histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the inventory repository history in the entity cache if it is enabled.
     *
     * @param inventoryRepositoryHistory the inventory repository history
     */
    public void cacheResult(InventoryRepositoryHistory inventoryRepositoryHistory);


    /**
     * Caches the inventory repository histories in the entity cache if it is enabled.
     *
     * @param inventoryRepositoryHistories the inventory repository histories
     */
    public void cacheResult(java.util.List<InventoryRepositoryHistory> inventoryRepositoryHistories);


    /**
     * Creates a new inventory repository history with the primary key. Does not add the
     * inventory repository history to the database.
     *
     * @param inventoryRepositoryHistoryIndex the primary key for the new inventory
     *            repository history
     * @return the new inventory repository history
     */
    public InventoryRepositoryHistory create(long inventoryRepositoryHistoryIndex);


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
    public InventoryRepositoryHistory remove(long inventoryRepositoryHistoryIndex) throws NoSuchInventoryRepositoryHistoryException;


    public InventoryRepositoryHistory updateImpl(InventoryRepositoryHistory inventoryRepositoryHistory);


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
    public InventoryRepositoryHistory findByPrimaryKey(long inventoryRepositoryHistoryIndex) throws NoSuchInventoryRepositoryHistoryException;


    /**
     * Returns the inventory repository history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history, or <code>null</code> if a inventory
     *         repository history with the primary key could not be found
     */
    public InventoryRepositoryHistory fetchByPrimaryKey(long inventoryRepositoryHistoryIndex);


    /**
     * Returns all the inventory repository histories.
     *
     * @return the inventory repository histories
     */
    public java.util.List<InventoryRepositoryHistory> findAll();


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
    public java.util.List<InventoryRepositoryHistory> findAll(int start, int end);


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
    public java.util.List<InventoryRepositoryHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator);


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
    public java.util.List<InventoryRepositoryHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryRepositoryHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the inventory repository histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of inventory repository histories.
     *
     * @return the number of inventory repository histories
     */
    public int countAll();
}