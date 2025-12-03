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
 * {@link com.alepo.se.crm.subscriber.service.http.PasswordHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PasswordHistorySoap implements Serializable
{

    public static PasswordHistorySoap toSoapModel(PasswordHistory model)
    {
        PasswordHistorySoap soapModel = new PasswordHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPasswordHistoryIndex(model.getPasswordHistoryIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setPassword(model.getPassword());
        soapModel.setUpdatedTimeStamp(model.getUpdatedTimeStamp());
        return soapModel;
    }


    public static PasswordHistorySoap[] toSoapModels(PasswordHistory[] models)
    {
        PasswordHistorySoap[] soapModels = new PasswordHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PasswordHistorySoap[][] toSoapModels(PasswordHistory[][] models)
    {
        PasswordHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PasswordHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PasswordHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PasswordHistorySoap[] toSoapModels(List<PasswordHistory> models)
    {
        List<PasswordHistorySoap> soapModels = new ArrayList<PasswordHistorySoap>(models.size());
        for (PasswordHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PasswordHistorySoap[soapModels.size()]);
    }


    public PasswordHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _passwordHistoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPasswordHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPasswordHistoryIndex()
    {
        return _passwordHistoryIndex;
    }


    public void setPasswordHistoryIndex(long passwordHistoryIndex)
    {
        _passwordHistoryIndex = passwordHistoryIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getPassword()
    {
        return _password;
    }


    public void setPassword(String password)
    {
        _password = password;
    }


    public Date getUpdatedTimeStamp()
    {
        return _updatedTimeStamp;
    }


    public void setUpdatedTimeStamp(Date updatedTimeStamp)
    {
        _updatedTimeStamp = updatedTimeStamp;
    }

    private long _companyId;
    private long _passwordHistoryIndex;
    private long _subscriberIndex;
    private String _password;
    private Date _updatedTimeStamp;
}