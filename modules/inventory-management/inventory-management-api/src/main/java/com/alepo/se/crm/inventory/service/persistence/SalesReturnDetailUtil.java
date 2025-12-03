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

import com.alepo.se.crm.inventory.model.SalesReturnDetail;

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
 * The persistence utility for the sales return detail service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.SalesReturnDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnDetailPersistence
 * @generated
 */
public class SalesReturnDetailUtil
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
    public static void clearCache(SalesReturnDetail salesReturnDetail)
    {
        getPersistence().clearCache(salesReturnDetail);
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
    public static Map<Serializable, SalesReturnDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SalesReturnDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SalesReturnDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SalesReturnDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SalesReturnDetail update(SalesReturnDetail salesReturnDetail)
    {
        return getPersistence().update(salesReturnDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SalesReturnDetail update(SalesReturnDetail salesReturnDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(salesReturnDetail, serviceContext);
    }


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or throws a <code>NoSuchSalesReturnDetailException</code> if it could not
     * be found.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    public static SalesReturnDetail findByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().findByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId);
    }


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the matching sales return detail, or <code>null</code> if a matching sales
     *         return detail could not be found
     */
    public static SalesReturnDetail fetchByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId)
    {
        return getPersistence().fetchByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId);
    }


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales return detail, or <code>null</code> if a matching sales
     *         return detail could not be found
     */
    public static SalesReturnDetail fetchByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId, useFinderCache);
    }


    /**
     * Removes the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the sales return detail that was removed
     */
    public static SalesReturnDetail removeByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().removeByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId);
    }


    /**
     * Returns the number of sales return details where dispatchOrderItemIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the number of matching sales return details
     */
    public static int countByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId)
    {
        return getPersistence().countByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId);
    }


    /**
     * Returns all the sales return details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales return details
     */
    public static List<SalesReturnDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of matching sales return details
     */
    public static List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales return details
     */
    public static List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales return details
     */
    public static List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    public static SalesReturnDetail findByCompanyId_First(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return detail, or <code>null</code> if a matching
     *         sales return detail could not be found
     */
    public static SalesReturnDetail fetchByCompanyId_First(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    public static SalesReturnDetail findByCompanyId_Last(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return detail, or <code>null</code> if a matching
     *         sales return detail could not be found
     */
    public static SalesReturnDetail fetchByCompanyId_Last(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the sales return details before and after the current sales return detail
     * in the ordered set where companyId = &#63;.
     *
     * @param returnDetailIndex the primary key of the current sales return detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    public static SalesReturnDetail[] findByCompanyId_PrevAndNext(long returnDetailIndex, long companyId,
            OrderByComparator<SalesReturnDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(returnDetailIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the sales return details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of sales return details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales return details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the sales return detail in the entity cache if it is enabled.
     *
     * @param salesReturnDetail the sales return detail
     */
    public static void cacheResult(SalesReturnDetail salesReturnDetail)
    {
        getPersistence().cacheResult(salesReturnDetail);
    }


    /**
     * Caches the sales return details in the entity cache if it is enabled.
     *
     * @param salesReturnDetails the sales return details
     */
    public static void cacheResult(List<SalesReturnDetail> salesReturnDetails)
    {
        getPersistence().cacheResult(salesReturnDetails);
    }


    /**
     * Creates a new sales return detail with the primary key. Does not add the sales
     * return detail to the database.
     *
     * @param returnDetailIndex the primary key for the new sales return detail
     * @return the new sales return detail
     */
    public static SalesReturnDetail create(long returnDetailIndex)
    {
        return getPersistence().create(returnDetailIndex);
    }


    /**
     * Removes the sales return detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail that was removed
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    public static SalesReturnDetail remove(long returnDetailIndex) throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().remove(returnDetailIndex);
    }


    public static SalesReturnDetail updateImpl(SalesReturnDetail salesReturnDetail)
    {
        return getPersistence().updateImpl(salesReturnDetail);
    }


    /**
     * Returns the sales return detail with the primary key or throws a
     * <code>NoSuchSalesReturnDetailException</code> if it could not be found.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    public static SalesReturnDetail findByPrimaryKey(long returnDetailIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException
    {
        return getPersistence().findByPrimaryKey(returnDetailIndex);
    }


    /**
     * Returns the sales return detail with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail, or <code>null</code> if a sales return detail with
     *         the primary key could not be found
     */
    public static SalesReturnDetail fetchByPrimaryKey(long returnDetailIndex)
    {
        return getPersistence().fetchByPrimaryKey(returnDetailIndex);
    }


    /**
     * Returns all the sales return details.
     *
     * @return the sales return details
     */
    public static List<SalesReturnDetail> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of sales return details
     */
    public static List<SalesReturnDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales return details
     */
    public static List<SalesReturnDetail> findAll(int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales return details
     */
    public static List<SalesReturnDetail> findAll(int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the sales return details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of sales return details.
     *
     * @return the number of sales return details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SalesReturnDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SalesReturnDetailPersistence, SalesReturnDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SalesReturnDetailPersistence.class);
        ServiceTracker<SalesReturnDetailPersistence, SalesReturnDetailPersistence> serviceTracker = new ServiceTracker<SalesReturnDetailPersistence, SalesReturnDetailPersistence>(
                bundle.getBundleContext(), SalesReturnDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}