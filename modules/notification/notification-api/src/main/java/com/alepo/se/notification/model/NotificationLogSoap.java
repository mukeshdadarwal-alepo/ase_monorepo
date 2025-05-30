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
 * {@link com.alepo.se.notification.service.http.NotificationLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class NotificationLogSoap implements Serializable
{

    public static NotificationLogSoap toSoapModel(NotificationLog model)
    {
        NotificationLogSoap soapModel = new NotificationLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setNotificationLogId(model.getNotificationLogId());
        soapModel.setNotificationId(model.getNotificationId());
        soapModel.setCreatedDate(model.getCreatedDate());
        soapModel.setProcessDate(model.getProcessDate());
        soapModel.setResponseCode(model.getResponseCode());
        soapModel.setResponseString(model.getResponseString());
        soapModel.setCurrentRetryCount(model.getCurrentRetryCount());
        soapModel.setContents(model.getContents());
        soapModel.setEventName(model.getEventName());
        soapModel.setEventTypeIndex(model.getEventTypeIndex());
        soapModel.setTimeToLive(model.getTimeToLive());
        soapModel.setSync(model.isSync());
        soapModel.setSerializedObj(model.getSerializedObj());
        return soapModel;
    }


    public static NotificationLogSoap[] toSoapModels(NotificationLog[] models)
    {
        NotificationLogSoap[] soapModels = new NotificationLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static NotificationLogSoap[][] toSoapModels(NotificationLog[][] models)
    {
        NotificationLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new NotificationLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new NotificationLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static NotificationLogSoap[] toSoapModels(List<NotificationLog> models)
    {
        List<NotificationLogSoap> soapModels = new ArrayList<NotificationLogSoap>(models.size());
        for (NotificationLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new NotificationLogSoap[soapModels.size()]);
    }


    public NotificationLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _notificationLogId;
    }


    public void setPrimaryKey(long pk)
    {
        setNotificationLogId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getNotificationLogId()
    {
        return _notificationLogId;
    }


    public void setNotificationLogId(long notificationLogId)
    {
        _notificationLogId = notificationLogId;
    }


    public long getNotificationId()
    {
        return _notificationId;
    }


    public void setNotificationId(long notificationId)
    {
        _notificationId = notificationId;
    }


    public Date getCreatedDate()
    {
        return _createdDate;
    }


    public void setCreatedDate(Date createdDate)
    {
        _createdDate = createdDate;
    }


    public Date getProcessDate()
    {
        return _processDate;
    }


    public void setProcessDate(Date processDate)
    {
        _processDate = processDate;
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


    public int getCurrentRetryCount()
    {
        return _currentRetryCount;
    }


    public void setCurrentRetryCount(int currentRetryCount)
    {
        _currentRetryCount = currentRetryCount;
    }


    public String getContents()
    {
        return _contents;
    }


    public void setContents(String contents)
    {
        _contents = contents;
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


    public long getTimeToLive()
    {
        return _timeToLive;
    }


    public void setTimeToLive(long timeToLive)
    {
        _timeToLive = timeToLive;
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


    public String getSerializedObj()
    {
        return _serializedObj;
    }


    public void setSerializedObj(String serializedObj)
    {
        _serializedObj = serializedObj;
    }

    private long _companyId;
    private long _notificationLogId;
    private long _notificationId;
    private Date _createdDate;
    private Date _processDate;
    private int _responseCode;
    private String _responseString;
    private int _currentRetryCount;
    private String _contents;
    private String _eventName;
    private long _eventTypeIndex;
    private long _timeToLive;
    private boolean _sync;
    private String _serializedObj;
}