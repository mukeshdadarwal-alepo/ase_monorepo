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
package com.alepo.se.config.management.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.config.management.service.http.DSCNotificationServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DSCNotificationSoap implements Serializable
{

    public static DSCNotificationSoap toSoapModel(DSCNotification model)
    {
        DSCNotificationSoap soapModel = new DSCNotificationSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setConfigurationId(model.getConfigurationId());
        soapModel.setNodeId(model.getNodeId());
        soapModel.setNotifyPort(model.getNotifyPort());
        soapModel.setModifiedData(model.getModifiedData());
        return soapModel;
    }


    public static DSCNotificationSoap[] toSoapModels(DSCNotification[] models)
    {
        DSCNotificationSoap[] soapModels = new DSCNotificationSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static DSCNotificationSoap[][] toSoapModels(DSCNotification[][] models)
    {
        DSCNotificationSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new DSCNotificationSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new DSCNotificationSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static DSCNotificationSoap[] toSoapModels(List<DSCNotification> models)
    {
        List<DSCNotificationSoap> soapModels = new ArrayList<DSCNotificationSoap>(models.size());
        for (DSCNotification model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new DSCNotificationSoap[soapModels.size()]);
    }


    public DSCNotificationSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _recId;
    }


    public void setPrimaryKey(long pk)
    {
        setRecId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRecId()
    {
        return _recId;
    }


    public void setRecId(long recId)
    {
        _recId = recId;
    }


    public long getConfigurationId()
    {
        return _configurationId;
    }


    public void setConfigurationId(long configurationId)
    {
        _configurationId = configurationId;
    }


    public long getNodeId()
    {
        return _nodeId;
    }


    public void setNodeId(long nodeId)
    {
        _nodeId = nodeId;
    }


    public String getNotifyPort()
    {
        return _notifyPort;
    }


    public void setNotifyPort(String notifyPort)
    {
        _notifyPort = notifyPort;
    }


    public String getModifiedData()
    {
        return _modifiedData;
    }


    public void setModifiedData(String modifiedData)
    {
        _modifiedData = modifiedData;
    }

    private long _companyId;
    private long _recId;
    private long _configurationId;
    private long _nodeId;
    private String _notifyPort;
    private String _modifiedData;
}