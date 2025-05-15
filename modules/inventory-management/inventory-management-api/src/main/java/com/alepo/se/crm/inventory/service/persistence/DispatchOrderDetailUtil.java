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

import com.alepo.se.crm.inventory.model.DispatchOrderDetail;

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
 * The persistence utility for the dispatch order detail service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.DispatchOrderDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderDetailPersistence
 * @generated
 */
public class DispatchOrderDetailUtil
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
    public static void clearCache(DispatchOrderDetail dispatchOrderDetail)
    {
        getPersistence().clearCache(dispatchOrderDetail);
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
    public static Map<Serializable, DispatchOrderDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<DispatchOrderDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<DispatchOrderDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<DispatchOrderDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static DispatchOrderDetail update(DispatchOrderDetail dispatchOrderDetail)
    {
        return getPersistence().update(dispatchOrderDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static DispatchOrderDetail update(DispatchOrderDetail dispatchOrderDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(dispatchOrderDetail, serviceContext);
    }


    /**
     * Returns all the dispatch order details where dispatchOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @return the matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId)
    {
        return getPersistence().findByDispatchOrderIndex(dispatchOrderIndex, companyId);
    }


    /**
     * Returns a range of all the dispatch order details where dispatchOrderIndex = &#63;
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
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId, int start, int end)
    {
        return getPersistence().findByDispatchOrderIndex(dispatchOrderIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the dispatch order details where dispatchOrderIndex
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
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId, int start, int end,
            OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().findByDispatchOrderIndex(dispatchOrderIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dispatch order details where dispatchOrderIndex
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
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId, int start, int end,
            OrderByComparator<DispatchOrderDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByDispatchOrderIndex(dispatchOrderIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public static DispatchOrderDetail findByDispatchOrderIndex_First(long dispatchOrderIndex, long companyId,
            OrderByComparator<DispatchOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByDispatchOrderIndex_First(dispatchOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail, or <code>null</code> if a
     *         matching dispatch order detail could not be found
     */
    public static DispatchOrderDetail fetchByDispatchOrderIndex_First(long dispatchOrderIndex, long companyId,
            OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().fetchByDispatchOrderIndex_First(dispatchOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public static DispatchOrderDetail findByDispatchOrderIndex_Last(long dispatchOrderIndex, long companyId,
            OrderByComparator<DispatchOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByDispatchOrderIndex_Last(dispatchOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail, or <code>null</code> if a matching
     *         dispatch order detail could not be found
     */
    public static DispatchOrderDetail fetchByDispatchOrderIndex_Last(long dispatchOrderIndex, long companyId,
            OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().fetchByDispatchOrderIndex_Last(dispatchOrderIndex, companyId, orderByComparator);
    }


    /**
     * Returns the dispatch order details before and after the current dispatch order
     * detail in the ordered set where dispatchOrderIndex = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the primary key of the current dispatch order
     *            detail
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public static DispatchOrderDetail[] findByDispatchOrderIndex_PrevAndNext(long dispatchOrderDetailIndex, long dispatchOrderIndex, long companyId,
            OrderByComparator<DispatchOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByDispatchOrderIndex_PrevAndNext(dispatchOrderDetailIndex, dispatchOrderIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the dispatch order details where dispatchOrderIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     */
    public static void removeByDispatchOrderIndex(long dispatchOrderIndex, long companyId)
    {
        getPersistence().removeByDispatchOrderIndex(dispatchOrderIndex, companyId);
    }


    /**
     * Returns the number of dispatch order details where dispatchOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @return the number of matching dispatch order details
     */
    public static int countByDispatchOrderIndex(long dispatchOrderIndex, long companyId)
    {
        return getPersistence().countByDispatchOrderIndex(dispatchOrderIndex, companyId);
    }


    /**
     * Returns all the dispatch order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the dispatch order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the dispatch order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dispatch order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dispatch order details
     */
    public static List<DispatchOrderDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DispatchOrderDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public static DispatchOrderDetail findByCompanyId_First(long companyId, OrderByComparator<DispatchOrderDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail, or <code>null</code> if a
     *         matching dispatch order detail could not be found
     */
    public static DispatchOrderDetail fetchByCompanyId_First(long companyId, OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public static DispatchOrderDetail findByCompanyId_Last(long companyId, OrderByComparator<DispatchOrderDetail> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail, or <code>null</code> if a matching
     *         dispatch order detail could not be found
     */
    public static DispatchOrderDetail fetchByCompanyId_Last(long companyId, OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the dispatch order details before and after the current dispatch order
     * detail in the ordered set where companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the primary key of the current dispatch order
     *            detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public static DispatchOrderDetail[] findByCompanyId_PrevAndNext(long dispatchOrderDetailIndex, long companyId,
            OrderByComparator<DispatchOrderDetail> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(dispatchOrderDetailIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the dispatch order details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of dispatch order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dispatch order details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the dispatch order detail in the entity cache if it is enabled.
     *
     * @param dispatchOrderDetail the dispatch order detail
     */
    public static void cacheResult(DispatchOrderDetail dispatchOrderDetail)
    {
        getPersistence().cacheResult(dispatchOrderDetail);
    }


    /**
     * Caches the dispatch order details in the entity cache if it is enabled.
     *
     * @param dispatchOrderDetails the dispatch order details
     */
    public static void cacheResult(List<DispatchOrderDetail> dispatchOrderDetails)
    {
        getPersistence().cacheResult(dispatchOrderDetails);
    }


    /**
     * Creates a new dispatch order detail with the primary key. Does not add the dispatch
     * order detail to the database.
     *
     * @param dispatchOrderDetailIndex the primary key for the new dispatch order detail
     * @return the new dispatch order detail
     */
    public static DispatchOrderDetail create(long dispatchOrderDetailIndex)
    {
        return getPersistence().create(dispatchOrderDetailIndex);
    }


    /**
     * Removes the dispatch order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail that was removed
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public static DispatchOrderDetail remove(long dispatchOrderDetailIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().remove(dispatchOrderDetailIndex);
    }


    public static DispatchOrderDetail updateImpl(DispatchOrderDetail dispatchOrderDetail)
    {
        return getPersistence().updateImpl(dispatchOrderDetail);
    }


    /**
     * Returns the dispatch order detail with the primary key or throws a
     * <code>NoSuchDispatchOrderDetailException</code> if it could not be found.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public static DispatchOrderDetail findByPrimaryKey(long dispatchOrderDetailIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException
    {
        return getPersistence().findByPrimaryKey(dispatchOrderDetailIndex);
    }


    /**
     * Returns the dispatch order detail with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail, or <code>null</code> if a dispatch order detail
     *         with the primary key could not be found
     */
    public static DispatchOrderDetail fetchByPrimaryKey(long dispatchOrderDetailIndex)
    {
        return getPersistence().fetchByPrimaryKey(dispatchOrderDetailIndex);
    }


    /**
     * Returns all the dispatch order details.
     *
     * @return the dispatch order details
     */
    public static List<DispatchOrderDetail> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the dispatch order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of dispatch order details
     */
    public static List<DispatchOrderDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the dispatch order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dispatch order details
     */
    public static List<DispatchOrderDetail> findAll(int start, int end, OrderByComparator<DispatchOrderDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the dispatch order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dispatch order details
     */
    public static List<DispatchOrderDetail> findAll(int start, int end, OrderByComparator<DispatchOrderDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the dispatch order details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of dispatch order details.
     *
     * @return the number of dispatch order details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static DispatchOrderDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<DispatchOrderDetailPersistence, DispatchOrderDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(DispatchOrderDetailPersistence.class);
        ServiceTracker<DispatchOrderDetailPersistence, DispatchOrderDetailPersistence> serviceTracker = new ServiceTracker<DispatchOrderDetailPersistence, DispatchOrderDetailPersistence>(
                bundle.getBundleContext(), DispatchOrderDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}