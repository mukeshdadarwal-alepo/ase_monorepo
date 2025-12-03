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

import com.alepo.se.crm.inventory.model.StockTransferHistory;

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
 * The persistence utility for the stock transfer history service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.StockTransferHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferHistoryPersistence
 * @generated
 */
public class StockTransferHistoryUtil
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
    public static void clearCache(StockTransferHistory stockTransferHistory)
    {
        getPersistence().clearCache(stockTransferHistory);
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
    public static Map<Serializable, StockTransferHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<StockTransferHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<StockTransferHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<StockTransferHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static StockTransferHistory update(StockTransferHistory stockTransferHistory)
    {
        return getPersistence().update(stockTransferHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static StockTransferHistory update(StockTransferHistory stockTransferHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(stockTransferHistory, serviceContext);
    }


    /**
     * Returns all the stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @return the matching stock transfer histories
     */
    public static List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId)
    {
        return getPersistence().findByStockTransferHistory(stockTransferId, companyId);
    }


    /**
     * Returns a range of all the stock transfer histories where stockTransferId = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of matching stock transfer histories
     */
    public static List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end)
    {
        return getPersistence().findByStockTransferHistory(stockTransferId, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where stockTransferId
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer histories
     */
    public static List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().findByStockTransferHistory(stockTransferId, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where stockTransferId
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer histories
     */
    public static List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByStockTransferHistory(stockTransferId, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public static StockTransferHistory findByStockTransferHistory_First(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByStockTransferHistory_First(stockTransferId, companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public static StockTransferHistory fetchByStockTransferHistory_First(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().fetchByStockTransferHistory_First(stockTransferId, companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public static StockTransferHistory findByStockTransferHistory_Last(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByStockTransferHistory_Last(stockTransferId, companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public static StockTransferHistory fetchByStockTransferHistory_Last(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().fetchByStockTransferHistory_Last(stockTransferId, companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer histories before and after the current stock transfer
     * history in the ordered set where stockTransferId = &#63; and companyId = &#63;.
     *
     * @param id the primary key of the current stock transfer history
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public static StockTransferHistory[] findByStockTransferHistory_PrevAndNext(long id, long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByStockTransferHistory_PrevAndNext(id, stockTransferId, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63; from the database.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     */
    public static void removeByStockTransferHistory(long stockTransferId, long companyId)
    {
        getPersistence().removeByStockTransferHistory(stockTransferId, companyId);
    }


    /**
     * Returns the number of stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @return the number of matching stock transfer histories
     */
    public static int countByStockTransferHistory(long stockTransferId, long companyId)
    {
        return getPersistence().countByStockTransferHistory(stockTransferId, companyId);
    }


    /**
     * Returns all the stock transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer histories
     */
    public static List<StockTransferHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the stock transfer histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of matching stock transfer histories
     */
    public static List<StockTransferHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer histories
     */
    public static List<StockTransferHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer histories
     */
    public static List<StockTransferHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public static StockTransferHistory findByCompanyId_First(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public static StockTransferHistory fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public static StockTransferHistory findByCompanyId_Last(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public static StockTransferHistory fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer histories before and after the current stock transfer
     * history in the ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current stock transfer history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public static StockTransferHistory[] findByCompanyId_PrevAndNext(long id, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(id, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of stock transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the stock transfer history in the entity cache if it is enabled.
     *
     * @param stockTransferHistory the stock transfer history
     */
    public static void cacheResult(StockTransferHistory stockTransferHistory)
    {
        getPersistence().cacheResult(stockTransferHistory);
    }


    /**
     * Caches the stock transfer histories in the entity cache if it is enabled.
     *
     * @param stockTransferHistories the stock transfer histories
     */
    public static void cacheResult(List<StockTransferHistory> stockTransferHistories)
    {
        getPersistence().cacheResult(stockTransferHistories);
    }


    /**
     * Creates a new stock transfer history with the primary key. Does not add the stock
     * transfer history to the database.
     *
     * @param id the primary key for the new stock transfer history
     * @return the new stock transfer history
     */
    public static StockTransferHistory create(long id)
    {
        return getPersistence().create(id);
    }


    /**
     * Removes the stock transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history that was removed
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public static StockTransferHistory remove(long id) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().remove(id);
    }


    public static StockTransferHistory updateImpl(StockTransferHistory stockTransferHistory)
    {
        return getPersistence().updateImpl(stockTransferHistory);
    }


    /**
     * Returns the stock transfer history with the primary key or throws a
     * <code>NoSuchStockTransferHistoryException</code> if it could not be found.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public static StockTransferHistory findByPrimaryKey(long id) throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException
    {
        return getPersistence().findByPrimaryKey(id);
    }


    /**
     * Returns the stock transfer history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history, or <code>null</code> if a stock transfer
     *         history with the primary key could not be found
     */
    public static StockTransferHistory fetchByPrimaryKey(long id)
    {
        return getPersistence().fetchByPrimaryKey(id);
    }


    /**
     * Returns all the stock transfer histories.
     *
     * @return the stock transfer histories
     */
    public static List<StockTransferHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of stock transfer histories
     */
    public static List<StockTransferHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer histories
     */
    public static List<StockTransferHistory> findAll(int start, int end, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer histories
     */
    public static List<StockTransferHistory> findAll(int start, int end, OrderByComparator<StockTransferHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the stock transfer histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of stock transfer histories.
     *
     * @return the number of stock transfer histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static StockTransferHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<StockTransferHistoryPersistence, StockTransferHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(StockTransferHistoryPersistence.class);
        ServiceTracker<StockTransferHistoryPersistence, StockTransferHistoryPersistence> serviceTracker = new ServiceTracker<StockTransferHistoryPersistence, StockTransferHistoryPersistence>(
                bundle.getBundleContext(), StockTransferHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}