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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.billing.service.http.CurrencyExchangeRatesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CurrencyExchangeRatesSoap implements Serializable
{

    public static CurrencyExchangeRatesSoap toSoapModel(CurrencyExchangeRates model)
    {
        CurrencyExchangeRatesSoap soapModel = new CurrencyExchangeRatesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCurrencyRatesIndex(model.getCurrencyRatesIndex());
        soapModel.setFromCurrencyName(model.getFromCurrencyName());
        soapModel.setToCurrencyName(model.getToCurrencyName());
        soapModel.setExchangeRate(model.getExchangeRate());
        soapModel.setImportDate(model.getImportDate());
        return soapModel;
    }


    public static CurrencyExchangeRatesSoap[] toSoapModels(CurrencyExchangeRates[] models)
    {
        CurrencyExchangeRatesSoap[] soapModels = new CurrencyExchangeRatesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CurrencyExchangeRatesSoap[][] toSoapModels(CurrencyExchangeRates[][] models)
    {
        CurrencyExchangeRatesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CurrencyExchangeRatesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CurrencyExchangeRatesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CurrencyExchangeRatesSoap[] toSoapModels(List<CurrencyExchangeRates> models)
    {
        List<CurrencyExchangeRatesSoap> soapModels = new ArrayList<CurrencyExchangeRatesSoap>(models.size());
        for (CurrencyExchangeRates model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CurrencyExchangeRatesSoap[soapModels.size()]);
    }


    public CurrencyExchangeRatesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _currencyRatesIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setCurrencyRatesIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getCurrencyRatesIndex()
    {
        return _currencyRatesIndex;
    }


    public void setCurrencyRatesIndex(long currencyRatesIndex)
    {
        _currencyRatesIndex = currencyRatesIndex;
    }


    public String getFromCurrencyName()
    {
        return _fromCurrencyName;
    }


    public void setFromCurrencyName(String fromCurrencyName)
    {
        _fromCurrencyName = fromCurrencyName;
    }


    public String getToCurrencyName()
    {
        return _toCurrencyName;
    }


    public void setToCurrencyName(String toCurrencyName)
    {
        _toCurrencyName = toCurrencyName;
    }


    public Double getExchangeRate()
    {
        return _exchangeRate;
    }


    public void setExchangeRate(Double exchangeRate)
    {
        _exchangeRate = exchangeRate;
    }


    public Date getImportDate()
    {
        return _importDate;
    }


    public void setImportDate(Date importDate)
    {
        _importDate = importDate;
    }

    private long _companyId;
    private long _currencyRatesIndex;
    private String _fromCurrencyName;
    private String _toCurrencyName;
    private Double _exchangeRate;
    private Date _importDate;
}