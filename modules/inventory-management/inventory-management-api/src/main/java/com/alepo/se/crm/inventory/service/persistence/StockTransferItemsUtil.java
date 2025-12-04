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

import com.alepo.se.crm.inventory.model.StockTransferItems;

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
 * The persistence utility for the stock transfer items service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.StockTransferItemsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferItemsPersistence
 * @generated
 */
public class StockTransferItemsUtil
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
    public static void clearCache(StockTransferItems stockTransferItems)
    {
        getPersistence().clearCache(stockTransferItems);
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
    public static Map<Serializable, StockTransferItems> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<StockTransferItems> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<StockTransferItems> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<StockTransferItems> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static StockTransferItems update(StockTransferItems stockTransferItems)
    {
        return getPersistence().update(stockTransferItems);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static StockTransferItems update(StockTransferItems stockTransferItems, ServiceContext serviceContext)
    {
        return getPersistence().update(stockTransferItems, serviceContext);
    }


    /**
     * Returns all the stock transfer itemses where noteIndex = &#63; and companyId =
     * &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @return the matching stock transfer itemses
     */
    public static List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId)
    {
        return getPersistence().findByNoteIndex(noteIndex, companyId);
    }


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
    public static List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end)
    {
        return getPersistence().findByNoteIndex(noteIndex, companyId, start, end);
    }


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
    public static List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().findByNoteIndex(noteIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByNoteIndex(noteIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static StockTransferItems findByNoteIndex_First(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByNoteIndex_First(noteIndex, companyId, orderByComparator);
    }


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
    public static StockTransferItems fetchByNoteIndex_First(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().fetchByNoteIndex_First(noteIndex, companyId, orderByComparator);
    }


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
    public static StockTransferItems findByNoteIndex_Last(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByNoteIndex_Last(noteIndex, companyId, orderByComparator);
    }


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
    public static StockTransferItems fetchByNoteIndex_Last(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().fetchByNoteIndex_Last(noteIndex, companyId, orderByComparator);
    }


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
    public static StockTransferItems[] findByNoteIndex_PrevAndNext(long transferItemIndex, long noteIndex, long companyId,
            OrderByComparator<StockTransferItems> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByNoteIndex_PrevAndNext(transferItemIndex, noteIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer itemses where noteIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     */
    public static void removeByNoteIndex(long noteIndex, long companyId)
    {
        getPersistence().removeByNoteIndex(noteIndex, companyId);
    }


    /**
     * Returns the number of stock transfer itemses where noteIndex = &#63; and companyId
     * = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @return the number of matching stock transfer itemses
     */
    public static int countByNoteIndex(long noteIndex, long companyId)
    {
        return getPersistence().countByNoteIndex(noteIndex, companyId);
    }


    /**
     * Returns all the stock transfer itemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer itemses
     */
    public static List<StockTransferItems> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<StockTransferItems> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<StockTransferItems> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<StockTransferItems> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static StockTransferItems findByCompanyId_First(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    public static StockTransferItems fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static StockTransferItems findByCompanyId_Last(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    public static StockTransferItems fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static StockTransferItems[] findByCompanyId_PrevAndNext(long transferItemIndex, long companyId,
            OrderByComparator<StockTransferItems> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(transferItemIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer itemses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of stock transfer itemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer itemses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the stock transfer items in the entity cache if it is enabled.
     *
     * @param stockTransferItems the stock transfer items
     */
    public static void cacheResult(StockTransferItems stockTransferItems)
    {
        getPersistence().cacheResult(stockTransferItems);
    }


    /**
     * Caches the stock transfer itemses in the entity cache if it is enabled.
     *
     * @param stockTransferItemses the stock transfer itemses
     */
    public static void cacheResult(List<StockTransferItems> stockTransferItemses)
    {
        getPersistence().cacheResult(stockTransferItemses);
    }


    /**
     * Creates a new stock transfer items with the primary key. Does not add the stock
     * transfer items to the database.
     *
     * @param transferItemIndex the primary key for the new stock transfer items
     * @return the new stock transfer items
     */
    public static StockTransferItems create(long transferItemIndex)
    {
        return getPersistence().create(transferItemIndex);
    }


    /**
     * Removes the stock transfer items with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items that was removed
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    public static StockTransferItems remove(long transferItemIndex) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().remove(transferItemIndex);
    }


    public static StockTransferItems updateImpl(StockTransferItems stockTransferItems)
    {
        return getPersistence().updateImpl(stockTransferItems);
    }


    /**
     * Returns the stock transfer items with the primary key or throws a
     * <code>NoSuchStockTransferItemsException</code> if it could not be found.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    public static StockTransferItems findByPrimaryKey(long transferItemIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException
    {
        return getPersistence().findByPrimaryKey(transferItemIndex);
    }


    /**
     * Returns the stock transfer items with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items, or <code>null</code> if a stock transfer items
     *         with the primary key could not be found
     */
    public static StockTransferItems fetchByPrimaryKey(long transferItemIndex)
    {
        return getPersistence().fetchByPrimaryKey(transferItemIndex);
    }


    /**
     * Returns all the stock transfer itemses.
     *
     * @return the stock transfer itemses
     */
    public static List<StockTransferItems> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<StockTransferItems> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<StockTransferItems> findAll(int start, int end, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<StockTransferItems> findAll(int start, int end, OrderByComparator<StockTransferItems> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the stock transfer itemses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of stock transfer itemses.
     *
     * @return the number of stock transfer itemses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static StockTransferItemsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<StockTransferItemsPersistence, StockTransferItemsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(StockTransferItemsPersistence.class);
        ServiceTracker<StockTransferItemsPersistence, StockTransferItemsPersistence> serviceTracker = new ServiceTracker<StockTransferItemsPersistence, StockTransferItemsPersistence>(
                bundle.getBundleContext(), StockTransferItemsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}