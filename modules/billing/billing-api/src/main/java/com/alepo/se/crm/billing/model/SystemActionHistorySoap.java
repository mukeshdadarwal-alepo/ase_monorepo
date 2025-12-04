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
 * {@link com.alepo.se.crm.billing.service.http.SystemActionHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SystemActionHistorySoap implements Serializable
{

    public static SystemActionHistorySoap toSoapModel(SystemActionHistory model)
    {
        SystemActionHistorySoap soapModel = new SystemActionHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setActionType(model.getActionType());
        soapModel.setActionDate(model.getActionDate());
        soapModel.setStartTime(model.getStartTime());
        soapModel.setEndTime(model.getEndTime());
        soapModel.setStatus(model.getStatus());
        soapModel.setMaxBillingErrorAllowed(model.getMaxBillingErrorAllowed());
        return soapModel;
    }


    public static SystemActionHistorySoap[] toSoapModels(SystemActionHistory[] models)
    {
        SystemActionHistorySoap[] soapModels = new SystemActionHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SystemActionHistorySoap[][] toSoapModels(SystemActionHistory[][] models)
    {
        SystemActionHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SystemActionHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SystemActionHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SystemActionHistorySoap[] toSoapModels(List<SystemActionHistory> models)
    {
        List<SystemActionHistorySoap> soapModels = new ArrayList<SystemActionHistorySoap>(models.size());
        for (SystemActionHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SystemActionHistorySoap[soapModels.size()]);
    }


    public SystemActionHistorySoap()
    {
    }


    public int getPrimaryKey()
    {
        return _actionType;
    }


    public void setPrimaryKey(int pk)
    {
        setActionType(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public int getActionType()
    {
        return _actionType;
    }


    public void setActionType(int actionType)
    {
        _actionType = actionType;
    }


    public Date getActionDate()
    {
        return _actionDate;
    }


    public void setActionDate(Date actionDate)
    {
        _actionDate = actionDate;
    }


    public Date getStartTime()
    {
        return _startTime;
    }


    public void setStartTime(Date startTime)
    {
        _startTime = startTime;
    }


    public Date getEndTime()
    {
        return _endTime;
    }


    public void setEndTime(Date endTime)
    {
        _endTime = endTime;
    }


    public String getStatus()
    {
        return _status;
    }


    public void setStatus(String status)
    {
        _status = status;
    }


    public int getMaxBillingErrorAllowed()
    {
        return _maxBillingErrorAllowed;
    }


    public void setMaxBillingErrorAllowed(int maxBillingErrorAllowed)
    {
        _maxBillingErrorAllowed = maxBillingErrorAllowed;
    }

    private long _companyId;
    private int _actionType;
    private Date _actionDate;
    private Date _startTime;
    private Date _endTime;
    private String _status;
    private int _maxBillingErrorAllowed;
}