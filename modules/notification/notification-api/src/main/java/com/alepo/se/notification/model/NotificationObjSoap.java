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
package com.alepo.se.notification.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.notification.service.http.NotificationObjServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class NotificationObjSoap implements Serializable
{

    public static NotificationObjSoap toSoapModel(NotificationObj model)
    {
        NotificationObjSoap soapModel = new NotificationObjSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setNotificationId(model.getNotificationId());
        soapModel.setContents(model.getContents());
        soapModel.setCreatedDate(model.getCreatedDate());
        soapModel.setLastProcessDate(model.getLastProcessDate());
        soapModel.setResponseCode(model.getResponseCode());
        soapModel.setResponseString(model.getResponseString());
        soapModel.setRetryCount(model.getRetryCount());
        soapModel.setTimetolive(model.getTimetolive());
        soapModel.setSync(model.isSync());
        soapModel.setEventName(model.getEventName());
        soapModel.setEventTypeIndex(model.getEventTypeIndex());
        soapModel.setSerializedObj(model.getSerializedObj());
        return soapModel;
    }


    public static NotificationObjSoap[] toSoapModels(NotificationObj[] models)
    {
        NotificationObjSoap[] soapModels = new NotificationObjSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static NotificationObjSoap[][] toSoapModels(NotificationObj[][] models)
    {
        NotificationObjSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new NotificationObjSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new NotificationObjSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static NotificationObjSoap[] toSoapModels(List<NotificationObj> models)
    {
        List<NotificationObjSoap> soapModels = new ArrayList<NotificationObjSoap>(models.size());
        for (NotificationObj model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new NotificationObjSoap[soapModels.size()]);
    }


    public NotificationObjSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _notificationId;
    }


    public void setPrimaryKey(long pk)
    {
        setNotificationId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getNotificationId()
    {
        return _notificationId;
    }


    public void setNotificationId(long notificationId)
    {
        _notificationId = notificationId;
    }


    public String getContents()
    {
        return _contents;
    }


    public void setContents(String contents)
    {
        _contents = contents;
    }


    public Date getCreatedDate()
    {
        return _createdDate;
    }


    public void setCreatedDate(Date createdDate)
    {
        _createdDate = createdDate;
    }


    public Date getLastProcessDate()
    {
        return _lastProcessDate;
    }


    public void setLastProcessDate(Date lastProcessDate)
    {
        _lastProcessDate = lastProcessDate;
    }


    public int getResponseCode()
    {
        return _responseCode;
    }


    public void setResponseCode(int responseCode)
    {
        _responseCode = responseCode;
    }


    public String getResponseString()
    {
        return _responseString;
    }


    public void setResponseString(String responseString)
    {
        _responseString = responseString;
    }


    public int getRetryCount()
    {
        return _retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        _retryCount = retryCount;
    }


    public long getTimetolive()
    {
        return _timetolive;
    }


    public void setTimetolive(long timetolive)
    {
        _timetolive = timetolive;
    }


    public boolean getSync()
    {
        return _sync;
    }


    public boolean isSync()
    {
        return _sync;
    }


    public void setSync(boolean sync)
    {
        _sync = sync;
    }


    public String getEventName()
    {
        return _eventName;
    }


    public void setEventName(String eventName)
    {
        _eventName = eventName;
    }


    public long getEventTypeIndex()
    {
        return _eventTypeIndex;
    }


    public void setEventTypeIndex(long eventTypeIndex)
    {
        _eventTypeIndex = eventTypeIndex;
    }


    public String getSerializedObj()
    {
        return _serializedObj;
    }


    public void setSerializedObj(String serializedObj)
    {
        _serializedObj = serializedObj;
    }

    private long _companyId;
    private long _notificationId;
    private String _contents;
    private Date _createdDate;
    private Date _lastProcessDate;
    private int _responseCode;
    private String _responseString;
    private int _retryCount;
    private long _timetolive;
    private boolean _sync;
    private String _eventName;
    private long _eventTypeIndex;
    private String _serializedObj;
}