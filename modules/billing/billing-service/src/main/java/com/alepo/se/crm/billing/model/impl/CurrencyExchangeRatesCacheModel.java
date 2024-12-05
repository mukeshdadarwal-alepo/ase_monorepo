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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.CurrencyExchangeRates;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CurrencyExchangeRates in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CurrencyExchangeRatesCacheModel implements CacheModel<CurrencyExchangeRates>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CurrencyExchangeRatesCacheModel))
        {
            return false;
        }
        CurrencyExchangeRatesCacheModel currencyExchangeRatesCacheModel = (CurrencyExchangeRatesCacheModel) object;
        if (currencyRatesIndex == currencyExchangeRatesCacheModel.currencyRatesIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, currencyRatesIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", currencyRatesIndex=");
        sb.append(currencyRatesIndex);
        sb.append(", fromCurrencyName=");
        sb.append(fromCurrencyName);
        sb.append(", toCurrencyName=");
        sb.append(toCurrencyName);
        sb.append(", exchangeRate=");
        sb.append(exchangeRate);
        sb.append(", importDate=");
        sb.append(importDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CurrencyExchangeRates toEntityModel()
    {
        CurrencyExchangeRatesImpl currencyExchangeRatesImpl = new CurrencyExchangeRatesImpl();
        currencyExchangeRatesImpl.setCompanyId(companyId);
        currencyExchangeRatesImpl.setCurrencyRatesIndex(currencyRatesIndex);
        if (fromCurrencyName == null)
        {
            currencyExchangeRatesImpl.setFromCurrencyName("");
        }
        else
        {
            currencyExchangeRatesImpl.setFromCurrencyName(fromCurrencyName);
        }
        if (toCurrencyName == null)
        {
            currencyExchangeRatesImpl.setToCurrencyName("");
        }
        else
        {
            currencyExchangeRatesImpl.setToCurrencyName(toCurrencyName);
        }
        currencyExchangeRatesImpl.setExchangeRate(exchangeRate);
        if (importDate == Long.MIN_VALUE)
        {
            currencyExchangeRatesImpl.setImportDate(null);
        }
        else
        {
            currencyExchangeRatesImpl.setImportDate(new Date(importDate));
        }
        currencyExchangeRatesImpl.resetOriginalValues();
        return currencyExchangeRatesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        currencyRatesIndex = objectInput.readLong();
        fromCurrencyName = objectInput.readUTF();
        toCurrencyName = objectInput.readUTF();
        exchangeRate = objectInput.readDouble();
        importDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(currencyRatesIndex);
        if (fromCurrencyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fromCurrencyName);
        }
        if (toCurrencyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(toCurrencyName);
        }
        objectOutput.writeDouble(exchangeRate);
        objectOutput.writeLong(importDate);
    }

    public long companyId;
    public long currencyRatesIndex;
    public String fromCurrencyName;
    public String toCurrencyName;
    public double exchangeRate;
    public long importDate;
}