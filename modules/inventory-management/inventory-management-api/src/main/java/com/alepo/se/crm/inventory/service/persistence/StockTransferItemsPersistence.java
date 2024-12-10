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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException;
import com.alepo.se.crm.inventory.model.StockTransferItems;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the stock transfer items service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferItemsUtil
 * @generated
 */
@ProviderType
public interface StockTransferItemsPersistence extends BasePersistence<StockTransferItems>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * StockTransferItemsUtil} to access the stock transfer items persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the stock transfer itemses where noteIndex = &#63; and companyId =
     * &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @return the matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId);


    /**
     * Returns a range of all the stock transfer itemses where noteIndex = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer itemses where noteIndex = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer itemses where noteIndex = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    public StockTransferItems findByNoteIndex_First(long noteIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException;


    /**
     * Returns the first stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    public StockTransferItems fetchByNoteIndex_First(long noteIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns the last stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    public StockTransferItems findByNoteIndex_Last(long noteIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException;


    /**
     * Returns the last stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    public StockTransferItems fetchByNoteIndex_Last(long noteIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns the stock transfer itemses before and after the current stock transfer
     * items in the ordered set where noteIndex = &#63; and companyId = &#63;.
     *
     * @param transferItemIndex the primary key of the current stock transfer items
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    public StockTransferItems[] findByNoteIndex_PrevAndNext(long transferItemIndex, long noteIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException;


    /**
     * Removes all the stock transfer itemses where noteIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     */
    public void removeByNoteIndex(long noteIndex, long companyId);


    /**
     * Returns the number of stock transfer itemses where noteIndex = &#63; and companyId
     * = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @return the number of matching stock transfer itemses
     */
    public int countByNoteIndex(long noteIndex, long companyId);


    /**
     * Returns all the stock transfer itemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByCompanyId(long companyId);


    /**
     * Returns a range of all the stock transfer itemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer itemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer itemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer itemses
     */
    public java.util.List<StockTransferItems> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    public StockTransferItems findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException;


    /**
     * Returns the first stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    public StockTransferItems fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns the last stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    public StockTransferItems findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException;


    /**
     * Returns the last stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    public StockTransferItems fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns the stock transfer itemses before and after the current stock transfer
     * items in the ordered set where companyId = &#63;.
     *
     * @param transferItemIndex the primary key of the current stock transfer items
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    public StockTransferItems[] findByCompanyId_PrevAndNext(long transferItemIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException;


    /**
     * Removes all the stock transfer itemses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of stock transfer itemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer itemses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the stock transfer items in the entity cache if it is enabled.
     *
     * @param stockTransferItems the stock transfer items
     */
    public void cacheResult(StockTransferItems stockTransferItems);


    /**
     * Caches the stock transfer itemses in the entity cache if it is enabled.
     *
     * @param stockTransferItemses the stock transfer itemses
     */
    public void cacheResult(java.util.List<StockTransferItems> stockTransferItemses);


    /**
     * Creates a new stock transfer items with the primary key. Does not add the stock
     * transfer items to the database.
     *
     * @param transferItemIndex the primary key for the new stock transfer items
     * @return the new stock transfer items
     */
    public StockTransferItems create(long transferItemIndex);


    /**
     * Removes the stock transfer items with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items that was removed
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    public StockTransferItems remove(long transferItemIndex) throws NoSuchStockTransferItemsException;


    public StockTransferItems updateImpl(StockTransferItems stockTransferItems);


    /**
     * Returns the stock transfer items with the primary key or throws a
     * <code>NoSuchStockTransferItemsException</code> if it could not be found.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    public StockTransferItems findByPrimaryKey(long transferItemIndex) throws NoSuchStockTransferItemsException;


    /**
     * Returns the stock transfer items with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items, or <code>null</code> if a stock transfer items
     *         with the primary key could not be found
     */
    public StockTransferItems fetchByPrimaryKey(long transferItemIndex);


    /**
     * Returns all the stock transfer itemses.
     *
     * @return the stock transfer itemses
     */
    public java.util.List<StockTransferItems> findAll();


    /**
     * Returns a range of all the stock transfer itemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of stock transfer itemses
     */
    public java.util.List<StockTransferItems> findAll(int start, int end);


    /**
     * Returns an ordered range of all the stock transfer itemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer itemses
     */
    public java.util.List<StockTransferItems> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer itemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer itemses
     */
    public java.util.List<StockTransferItems> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the stock transfer itemses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of stock transfer itemses.
     *
     * @return the number of stock transfer itemses
     */
    public int countAll();
}