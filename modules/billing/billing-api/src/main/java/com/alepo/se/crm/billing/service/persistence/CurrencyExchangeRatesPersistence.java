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

import com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException;
import com.alepo.se.crm.billing.model.CurrencyExchangeRates;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the currency exchange rates service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRatesUtil
 * @generated
 */
@ProviderType
public interface CurrencyExchangeRatesPersistence extends BasePersistence<CurrencyExchangeRates>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CurrencyExchangeRatesUtil} to access the currency exchange rates persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Caches the currency exchange rates in the entity cache if it is enabled.
     *
     * @param currencyExchangeRates the currency exchange rates
     */
    public void cacheResult(CurrencyExchangeRates currencyExchangeRates);


    /**
     * Caches the currency exchange rateses in the entity cache if it is enabled.
     *
     * @param currencyExchangeRateses the currency exchange rateses
     */
    public void cacheResult(java.util.List<CurrencyExchangeRates> currencyExchangeRateses);


    /**
     * Creates a new currency exchange rates with the primary key. Does not add the
     * currency exchange rates to the database.
     *
     * @param currencyRatesIndex the primary key for the new currency exchange rates
     * @return the new currency exchange rates
     */
    public CurrencyExchangeRates create(long currencyRatesIndex);


    /**
     * Removes the currency exchange rates with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates that was removed
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    public CurrencyExchangeRates remove(long currencyRatesIndex) throws NoSuchCurrencyExchangeRatesException;


    public CurrencyExchangeRates updateImpl(CurrencyExchangeRates currencyExchangeRates);


    /**
     * Returns the currency exchange rates with the primary key or throws a
     * <code>NoSuchCurrencyExchangeRatesException</code> if it could not be found.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    public CurrencyExchangeRates findByPrimaryKey(long currencyRatesIndex) throws NoSuchCurrencyExchangeRatesException;


    /**
     * Returns the currency exchange rates with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates, or <code>null</code> if a currency exchange
     *         rates with the primary key could not be found
     */
    public CurrencyExchangeRates fetchByPrimaryKey(long currencyRatesIndex);


    /**
     * Returns all the currency exchange rateses.
     *
     * @return the currency exchange rateses
     */
    public java.util.List<CurrencyExchangeRates> findAll();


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
    public java.util.List<CurrencyExchangeRates> findAll(int start, int end);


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
    public java.util.List<CurrencyExchangeRates> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CurrencyExchangeRates> orderByComparator);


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
    public java.util.List<CurrencyExchangeRates> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CurrencyExchangeRates> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the currency exchange rateses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of currency exchange rateses.
     *
     * @return the number of currency exchange rateses
     */
    public int countAll();
}