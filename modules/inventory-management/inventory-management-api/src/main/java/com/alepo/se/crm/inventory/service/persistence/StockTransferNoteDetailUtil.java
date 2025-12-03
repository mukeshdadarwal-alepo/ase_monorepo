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

import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;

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
 * The persistence utility for the stock transfer note detail service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.StockTransferNoteDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNoteDetailPersistence
 * @generated
 */
public class StockTransferNoteDetailUtil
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
    public static void clearCache(StockTransferNoteDetail stockTransferNoteDetail)
    {
        getPersistence().clearCache(stockTransferNoteDetail);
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
    public static Map<Serializable, StockTransferNoteDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<StockTransferNoteDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<StockTransferNoteDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<StockTransferNoteDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static StockTransferNoteDetail update(StockTransferNoteDetail stockTransferNoteDetail)
    {
        return getPersistence().update(stockTransferNoteDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static StockTransferNoteDetail update(StockTransferNoteDetail stockTransferNoteDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(stockTransferNoteDetail, serviceContext);
    }


    /**
     * Returns all the stock transfer note details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer note details
     */
    public static List<StockTransferNoteDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the stock transfer note details where companyId = &#63;.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of matching stock transfer note details
     */
    public static List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer note details where companyId =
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
     * include the default ORDER BY logic from
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer note details
     */
    public static List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer note details where companyId =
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
     * include the default ORDER BY logic from
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer note details
     */
    public static List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferNoteDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a matching stock transfer note
     *             detail could not be found
     */
    public static StockTransferNoteDetail findByCompanyId_First(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer note detail, or <code>null</code> if a
     *         matching stock transfer note detail could not be found
     */
    public static StockTransferNoteDetail fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a matching stock transfer note
     *             detail could not be found
     */
    public static StockTransferNoteDetail findByCompanyId_Last(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer note detail, or <code>null</code> if a
     *         matching stock transfer note detail could not be found
     */
    public static StockTransferNoteDetail fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the stock transfer note details before and after the current stock transfer
     * note detail in the ordered set where companyId = &#63;.
     *
     * @param stockTransferNoteDetailIndex the primary key of the current stock transfer
     *            note detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    public static StockTransferNoteDetail[] findByCompanyId_PrevAndNext(long stockTransferNoteDetailIndex, long companyId,
            OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(stockTransferNoteDetailIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the stock transfer note details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of stock transfer note details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer note details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the stock transfer note detail in the entity cache if it is enabled.
     *
     * @param stockTransferNoteDetail the stock transfer note detail
     */
    public static void cacheResult(StockTransferNoteDetail stockTransferNoteDetail)
    {
        getPersistence().cacheResult(stockTransferNoteDetail);
    }


    /**
     * Caches the stock transfer note details in the entity cache if it is enabled.
     *
     * @param stockTransferNoteDetails the stock transfer note details
     */
    public static void cacheResult(List<StockTransferNoteDetail> stockTransferNoteDetails)
    {
        getPersistence().cacheResult(stockTransferNoteDetails);
    }


    /**
     * Creates a new stock transfer note detail with the primary key. Does not add the
     * stock transfer note detail to the database.
     *
     * @param stockTransferNoteDetailIndex the primary key for the new stock transfer note
     *            detail
     * @return the new stock transfer note detail
     */
    public static StockTransferNoteDetail create(long stockTransferNoteDetailIndex)
    {
        return getPersistence().create(stockTransferNoteDetailIndex);
    }


    /**
     * Removes the stock transfer note detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail that was removed
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    public static StockTransferNoteDetail remove(long stockTransferNoteDetailIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException
    {
        return getPersistence().remove(stockTransferNoteDetailIndex);
    }


    public static StockTransferNoteDetail updateImpl(StockTransferNoteDetail stockTransferNoteDetail)
    {
        return getPersistence().updateImpl(stockTransferNoteDetail);
    }


    /**
     * Returns the stock transfer note detail with the primary key or throws a
     * <code>NoSuchStockTransferNoteDetailException</code> if it could not be found.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    public static StockTransferNoteDetail findByPrimaryKey(long stockTransferNoteDetailIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException
    {
        return getPersistence().findByPrimaryKey(stockTransferNoteDetailIndex);
    }


    /**
     * Returns the stock transfer note detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail, or <code>null</code> if a stock transfer
     *         note detail with the primary key could not be found
     */
    public static StockTransferNoteDetail fetchByPrimaryKey(long stockTransferNoteDetailIndex)
    {
        return getPersistence().fetchByPrimaryKey(stockTransferNoteDetailIndex);
    }


    /**
     * Returns all the stock transfer note details.
     *
     * @return the stock transfer note details
     */
    public static List<StockTransferNoteDetail> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of stock transfer note details
     */
    public static List<StockTransferNoteDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer note details
     */
    public static List<StockTransferNoteDetail> findAll(int start, int end, OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer note details
     */
    public static List<StockTransferNoteDetail> findAll(int start, int end, OrderByComparator<StockTransferNoteDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the stock transfer note details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of stock transfer note details.
     *
     * @return the number of stock transfer note details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static StockTransferNoteDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<StockTransferNoteDetailPersistence, StockTransferNoteDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(StockTransferNoteDetailPersistence.class);
        ServiceTracker<StockTransferNoteDetailPersistence, StockTransferNoteDetailPersistence> serviceTracker = new ServiceTracker<StockTransferNoteDetailPersistence, StockTransferNoteDetailPersistence>(
                bundle.getBundleContext(), StockTransferNoteDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}