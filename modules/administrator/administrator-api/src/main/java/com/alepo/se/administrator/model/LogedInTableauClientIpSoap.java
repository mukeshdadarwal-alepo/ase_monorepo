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
package com.alepo.se.administrator.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.administrator.service.http.LogedInTableauClientIpServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LogedInTableauClientIpSoap implements Serializable
{

    public static LogedInTableauClientIpSoap toSoapModel(LogedInTableauClientIp model)
    {
        LogedInTableauClientIpSoap soapModel = new LogedInTableauClientIpSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setClientIp(model.getClientIp());
        soapModel.setTableauTicket(model.getTableauTicket());
        soapModel.setAccessCount(model.getAccessCount());
        return soapModel;
    }


    public static LogedInTableauClientIpSoap[] toSoapModels(LogedInTableauClientIp[] models)
    {
        LogedInTableauClientIpSoap[] soapModels = new LogedInTableauClientIpSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static LogedInTableauClientIpSoap[][] toSoapModels(LogedInTableauClientIp[][] models)
    {
        LogedInTableauClientIpSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new LogedInTableauClientIpSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new LogedInTableauClientIpSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static LogedInTableauClientIpSoap[] toSoapModels(List<LogedInTableauClientIp> models)
    {
        List<LogedInTableauClientIpSoap> soapModels = new ArrayList<LogedInTableauClientIpSoap>(models.size());
        for (LogedInTableauClientIp model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new LogedInTableauClientIpSoap[soapModels.size()]);
    }


    public LogedInTableauClientIpSoap()
    {
    }


    public String getPrimaryKey()
    {
        return _clientIp;
    }


    public void setPrimaryKey(String pk)
    {
        setClientIp(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getClientIp()
    {
        return _clientIp;
    }


    public void setClientIp(String clientIp)
    {
        _clientIp = clientIp;
    }


    public String getTableauTicket()
    {
        return _tableauTicket;
    }


    public void setTableauTicket(String tableauTicket)
    {
        _tableauTicket = tableauTicket;
    }


    public int getAccessCount()
    {
        return _accessCount;
    }


    public void setAccessCount(int accessCount)
    {
        _accessCount = accessCount;
    }

    private long _companyId;
    private String _clientIp;
    private String _tableauTicket;
    private int _accessCount;
}