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
 * {@link com.alepo.se.crm.subscriber.service.http.DunningNotificationLogsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DunningNotificationLogsSoap implements Serializable
{

    public static DunningNotificationLogsSoap toSoapModel(DunningNotificationLogs model)
    {
        DunningNotificationLogsSoap soapModel = new DunningNotificationLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setNotificationLogIndex(model.getNotificationLogIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setHotLineStatus(model.getHotLineStatus());
        soapModel.setTimeStamp(model.getTimeStamp());
        soapModel.setIsAcknowledged(model.getIsAcknowledged());
        return soapModel;
    }


    public static DunningNotificationLogsSoap[] toSoapModels(DunningNotificationLogs[] models)
    {
        DunningNotificationLogsSoap[] soapModels = new DunningNotificationLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static DunningNotificationLogsSoap[][] toSoapModels(DunningNotificationLogs[][] models)
    {
        DunningNotificationLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new DunningNotificationLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new DunningNotificationLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static DunningNotificationLogsSoap[] toSoapModels(List<DunningNotificationLogs> models)
    {
        List<DunningNotificationLogsSoap> soapModels = new ArrayList<DunningNotificationLogsSoap>(models.size());
        for (DunningNotificationLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new DunningNotificationLogsSoap[soapModels.size()]);
    }


    public DunningNotificationLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _notificationLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setNotificationLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getNotificationLogIndex()
    {
        return _notificationLogIndex;
    }


    public void setNotificationLogIndex(long notificationLogIndex)
    {
        _notificationLogIndex = notificationLogIndex;
    }


    public int getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(int userIndex)
    {
        _userIndex = userIndex;
    }


    public int getHotLineStatus()
    {
        return _hotLineStatus;
    }


    public void setHotLineStatus(int hotLineStatus)
    {
        _hotLineStatus = hotLineStatus;
    }


    public Date getTimeStamp()
    {
        return _timeStamp;
    }


    public void setTimeStamp(Date timeStamp)
    {
        _timeStamp = timeStamp;
    }


    public int getIsAcknowledged()
    {
        return _isAcknowledged;
    }


    public void setIsAcknowledged(int isAcknowledged)
    {
        _isAcknowledged = isAcknowledged;
    }

    private long _companyId;
    private long _notificationLogIndex;
    private int _userIndex;
    private int _hotLineStatus;
    private Date _timeStamp;
    private int _isAcknowledged;
}