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
package com.alepo.se.crm.archive.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.archive.service.http.BankInstancesHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BankInstancesHistorySoap implements Serializable
{

    public static BankInstancesHistorySoap toSoapModel(BankInstancesHistory model)
    {
        BankInstancesHistorySoap soapModel = new BankInstancesHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBankInstanceIndex(model.getBankInstanceIndex());
        soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setCrmSystemId(model.getCrmSystemId());
        soapModel.setBalance(model.getBalance());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setValidityDate(model.getValidityDate());
        soapModel.setAccumulatedUsage(model.getAccumulatedUsage());
        soapModel.setCreditLimit(model.getCreditLimit());
        soapModel.setCreditLine(model.getCreditLine());
        soapModel.setAssociatedServices(model.getAssociatedServices());
        soapModel.setIsUnlimitedBank(model.getIsUnlimitedBank());
        soapModel.setReservedUnits(model.getReservedUnits());
        soapModel.setSubscriptionIdentifierIndex(model.getSubscriptionIdentifierIndex());
        soapModel.setFeatures(model.getFeatures());
        soapModel.setPreviousBalance(model.getPreviousBalance());
        soapModel.setRecurringBalance(model.getRecurringBalance());
        soapModel.setHistoryDate(model.getHistoryDate());
        return soapModel;
    }


    public static BankInstancesHistorySoap[] toSoapModels(BankInstancesHistory[] models)
    {
        BankInstancesHistorySoap[] soapModels = new BankInstancesHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BankInstancesHistorySoap[][] toSoapModels(BankInstancesHistory[][] models)
    {
        BankInstancesHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BankInstancesHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BankInstancesHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BankInstancesHistorySoap[] toSoapModels(List<BankInstancesHistory> models)
    {
        List<BankInstancesHistorySoap> soapModels = new ArrayList<BankInstancesHistorySoap>(models.size());
        for (BankInstancesHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BankInstancesHistorySoap[soapModels.size()]);
    }


    public BankInstancesHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _bankInstanceIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBankInstanceIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBankInstanceIndex()
    {
        return _bankInstanceIndex;
    }


    public void setBankInstanceIndex(long bankInstanceIndex)
    {
        _bankInstanceIndex = bankInstanceIndex;
    }


    public long getSubscriptionIndex()
    {
        return _subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        _subscriptionIndex = subscriptionIndex;
    }


    public long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public String getCrmSystemId()
    {
        return _crmSystemId;
    }


    public void setCrmSystemId(String crmSystemId)
    {
        _crmSystemId = crmSystemId;
    }


    public Double getBalance()
    {
        return _balance;
    }


    public void setBalance(Double balance)
    {
        _balance = balance;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getValidityDate()
    {
        return _validityDate;
    }


    public void setValidityDate(Date validityDate)
    {
        _validityDate = validityDate;
    }


    public Double getAccumulatedUsage()
    {
        return _accumulatedUsage;
    }


    public void setAccumulatedUsage(Double accumulatedUsage)
    {
        _accumulatedUsage = accumulatedUsage;
    }


    public Double getCreditLimit()
    {
        return _creditLimit;
    }


    public void setCreditLimit(Double creditLimit)
    {
        _creditLimit = creditLimit;
    }


    public Double getCreditLine()
    {
        return _creditLine;
    }


    public void setCreditLine(Double creditLine)
    {
        _creditLine = creditLine;
    }


    public String getAssociatedServices()
    {
        return _associatedServices;
    }


    public void setAssociatedServices(String associatedServices)
    {
        _associatedServices = associatedServices;
    }


    public int getIsUnlimitedBank()
    {
        return _isUnlimitedBank;
    }


    public void setIsUnlimitedBank(int isUnlimitedBank)
    {
        _isUnlimitedBank = isUnlimitedBank;
    }


    public Double getReservedUnits()
    {
        return _reservedUnits;
    }


    public void setReservedUnits(Double reservedUnits)
    {
        _reservedUnits = reservedUnits;
    }


    public long getSubscriptionIdentifierIndex()
    {
        return _subscriptionIdentifierIndex;
    }


    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        _subscriptionIdentifierIndex = subscriptionIdentifierIndex;
    }


    public String getFeatures()
    {
        return _features;
    }


    public void setFeatures(String features)
    {
        _features = features;
    }


    public float getPreviousBalance()
    {
        return _previousBalance;
    }


    public void setPreviousBalance(float previousBalance)
    {
        _previousBalance = previousBalance;
    }


    public float getRecurringBalance()
    {
        return _recurringBalance;
    }


    public void setRecurringBalance(float recurringBalance)
    {
        _recurringBalance = recurringBalance;
    }


    public Date getHistoryDate()
    {
        return _historyDate;
    }


    public void setHistoryDate(Date historyDate)
    {
        _historyDate = historyDate;
    }

    private long _companyId;
    private long _bankInstanceIndex;
    private long _subscriptionIndex;
    private long _bankTypeIndex;
    private String _crmSystemId;
    private Double _balance;
    private Date _startDate;
    private Date _validityDate;
    private Double _accumulatedUsage;
    private Double _creditLimit;
    private Double _creditLine;
    private String _associatedServices;
    private int _isUnlimitedBank;
    private Double _reservedUnits;
    private long _subscriptionIdentifierIndex;
    private String _features;
    private float _previousBalance;
    private float _recurringBalance;
    private Date _historyDate;
}