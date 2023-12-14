/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.exception.NoSuchBillsException;
import com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.CurrencyExchangeRates;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.CurrencyExchangeRatesLocalServiceBaseImpl;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the currency exchange rates local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRatesLocalServiceBaseImpl
 */
@Component(
    property = "model.class.name=com.alepo.se.crm.billing.model.CurrencyExchangeRates",
    service = AopService.class
)
public class CurrencyExchangeRatesLocalServiceImpl
    extends CurrencyExchangeRatesLocalServiceBaseImpl {
    
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat decimalFormat = new DecimalFormat(constantsMap.get("currencyFormat"));

    public JSONObject convertCurrency(double amount, String foreignCurrency) throws AlepoRollBackException
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", "");
        if (GetterUtil.getString(defaultCurrency).equalsIgnoreCase(foreignCurrency))
        {
            object.put("totalAmountToPost", decimalFormat.format(amount));
            object.put("exchangeRate", "1");
            object.put("defaultCurrency", defaultCurrency);
            object.put("totalForeignCurrencyCharge", decimalFormat.format(amount));
            return object;
        }
        else
        {
            try
            {
                CurrencyExchangeRates currencyExchangeRate = getCurrencyExchangeRate(defaultCurrency, foreignCurrency);
                double totalForeignCurrencyCharge = amount / currencyExchangeRate.getExchangeRate();
                double totalAmountToPost = Double.parseDouble(decimalFormat.format(totalForeignCurrencyCharge));
                object.put("totalAmountToPost", String.valueOf(totalAmountToPost));
                object.put("exchangeRate", currencyExchangeRate.getExchangeRate() + "");
                object.put("totalForeignCurrencyCharge", decimalFormat.format(amount));
                object.put("defaultCurrency", defaultCurrency);
                Format formatter = new SimpleDateFormat("dd-MM-yyyy");
                String dateString = formatter.format(currencyExchangeRate.getImportDate());
                object.put("appiledExchangeRateDate",dateString);
            }
            catch (NoSuchCurrencyExchangeRatesException e)
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_NO_EXCHANGERATES_DEFINED, defaultCurrency, foreignCurrency);
            }
            catch (SystemException e)
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
            }
        }
        return object;
    }


    public JSONObject convertCurrencyForBill(long subscriberIndex, long invoiceNumber, String foreignCurrency) throws AlepoRollBackException
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", "");
        try
        {
            Bills bill = BillsLocalServiceUtil.getBills(invoiceNumber, subscriberIndex);
            if (GetterUtil.getString(defaultCurrency).equalsIgnoreCase(foreignCurrency))
            {
                object.put("totalAmountToPost", bill.getTotal() + "");
                object.put("totalForeignCurrencyCharge", bill.getTotal() + "");
                object.put("exchangeRate", "1");
                object.put("defaultCurrency", defaultCurrency);
                return object;
            }
            else
            {
                CurrencyExchangeRates currencyExchangeRate = getCurrencyExchangeRate(defaultCurrency, foreignCurrency);
                object.put("totalAmountToPost", bill.getTotal() + "");
                object.put("totalForeignCurrencyCharge", bill.getTotalForeignCurrencyCharge() + "");
                object.put("exchangeRate", bill.getToForeignCurrencyExchRate() + "");
                object.put("defaultCurrency", defaultCurrency);
                Format formatter = new SimpleDateFormat("dd-MM-yyyy");
                String dateString = formatter.format(bill.getCreateDate());
                object.put("appiledExchangeRateDate",dateString);
            }
        }
        catch (NoSuchCurrencyExchangeRatesException e)
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_NO_EXCHANGERATES_DEFINED, defaultCurrency, foreignCurrency);
        }
        catch (NoSuchBillsException nex)
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_INVALID_INVOICE_NO, invoiceNumber + "");
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (PortalException e)
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
        return object;
    }


    public CurrencyExchangeRates getCurrencyExchangeRate(String fromCurrency, String toCurrency)
            throws SystemException, NoSuchCurrencyExchangeRatesException
    {
        DynamicQuery dynamicQuery = CurrencyExchangeRatesLocalServiceUtil.dynamicQuery().addOrder(OrderFactoryUtil.desc("importDate"));
        dynamicQuery.setLimit(0, 1);
        dynamicQuery.add(RestrictionsFactoryUtil.eq("fromCurrencyName", fromCurrency));
        dynamicQuery.add(RestrictionsFactoryUtil.eq("toCurrencyName", toCurrency));
        List<CurrencyExchangeRates> currencyExchangeRatesList = (List) CurrencyExchangeRatesLocalServiceUtil.dynamicQuery(dynamicQuery);
        if (currencyExchangeRatesList.isEmpty())
        {
            throw new NoSuchCurrencyExchangeRatesException();
        }
        return currencyExchangeRatesList.get(0);
    }
}
