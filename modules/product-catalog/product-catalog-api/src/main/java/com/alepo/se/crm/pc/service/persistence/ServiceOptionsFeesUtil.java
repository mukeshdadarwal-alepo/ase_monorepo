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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.ServiceOptionsFees;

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
 * The persistence utility for the service options fees service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ServiceOptionsFeesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFeesPersistence
 * @generated
 */
public class ServiceOptionsFeesUtil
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
    public static void clearCache(ServiceOptionsFees serviceOptionsFees)
    {
        getPersistence().clearCache(serviceOptionsFees);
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
    public static Map<Serializable, ServiceOptionsFees> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceOptionsFees> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceOptionsFees> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceOptionsFees> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceOptionsFees update(ServiceOptionsFees serviceOptionsFees)
    {
        return getPersistence().update(serviceOptionsFees);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceOptionsFees update(ServiceOptionsFees serviceOptionsFees, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceOptionsFees, serviceContext);
    }


    /**
     * Returns all the service options feeses where serviceOptionIndex = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @return the matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex);
    }


    /**
     * Returns a range of all the service options feeses where serviceOptionIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, int start, int end)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, start, end);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public static ServiceOptionsFees findByServiceOption_First(Long serviceOptionIndex, OrderByComparator<ServiceOptionsFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOption_First(serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public static ServiceOptionsFees fetchByServiceOption_First(Long serviceOptionIndex, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().fetchByServiceOption_First(serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public static ServiceOptionsFees findByServiceOption_Last(Long serviceOptionIndex, OrderByComparator<ServiceOptionsFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOption_Last(serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public static ServiceOptionsFees fetchByServiceOption_Last(Long serviceOptionIndex, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().fetchByServiceOption_Last(serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where serviceOptionIndex = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public static ServiceOptionsFees[] findByServiceOption_PrevAndNext(long serviceOptionFeeIndex, Long serviceOptionIndex,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOption_PrevAndNext(serviceOptionFeeIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Removes all the service options feeses where serviceOptionIndex = &#63; from the
     * database.
     *
     * @param serviceOptionIndex the service option index
     */
    public static void removeByServiceOption(Long serviceOptionIndex)
    {
        getPersistence().removeByServiceOption(serviceOptionIndex);
    }


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @return the number of matching service options feeses
     */
    public static int countByServiceOption(Long serviceOptionIndex)
    {
        return getPersistence().countByServiceOption(serviceOptionIndex);
    }


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; or throws a <code>NoSuchServiceOptionsFeesException</code> if it could not
     * be found.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @return the matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public static ServiceOptionsFees findByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @return the matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public static ServiceOptionsFees fetchByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex)
    {
        return getPersistence().fetchByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public static ServiceOptionsFees fetchByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, boolean useFinderCache)
    {
        return getPersistence().fetchByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex, useFinderCache);
    }


    /**
     * Removes the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @return the service options fees that was removed
     */
    public static ServiceOptionsFees removeByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().removeByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @return the number of matching service options feeses
     */
    public static int countByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex)
    {
        return getPersistence().countByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    /**
     * Returns all the service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @return the matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory)
    {
        return getPersistence().findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
    }


    /**
     * Returns a range of all the service options feeses where serviceOptionIndex = &#63;
     * and feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, int start, int end)
    {
        return getPersistence().findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, start, end);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    public static List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and feeCategory = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public static ServiceOptionsFees findByServiceOptionAndFeeCategory_First(Long serviceOptionIndex, int feeCategory,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOptionAndFeeCategory_First(serviceOptionIndex, feeCategory, orderByComparator);
    }


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and feeCategory = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public static ServiceOptionsFees fetchByServiceOptionAndFeeCategory_First(Long serviceOptionIndex, int feeCategory,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionAndFeeCategory_First(serviceOptionIndex, feeCategory, orderByComparator);
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and feeCategory = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public static ServiceOptionsFees findByServiceOptionAndFeeCategory_Last(Long serviceOptionIndex, int feeCategory,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOptionAndFeeCategory_Last(serviceOptionIndex, feeCategory, orderByComparator);
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and feeCategory = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public static ServiceOptionsFees fetchByServiceOptionAndFeeCategory_Last(Long serviceOptionIndex, int feeCategory,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionAndFeeCategory_Last(serviceOptionIndex, feeCategory, orderByComparator);
    }


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where serviceOptionIndex = &#63; and feeCategory = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public static ServiceOptionsFees[] findByServiceOptionAndFeeCategory_PrevAndNext(long serviceOptionFeeIndex, Long serviceOptionIndex,
            int feeCategory, OrderByComparator<ServiceOptionsFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByServiceOptionAndFeeCategory_PrevAndNext(serviceOptionFeeIndex, serviceOptionIndex, feeCategory,
                orderByComparator);
    }


    /**
     * Removes all the service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     */
    public static void removeByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory)
    {
        getPersistence().removeByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
    }


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @return the number of matching service options feeses
     */
    public static int countByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory)
    {
        return getPersistence().countByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
    }


    /**
     * Caches the service options fees in the entity cache if it is enabled.
     *
     * @param serviceOptionsFees the service options fees
     */
    public static void cacheResult(ServiceOptionsFees serviceOptionsFees)
    {
        getPersistence().cacheResult(serviceOptionsFees);
    }


    /**
     * Caches the service options feeses in the entity cache if it is enabled.
     *
     * @param serviceOptionsFeeses the service options feeses
     */
    public static void cacheResult(List<ServiceOptionsFees> serviceOptionsFeeses)
    {
        getPersistence().cacheResult(serviceOptionsFeeses);
    }


    /**
     * Creates a new service options fees with the primary key. Does not add the service
     * options fees to the database.
     *
     * @param serviceOptionFeeIndex the primary key for the new service options fees
     * @return the new service options fees
     */
    public static ServiceOptionsFees create(long serviceOptionFeeIndex)
    {
        return getPersistence().create(serviceOptionFeeIndex);
    }


    /**
     * Removes the service options fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees that was removed
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public static ServiceOptionsFees remove(long serviceOptionFeeIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().remove(serviceOptionFeeIndex);
    }


    public static ServiceOptionsFees updateImpl(ServiceOptionsFees serviceOptionsFees)
    {
        return getPersistence().updateImpl(serviceOptionsFees);
    }


    /**
     * Returns the service options fees with the primary key or throws a
     * <code>NoSuchServiceOptionsFeesException</code> if it could not be found.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public static ServiceOptionsFees findByPrimaryKey(long serviceOptionFeeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException
    {
        return getPersistence().findByPrimaryKey(serviceOptionFeeIndex);
    }


    /**
     * Returns the service options fees with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees, or <code>null</code> if a service options fees
     *         with the primary key could not be found
     */
    public static ServiceOptionsFees fetchByPrimaryKey(long serviceOptionFeeIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceOptionFeeIndex);
    }


    /**
     * Returns all the service options feeses.
     *
     * @return the service options feeses
     */
    public static List<ServiceOptionsFees> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of service options feeses
     */
    public static List<ServiceOptionsFees> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service options feeses
     */
    public static List<ServiceOptionsFees> findAll(int start, int end, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service options feeses
     */
    public static List<ServiceOptionsFees> findAll(int start, int end, OrderByComparator<ServiceOptionsFees> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service options feeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service options feeses.
     *
     * @return the number of service options feeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceOptionsFeesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceOptionsFeesPersistence, ServiceOptionsFeesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceOptionsFeesPersistence.class);
        ServiceTracker<ServiceOptionsFeesPersistence, ServiceOptionsFeesPersistence> serviceTracker = new ServiceTracker<ServiceOptionsFeesPersistence, ServiceOptionsFeesPersistence>(
                bundle.getBundleContext(), ServiceOptionsFeesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}