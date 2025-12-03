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
 * {@link com.alepo.se.crm.billing.service.http.CashRegisterLedgerServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CashRegisterLedgerSoap implements Serializable
{

    public static CashRegisterLedgerSoap toSoapModel(CashRegisterLedger model)
    {
        CashRegisterLedgerSoap soapModel = new CashRegisterLedgerSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLedgerIndex(model.getLedgerIndex());
        soapModel.setCashRegisterIndex(model.getCashRegisterIndex());
        soapModel.setCashTendered(model.getCashTendered());
        soapModel.setTransactionValue(model.getTransactionValue());
        soapModel.setChangeReturned(model.getChangeReturned());
        soapModel.setBalance(model.getBalance());
        soapModel.setTransactionType(model.getTransactionType());
        soapModel.setTransactionBy(model.getTransactionBy());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setRemarks(model.getRemarks());
        soapModel.setSubscriberId(model.getSubscriberId());
        soapModel.setPaymentMethod(model.getPaymentMethod());
        soapModel.setOperation(model.getOperation());
        soapModel.setReference(model.getReference());
        soapModel.setAdjustmentType(model.getAdjustmentType());
        soapModel.setNumber(model.getNumber());
        return soapModel;
    }


    public static CashRegisterLedgerSoap[] toSoapModels(CashRegisterLedger[] models)
    {
        CashRegisterLedgerSoap[] soapModels = new CashRegisterLedgerSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CashRegisterLedgerSoap[][] toSoapModels(CashRegisterLedger[][] models)
    {
        CashRegisterLedgerSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CashRegisterLedgerSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CashRegisterLedgerSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CashRegisterLedgerSoap[] toSoapModels(List<CashRegisterLedger> models)
    {
        List<CashRegisterLedgerSoap> soapModels = new ArrayList<CashRegisterLedgerSoap>(models.size());
        for (CashRegisterLedger model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CashRegisterLedgerSoap[soapModels.size()]);
    }


    public CashRegisterLedgerSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ledgerIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setLedgerIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getLedgerIndex()
    {
        return _ledgerIndex;
    }


    public void setLedgerIndex(long ledgerIndex)
    {
        _ledgerIndex = ledgerIndex;
    }


    public long getCashRegisterIndex()
    {
        return _cashRegisterIndex;
    }


    public void setCashRegisterIndex(long cashRegisterIndex)
    {
        _cashRegisterIndex = cashRegisterIndex;
    }


    public double getCashTendered()
    {
        return _cashTendered;
    }


    public void setCashTendered(double cashTendered)
    {
        _cashTendered = cashTendered;
    }


    public double getTransactionValue()
    {
        return _transactionValue;
    }


    public void setTransactionValue(double transactionValue)
    {
        _transactionValue = transactionValue;
    }


    public double getChangeReturned()
    {
        return _changeReturned;
    }


    public void setChangeReturned(double changeReturned)
    {
        _changeReturned = changeReturned;
    }


    public double getBalance()
    {
        return _balance;
    }


    public void setBalance(double balance)
    {
        _balance = balance;
    }


    public String getTransactionType()
    {
        return _transactionType;
    }


    public void setTransactionType(String transactionType)
    {
        _transactionType = transactionType;
    }


    public String getTransactionBy()
    {
        return _transactionBy;
    }


    public void setTransactionBy(String transactionBy)
    {
        _transactionBy = transactionBy;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public String getRemarks()
    {
        return _remarks;
    }


    public void setRemarks(String remarks)
    {
        _remarks = remarks;
    }


    public String getSubscriberId()
    {
        return _subscriberId;
    }


    public void setSubscriberId(String subscriberId)
    {
        _subscriberId = subscriberId;
    }


    public int getPaymentMethod()
    {
        return _paymentMethod;
    }


    public void setPaymentMethod(int paymentMethod)
    {
        _paymentMethod = paymentMethod;
    }


    public String getOperation()
    {
        return _operation;
    }


    public void setOperation(String operation)
    {
        _operation = operation;
    }


    public int getReference()
    {
        return _reference;
    }


    public void setReference(int reference)
    {
        _reference = reference;
    }


    public String getAdjustmentType()
    {
        return _adjustmentType;
    }


    public void setAdjustmentType(String adjustmentType)
    {
        _adjustmentType = adjustmentType;
    }


    public String getNumber()
    {
        return _number;
    }


    public void setNumber(String number)
    {
        _number = number;
    }

    private long _companyId;
    private long _ledgerIndex;
    private long _cashRegisterIndex;
    private double _cashTendered;
    private double _transactionValue;
    private double _changeReturned;
    private double _balance;
    private String _transactionType;
    private String _transactionBy;
    private Date _transactionDate;
    private String _remarks;
    private String _subscriberId;
    private int _paymentMethod;
    private String _operation;
    private int _reference;
    private String _adjustmentType;
    private String _number;
}