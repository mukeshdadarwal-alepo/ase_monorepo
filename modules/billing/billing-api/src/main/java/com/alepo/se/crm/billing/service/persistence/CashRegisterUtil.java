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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.model.CashRegister;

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
 * The persistence utility for the cash register service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.CashRegisterPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterPersistence
 * @generated
 */
public class CashRegisterUtil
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
    public static void clearCache(CashRegister cashRegister)
    {
        getPersistence().clearCache(cashRegister);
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
    public static Map<Serializable, CashRegister> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CashRegister> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CashRegister> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CashRegister> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CashRegister> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CashRegister update(CashRegister cashRegister)
    {
        return getPersistence().update(cashRegister);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CashRegister update(CashRegister cashRegister, ServiceContext serviceContext)
    {
        return getPersistence().update(cashRegister, serviceContext);
    }


    /**
     * Returns the cash register where assignedTo = &#63; and companyId = &#63; or throws
     * a <code>NoSuchCashRegisterException</code> if it could not be found.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the matching cash register
     * @throws NoSuchCashRegisterException if a matching cash register could not be found
     */
    public static CashRegister findByAssignedTo(String assignedTo, long companyId)
            throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().findByAssignedTo(assignedTo, companyId);
    }


    /**
     * Returns the cash register where assignedTo = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public static CashRegister fetchByAssignedTo(String assignedTo, long companyId)
    {
        return getPersistence().fetchByAssignedTo(assignedTo, companyId);
    }


    /**
     * Returns the cash register where assignedTo = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public static CashRegister fetchByAssignedTo(String assignedTo, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByAssignedTo(assignedTo, companyId, useFinderCache);
    }


    /**
     * Removes the cash register where assignedTo = &#63; and companyId = &#63; from the
     * database.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the cash register that was removed
     */
    public static CashRegister removeByAssignedTo(String assignedTo, long companyId)
            throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().removeByAssignedTo(assignedTo, companyId);
    }


    /**
     * Returns the number of cash registers where assignedTo = &#63; and companyId =
     * &#63;.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the number of matching cash registers
     */
    public static int countByAssignedTo(String assignedTo, long companyId)
    {
        return getPersistence().countByAssignedTo(assignedTo, companyId);
    }


    /**
     * Returns all the cash registers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cash registers
     */
    public static List<CashRegister> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the cash registers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @return the range of matching cash registers
     */
    public static List<CashRegister> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the cash registers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cash registers
     */
    public static List<CashRegister> findByCompanyId(long companyId, int start, int end, OrderByComparator<CashRegister> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the cash registers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cash registers
     */
    public static List<CashRegister> findByCompanyId(long companyId, int start, int end, OrderByComparator<CashRegister> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register
     * @throws NoSuchCashRegisterException if a matching cash register could not be found
     */
    public static CashRegister findByCompanyId_First(long companyId, OrderByComparator<CashRegister> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public static CashRegister fetchByCompanyId_First(long companyId, OrderByComparator<CashRegister> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register
     * @throws NoSuchCashRegisterException if a matching cash register could not be found
     */
    public static CashRegister findByCompanyId_Last(long companyId, OrderByComparator<CashRegister> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public static CashRegister fetchByCompanyId_Last(long companyId, OrderByComparator<CashRegister> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the cash registers before and after the current cash register in the
     * ordered set where companyId = &#63;.
     *
     * @param cashRegisterIndex the primary key of the current cash register
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cash register
     * @throws NoSuchCashRegisterException if a cash register with the primary key could
     *             not be found
     */
    public static CashRegister[] findByCompanyId_PrevAndNext(long cashRegisterIndex, long companyId,
            OrderByComparator<CashRegister> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().findByCompanyId_PrevAndNext(cashRegisterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the cash registers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of cash registers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cash registers
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the cash register in the entity cache if it is enabled.
     *
     * @param cashRegister the cash register
     */
    public static void cacheResult(CashRegister cashRegister)
    {
        getPersistence().cacheResult(cashRegister);
    }


    /**
     * Caches the cash registers in the entity cache if it is enabled.
     *
     * @param cashRegisters the cash registers
     */
    public static void cacheResult(List<CashRegister> cashRegisters)
    {
        getPersistence().cacheResult(cashRegisters);
    }


    /**
     * Creates a new cash register with the primary key. Does not add the cash register to
     * the database.
     *
     * @param cashRegisterIndex the primary key for the new cash register
     * @return the new cash register
     */
    public static CashRegister create(long cashRegisterIndex)
    {
        return getPersistence().create(cashRegisterIndex);
    }


    /**
     * Removes the cash register with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register that was removed
     * @throws NoSuchCashRegisterException if a cash register with the primary key could
     *             not be found
     */
    public static CashRegister remove(long cashRegisterIndex) throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().remove(cashRegisterIndex);
    }


    public static CashRegister updateImpl(CashRegister cashRegister)
    {
        return getPersistence().updateImpl(cashRegister);
    }


    /**
     * Returns the cash register with the primary key or throws a
     * <code>NoSuchCashRegisterException</code> if it could not be found.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register
     * @throws NoSuchCashRegisterException if a cash register with the primary key could
     *             not be found
     */
    public static CashRegister findByPrimaryKey(long cashRegisterIndex) throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterException
    {
        return getPersistence().findByPrimaryKey(cashRegisterIndex);
    }


    /**
     * Returns the cash register with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register, or <code>null</code> if a cash register with the primary
     *         key could not be found
     */
    public static CashRegister fetchByPrimaryKey(long cashRegisterIndex)
    {
        return getPersistence().fetchByPrimaryKey(cashRegisterIndex);
    }


    /**
     * Returns all the cash registers.
     *
     * @return the cash registers
     */
    public static List<CashRegister> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the cash registers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @return the range of cash registers
     */
    public static List<CashRegister> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the cash registers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash registers
     */
    public static List<CashRegister> findAll(int start, int end, OrderByComparator<CashRegister> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the cash registers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash registers
     */
    public static List<CashRegister> findAll(int start, int end, OrderByComparator<CashRegister> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the cash registers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of cash registers.
     *
     * @return the number of cash registers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CashRegisterPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CashRegisterPersistence, CashRegisterPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CashRegisterPersistence.class);
        ServiceTracker<CashRegisterPersistence, CashRegisterPersistence> serviceTracker = new ServiceTracker<CashRegisterPersistence, CashRegisterPersistence>(
                bundle.getBundleContext(), CashRegisterPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}