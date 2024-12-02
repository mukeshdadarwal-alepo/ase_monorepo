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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CurrencyExchangeRatesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRatesLocalService
 * @generated
 */
public class CurrencyExchangeRatesLocalServiceWrapper implements CurrencyExchangeRatesLocalService, ServiceWrapper<CurrencyExchangeRatesLocalService>
{

    public CurrencyExchangeRatesLocalServiceWrapper(CurrencyExchangeRatesLocalService currencyExchangeRatesLocalService)
    {
        _currencyExchangeRatesLocalService = currencyExchangeRatesLocalService;
    }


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
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates addCurrencyExchangeRates(
            com.alepo.se.crm.billing.model.CurrencyExchangeRates currencyExchangeRates)
    {
        return _currencyExchangeRatesLocalService.addCurrencyExchangeRates(currencyExchangeRates);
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
    @Override
    public com.liferay.portal.kernel.json.JSONObject convertCurrency(double amount, String foreignCurrency)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _currencyExchangeRatesLocalService.convertCurrency(amount, foreignCurrency);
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
    @Override
    public com.liferay.portal.kernel.json.JSONObject convertCurrencyForBill(long subscriberIndex, long invoiceNumber, String foreignCurrency)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _currencyExchangeRatesLocalService.convertCurrencyForBill(subscriberIndex, invoiceNumber, foreignCurrency);
    }


    /**
     * Creates a new currency exchange rates with the primary key. Does not add the
     * currency exchange rates to the database.
     *
     * @param currencyRatesIndex the primary key for the new currency exchange rates
     * @return the new currency exchange rates
     */
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates createCurrencyExchangeRates(long currencyRatesIndex)
    {
        return _currencyExchangeRatesLocalService.createCurrencyExchangeRates(currencyRatesIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _currencyExchangeRatesLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates deleteCurrencyExchangeRates(
            com.alepo.se.crm.billing.model.CurrencyExchangeRates currencyExchangeRates)
    {
        return _currencyExchangeRatesLocalService.deleteCurrencyExchangeRates(currencyExchangeRates);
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
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates deleteCurrencyExchangeRates(long currencyRatesIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _currencyExchangeRatesLocalService.deleteCurrencyExchangeRates(currencyRatesIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _currencyExchangeRatesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _currencyExchangeRatesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _currencyExchangeRatesLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _currencyExchangeRatesLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _currencyExchangeRatesLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _currencyExchangeRatesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _currencyExchangeRatesLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _currencyExchangeRatesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates fetchCurrencyExchangeRates(long currencyRatesIndex)
    {
        return _currencyExchangeRatesLocalService.fetchCurrencyExchangeRates(currencyRatesIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _currencyExchangeRatesLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves the exchange rate between two specified currencies.
     *
     * @param fromCurrency The currency code to convert from.
     * @param toCurrency The currency code to convert to.
     * @return The CurrencyExchangeRates object containing the exchange rate
     *         information. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates getCurrencyExchangeRate(String fromCurrency, String toCurrency)
            throws com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _currencyExchangeRatesLocalService.getCurrencyExchangeRate(fromCurrency, toCurrency);
    }


    /**
     * Returns the currency exchange rates with the primary key.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates
     * @throws PortalException if a currency exchange rates with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates getCurrencyExchangeRates(long currencyRatesIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _currencyExchangeRatesLocalService.getCurrencyExchangeRates(currencyRatesIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.CurrencyExchangeRates> getCurrencyExchangeRateses(int start, int end)
    {
        return _currencyExchangeRatesLocalService.getCurrencyExchangeRateses(start, end);
    }


    /**
     * Returns the number of currency exchange rateses.
     *
     * @return the number of currency exchange rateses
     */
    @Override
    public int getCurrencyExchangeRatesesCount()
    {
        return _currencyExchangeRatesLocalService.getCurrencyExchangeRatesesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _currencyExchangeRatesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _currencyExchangeRatesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _currencyExchangeRatesLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.CurrencyExchangeRates updateCurrencyExchangeRates(
            com.alepo.se.crm.billing.model.CurrencyExchangeRates currencyExchangeRates)
    {
        return _currencyExchangeRatesLocalService.updateCurrencyExchangeRates(currencyExchangeRates);
    }


    @Override
    public CurrencyExchangeRatesLocalService getWrappedService()
    {
        return _currencyExchangeRatesLocalService;
    }


    @Override
    public void setWrappedService(CurrencyExchangeRatesLocalService currencyExchangeRatesLocalService)
    {
        _currencyExchangeRatesLocalService = currencyExchangeRatesLocalService;
    }

    private CurrencyExchangeRatesLocalService _currencyExchangeRatesLocalService;
}