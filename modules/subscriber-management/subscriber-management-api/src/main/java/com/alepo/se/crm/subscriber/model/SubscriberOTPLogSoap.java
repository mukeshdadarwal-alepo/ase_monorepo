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
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriberOTPLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberOTPLogSoap implements Serializable
{

    public static SubscriberOTPLogSoap toSoapModel(SubscriberOTPLog model)
    {
        SubscriberOTPLogSoap soapModel = new SubscriberOTPLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLogIndex(model.getLogIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setEmailOrMobile(model.getEmailOrMobile());
        soapModel.setEventDate(model.getEventDate());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setResendAttempts(model.getResendAttempts());
        soapModel.setInvalidAttempts(model.getInvalidAttempts());
        return soapModel;
    }


    public static SubscriberOTPLogSoap[] toSoapModels(SubscriberOTPLog[] models)
    {
        SubscriberOTPLogSoap[] soapModels = new SubscriberOTPLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberOTPLogSoap[][] toSoapModels(SubscriberOTPLog[][] models)
    {
        SubscriberOTPLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberOTPLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberOTPLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberOTPLogSoap[] toSoapModels(List<SubscriberOTPLog> models)
    {
        List<SubscriberOTPLogSoap> soapModels = new ArrayList<SubscriberOTPLogSoap>(models.size());
        for (SubscriberOTPLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberOTPLogSoap[soapModels.size()]);
    }


    public SubscriberOTPLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _logIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getLogIndex()
    {
        return _logIndex;
    }


    public void setLogIndex(long logIndex)
    {
        _logIndex = logIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getEmailOrMobile()
    {
        return _emailOrMobile;
    }


    public void setEmailOrMobile(String emailOrMobile)
    {
        _emailOrMobile = emailOrMobile;
    }


    public Date getEventDate()
    {
        return _eventDate;
    }


    public void setEventDate(Date eventDate)
    {
        _eventDate = eventDate;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public int getResendAttempts()
    {
        return _resendAttempts;
    }


    public void setResendAttempts(int resendAttempts)
    {
        _resendAttempts = resendAttempts;
    }


    public int getInvalidAttempts()
    {
        return _invalidAttempts;
    }


    public void setInvalidAttempts(int invalidAttempts)
    {
        _invalidAttempts = invalidAttempts;
    }

    private long _companyId;
    private long _logIndex;
    private long _subscriberIndex;
    private String _emailOrMobile;
    private Date _eventDate;
    private Date _expiryDate;
    private int _resendAttempts;
    private int _invalidAttempts;
}