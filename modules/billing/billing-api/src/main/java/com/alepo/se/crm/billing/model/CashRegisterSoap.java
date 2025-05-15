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
 * {@link com.alepo.se.crm.billing.service.http.CashRegisterServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CashRegisterSoap implements Serializable
{

    public static CashRegisterSoap toSoapModel(CashRegister model)
    {
        CashRegisterSoap soapModel = new CashRegisterSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCashRegisterIndex(model.getCashRegisterIndex());
        soapModel.setCashRegisterId(model.getCashRegisterId());
        soapModel.setDescription(model.getDescription());
        soapModel.setCurrentBalance(model.getCurrentBalance());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setAssignedTo(model.getAssignedTo());
        soapModel.setUpdatedBy(model.getUpdatedBy());
        soapModel.setUpdatedDate(model.getUpdatedDate());
        soapModel.setClockInOutTime(model.getClockInOutTime());
        soapModel.setStatus(model.getStatus());
        return soapModel;
    }


    public static CashRegisterSoap[] toSoapModels(CashRegister[] models)
    {
        CashRegisterSoap[] soapModels = new CashRegisterSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CashRegisterSoap[][] toSoapModels(CashRegister[][] models)
    {
        CashRegisterSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CashRegisterSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CashRegisterSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CashRegisterSoap[] toSoapModels(List<CashRegister> models)
    {
        List<CashRegisterSoap> soapModels = new ArrayList<CashRegisterSoap>(models.size());
        for (CashRegister model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CashRegisterSoap[soapModels.size()]);
    }


    public CashRegisterSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _cashRegisterIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setCashRegisterIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getCashRegisterIndex()
    {
        return _cashRegisterIndex;
    }


    public void setCashRegisterIndex(long cashRegisterIndex)
    {
        _cashRegisterIndex = cashRegisterIndex;
    }


    public String getCashRegisterId()
    {
        return _cashRegisterId;
    }


    public void setCashRegisterId(String cashRegisterId)
    {
        _cashRegisterId = cashRegisterId;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public double getCurrentBalance()
    {
        return _currentBalance;
    }


    public void setCurrentBalance(double currentBalance)
    {
        _currentBalance = currentBalance;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public String getAssignedTo()
    {
        return _assignedTo;
    }


    public void setAssignedTo(String assignedTo)
    {
        _assignedTo = assignedTo;
    }


    public String getUpdatedBy()
    {
        return _updatedBy;
    }


    public void setUpdatedBy(String updatedBy)
    {
        _updatedBy = updatedBy;
    }


    public Date getUpdatedDate()
    {
        return _updatedDate;
    }


    public void setUpdatedDate(Date updatedDate)
    {
        _updatedDate = updatedDate;
    }


    public Date getClockInOutTime()
    {
        return _clockInOutTime;
    }


    public void setClockInOutTime(Date clockInOutTime)
    {
        _clockInOutTime = clockInOutTime;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }

    private long _companyId;
    private long _cashRegisterIndex;
    private String _cashRegisterId;
    private String _description;
    private double _currentBalance;
    private long _affiliateIndex;
    private String _assignedTo;
    private String _updatedBy;
    private Date _updatedDate;
    private Date _clockInOutTime;
    private int _status;
}