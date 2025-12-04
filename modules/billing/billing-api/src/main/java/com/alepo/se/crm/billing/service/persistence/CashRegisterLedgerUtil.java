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

import com.alepo.se.crm.billing.model.CashRegisterLedger;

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
 * The persistence utility for the cash register ledger service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.CashRegisterLedgerPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedgerPersistence
 * @generated
 */
public class CashRegisterLedgerUtil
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
    public static void clearCache(CashRegisterLedger cashRegisterLedger)
    {
        getPersistence().clearCache(cashRegisterLedger);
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
    public static Map<Serializable, CashRegisterLedger> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CashRegisterLedger> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CashRegisterLedger> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CashRegisterLedger> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CashRegisterLedger> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CashRegisterLedger update(CashRegisterLedger cashRegisterLedger)
    {
        return getPersistence().update(cashRegisterLedger);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CashRegisterLedger update(CashRegisterLedger cashRegisterLedger, ServiceContext serviceContext)
    {
        return getPersistence().update(cashRegisterLedger, serviceContext);
    }


    /**
     * Returns all the cash register ledgers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cash register ledgers
     */
    public static List<CashRegisterLedger> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the cash register ledgers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @return the range of matching cash register ledgers
     */
    public static List<CashRegisterLedger> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the cash register ledgers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cash register ledgers
     */
    public static List<CashRegisterLedger> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CashRegisterLedger> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the cash register ledgers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cash register ledgers
     */
    public static List<CashRegisterLedger> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CashRegisterLedger> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a matching cash register ledger could
     *             not be found
     */
    public static CashRegisterLedger findByCompanyId_First(long companyId, OrderByComparator<CashRegisterLedger> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register ledger, or <code>null</code> if a matching
     *         cash register ledger could not be found
     */
    public static CashRegisterLedger fetchByCompanyId_First(long companyId, OrderByComparator<CashRegisterLedger> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a matching cash register ledger could
     *             not be found
     */
    public static CashRegisterLedger findByCompanyId_Last(long companyId, OrderByComparator<CashRegisterLedger> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last cash register ledger in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register ledger, or <code>null</code> if a matching
     *         cash register ledger could not be found
     */
    public static CashRegisterLedger fetchByCompanyId_Last(long companyId, OrderByComparator<CashRegisterLedger> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the cash register ledgers before and after the current cash register ledger
     * in the ordered set where companyId = &#63;.
     *
     * @param ledgerIndex the primary key of the current cash register ledger
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    public static CashRegisterLedger[] findByCompanyId_PrevAndNext(long ledgerIndex, long companyId,
            OrderByComparator<CashRegisterLedger> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ledgerIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the cash register ledgers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of cash register ledgers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cash register ledgers
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the cash register ledger in the entity cache if it is enabled.
     *
     * @param cashRegisterLedger the cash register ledger
     */
    public static void cacheResult(CashRegisterLedger cashRegisterLedger)
    {
        getPersistence().cacheResult(cashRegisterLedger);
    }


    /**
     * Caches the cash register ledgers in the entity cache if it is enabled.
     *
     * @param cashRegisterLedgers the cash register ledgers
     */
    public static void cacheResult(List<CashRegisterLedger> cashRegisterLedgers)
    {
        getPersistence().cacheResult(cashRegisterLedgers);
    }


    /**
     * Creates a new cash register ledger with the primary key. Does not add the cash
     * register ledger to the database.
     *
     * @param ledgerIndex the primary key for the new cash register ledger
     * @return the new cash register ledger
     */
    public static CashRegisterLedger create(long ledgerIndex)
    {
        return getPersistence().create(ledgerIndex);
    }


    /**
     * Removes the cash register ledger with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger that was removed
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    public static CashRegisterLedger remove(long ledgerIndex) throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException
    {
        return getPersistence().remove(ledgerIndex);
    }


    public static CashRegisterLedger updateImpl(CashRegisterLedger cashRegisterLedger)
    {
        return getPersistence().updateImpl(cashRegisterLedger);
    }


    /**
     * Returns the cash register ledger with the primary key or throws a
     * <code>NoSuchCashRegisterLedgerException</code> if it could not be found.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    public static CashRegisterLedger findByPrimaryKey(long ledgerIndex) throws com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException
    {
        return getPersistence().findByPrimaryKey(ledgerIndex);
    }


    /**
     * Returns the cash register ledger with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger, or <code>null</code> if a cash register ledger
     *         with the primary key could not be found
     */
    public static CashRegisterLedger fetchByPrimaryKey(long ledgerIndex)
    {
        return getPersistence().fetchByPrimaryKey(ledgerIndex);
    }


    /**
     * Returns all the cash register ledgers.
     *
     * @return the cash register ledgers
     */
    public static List<CashRegisterLedger> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @return the range of cash register ledgers
     */
    public static List<CashRegisterLedger> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash register ledgers
     */
    public static List<CashRegisterLedger> findAll(int start, int end, OrderByComparator<CashRegisterLedger> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash register ledgers
     */
    public static List<CashRegisterLedger> findAll(int start, int end, OrderByComparator<CashRegisterLedger> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the cash register ledgers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of cash register ledgers.
     *
     * @return the number of cash register ledgers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CashRegisterLedgerPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CashRegisterLedgerPersistence, CashRegisterLedgerPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CashRegisterLedgerPersistence.class);
        ServiceTracker<CashRegisterLedgerPersistence, CashRegisterLedgerPersistence> serviceTracker = new ServiceTracker<CashRegisterLedgerPersistence, CashRegisterLedgerPersistence>(
                bundle.getBundleContext(), CashRegisterLedgerPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}