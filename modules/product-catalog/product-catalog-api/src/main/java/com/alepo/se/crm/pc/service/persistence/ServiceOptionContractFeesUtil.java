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

import com.alepo.se.crm.pc.model.ServiceOptionContractFees;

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
 * The persistence utility for the service option contract fees service. This utility
 * wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ServiceOptionContractFeesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFeesPersistence
 * @generated
 */
public class ServiceOptionContractFeesUtil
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
    public static void clearCache(ServiceOptionContractFees serviceOptionContractFees)
    {
        getPersistence().clearCache(serviceOptionContractFees);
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
    public static Map<Serializable, ServiceOptionContractFees> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceOptionContractFees> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceOptionContractFees> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceOptionContractFees> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceOptionContractFees update(ServiceOptionContractFees serviceOptionContractFees)
    {
        return getPersistence().update(serviceOptionContractFees);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceOptionContractFees update(ServiceOptionContractFees serviceOptionContractFees, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceOptionContractFees, serviceContext);
    }


    /**
     * Returns all the service option contract feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId);
    }


    /**
     * Returns a range of all the service option contract feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public static ServiceOptionContractFees findByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public static ServiceOptionContractFees fetchByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().fetchByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public static ServiceOptionContractFees findByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public static ServiceOptionContractFees fetchByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().fetchByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public static ServiceOptionContractFees[] findByServiceOption_PrevAndNext(long serviceOptionContractFeeIndex, long serviceOptionIndex,
            long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByServiceOption_PrevAndNext(serviceOptionContractFeeIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service option contract feeses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public static void removeByServiceOption(long serviceOptionIndex, long companyId)
    {
        getPersistence().removeByServiceOption(serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of service option contract feeses where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    public static int countByServiceOption(long serviceOptionIndex, long companyId)
    {
        return getPersistence().countByServiceOption(serviceOptionIndex, companyId);
    }


    /**
     * Returns all the service option contract feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId)
    {
        return getPersistence().findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId);
    }


    /**
     * Returns a range of all the service option contract feeses where serviceOptionIndex
     * = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, int start, int end)
    {
        return getPersistence().findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public static ServiceOptionContractFees findByContractSpecificFee_First(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByContractSpecificFee_First(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public static ServiceOptionContractFees fetchByContractSpecificFee_First(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().fetchByContractSpecificFee_First(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public static ServiceOptionContractFees findByContractSpecificFee_Last(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByContractSpecificFee_Last(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public static ServiceOptionContractFees fetchByContractSpecificFee_Last(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().fetchByContractSpecificFee_Last(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public static ServiceOptionContractFees[] findByContractSpecificFee_PrevAndNext(long serviceOptionContractFeeIndex, long serviceOptionIndex,
            long feeTypeIndex, long contractIndex, long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByContractSpecificFee_PrevAndNext(serviceOptionContractFeeIndex, serviceOptionIndex, feeTypeIndex, contractIndex,
                companyId, orderByComparator);
    }


    /**
     * Removes all the service option contract feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     */
    public static void removeByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId)
    {
        getPersistence().removeByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId);
    }


    /**
     * Returns the number of service option contract feeses where serviceOptionIndex =
     * &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    public static int countByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId)
    {
        return getPersistence().countByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId);
    }


    /**
     * Returns all the service option contract feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the service option contract feeses where companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where companyId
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where companyId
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    public static List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public static ServiceOptionContractFees findByCompanyId_First(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public static ServiceOptionContractFees fetchByCompanyId_First(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public static ServiceOptionContractFees findByCompanyId_Last(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public static ServiceOptionContractFees fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public static ServiceOptionContractFees[] findByCompanyId_PrevAndNext(long serviceOptionContractFeeIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(serviceOptionContractFeeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service option contract feeses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of service option contract feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the service option contract fees in the entity cache if it is enabled.
     *
     * @param serviceOptionContractFees the service option contract fees
     */
    public static void cacheResult(ServiceOptionContractFees serviceOptionContractFees)
    {
        getPersistence().cacheResult(serviceOptionContractFees);
    }


    /**
     * Caches the service option contract feeses in the entity cache if it is enabled.
     *
     * @param serviceOptionContractFeeses the service option contract feeses
     */
    public static void cacheResult(List<ServiceOptionContractFees> serviceOptionContractFeeses)
    {
        getPersistence().cacheResult(serviceOptionContractFeeses);
    }


    /**
     * Creates a new service option contract fees with the primary key. Does not add the
     * service option contract fees to the database.
     *
     * @param serviceOptionContractFeeIndex the primary key for the new service option
     *            contract fees
     * @return the new service option contract fees
     */
    public static ServiceOptionContractFees create(long serviceOptionContractFeeIndex)
    {
        return getPersistence().create(serviceOptionContractFeeIndex);
    }


    /**
     * Removes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees that was removed
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public static ServiceOptionContractFees remove(long serviceOptionContractFeeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().remove(serviceOptionContractFeeIndex);
    }


    public static ServiceOptionContractFees updateImpl(ServiceOptionContractFees serviceOptionContractFees)
    {
        return getPersistence().updateImpl(serviceOptionContractFees);
    }


    /**
     * Returns the service option contract fees with the primary key or throws a
     * <code>NoSuchServiceOptionContractFeesException</code> if it could not be found.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public static ServiceOptionContractFees findByPrimaryKey(long serviceOptionContractFeeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException
    {
        return getPersistence().findByPrimaryKey(serviceOptionContractFeeIndex);
    }


    /**
     * Returns the service option contract fees with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees, or <code>null</code> if a service option
     *         contract fees with the primary key could not be found
     */
    public static ServiceOptionContractFees fetchByPrimaryKey(long serviceOptionContractFeeIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceOptionContractFeeIndex);
    }


    /**
     * Returns all the service option contract feeses.
     *
     * @return the service option contract feeses
     */
    public static List<ServiceOptionContractFees> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the service option contract feeses.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of service option contract feeses
     */
    public static List<ServiceOptionContractFees> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the service option contract feeses.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service option contract feeses
     */
    public static List<ServiceOptionContractFees> findAll(int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service option contract feeses.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service option contract feeses
     */
    public static List<ServiceOptionContractFees> findAll(int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service option contract feeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service option contract feeses.
     *
     * @return the number of service option contract feeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceOptionContractFeesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceOptionContractFeesPersistence, ServiceOptionContractFeesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceOptionContractFeesPersistence.class);
        ServiceTracker<ServiceOptionContractFeesPersistence, ServiceOptionContractFeesPersistence> serviceTracker = new ServiceTracker<ServiceOptionContractFeesPersistence, ServiceOptionContractFeesPersistence>(
                bundle.getBundleContext(), ServiceOptionContractFeesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}