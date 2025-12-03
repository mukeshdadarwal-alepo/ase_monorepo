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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ServicesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServicesSoap implements Serializable
{

    public static ServicesSoap toSoapModel(Services model)
    {
        ServicesSoap soapModel = new ServicesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceIndex(model.getServiceIndex());
        soapModel.setServiceName(model.getServiceName());
        soapModel.setDescription(model.getDescription());
        soapModel.setServiceType(model.getServiceType());
        soapModel.setOnAddCommand(model.getOnAddCommand());
        soapModel.setOnUpdateCommand(model.getOnUpdateCommand());
        soapModel.setOnRemoveCommand(model.getOnRemoveCommand());
        soapModel.setSubscriptionType(model.getSubscriptionType());
        soapModel.setServiceDisplayName(model.getServiceDisplayName());
        return soapModel;
    }


    public static ServicesSoap[] toSoapModels(Services[] models)
    {
        ServicesSoap[] soapModels = new ServicesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServicesSoap[][] toSoapModels(Services[][] models)
    {
        ServicesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServicesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServicesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServicesSoap[] toSoapModels(List<Services> models)
    {
        List<ServicesSoap> soapModels = new ArrayList<ServicesSoap>(models.size());
        for (Services model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServicesSoap[soapModels.size()]);
    }


    public ServicesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(long serviceIndex)
    {
        _serviceIndex = serviceIndex;
    }


    public String getServiceName()
    {
        return _serviceName;
    }


    public void setServiceName(String serviceName)
    {
        _serviceName = serviceName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getServiceType()
    {
        return _serviceType;
    }


    public void setServiceType(int serviceType)
    {
        _serviceType = serviceType;
    }


    public String getOnAddCommand()
    {
        return _onAddCommand;
    }


    public void setOnAddCommand(String onAddCommand)
    {
        _onAddCommand = onAddCommand;
    }


    public String getOnUpdateCommand()
    {
        return _onUpdateCommand;
    }


    public void setOnUpdateCommand(String onUpdateCommand)
    {
        _onUpdateCommand = onUpdateCommand;
    }


    public String getOnRemoveCommand()
    {
        return _onRemoveCommand;
    }


    public void setOnRemoveCommand(String onRemoveCommand)
    {
        _onRemoveCommand = onRemoveCommand;
    }


    public String getSubscriptionType()
    {
        return _subscriptionType;
    }


    public void setSubscriptionType(String subscriptionType)
    {
        _subscriptionType = subscriptionType;
    }


    public String getServiceDisplayName()
    {
        return _serviceDisplayName;
    }


    public void setServiceDisplayName(String serviceDisplayName)
    {
        _serviceDisplayName = serviceDisplayName;
    }

    private long _companyId;
    private long _serviceIndex;
    private String _serviceName;
    private String _description;
    private int _serviceType;
    private String _onAddCommand;
    private String _onUpdateCommand;
    private String _onRemoveCommand;
    private String _subscriptionType;
    private String _serviceDisplayName;
}