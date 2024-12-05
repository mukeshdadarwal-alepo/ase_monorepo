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
 * {@link com.alepo.se.crm.billing.service.http.CashRegisterAuditServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CashRegisterAuditSoap implements Serializable
{

    public static CashRegisterAuditSoap toSoapModel(CashRegisterAudit model)
    {
        CashRegisterAuditSoap soapModel = new CashRegisterAuditSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAuditIndex(model.getAuditIndex());
        soapModel.setCashRegisterId(model.getCashRegisterId());
        soapModel.setRemarks(model.getRemarks());
        soapModel.setOpenBalance(model.getOpenBalance());
        soapModel.setCloseBalance(model.getCloseBalance());
        soapModel.setBalanceDifference(model.getBalanceDifference());
        soapModel.setUpdatedBy(model.getUpdatedBy());
        soapModel.setCloseTime(model.getCloseTime());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setStatus(model.getStatus());
        soapModel.setIsVerified(model.isIsVerified());
        return soapModel;
    }


    public static CashRegisterAuditSoap[] toSoapModels(CashRegisterAudit[] models)
    {
        CashRegisterAuditSoap[] soapModels = new CashRegisterAuditSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CashRegisterAuditSoap[][] toSoapModels(CashRegisterAudit[][] models)
    {
        CashRegisterAuditSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CashRegisterAuditSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CashRegisterAuditSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CashRegisterAuditSoap[] toSoapModels(List<CashRegisterAudit> models)
    {
        List<CashRegisterAuditSoap> soapModels = new ArrayList<CashRegisterAuditSoap>(models.size());
        for (CashRegisterAudit model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CashRegisterAuditSoap[soapModels.size()]);
    }


    public CashRegisterAuditSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _auditIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAuditIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAuditIndex()
    {
        return _auditIndex;
    }


    public void setAuditIndex(long auditIndex)
    {
        _auditIndex = auditIndex;
    }


    public String getCashRegisterId()
    {
        return _cashRegisterId;
    }


    public void setCashRegisterId(String cashRegisterId)
    {
        _cashRegisterId = cashRegisterId;
    }


    public String getRemarks()
    {
        return _remarks;
    }


    public void setRemarks(String remarks)
    {
        _remarks = remarks;
    }


    public double getOpenBalance()
    {
        return _openBalance;
    }


    public void setOpenBalance(double openBalance)
    {
        _openBalance = openBalance;
    }


    public double getCloseBalance()
    {
        return _closeBalance;
    }


    public void setCloseBalance(double closeBalance)
    {
        _closeBalance = closeBalance;
    }


    public double getBalanceDifference()
    {
        return _balanceDifference;
    }


    public void setBalanceDifference(double balanceDifference)
    {
        _balanceDifference = balanceDifference;
    }


    public String getUpdatedBy()
    {
        return _updatedBy;
    }


    public void setUpdatedBy(String updatedBy)
    {
        _updatedBy = updatedBy;
    }


    public Date getCloseTime()
    {
        return _closeTime;
    }


    public void setCloseTime(Date closeTime)
    {
        _closeTime = closeTime;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public boolean getIsVerified()
    {
        return _isVerified;
    }


    public boolean isIsVerified()
    {
        return _isVerified;
    }


    public void setIsVerified(boolean isVerified)
    {
        _isVerified = isVerified;
    }

    private long _companyId;
    private long _auditIndex;
    private String _cashRegisterId;
    private String _remarks;
    private double _openBalance;
    private double _closeBalance;
    private double _balanceDifference;
    private String _updatedBy;
    private Date _closeTime;
    private Date _startDate;
    private int _status;
    private boolean _isVerified;
}