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

import com.alepo.se.crm.billing.model.ProvisioningTransaction;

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
 * The persistence utility for the provisioning transaction service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.ProvisioningTransactionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransactionPersistence
 * @generated
 */
public class ProvisioningTransactionUtil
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
    public static void clearCache(ProvisioningTransaction provisioningTransaction)
    {
        getPersistence().clearCache(provisioningTransaction);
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
    public static Map<Serializable, ProvisioningTransaction> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProvisioningTransaction> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProvisioningTransaction> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProvisioningTransaction> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProvisioningTransaction update(ProvisioningTransaction provisioningTransaction)
    {
        return getPersistence().update(provisioningTransaction);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProvisioningTransaction update(ProvisioningTransaction provisioningTransaction, ServiceContext serviceContext)
    {
        return getPersistence().update(provisioningTransaction, serviceContext);
    }


    /**
     * Returns all the provisioning transactions where billIndex = &#63; and companyId =
     * &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @return the matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId)
    {
        return getPersistence().findByBillIndex(billIndex, companyId);
    }


    /**
     * Returns a range of all the provisioning transactions where billIndex = &#63; and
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end)
    {
        return getPersistence().findByBillIndex(billIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where billIndex =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().findByBillIndex(billIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where billIndex =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByBillIndex(billIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public static ProvisioningTransaction findByBillIndex_First(long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByBillIndex_First(billIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public static ProvisioningTransaction fetchByBillIndex_First(long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().fetchByBillIndex_First(billIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public static ProvisioningTransaction findByBillIndex_Last(long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByBillIndex_Last(billIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public static ProvisioningTransaction fetchByBillIndex_Last(long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().fetchByBillIndex_Last(billIndex, companyId, orderByComparator);
    }


    /**
     * Returns the provisioning transactions before and after the current provisioning
     * transaction in the ordered set where billIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionIndex the primary key of the current provisioning
     *            transaction
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public static ProvisioningTransaction[] findByBillIndex_PrevAndNext(long provisioningTransactionIndex, long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByBillIndex_PrevAndNext(provisioningTransactionIndex, billIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning transactions where billIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     */
    public static void removeByBillIndex(long billIndex, long companyId)
    {
        getPersistence().removeByBillIndex(billIndex, companyId);
    }


    /**
     * Returns the number of provisioning transactions where billIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @return the number of matching provisioning transactions
     */
    public static int countByBillIndex(long billIndex, long companyId)
    {
        return getPersistence().countByBillIndex(billIndex, companyId);
    }


    /**
     * Returns all the provisioning transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the provisioning transactions where companyId = &#63;.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where companyId =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where companyId =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning transactions
     */
    public static List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public static ProvisioningTransaction findByCompanyId_First(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public static ProvisioningTransaction fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public static ProvisioningTransaction findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public static ProvisioningTransaction fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the provisioning transactions before and after the current provisioning
     * transaction in the ordered set where companyId = &#63;.
     *
     * @param provisioningTransactionIndex the primary key of the current provisioning
     *            transaction
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public static ProvisioningTransaction[] findByCompanyId_PrevAndNext(long provisioningTransactionIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(provisioningTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning transactions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of provisioning transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning transactions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the provisioning transaction in the entity cache if it is enabled.
     *
     * @param provisioningTransaction the provisioning transaction
     */
    public static void cacheResult(ProvisioningTransaction provisioningTransaction)
    {
        getPersistence().cacheResult(provisioningTransaction);
    }


    /**
     * Caches the provisioning transactions in the entity cache if it is enabled.
     *
     * @param provisioningTransactions the provisioning transactions
     */
    public static void cacheResult(List<ProvisioningTransaction> provisioningTransactions)
    {
        getPersistence().cacheResult(provisioningTransactions);
    }


    /**
     * Creates a new provisioning transaction with the primary key. Does not add the
     * provisioning transaction to the database.
     *
     * @param provisioningTransactionIndex the primary key for the new provisioning
     *            transaction
     * @return the new provisioning transaction
     */
    public static ProvisioningTransaction create(long provisioningTransactionIndex)
    {
        return getPersistence().create(provisioningTransactionIndex);
    }


    /**
     * Removes the provisioning transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction that was removed
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public static ProvisioningTransaction remove(long provisioningTransactionIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().remove(provisioningTransactionIndex);
    }


    public static ProvisioningTransaction updateImpl(ProvisioningTransaction provisioningTransaction)
    {
        return getPersistence().updateImpl(provisioningTransaction);
    }


    /**
     * Returns the provisioning transaction with the primary key or throws a
     * <code>NoSuchProvisioningTransactionException</code> if it could not be found.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public static ProvisioningTransaction findByPrimaryKey(long provisioningTransactionIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException
    {
        return getPersistence().findByPrimaryKey(provisioningTransactionIndex);
    }


    /**
     * Returns the provisioning transaction with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction, or <code>null</code> if a provisioning
     *         transaction with the primary key could not be found
     */
    public static ProvisioningTransaction fetchByPrimaryKey(long provisioningTransactionIndex)
    {
        return getPersistence().fetchByPrimaryKey(provisioningTransactionIndex);
    }


    /**
     * Returns all the provisioning transactions.
     *
     * @return the provisioning transactions
     */
    public static List<ProvisioningTransaction> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the provisioning transactions.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of provisioning transactions
     */
    public static List<ProvisioningTransaction> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the provisioning transactions.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning transactions
     */
    public static List<ProvisioningTransaction> findAll(int start, int end, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning transactions.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning transactions
     */
    public static List<ProvisioningTransaction> findAll(int start, int end, OrderByComparator<ProvisioningTransaction> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the provisioning transactions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of provisioning transactions.
     *
     * @return the number of provisioning transactions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProvisioningTransactionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProvisioningTransactionPersistence, ProvisioningTransactionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProvisioningTransactionPersistence.class);
        ServiceTracker<ProvisioningTransactionPersistence, ProvisioningTransactionPersistence> serviceTracker = new ServiceTracker<ProvisioningTransactionPersistence, ProvisioningTransactionPersistence>(
                bundle.getBundleContext(), ProvisioningTransactionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}