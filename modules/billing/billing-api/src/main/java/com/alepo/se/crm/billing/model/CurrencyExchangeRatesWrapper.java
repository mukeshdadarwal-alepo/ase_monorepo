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
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CurrencyExchangeRates}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRates
 * @generated
 */
public class CurrencyExchangeRatesWrapper extends BaseModelWrapper<CurrencyExchangeRates>
        implements
            CurrencyExchangeRates,
            ModelWrapper<CurrencyExchangeRates>
{

    public CurrencyExchangeRatesWrapper(CurrencyExchangeRates currencyExchangeRates)
    {
        super(currencyExchangeRates);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("currencyRatesIndex", getCurrencyRatesIndex());
        attributes.put("fromCurrencyName", getFromCurrencyName());
        attributes.put("toCurrencyName", getToCurrencyName());
        attributes.put("exchangeRate", getExchangeRate());
        attributes.put("importDate", getImportDate());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long currencyRatesIndex = (Long) attributes.get("currencyRatesIndex");
        if (currencyRatesIndex != null)
        {
            setCurrencyRatesIndex(currencyRatesIndex);
        }
        String fromCurrencyName = (String) attributes.get("fromCurrencyName");
        if (fromCurrencyName != null)
        {
            setFromCurrencyName(fromCurrencyName);
        }
        String toCurrencyName = (String) attributes.get("toCurrencyName");
        if (toCurrencyName != null)
        {
            setToCurrencyName(toCurrencyName);
        }
        Double exchangeRate = (Double) attributes.get("exchangeRate");
        if (exchangeRate != null)
        {
            setExchangeRate(exchangeRate);
        }
        Date importDate = (Date) attributes.get("importDate");
        if (importDate != null)
        {
            setImportDate(importDate);
        }
    }


    /**
     * Returns the company ID of this currency exchange rates.
     *
     * @return the company ID of this currency exchange rates
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the currency rates index of this currency exchange rates.
     *
     * @return the currency rates index of this currency exchange rates
     */
    @Override
    public long getCurrencyRatesIndex()
    {
        return model.getCurrencyRatesIndex();
    }


    /**
     * Returns the exchange rate of this currency exchange rates.
     *
     * @return the exchange rate of this currency exchange rates
     */
    @Override
    public Double getExchangeRate()
    {
        return model.getExchangeRate();
    }


    /**
     * Returns the from currency name of this currency exchange rates.
     *
     * @return the from currency name of this currency exchange rates
     */
    @Override
    public String getFromCurrencyName()
    {
        return model.getFromCurrencyName();
    }


    /**
     * Returns the import date of this currency exchange rates.
     *
     * @return the import date of this currency exchange rates
     */
    @Override
    public Date getImportDate()
    {
        return model.getImportDate();
    }


    /**
     * Returns the primary key of this currency exchange rates.
     *
     * @return the primary key of this currency exchange rates
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the to currency name of this currency exchange rates.
     *
     * @return the to currency name of this currency exchange rates
     */
    @Override
    public String getToCurrencyName()
    {
        return model.getToCurrencyName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this currency exchange rates.
     *
     * @param companyId the company ID of this currency exchange rates
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the currency rates index of this currency exchange rates.
     *
     * @param currencyRatesIndex the currency rates index of this currency exchange rates
     */
    @Override
    public void setCurrencyRatesIndex(long currencyRatesIndex)
    {
        model.setCurrencyRatesIndex(currencyRatesIndex);
    }


    /**
     * Sets the exchange rate of this currency exchange rates.
     *
     * @param exchangeRate the exchange rate of this currency exchange rates
     */
    @Override
    public void setExchangeRate(Double exchangeRate)
    {
        model.setExchangeRate(exchangeRate);
    }


    /**
     * Sets the from currency name of this currency exchange rates.
     *
     * @param fromCurrencyName the from currency name of this currency exchange rates
     */
    @Override
    public void setFromCurrencyName(String fromCurrencyName)
    {
        model.setFromCurrencyName(fromCurrencyName);
    }


    /**
     * Sets the import date of this currency exchange rates.
     *
     * @param importDate the import date of this currency exchange rates
     */
    @Override
    public void setImportDate(Date importDate)
    {
        model.setImportDate(importDate);
    }


    /**
     * Sets the primary key of this currency exchange rates.
     *
     * @param primaryKey the primary key of this currency exchange rates
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the to currency name of this currency exchange rates.
     *
     * @param toCurrencyName the to currency name of this currency exchange rates
     */
    @Override
    public void setToCurrencyName(String toCurrencyName)
    {
        model.setToCurrencyName(toCurrencyName);
    }


    @Override
    protected CurrencyExchangeRatesWrapper wrap(CurrencyExchangeRates currencyExchangeRates)
    {
        return new CurrencyExchangeRatesWrapper(currencyExchangeRates);
    }
}