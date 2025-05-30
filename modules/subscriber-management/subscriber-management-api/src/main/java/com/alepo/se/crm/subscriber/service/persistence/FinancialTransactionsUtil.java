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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.FinancialTransactions;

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
 * The persistence utility for the financial transactions service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.FinancialTransactionsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FinancialTransactionsPersistence
 * @generated
 */
public class FinancialTransactionsUtil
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
    public static void clearCache(FinancialTransactions financialTransactions)
    {
        getPersistence().clearCache(financialTransactions);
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
    public static Map<Serializable, FinancialTransactions> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<FinancialTransactions> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<FinancialTransactions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<FinancialTransactions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static FinancialTransactions update(FinancialTransactions financialTransactions)
    {
        return getPersistence().update(financialTransactions);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static FinancialTransactions update(FinancialTransactions financialTransactions, ServiceContext serviceContext)
    {
        return getPersistence().update(financialTransactions, serviceContext);
    }


    /**
     * Returns all the financial transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching financial transactionses
     */
    public static List<FinancialTransactions> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the financial transactionses where companyId = &#63;.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of matching financial transactionses
     */
    public static List<FinancialTransactions> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the financial transactionses where companyId =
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching financial transactionses
     */
    public static List<FinancialTransactions> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the financial transactionses where companyId =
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching financial transactionses
     */
    public static List<FinancialTransactions> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<FinancialTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first financial transactions in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching financial transactions
     * @throws NoSuchFinancialTransactionsException if a matching financial transactions
     *             could not be found
     */
    public static FinancialTransactions findByCompanyId_First(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first financial transactions in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching financial transactions, or <code>null</code> if a
     *         matching financial transactions could not be found
     */
    public static FinancialTransactions fetchByCompanyId_First(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last financial transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching financial transactions
     * @throws NoSuchFinancialTransactionsException if a matching financial transactions
     *             could not be found
     */
    public static FinancialTransactions findByCompanyId_Last(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last financial transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching financial transactions, or <code>null</code> if a
     *         matching financial transactions could not be found
     */
    public static FinancialTransactions fetchByCompanyId_Last(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the financial transactionses before and after the current financial
     * transactions in the ordered set where companyId = &#63;.
     *
     * @param financialTransactionIndex the primary key of the current financial
     *            transactions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    public static FinancialTransactions[] findByCompanyId_PrevAndNext(long financialTransactionIndex, long companyId,
            OrderByComparator<FinancialTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(financialTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the financial transactionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of financial transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching financial transactionses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the financial transactions in the entity cache if it is enabled.
     *
     * @param financialTransactions the financial transactions
     */
    public static void cacheResult(FinancialTransactions financialTransactions)
    {
        getPersistence().cacheResult(financialTransactions);
    }


    /**
     * Caches the financial transactionses in the entity cache if it is enabled.
     *
     * @param financialTransactionses the financial transactionses
     */
    public static void cacheResult(List<FinancialTransactions> financialTransactionses)
    {
        getPersistence().cacheResult(financialTransactionses);
    }


    /**
     * Creates a new financial transactions with the primary key. Does not add the
     * financial transactions to the database.
     *
     * @param financialTransactionIndex the primary key for the new financial transactions
     * @return the new financial transactions
     */
    public static FinancialTransactions create(long financialTransactionIndex)
    {
        return getPersistence().create(financialTransactionIndex);
    }


    /**
     * Removes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    public static FinancialTransactions remove(long financialTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException
    {
        return getPersistence().remove(financialTransactionIndex);
    }


    public static FinancialTransactions updateImpl(FinancialTransactions financialTransactions)
    {
        return getPersistence().updateImpl(financialTransactions);
    }


    /**
     * Returns the financial transactions with the primary key or throws a
     * <code>NoSuchFinancialTransactionsException</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    public static FinancialTransactions findByPrimaryKey(long financialTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException
    {
        return getPersistence().findByPrimaryKey(financialTransactionIndex);
    }


    /**
     * Returns the financial transactions with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions, or <code>null</code> if a financial
     *         transactions with the primary key could not be found
     */
    public static FinancialTransactions fetchByPrimaryKey(long financialTransactionIndex)
    {
        return getPersistence().fetchByPrimaryKey(financialTransactionIndex);
    }


    /**
     * Returns all the financial transactionses.
     *
     * @return the financial transactionses
     */
    public static List<FinancialTransactions> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of financial transactionses
     */
    public static List<FinancialTransactions> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of financial transactionses
     */
    public static List<FinancialTransactions> findAll(int start, int end, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of financial transactionses
     */
    public static List<FinancialTransactions> findAll(int start, int end, OrderByComparator<FinancialTransactions> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the financial transactionses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of financial transactionses.
     *
     * @return the number of financial transactionses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static FinancialTransactionsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<FinancialTransactionsPersistence, FinancialTransactionsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(FinancialTransactionsPersistence.class);
        ServiceTracker<FinancialTransactionsPersistence, FinancialTransactionsPersistence> serviceTracker = new ServiceTracker<FinancialTransactionsPersistence, FinancialTransactionsPersistence>(
                bundle.getBundleContext(), FinancialTransactionsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}