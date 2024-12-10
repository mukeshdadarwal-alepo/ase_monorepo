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
package com.alepo.se.crm.inventory.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.AirtimeTransactionServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AirtimeTransactionSoap implements Serializable
{

    public static AirtimeTransactionSoap toSoapModel(AirtimeTransaction model)
    {
        AirtimeTransactionSoap soapModel = new AirtimeTransactionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAirtimeTransactionIndex(model.getAirtimeTransactionIndex());
        soapModel.setHistoryIndex(model.getHistoryIndex());
        soapModel.setAfiliateIndex(model.getAfiliateIndex());
        soapModel.setBanktypeIndex(model.getBanktypeIndex());
        soapModel.setSenderMobile(model.getSenderMobile());
        soapModel.setReceiverMobile(model.getReceiverMobile());
        soapModel.setQuantity(model.getQuantity());
        soapModel.setCalculatedTax(model.getCalculatedTax());
        soapModel.setTax(model.getTax());
        soapModel.setDiscount(model.getDiscount());
        soapModel.setDiscounttype(model.getDiscounttype());
        soapModel.setCalculatedDiscount(model.getCalculatedDiscount());
        soapModel.setCost(model.getCost());
        soapModel.setTotal(model.getTotal());
        soapModel.setTaxExclusiveAmount(model.getTaxExclusiveAmount());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomDateField1(model.getCustomDateField1());
        soapModel.setCustomDateField2(model.getCustomDateField2());
        soapModel.setCustomDateField3(model.getCustomDateField3());
        soapModel.setCustomDateField4(model.getCustomDateField4());
        soapModel.setCustomDateField5(model.getCustomDateField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        return soapModel;
    }


    public static AirtimeTransactionSoap[] toSoapModels(AirtimeTransaction[] models)
    {
        AirtimeTransactionSoap[] soapModels = new AirtimeTransactionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AirtimeTransactionSoap[][] toSoapModels(AirtimeTransaction[][] models)
    {
        AirtimeTransactionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AirtimeTransactionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AirtimeTransactionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AirtimeTransactionSoap[] toSoapModels(List<AirtimeTransaction> models)
    {
        List<AirtimeTransactionSoap> soapModels = new ArrayList<AirtimeTransactionSoap>(models.size());
        for (AirtimeTransaction model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AirtimeTransactionSoap[soapModels.size()]);
    }


    public AirtimeTransactionSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _airtimeTransactionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAirtimeTransactionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAirtimeTransactionIndex()
    {
        return _airtimeTransactionIndex;
    }


    public void setAirtimeTransactionIndex(long airtimeTransactionIndex)
    {
        _airtimeTransactionIndex = airtimeTransactionIndex;
    }


    public long getHistoryIndex()
    {
        return _historyIndex;
    }


    public void setHistoryIndex(long historyIndex)
    {
        _historyIndex = historyIndex;
    }


    public long getAfiliateIndex()
    {
        return _afiliateIndex;
    }


    public void setAfiliateIndex(long afiliateIndex)
    {
        _afiliateIndex = afiliateIndex;
    }


    public int getBanktypeIndex()
    {
        return _banktypeIndex;
    }


    public void setBanktypeIndex(int banktypeIndex)
    {
        _banktypeIndex = banktypeIndex;
    }


    public String getSenderMobile()
    {
        return _senderMobile;
    }


    public void setSenderMobile(String senderMobile)
    {
        _senderMobile = senderMobile;
    }


    public String getReceiverMobile()
    {
        return _receiverMobile;
    }


    public void setReceiverMobile(String receiverMobile)
    {
        _receiverMobile = receiverMobile;
    }


    public double getQuantity()
    {
        return _quantity;
    }


    public void setQuantity(double quantity)
    {
        _quantity = quantity;
    }


    public double getCalculatedTax()
    {
        return _calculatedTax;
    }


    public void setCalculatedTax(double calculatedTax)
    {
        _calculatedTax = calculatedTax;
    }


    public double getTax()
    {
        return _tax;
    }


    public void setTax(double tax)
    {
        _tax = tax;
    }


    public double getDiscount()
    {
        return _discount;
    }


    public void setDiscount(double discount)
    {
        _discount = discount;
    }


    public int getDiscounttype()
    {
        return _discounttype;
    }


    public void setDiscounttype(int discounttype)
    {
        _discounttype = discounttype;
    }


    public double getCalculatedDiscount()
    {
        return _calculatedDiscount;
    }


    public void setCalculatedDiscount(double calculatedDiscount)
    {
        _calculatedDiscount = calculatedDiscount;
    }


    public double getCost()
    {
        return _cost;
    }


    public void setCost(double cost)
    {
        _cost = cost;
    }


    public double getTotal()
    {
        return _total;
    }


    public void setTotal(double total)
    {
        _total = total;
    }


    public double getTaxExclusiveAmount()
    {
        return _taxExclusiveAmount;
    }


    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        _taxExclusiveAmount = taxExclusiveAmount;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public Date getCustomDateField1()
    {
        return _customDateField1;
    }


    public void setCustomDateField1(Date customDateField1)
    {
        _customDateField1 = customDateField1;
    }


    public Date getCustomDateField2()
    {
        return _customDateField2;
    }


    public void setCustomDateField2(Date customDateField2)
    {
        _customDateField2 = customDateField2;
    }


    public Date getCustomDateField3()
    {
        return _customDateField3;
    }


    public void setCustomDateField3(Date customDateField3)
    {
        _customDateField3 = customDateField3;
    }


    public Date getCustomDateField4()
    {
        return _customDateField4;
    }


    public void setCustomDateField4(Date customDateField4)
    {
        _customDateField4 = customDateField4;
    }


    public Date getCustomDateField5()
    {
        return _customDateField5;
    }


    public void setCustomDateField5(Date customDateField5)
    {
        _customDateField5 = customDateField5;
    }


    public long getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(long customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public long getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(long customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public long getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(long customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public long getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(long customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public long getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(long customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public long getTaxTypeIndex()
    {
        return _taxTypeIndex;
    }


    public void setTaxTypeIndex(long taxTypeIndex)
    {
        _taxTypeIndex = taxTypeIndex;
    }

    private long _companyId;
    private long _airtimeTransactionIndex;
    private long _historyIndex;
    private long _afiliateIndex;
    private int _banktypeIndex;
    private String _senderMobile;
    private String _receiverMobile;
    private double _quantity;
    private double _calculatedTax;
    private double _tax;
    private double _discount;
    private int _discounttype;
    private double _calculatedDiscount;
    private double _cost;
    private double _total;
    private double _taxExclusiveAmount;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private Date _customDateField1;
    private Date _customDateField2;
    private Date _customDateField3;
    private Date _customDateField4;
    private Date _customDateField5;
    private long _customNumField1;
    private long _customNumField2;
    private long _customNumField3;
    private long _customNumField4;
    private long _customNumField5;
    private long _taxTypeIndex;
}