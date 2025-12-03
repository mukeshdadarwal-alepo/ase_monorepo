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
package com.alepo.se.crm.billing.service;

import com.alepo.se.crm.billing.model.CurrencyExchangeRates;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CurrencyExchangeRates. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.CurrencyExchangeRatesLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRatesLocalService
 * @generated
 */
public class CurrencyExchangeRatesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.CurrencyExchangeRatesLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the currency exchange rates to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CurrencyExchangeRatesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param currencyExchangeRates the currency exchange rates
     * @return the currency exchange rates that was added
     */
    public static CurrencyExchangeRates addCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates)
    {
        return getService().addCurrencyExchangeRates(currencyExchangeRates);
    }


    /**
     * Converts a specified amount of money to a different currency. The conversion uses
     * the current exchange rate for the specified foreign currency.
     *
     * @param amount The amount of money to convert.
     * @param foreignCurrency The code of the foreign currency to convert to.
     * @throws AlepoRollBackException If there is an error during the conversion
     *             process. @AIGeneratedComment.
     */
    public static com.liferay.portal.kernel.json.JSONObject convertCurrency(double amount, String foreignCurrency)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().convertCurrency(amount, foreignCurrency);
    }


    /**
     * Converts the currency of a subscriber's bill to a specified foreign currency. This
     * method uses the current exchange rate to calculate the converted amounts.
     *
     * @param subscriberIndex The index of the subscriber whose bill is to be converted.
     * @param invoiceNumber The invoice number of the bill to convert.
     * @param foreignCurrency The code of the foreign currency to convert to.
     * @throws AlepoRollBackException If there is an error during the conversion
     *             process. @AIGeneratedComment.
     */
    public static com.liferay.portal.kernel.json.JSONObject convertCurrencyForBill(long subscriberIndex, long invoiceNumber, String foreignCurrency)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().convertCurrencyForBill(subscriberIndex, invoiceNumber, foreignCurrency);
    }


    /**
     * Creates a new currency exchange rates with the primary key. Does not add the
     * currency exchange rates to the database.
     *
     * @param currencyRatesIndex the primary key for the new currency exchange rates
     * @return the new currency exchange rates
     */
    public static CurrencyExchangeRates createCurrencyExchangeRates(long currencyRatesIndex)
    {
        return getService().createCurrencyExchangeRates(currencyRatesIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the currency exchange rates from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CurrencyExchangeRatesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param currencyExchangeRates the currency exchange rates
     * @return the currency exchange rates that was removed
     */
    public static CurrencyExchangeRates deleteCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates)
    {
        return getService().deleteCurrencyExchangeRates(currencyExchangeRates);
    }


    /**
     * Deletes the currency exchange rates with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CurrencyExchangeRatesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates that was removed
     * @throws PortalException if a currency exchange rates with the primary key could not
     *             be found
     */
    public static CurrencyExchangeRates deleteCurrencyExchangeRates(long currencyRatesIndex) throws PortalException
    {
        return getService().deleteCurrencyExchangeRates(currencyRatesIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.billing.model.impl.CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.billing.model.impl.CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static CurrencyExchangeRates fetchCurrencyExchangeRates(long currencyRatesIndex)
    {
        return getService().fetchCurrencyExchangeRates(currencyRatesIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves the exchange rate between two specified currencies.
     *
     * @param fromCurrency The currency code to convert from.
     * @param toCurrency The currency code to convert to.
     * @return The CurrencyExchangeRates object containing the exchange rate
     *         information. @AIGeneratedComment.
     */
    public static CurrencyExchangeRates getCurrencyExchangeRate(String fromCurrency, String toCurrency)
            throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException, SystemException
    {
        return getService().getCurrencyExchangeRate(fromCurrency, toCurrency);
    }


    /**
     * Returns the currency exchange rates with the primary key.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates
     * @throws PortalException if a currency exchange rates with the primary key could not
     *             be found
     */
    public static CurrencyExchangeRates getCurrencyExchangeRates(long currencyRatesIndex) throws PortalException
    {
        return getService().getCurrencyExchangeRates(currencyRatesIndex);
    }


    /**
     * Returns a range of all the currency exchange rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.billing.model.impl.CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @return the range of currency exchange rateses
     */
    public static List<CurrencyExchangeRates> getCurrencyExchangeRateses(int start, int end)
    {
        return getService().getCurrencyExchangeRateses(start, end);
    }


    /**
     * Returns the number of currency exchange rateses.
     *
     * @return the number of currency exchange rateses
     */
    public static int getCurrencyExchangeRatesesCount()
    {
        return getService().getCurrencyExchangeRatesesCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the currency exchange rates in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CurrencyExchangeRatesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param currencyExchangeRates the currency exchange rates
     * @return the currency exchange rates that was updated
     */
    public static CurrencyExchangeRates updateCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates)
    {
        return getService().updateCurrencyExchangeRates(currencyExchangeRates);
    }


    public static CurrencyExchangeRatesLocalService getService()
    {
        return _service;
    }

    private static volatile CurrencyExchangeRatesLocalService _service;
}