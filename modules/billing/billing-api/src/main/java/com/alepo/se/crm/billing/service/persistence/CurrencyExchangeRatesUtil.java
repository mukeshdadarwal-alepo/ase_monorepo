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

import com.alepo.se.crm.billing.model.CurrencyExchangeRates;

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
 * The persistence utility for the currency exchange rates service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.CurrencyExchangeRatesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRatesPersistence
 * @generated
 */
public class CurrencyExchangeRatesUtil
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
    public static void clearCache(CurrencyExchangeRates currencyExchangeRates)
    {
        getPersistence().clearCache(currencyExchangeRates);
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
    public static Map<Serializable, CurrencyExchangeRates> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CurrencyExchangeRates> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CurrencyExchangeRates> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CurrencyExchangeRates> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CurrencyExchangeRates update(CurrencyExchangeRates currencyExchangeRates)
    {
        return getPersistence().update(currencyExchangeRates);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CurrencyExchangeRates update(CurrencyExchangeRates currencyExchangeRates, ServiceContext serviceContext)
    {
        return getPersistence().update(currencyExchangeRates, serviceContext);
    }


    /**
     * Returns all the currency exchange rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the currency exchange rateses where companyId = &#63;.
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
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @return the range of matching currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses where companyId =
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
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses where companyId =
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
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CurrencyExchangeRates> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a matching currency exchange rates
     *             could not be found
     */
    public static CurrencyExchangeRates findByCompanyId_First(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching currency exchange rates, or <code>null</code> if a
     *         matching currency exchange rates could not be found
     */
    public static CurrencyExchangeRates fetchByCompanyId_First(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a matching currency exchange rates
     *             could not be found
     */
    public static CurrencyExchangeRates findByCompanyId_Last(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching currency exchange rates, or <code>null</code> if a
     *         matching currency exchange rates could not be found
     */
    public static CurrencyExchangeRates fetchByCompanyId_Last(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the currency exchange rateses before and after the current currency
     * exchange rates in the ordered set where companyId = &#63;.
     *
     * @param currencyRatesIndex the primary key of the current currency exchange rates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    public static CurrencyExchangeRates[] findByCompanyId_PrevAndNext(long currencyRatesIndex, long companyId,
            OrderByComparator<CurrencyExchangeRates> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(currencyRatesIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the currency exchange rateses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of currency exchange rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching currency exchange rateses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the currency exchange rates in the entity cache if it is enabled.
     *
     * @param currencyExchangeRates the currency exchange rates
     */
    public static void cacheResult(CurrencyExchangeRates currencyExchangeRates)
    {
        getPersistence().cacheResult(currencyExchangeRates);
    }


    /**
     * Caches the currency exchange rateses in the entity cache if it is enabled.
     *
     * @param currencyExchangeRateses the currency exchange rateses
     */
    public static void cacheResult(List<CurrencyExchangeRates> currencyExchangeRateses)
    {
        getPersistence().cacheResult(currencyExchangeRateses);
    }


    /**
     * Creates a new currency exchange rates with the primary key. Does not add the
     * currency exchange rates to the database.
     *
     * @param currencyRatesIndex the primary key for the new currency exchange rates
     * @return the new currency exchange rates
     */
    public static CurrencyExchangeRates create(long currencyRatesIndex)
    {
        return getPersistence().create(currencyRatesIndex);
    }


    /**
     * Removes the currency exchange rates with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates that was removed
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    public static CurrencyExchangeRates remove(long currencyRatesIndex) throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException
    {
        return getPersistence().remove(currencyRatesIndex);
    }


    public static CurrencyExchangeRates updateImpl(CurrencyExchangeRates currencyExchangeRates)
    {
        return getPersistence().updateImpl(currencyExchangeRates);
    }


    /**
     * Returns the currency exchange rates with the primary key or throws a
     * <code>NoSuchCurrencyExchangeRatesException</code> if it could not be found.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    public static CurrencyExchangeRates findByPrimaryKey(long currencyRatesIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException
    {
        return getPersistence().findByPrimaryKey(currencyRatesIndex);
    }


    /**
     * Returns the currency exchange rates with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates, or <code>null</code> if a currency exchange
     *         rates with the primary key could not be found
     */
    public static CurrencyExchangeRates fetchByPrimaryKey(long currencyRatesIndex)
    {
        return getPersistence().fetchByPrimaryKey(currencyRatesIndex);
    }


    /**
     * Returns all the currency exchange rateses.
     *
     * @return the currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the currency exchange rateses.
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
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @return the range of currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses.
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
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findAll(int start, int end, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses.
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
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of currency exchange rateses
     */
    public static List<CurrencyExchangeRates> findAll(int start, int end, OrderByComparator<CurrencyExchangeRates> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the currency exchange rateses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of currency exchange rateses.
     *
     * @return the number of currency exchange rateses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CurrencyExchangeRatesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CurrencyExchangeRatesPersistence, CurrencyExchangeRatesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CurrencyExchangeRatesPersistence.class);
        ServiceTracker<CurrencyExchangeRatesPersistence, CurrencyExchangeRatesPersistence> serviceTracker = new ServiceTracker<CurrencyExchangeRatesPersistence, CurrencyExchangeRatesPersistence>(
                bundle.getBundleContext(), CurrencyExchangeRatesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}