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
package com.alepo.se.extension.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LoginTrackerSoap implements Serializable
{

    public static LoginTrackerSoap toSoapModel(LoginTracker model)
    {
        LoginTrackerSoap soapModel = new LoginTrackerSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLoginTrackerIndex(model.getLoginTrackerIndex());
        soapModel.setEventDate(model.getEventDate());
        soapModel.setUserId(model.getUserId());
        soapModel.setHost(model.getHost());
        soapModel.setStatus(model.getStatus());
        soapModel.setComments(model.getComments());
        return soapModel;
    }


    public static LoginTrackerSoap[] toSoapModels(LoginTracker[] models)
    {
        LoginTrackerSoap[] soapModels = new LoginTrackerSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static LoginTrackerSoap[][] toSoapModels(LoginTracker[][] models)
    {
        LoginTrackerSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new LoginTrackerSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new LoginTrackerSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static LoginTrackerSoap[] toSoapModels(List<LoginTracker> models)
    {
        List<LoginTrackerSoap> soapModels = new ArrayList<LoginTrackerSoap>(models.size());
        for (LoginTracker model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new LoginTrackerSoap[soapModels.size()]);
    }


    public LoginTrackerSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _loginTrackerIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setLoginTrackerIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getLoginTrackerIndex()
    {
        return _loginTrackerIndex;
    }


    public void setLoginTrackerIndex(long loginTrackerIndex)
    {
        _loginTrackerIndex = loginTrackerIndex;
    }


    public Date getEventDate()
    {
        return _eventDate;
    }


    public void setEventDate(Date eventDate)
    {
        _eventDate = eventDate;
    }


    public String getUserId()
    {
        return _userId;
    }


    public void setUserId(String userId)
    {
        _userId = userId;
    }


    public String getHost()
    {
        return _host;
    }


    public void setHost(String host)
    {
        _host = host;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }

    private long _companyId;
    private long _loginTrackerIndex;
    private Date _eventDate;
    private String _userId;
    private String _host;
    private int _status;
    private String _comments;
}