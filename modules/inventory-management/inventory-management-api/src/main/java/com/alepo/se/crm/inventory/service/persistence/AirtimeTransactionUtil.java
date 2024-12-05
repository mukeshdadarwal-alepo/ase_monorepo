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

import com.alepo.se.crm.inventory.model.AirtimeTransaction;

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
 * The persistence utility for the airtime transaction service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.AirtimeTransactionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransactionPersistence
 * @generated
 */
public class AirtimeTransactionUtil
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
    public static void clearCache(AirtimeTransaction airtimeTransaction)
    {
        getPersistence().clearCache(airtimeTransaction);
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
    public static Map<Serializable, AirtimeTransaction> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AirtimeTransaction> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AirtimeTransaction> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AirtimeTransaction> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AirtimeTransaction> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AirtimeTransaction update(AirtimeTransaction airtimeTransaction)
    {
        return getPersistence().update(airtimeTransaction);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AirtimeTransaction update(AirtimeTransaction airtimeTransaction, ServiceContext serviceContext)
    {
        return getPersistence().update(airtimeTransaction, serviceContext);
    }


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * or throws a <code>NoSuchAirtimeTransactionException</code> if it could not be
     * found.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    public static AirtimeTransaction findByafiliateIndex(long afiliateIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().findByafiliateIndex(afiliateIndex, companyId);
    }


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public static AirtimeTransaction fetchByafiliateIndex(long afiliateIndex, long companyId)
    {
        return getPersistence().fetchByafiliateIndex(afiliateIndex, companyId);
    }


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public static AirtimeTransaction fetchByafiliateIndex(long afiliateIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByafiliateIndex(afiliateIndex, companyId, useFinderCache);
    }


    /**
     * Removes the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the airtime transaction that was removed
     */
    public static AirtimeTransaction removeByafiliateIndex(long afiliateIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().removeByafiliateIndex(afiliateIndex, companyId);
    }


    /**
     * Returns the number of airtime transactions where afiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the number of matching airtime transactions
     */
    public static int countByafiliateIndex(long afiliateIndex, long companyId)
    {
        return getPersistence().countByafiliateIndex(afiliateIndex, companyId);
    }


    /**
     * Returns all the airtime transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching airtime transactions
     */
    public static List<AirtimeTransaction> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the airtime transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @return the range of matching airtime transactions
     */
    public static List<AirtimeTransaction> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the airtime transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime transactions
     */
    public static List<AirtimeTransaction> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AirtimeTransaction> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the airtime transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime transactions
     */
    public static List<AirtimeTransaction> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AirtimeTransaction> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    public static AirtimeTransaction findByCompanyId_First(long companyId, OrderByComparator<AirtimeTransaction> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public static AirtimeTransaction fetchByCompanyId_First(long companyId, OrderByComparator<AirtimeTransaction> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    public static AirtimeTransaction findByCompanyId_Last(long companyId, OrderByComparator<AirtimeTransaction> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public static AirtimeTransaction fetchByCompanyId_Last(long companyId, OrderByComparator<AirtimeTransaction> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the airtime transactions before and after the current airtime transaction
     * in the ordered set where companyId = &#63;.
     *
     * @param airtimeTransactionIndex the primary key of the current airtime transaction
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime transaction
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    public static AirtimeTransaction[] findByCompanyId_PrevAndNext(long airtimeTransactionIndex, long companyId,
            OrderByComparator<AirtimeTransaction> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(airtimeTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the airtime transactions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of airtime transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching airtime transactions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the airtime transaction in the entity cache if it is enabled.
     *
     * @param airtimeTransaction the airtime transaction
     */
    public static void cacheResult(AirtimeTransaction airtimeTransaction)
    {
        getPersistence().cacheResult(airtimeTransaction);
    }


    /**
     * Caches the airtime transactions in the entity cache if it is enabled.
     *
     * @param airtimeTransactions the airtime transactions
     */
    public static void cacheResult(List<AirtimeTransaction> airtimeTransactions)
    {
        getPersistence().cacheResult(airtimeTransactions);
    }


    /**
     * Creates a new airtime transaction with the primary key. Does not add the airtime
     * transaction to the database.
     *
     * @param airtimeTransactionIndex the primary key for the new airtime transaction
     * @return the new airtime transaction
     */
    public static AirtimeTransaction create(long airtimeTransactionIndex)
    {
        return getPersistence().create(airtimeTransactionIndex);
    }


    /**
     * Removes the airtime transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction that was removed
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    public static AirtimeTransaction remove(long airtimeTransactionIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().remove(airtimeTransactionIndex);
    }


    public static AirtimeTransaction updateImpl(AirtimeTransaction airtimeTransaction)
    {
        return getPersistence().updateImpl(airtimeTransaction);
    }


    /**
     * Returns the airtime transaction with the primary key or throws a
     * <code>NoSuchAirtimeTransactionException</code> if it could not be found.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    public static AirtimeTransaction findByPrimaryKey(long airtimeTransactionIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException
    {
        return getPersistence().findByPrimaryKey(airtimeTransactionIndex);
    }


    /**
     * Returns the airtime transaction with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction, or <code>null</code> if a airtime transaction with
     *         the primary key could not be found
     */
    public static AirtimeTransaction fetchByPrimaryKey(long airtimeTransactionIndex)
    {
        return getPersistence().fetchByPrimaryKey(airtimeTransactionIndex);
    }


    /**
     * Returns all the airtime transactions.
     *
     * @return the airtime transactions
     */
    public static List<AirtimeTransaction> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @return the range of airtime transactions
     */
    public static List<AirtimeTransaction> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime transactions
     */
    public static List<AirtimeTransaction> findAll(int start, int end, OrderByComparator<AirtimeTransaction> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime transactions
     */
    public static List<AirtimeTransaction> findAll(int start, int end, OrderByComparator<AirtimeTransaction> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the airtime transactions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of airtime transactions.
     *
     * @return the number of airtime transactions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AirtimeTransactionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AirtimeTransactionPersistence, AirtimeTransactionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AirtimeTransactionPersistence.class);
        ServiceTracker<AirtimeTransactionPersistence, AirtimeTransactionPersistence> serviceTracker = new ServiceTracker<AirtimeTransactionPersistence, AirtimeTransactionPersistence>(
                bundle.getBundleContext(), AirtimeTransactionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}