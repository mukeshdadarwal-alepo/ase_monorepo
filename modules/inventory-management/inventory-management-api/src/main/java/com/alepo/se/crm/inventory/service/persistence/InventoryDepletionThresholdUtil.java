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

import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;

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
 * The persistence utility for the inventory depletion threshold service. This utility
 * wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.InventoryDepletionThresholdPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryDepletionThresholdPersistence
 * @generated
 */
public class InventoryDepletionThresholdUtil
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
    public static void clearCache(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        getPersistence().clearCache(inventoryDepletionThreshold);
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
    public static Map<Serializable, InventoryDepletionThreshold> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InventoryDepletionThreshold> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InventoryDepletionThreshold> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InventoryDepletionThreshold> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InventoryDepletionThreshold update(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return getPersistence().update(inventoryDepletionThreshold);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InventoryDepletionThreshold update(InventoryDepletionThreshold inventoryDepletionThreshold, ServiceContext serviceContext)
    {
        return getPersistence().update(inventoryDepletionThreshold, serviceContext);
    }


    /**
     * Returns all the inventory depletion thresholds where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId)
    {
        return getPersistence().findByInventoryDepletionThresholds(affiliateIndex, companyId);
    }


    /**
     * Returns a range of all the inventory depletion thresholds where affiliateIndex =
     * &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end)
    {
        return getPersistence().findByInventoryDepletionThresholds(affiliateIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where
     * affiliateIndex = &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().findByInventoryDepletionThresholds(affiliateIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where
     * affiliateIndex = &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByInventoryDepletionThresholds(affiliateIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public static InventoryDepletionThreshold findByInventoryDepletionThresholds_First(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByInventoryDepletionThresholds_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public static InventoryDepletionThreshold fetchByInventoryDepletionThresholds_First(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().fetchByInventoryDepletionThresholds_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public static InventoryDepletionThreshold findByInventoryDepletionThresholds_Last(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByInventoryDepletionThresholds_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public static InventoryDepletionThreshold fetchByInventoryDepletionThresholds_Last(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().fetchByInventoryDepletionThresholds_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the inventory depletion thresholds before and after the current inventory
     * depletion threshold in the ordered set where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param thresholdIndex the primary key of the current inventory depletion threshold
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public static InventoryDepletionThreshold[] findByInventoryDepletionThresholds_PrevAndNext(long thresholdIndex, long affiliateIndex,
            long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByInventoryDepletionThresholds_PrevAndNext(thresholdIndex, affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory depletion thresholds where affiliateIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public static void removeByInventoryDepletionThresholds(long affiliateIndex, long companyId)
    {
        getPersistence().removeByInventoryDepletionThresholds(affiliateIndex, companyId);
    }


    /**
     * Returns the number of inventory depletion thresholds where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    public static int countByInventoryDepletionThresholds(long affiliateIndex, long companyId)
    {
        return getPersistence().countByInventoryDepletionThresholds(affiliateIndex, companyId);
    }


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryDepletionThresholdException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public static InventoryDepletionThreshold findByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public static InventoryDepletionThreshold fetchByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
    {
        return getPersistence().fetchByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public static InventoryDepletionThreshold fetchByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the inventory depletion threshold that was removed
     */
    public static InventoryDepletionThreshold removeByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().removeByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns the number of inventory depletion thresholds where affiliateIndex = &#63;
     * and inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    public static int countByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
    {
        return getPersistence().countByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId);
    }


    /**
     * Returns all the inventory depletion thresholds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the inventory depletion thresholds where companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where companyId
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where companyId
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first inventory depletion threshold in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public static InventoryDepletionThreshold findByCompanyId_First(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first inventory depletion threshold in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public static InventoryDepletionThreshold fetchByCompanyId_First(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public static InventoryDepletionThreshold findByCompanyId_Last(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public static InventoryDepletionThreshold fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the inventory depletion thresholds before and after the current inventory
     * depletion threshold in the ordered set where companyId = &#63;.
     *
     * @param thresholdIndex the primary key of the current inventory depletion threshold
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public static InventoryDepletionThreshold[] findByCompanyId_PrevAndNext(long thresholdIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByCompanyId_PrevAndNext(thresholdIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the inventory depletion thresholds where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of inventory depletion thresholds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the inventory depletion threshold in the entity cache if it is enabled.
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     */
    public static void cacheResult(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        getPersistence().cacheResult(inventoryDepletionThreshold);
    }


    /**
     * Caches the inventory depletion thresholds in the entity cache if it is enabled.
     *
     * @param inventoryDepletionThresholds the inventory depletion thresholds
     */
    public static void cacheResult(List<InventoryDepletionThreshold> inventoryDepletionThresholds)
    {
        getPersistence().cacheResult(inventoryDepletionThresholds);
    }


    /**
     * Creates a new inventory depletion threshold with the primary key. Does not add the
     * inventory depletion threshold to the database.
     *
     * @param thresholdIndex the primary key for the new inventory depletion threshold
     * @return the new inventory depletion threshold
     */
    public static InventoryDepletionThreshold create(long thresholdIndex)
    {
        return getPersistence().create(thresholdIndex);
    }


    /**
     * Removes the inventory depletion threshold with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public static InventoryDepletionThreshold remove(long thresholdIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().remove(thresholdIndex);
    }


    public static InventoryDepletionThreshold updateImpl(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return getPersistence().updateImpl(inventoryDepletionThreshold);
    }


    /**
     * Returns the inventory depletion threshold with the primary key or throws a
     * <code>NoSuchInventoryDepletionThresholdException</code> if it could not be found.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public static InventoryDepletionThreshold findByPrimaryKey(long thresholdIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException
    {
        return getPersistence().findByPrimaryKey(thresholdIndex);
    }


    /**
     * Returns the inventory depletion threshold with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold, or <code>null</code> if a inventory
     *         depletion threshold with the primary key could not be found
     */
    public static InventoryDepletionThreshold fetchByPrimaryKey(long thresholdIndex)
    {
        return getPersistence().fetchByPrimaryKey(thresholdIndex);
    }


    /**
     * Returns all the inventory depletion thresholds.
     *
     * @return the inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findAll(int start, int end, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> findAll(int start, int end, OrderByComparator<InventoryDepletionThreshold> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the inventory depletion thresholds from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of inventory depletion thresholds.
     *
     * @return the number of inventory depletion thresholds
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InventoryDepletionThresholdPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InventoryDepletionThresholdPersistence, InventoryDepletionThresholdPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InventoryDepletionThresholdPersistence.class);
        ServiceTracker<InventoryDepletionThresholdPersistence, InventoryDepletionThresholdPersistence> serviceTracker = new ServiceTracker<InventoryDepletionThresholdPersistence, InventoryDepletionThresholdPersistence>(
                bundle.getBundleContext(), InventoryDepletionThresholdPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}