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
 * {@link com.alepo.se.crm.subscriber.service.http.PinHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PinHistorySoap implements Serializable
{

    public static PinHistorySoap toSoapModel(PinHistory model)
    {
        PinHistorySoap soapModel = new PinHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPinHistoryIndex(model.getPinHistoryIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setPin(model.getPin());
        soapModel.setUpdatedTimeStamp(model.getUpdatedTimeStamp());
        return soapModel;
    }


    public static PinHistorySoap[] toSoapModels(PinHistory[] models)
    {
        PinHistorySoap[] soapModels = new PinHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PinHistorySoap[][] toSoapModels(PinHistory[][] models)
    {
        PinHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PinHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PinHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PinHistorySoap[] toSoapModels(List<PinHistory> models)
    {
        List<PinHistorySoap> soapModels = new ArrayList<PinHistorySoap>(models.size());
        for (PinHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PinHistorySoap[soapModels.size()]);
    }


    public PinHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _pinHistoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPinHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPinHistoryIndex()
    {
        return _pinHistoryIndex;
    }


    public void setPinHistoryIndex(long pinHistoryIndex)
    {
        _pinHistoryIndex = pinHistoryIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getPin()
    {
        return _pin;
    }


    public void setPin(String pin)
    {
        _pin = pin;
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
    private long _pinHistoryIndex;
    private long _subscriberIndex;
    private String _pin;
    private Date _updatedTimeStamp;
}