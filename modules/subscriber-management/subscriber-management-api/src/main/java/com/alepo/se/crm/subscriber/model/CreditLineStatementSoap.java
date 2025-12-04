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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.CreditLineStatementServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CreditLineStatementSoap implements Serializable
{

    public static CreditLineStatementSoap toSoapModel(CreditLineStatement model)
    {
        CreditLineStatementSoap soapModel = new CreditLineStatementSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setStatementIndex(model.getStatementIndex());
        soapModel.setBankInstanceIndex(model.getBankInstanceIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setCreditLine(model.getCreditLine());
        soapModel.setPerformedBy(model.getPerformedBy());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setTransactionID(model.getTransactionID());
        soapModel.setCharge(model.getCharge());
        soapModel.setReset(model.isReset());
        soapModel.setResetBy(model.getResetBy());
        soapModel.setFeeRecovered(model.isFeeRecovered());
        soapModel.setChargeToRecover(model.getChargeToRecover());
        return soapModel;
    }


    public static CreditLineStatementSoap[] toSoapModels(CreditLineStatement[] models)
    {
        CreditLineStatementSoap[] soapModels = new CreditLineStatementSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CreditLineStatementSoap[][] toSoapModels(CreditLineStatement[][] models)
    {
        CreditLineStatementSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CreditLineStatementSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CreditLineStatementSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CreditLineStatementSoap[] toSoapModels(List<CreditLineStatement> models)
    {
        List<CreditLineStatementSoap> soapModels = new ArrayList<CreditLineStatementSoap>(models.size());
        for (CreditLineStatement model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CreditLineStatementSoap[soapModels.size()]);
    }


    public CreditLineStatementSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _statementIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setStatementIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getStatementIndex()
    {
        return _statementIndex;
    }


    public void setStatementIndex(long statementIndex)
    {
        _statementIndex = statementIndex;
    }


    public Long getBankInstanceIndex()
    {
        return _bankInstanceIndex;
    }


    public void setBankInstanceIndex(Long bankInstanceIndex)
    {
        _bankInstanceIndex = bankInstanceIndex;
    }


    public Long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public double getCreditLine()
    {
        return _creditLine;
    }


    public void setCreditLine(double creditLine)
    {
        _creditLine = creditLine;
    }


    public String getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(String performedBy)
    {
        _performedBy = performedBy;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public String getTransactionID()
    {
        return _transactionID;
    }


    public void setTransactionID(String transactionID)
    {
        _transactionID = transactionID;
    }


    public double getCharge()
    {
        return _charge;
    }


    public void setCharge(double charge)
    {
        _charge = charge;
    }


    public boolean getReset()
    {
        return _reset;
    }


    public boolean isReset()
    {
        return _reset;
    }


    public void setReset(boolean reset)
    {
        _reset = reset;
    }


    public String getResetBy()
    {
        return _resetBy;
    }


    public void setResetBy(String resetBy)
    {
        _resetBy = resetBy;
    }


    public boolean getFeeRecovered()
    {
        return _feeRecovered;
    }


    public boolean isFeeRecovered()
    {
        return _feeRecovered;
    }


    public void setFeeRecovered(boolean feeRecovered)
    {
        _feeRecovered = feeRecovered;
    }


    public double getChargeToRecover()
    {
        return _chargeToRecover;
    }


    public void setChargeToRecover(double chargeToRecover)
    {
        _chargeToRecover = chargeToRecover;
    }

    private long _companyId;
    private long _statementIndex;
    private Long _bankInstanceIndex;
    private Long _subscriberIndex;
    private double _creditLine;
    private String _performedBy;
    private Date _transactionDate;
    private Date _expiryDate;
    private String _transactionID;
    private double _charge;
    private boolean _reset;
    private String _resetBy;
    private boolean _feeRecovered;
    private double _chargeToRecover;
}