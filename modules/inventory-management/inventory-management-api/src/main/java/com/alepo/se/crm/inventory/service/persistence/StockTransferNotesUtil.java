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

import com.alepo.se.crm.inventory.model.StockTransferNotes;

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
 * The persistence utility for the stock transfer notes service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.StockTransferNotesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNotesPersistence
 * @generated
 */
public class StockTransferNotesUtil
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
    public static void clearCache(StockTransferNotes stockTransferNotes)
    {
        getPersistence().clearCache(stockTransferNotes);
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
    public static Map<Serializable, StockTransferNotes> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<StockTransferNotes> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<StockTransferNotes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<StockTransferNotes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static StockTransferNotes update(StockTransferNotes stockTransferNotes)
    {
        return getPersistence().update(stockTransferNotes);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static StockTransferNotes update(StockTransferNotes stockTransferNotes, ServiceContext serviceContext)
    {
        return getPersistence().update(stockTransferNotes, serviceContext);
    }


    /**
     * Returns all the stock transfer noteses where transferTo = &#63; and companyId =
     * &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @return the matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId)
    {
        return getPersistence().findByAffiliateStock(transferTo, companyId);
    }


    /**
     * Returns a range of all the stock transfer noteses where transferTo = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end)
    {
        return getPersistence().findByAffiliateStock(transferTo, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where transferTo = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().findByAffiliateStock(transferTo, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where transferTo = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAffiliateStock(transferTo, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public static StockTransferNotes findByAffiliateStock_First(String transferTo, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByAffiliateStock_First(transferTo, companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public static StockTransferNotes fetchByAffiliateStock_First(String transferTo, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().fetchByAffiliateStock_First(transferTo, companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public static StockTransferNotes findByAffiliateStock_Last(String transferTo, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByAffiliateStock_Last(transferTo, companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public static StockTransferNotes fetchByAffiliateStock_Last(String transferTo, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().fetchByAffiliateStock_Last(transferTo, companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer noteses before and after the current stock transfer
     * notes in the ordered set where transferTo = &#63; and companyId = &#63;.
     *
     * @param noteIndex the primary key of the current stock transfer notes
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public static StockTransferNotes[] findByAffiliateStock_PrevAndNext(long noteIndex, String transferTo, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByAffiliateStock_PrevAndNext(noteIndex, transferTo, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer noteses where transferTo = &#63; and companyId =
     * &#63; from the database.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     */
    public static void removeByAffiliateStock(String transferTo, long companyId)
    {
        getPersistence().removeByAffiliateStock(transferTo, companyId);
    }


    /**
     * Returns the number of stock transfer noteses where transferTo = &#63; and companyId
     * = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @return the number of matching stock transfer noteses
     */
    public static int countByAffiliateStock(String transferTo, long companyId)
    {
        return getPersistence().countByAffiliateStock(transferTo, companyId);
    }


    /**
     * Returns all the stock transfer noteses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer noteses
     */
    public static List<StockTransferNotes> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public static StockTransferNotes findByCompanyId_First(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public static StockTransferNotes fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public static StockTransferNotes findByCompanyId_Last(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public static StockTransferNotes fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer noteses before and after the current stock transfer
     * notes in the ordered set where companyId = &#63;.
     *
     * @param noteIndex the primary key of the current stock transfer notes
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public static StockTransferNotes[] findByCompanyId_PrevAndNext(long noteIndex, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(noteIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer noteses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of stock transfer noteses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer noteses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the stock transfer notes in the entity cache if it is enabled.
     *
     * @param stockTransferNotes the stock transfer notes
     */
    public static void cacheResult(StockTransferNotes stockTransferNotes)
    {
        getPersistence().cacheResult(stockTransferNotes);
    }


    /**
     * Caches the stock transfer noteses in the entity cache if it is enabled.
     *
     * @param stockTransferNoteses the stock transfer noteses
     */
    public static void cacheResult(List<StockTransferNotes> stockTransferNoteses)
    {
        getPersistence().cacheResult(stockTransferNoteses);
    }


    /**
     * Creates a new stock transfer notes with the primary key. Does not add the stock
     * transfer notes to the database.
     *
     * @param noteIndex the primary key for the new stock transfer notes
     * @return the new stock transfer notes
     */
    public static StockTransferNotes create(long noteIndex)
    {
        return getPersistence().create(noteIndex);
    }


    /**
     * Removes the stock transfer notes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes that was removed
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public static StockTransferNotes remove(long noteIndex) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().remove(noteIndex);
    }


    public static StockTransferNotes updateImpl(StockTransferNotes stockTransferNotes)
    {
        return getPersistence().updateImpl(stockTransferNotes);
    }


    /**
     * Returns the stock transfer notes with the primary key or throws a
     * <code>NoSuchStockTransferNotesException</code> if it could not be found.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public static StockTransferNotes findByPrimaryKey(long noteIndex) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException
    {
        return getPersistence().findByPrimaryKey(noteIndex);
    }


    /**
     * Returns the stock transfer notes with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes, or <code>null</code> if a stock transfer notes
     *         with the primary key could not be found
     */
    public static StockTransferNotes fetchByPrimaryKey(long noteIndex)
    {
        return getPersistence().fetchByPrimaryKey(noteIndex);
    }


    /**
     * Returns all the stock transfer noteses.
     *
     * @return the stock transfer noteses
     */
    public static List<StockTransferNotes> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of stock transfer noteses
     */
    public static List<StockTransferNotes> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer noteses
     */
    public static List<StockTransferNotes> findAll(int start, int end, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer noteses
     */
    public static List<StockTransferNotes> findAll(int start, int end, OrderByComparator<StockTransferNotes> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the stock transfer noteses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of stock transfer noteses.
     *
     * @return the number of stock transfer noteses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static StockTransferNotesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<StockTransferNotesPersistence, StockTransferNotesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(StockTransferNotesPersistence.class);
        ServiceTracker<StockTransferNotesPersistence, StockTransferNotesPersistence> serviceTracker = new ServiceTracker<StockTransferNotesPersistence, StockTransferNotesPersistence>(
                bundle.getBundleContext(), StockTransferNotesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}