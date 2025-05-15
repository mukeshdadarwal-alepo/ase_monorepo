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

import com.alepo.se.crm.pc.model.ServiceAllowance;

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
 * The persistence utility for the service allowance service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ServiceAllowancePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowancePersistence
 * @generated
 */
public class ServiceAllowanceUtil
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
    public static void clearCache(ServiceAllowance serviceAllowance)
    {
        getPersistence().clearCache(serviceAllowance);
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
    public static Map<Serializable, ServiceAllowance> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceAllowance> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceAllowance> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceAllowance> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceAllowance update(ServiceAllowance serviceAllowance)
    {
        return getPersistence().update(serviceAllowance);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceAllowance update(ServiceAllowance serviceAllowance, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceAllowance, serviceContext);
    }


    /**
     * Returns all the service allowances where serviceOptionIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId);
    }


    /**
     * Returns a range of all the service allowances where serviceOptionIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOptionIndex(serviceOptionIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public static ServiceAllowance findByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByServiceOptionIndex_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public static ServiceAllowance fetchByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionIndex_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public static ServiceAllowance findByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByServiceOptionIndex_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public static ServiceAllowance fetchByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionIndex_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public static ServiceAllowance[] findByServiceOptionIndex_PrevAndNext(long ServiceAllowanceIndex, long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByServiceOptionIndex_PrevAndNext(ServiceAllowanceIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service allowances where serviceOptionIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public static void removeByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        getPersistence().removeByServiceOptionIndex(serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of service allowances where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    public static int countByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        return getPersistence().countByServiceOptionIndex(serviceOptionIndex, companyId);
    }


    /**
     * Returns all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId)
    {
        return getPersistence().findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns a range of all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start,
            int end)
    {
        return getPersistence().findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start,
            int end, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    public static List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start,
            int end, OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public static ServiceAllowance findByServiceOptionAndBankType_First(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByServiceOptionAndBankType_First(serviceOptionIndex, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public static ServiceAllowance fetchByServiceOptionAndBankType_First(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionAndBankType_First(serviceOptionIndex, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public static ServiceAllowance findByServiceOptionAndBankType_Last(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByServiceOptionAndBankType_Last(serviceOptionIndex, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public static ServiceAllowance fetchByServiceOptionAndBankType_Last(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionAndBankType_Last(serviceOptionIndex, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where serviceOptionIndex = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public static ServiceAllowance[] findByServiceOptionAndBankType_PrevAndNext(long ServiceAllowanceIndex, long serviceOptionIndex,
            long bankTypeIndex, long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByServiceOptionAndBankType_PrevAndNext(ServiceAllowanceIndex, serviceOptionIndex, bankTypeIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     */
    public static void removeByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId)
    {
        getPersistence().removeByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns the number of service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    public static int countByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId)
    {
        return getPersistence().countByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns all the service allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service allowances
     */
    public static List<ServiceAllowance> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    public static List<ServiceAllowance> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    public static List<ServiceAllowance> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    public static List<ServiceAllowance> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceAllowance> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public static ServiceAllowance findByCompanyId_First(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public static ServiceAllowance fetchByCompanyId_First(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public static ServiceAllowance findByCompanyId_Last(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public static ServiceAllowance fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public static ServiceAllowance[] findByCompanyId_PrevAndNext(long ServiceAllowanceIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ServiceAllowanceIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service allowances where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of service allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the service allowance in the entity cache if it is enabled.
     *
     * @param serviceAllowance the service allowance
     */
    public static void cacheResult(ServiceAllowance serviceAllowance)
    {
        getPersistence().cacheResult(serviceAllowance);
    }


    /**
     * Caches the service allowances in the entity cache if it is enabled.
     *
     * @param serviceAllowances the service allowances
     */
    public static void cacheResult(List<ServiceAllowance> serviceAllowances)
    {
        getPersistence().cacheResult(serviceAllowances);
    }


    /**
     * Creates a new service allowance with the primary key. Does not add the service
     * allowance to the database.
     *
     * @param ServiceAllowanceIndex the primary key for the new service allowance
     * @return the new service allowance
     */
    public static ServiceAllowance create(long ServiceAllowanceIndex)
    {
        return getPersistence().create(ServiceAllowanceIndex);
    }


    /**
     * Removes the service allowance with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance that was removed
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public static ServiceAllowance remove(long ServiceAllowanceIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().remove(ServiceAllowanceIndex);
    }


    public static ServiceAllowance updateImpl(ServiceAllowance serviceAllowance)
    {
        return getPersistence().updateImpl(serviceAllowance);
    }


    /**
     * Returns the service allowance with the primary key or throws a
     * <code>NoSuchServiceAllowanceException</code> if it could not be found.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public static ServiceAllowance findByPrimaryKey(long ServiceAllowanceIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException
    {
        return getPersistence().findByPrimaryKey(ServiceAllowanceIndex);
    }


    /**
     * Returns the service allowance with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance, or <code>null</code> if a service allowance with the
     *         primary key could not be found
     */
    public static ServiceAllowance fetchByPrimaryKey(long ServiceAllowanceIndex)
    {
        return getPersistence().fetchByPrimaryKey(ServiceAllowanceIndex);
    }


    /**
     * Returns all the service allowances.
     *
     * @return the service allowances
     */
    public static List<ServiceAllowance> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of service allowances
     */
    public static List<ServiceAllowance> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service allowances
     */
    public static List<ServiceAllowance> findAll(int start, int end, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service allowances
     */
    public static List<ServiceAllowance> findAll(int start, int end, OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service allowances from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service allowances.
     *
     * @return the number of service allowances
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceAllowancePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceAllowancePersistence, ServiceAllowancePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceAllowancePersistence.class);
        ServiceTracker<ServiceAllowancePersistence, ServiceAllowancePersistence> serviceTracker = new ServiceTracker<ServiceAllowancePersistence, ServiceAllowancePersistence>(
                bundle.getBundleContext(), ServiceAllowancePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}