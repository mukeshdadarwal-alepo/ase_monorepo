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
 * {@link com.alepo.se.crm.billing.service.http.BillsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BillsSoap implements Serializable
{

    public static BillsSoap toSoapModel(Bills model)
    {
        BillsSoap soapModel = new BillsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBillIndex(model.getBillIndex());
        soapModel.setBillType(model.getBillType());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setPaymentNumber(model.getPaymentNumber());
        soapModel.setBillStartDate(model.getBillStartDate());
        soapModel.setBillEndDate(model.getBillEndDate());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setEmailed(model.isEmailed());
        soapModel.setCharged(model.isCharged());
        soapModel.setEmailedSessions(model.isEmailedSessions());
        soapModel.setExported1(model.isExported1());
        soapModel.setExported2(model.isExported2());
        soapModel.setPaymentBalance(model.getPaymentBalance());
        soapModel.setTotal(model.getTotal());
        soapModel.setSubTotal(model.getSubTotal());
        soapModel.setExported3(model.getExported3());
        soapModel.setDueDate(model.getDueDate());
        soapModel.setInvoicePath(model.getInvoicePath());
        soapModel.setPreferredCurrency(model.getPreferredCurrency());
        soapModel.setTotalForeignCurrencyCharge(model.getTotalForeignCurrencyCharge());
        soapModel.setToForeignCurrencyExchRate(model.getToForeignCurrencyExchRate());
        soapModel.setFromForeignCurrencyExchRate(model.getFromForeignCurrencyExchRate());
        soapModel.setForeignCurrencyTotal(model.getForeignCurrencyTotal());
        soapModel.setForeignCurrencySubTotal(model.getForeignCurrencySubTotal());
        soapModel.setUnpaidAmount(model.getUnpaidAmount());
        soapModel.setPayBydate(model.getPayBydate());
        soapModel.setSendForAllocation(model.isSendForAllocation());
        soapModel.setStatus(model.getStatus());
        soapModel.setReferenceBillIndex(model.getReferenceBillIndex());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setLastUpdateDate(model.getLastUpdateDate());
        soapModel.setExternalRefNo(model.getExternalRefNo());
        soapModel.setUsagePeriodStartDate(model.getUsagePeriodStartDate());
        soapModel.setUsagePeriodEndDate(model.getUsagePeriodEndDate());
        soapModel.setSrcAcctIndex(model.getSrcAcctIndex());
        soapModel.setDescAcctIndex(model.getDescAcctIndex());
        soapModel.setBillingFunctionalCode(model.getBillingFunctionalCode());
        soapModel.setBillTestTargetIndex(model.getBillTestTargetIndex());
        return soapModel;
    }


    public static BillsSoap[] toSoapModels(Bills[] models)
    {
        BillsSoap[] soapModels = new BillsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BillsSoap[][] toSoapModels(Bills[][] models)
    {
        BillsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BillsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BillsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BillsSoap[] toSoapModels(List<Bills> models)
    {
        List<BillsSoap> soapModels = new ArrayList<BillsSoap>(models.size());
        for (Bills model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BillsSoap[soapModels.size()]);
    }


    public BillsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _billIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBillIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBillIndex()
    {
        return _billIndex;
    }


    public void setBillIndex(long billIndex)
    {
        _billIndex = billIndex;
    }


    public int getBillType()
    {
        return _billType;
    }


    public void setBillType(int billType)
    {
        _billType = billType;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public int getPaymentNumber()
    {
        return _paymentNumber;
    }


    public void setPaymentNumber(int paymentNumber)
    {
        _paymentNumber = paymentNumber;
    }


    public Date getBillStartDate()
    {
        return _billStartDate;
    }


    public void setBillStartDate(Date billStartDate)
    {
        _billStartDate = billStartDate;
    }


    public Date getBillEndDate()
    {
        return _billEndDate;
    }


    public void setBillEndDate(Date billEndDate)
    {
        _billEndDate = billEndDate;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public boolean getEmailed()
    {
        return _emailed;
    }


    public boolean isEmailed()
    {
        return _emailed;
    }


    public void setEmailed(boolean emailed)
    {
        _emailed = emailed;
    }


    public boolean getCharged()
    {
        return _charged;
    }


    public boolean isCharged()
    {
        return _charged;
    }


    public void setCharged(boolean charged)
    {
        _charged = charged;
    }


    public boolean getEmailedSessions()
    {
        return _emailedSessions;
    }


    public boolean isEmailedSessions()
    {
        return _emailedSessions;
    }


    public void setEmailedSessions(boolean emailedSessions)
    {
        _emailedSessions = emailedSessions;
    }


    public boolean getExported1()
    {
        return _exported1;
    }


    public boolean isExported1()
    {
        return _exported1;
    }


    public void setExported1(boolean exported1)
    {
        _exported1 = exported1;
    }


    public boolean getExported2()
    {
        return _exported2;
    }


    public boolean isExported2()
    {
        return _exported2;
    }


    public void setExported2(boolean exported2)
    {
        _exported2 = exported2;
    }


    public double getPaymentBalance()
    {
        return _paymentBalance;
    }


    public void setPaymentBalance(double paymentBalance)
    {
        _paymentBalance = paymentBalance;
    }


    public double getTotal()
    {
        return _total;
    }


    public void setTotal(double total)
    {
        _total = total;
    }


    public double getSubTotal()
    {
        return _subTotal;
    }


    public void setSubTotal(double subTotal)
    {
        _subTotal = subTotal;
    }


    public int getExported3()
    {
        return _exported3;
    }


    public void setExported3(int exported3)
    {
        _exported3 = exported3;
    }


    public Date getDueDate()
    {
        return _dueDate;
    }


    public void setDueDate(Date dueDate)
    {
        _dueDate = dueDate;
    }


    public String getInvoicePath()
    {
        return _invoicePath;
    }


    public void setInvoicePath(String invoicePath)
    {
        _invoicePath = invoicePath;
    }


    public String getPreferredCurrency()
    {
        return _preferredCurrency;
    }


    public void setPreferredCurrency(String preferredCurrency)
    {
        _preferredCurrency = preferredCurrency;
    }


    public float getTotalForeignCurrencyCharge()
    {
        return _totalForeignCurrencyCharge;
    }


    public void setTotalForeignCurrencyCharge(float totalForeignCurrencyCharge)
    {
        _totalForeignCurrencyCharge = totalForeignCurrencyCharge;
    }


    public float getToForeignCurrencyExchRate()
    {
        return _toForeignCurrencyExchRate;
    }


    public void setToForeignCurrencyExchRate(float toForeignCurrencyExchRate)
    {
        _toForeignCurrencyExchRate = toForeignCurrencyExchRate;
    }


    public float getFromForeignCurrencyExchRate()
    {
        return _fromForeignCurrencyExchRate;
    }


    public void setFromForeignCurrencyExchRate(float fromForeignCurrencyExchRate)
    {
        _fromForeignCurrencyExchRate = fromForeignCurrencyExchRate;
    }


    public double getForeignCurrencyTotal()
    {
        return _foreignCurrencyTotal;
    }


    public void setForeignCurrencyTotal(double foreignCurrencyTotal)
    {
        _foreignCurrencyTotal = foreignCurrencyTotal;
    }


    public double getForeignCurrencySubTotal()
    {
        return _foreignCurrencySubTotal;
    }


    public void setForeignCurrencySubTotal(double foreignCurrencySubTotal)
    {
        _foreignCurrencySubTotal = foreignCurrencySubTotal;
    }


    public double getUnpaidAmount()
    {
        return _unpaidAmount;
    }


    public void setUnpaidAmount(double unpaidAmount)
    {
        _unpaidAmount = unpaidAmount;
    }


    public Date getPayBydate()
    {
        return _payBydate;
    }


    public void setPayBydate(Date payBydate)
    {
        _payBydate = payBydate;
    }


    public boolean getSendForAllocation()
    {
        return _sendForAllocation;
    }


    public boolean isSendForAllocation()
    {
        return _sendForAllocation;
    }


    public void setSendForAllocation(boolean sendForAllocation)
    {
        _sendForAllocation = sendForAllocation;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public int getReferenceBillIndex()
    {
        return _referenceBillIndex;
    }


    public void setReferenceBillIndex(int referenceBillIndex)
    {
        _referenceBillIndex = referenceBillIndex;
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


    public Date getLastUpdateDate()
    {
        return _lastUpdateDate;
    }


    public void setLastUpdateDate(Date lastUpdateDate)
    {
        _lastUpdateDate = lastUpdateDate;
    }


    public String getExternalRefNo()
    {
        return _externalRefNo;
    }


    public void setExternalRefNo(String externalRefNo)
    {
        _externalRefNo = externalRefNo;
    }


    public Date getUsagePeriodStartDate()
    {
        return _usagePeriodStartDate;
    }


    public void setUsagePeriodStartDate(Date usagePeriodStartDate)
    {
        _usagePeriodStartDate = usagePeriodStartDate;
    }


    public Date getUsagePeriodEndDate()
    {
        return _usagePeriodEndDate;
    }


    public void setUsagePeriodEndDate(Date usagePeriodEndDate)
    {
        _usagePeriodEndDate = usagePeriodEndDate;
    }


    public int getSrcAcctIndex()
    {
        return _srcAcctIndex;
    }


    public void setSrcAcctIndex(int srcAcctIndex)
    {
        _srcAcctIndex = srcAcctIndex;
    }


    public int getDescAcctIndex()
    {
        return _descAcctIndex;
    }


    public void setDescAcctIndex(int descAcctIndex)
    {
        _descAcctIndex = descAcctIndex;
    }


    public int getBillingFunctionalCode()
    {
        return _billingFunctionalCode;
    }


    public void setBillingFunctionalCode(int billingFunctionalCode)
    {
        _billingFunctionalCode = billingFunctionalCode;
    }


    public int getBillTestTargetIndex()
    {
        return _billTestTargetIndex;
    }


    public void setBillTestTargetIndex(int billTestTargetIndex)
    {
        _billTestTargetIndex = billTestTargetIndex;
    }

    private long _companyId;
    private long _billIndex;
    private int _billType;
    private long _userIndex;
    private int _paymentNumber;
    private Date _billStartDate;
    private Date _billEndDate;
    private Date _createDate;
    private boolean _emailed;
    private boolean _charged;
    private boolean _emailedSessions;
    private boolean _exported1;
    private boolean _exported2;
    private double _paymentBalance;
    private double _total;
    private double _subTotal;
    private int _exported3;
    private Date _dueDate;
    private String _invoicePath;
    private String _preferredCurrency;
    private float _totalForeignCurrencyCharge;
    private float _toForeignCurrencyExchRate;
    private float _fromForeignCurrencyExchRate;
    private double _foreignCurrencyTotal;
    private double _foreignCurrencySubTotal;
    private double _unpaidAmount;
    private Date _payBydate;
    private boolean _sendForAllocation;
    private int _status;
    private int _referenceBillIndex;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private Date _lastUpdateDate;
    private String _externalRefNo;
    private Date _usagePeriodStartDate;
    private Date _usagePeriodEndDate;
    private int _srcAcctIndex;
    private int _descAcctIndex;
    private int _billingFunctionalCode;
    private int _billTestTargetIndex;
}