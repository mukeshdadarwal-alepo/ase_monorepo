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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.config.management.service.http.ConfigurationsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConfigurationsSoap implements Serializable
{

    public static ConfigurationsSoap toSoapModel(Configurations model)
    {
        ConfigurationsSoap soapModel = new ConfigurationsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setConfigId(model.getConfigId());
        soapModel.setUpdatingHost(model.getUpdatingHost());
        soapModel.setOperationIds(model.getOperationIds());
        soapModel.setConfPathId(model.getConfPathId());
        soapModel.setConfigurationFile(model.getConfigurationFile());
        soapModel.setDateAdded(model.getDateAdded());
        soapModel.setConfigType(model.getConfigType());
        soapModel.setClusterOperation(model.getClusterOperation());
        soapModel.setNodeTypeId(model.getNodeTypeId());
        soapModel.setUpdatingUser(model.getUpdatingUser());
        return soapModel;
    }


    public static ConfigurationsSoap[] toSoapModels(Configurations[] models)
    {
        ConfigurationsSoap[] soapModels = new ConfigurationsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ConfigurationsSoap[][] toSoapModels(Configurations[][] models)
    {
        ConfigurationsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ConfigurationsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ConfigurationsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ConfigurationsSoap[] toSoapModels(List<Configurations> models)
    {
        List<ConfigurationsSoap> soapModels = new ArrayList<ConfigurationsSoap>(models.size());
        for (Configurations model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ConfigurationsSoap[soapModels.size()]);
    }


    public ConfigurationsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _configId;
    }


    public void setPrimaryKey(long pk)
    {
        setConfigId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getConfigId()
    {
        return _configId;
    }


    public void setConfigId(long configId)
    {
        _configId = configId;
    }


    public String getUpdatingHost()
    {
        return _updatingHost;
    }


    public void setUpdatingHost(String updatingHost)
    {
        _updatingHost = updatingHost;
    }


    public String getOperationIds()
    {
        return _operationIds;
    }


    public void setOperationIds(String operationIds)
    {
        _operationIds = operationIds;
    }


    public long getConfPathId()
    {
        return _confPathId;
    }


    public void setConfPathId(long confPathId)
    {
        _confPathId = confPathId;
    }


    public String getConfigurationFile()
    {
        return _configurationFile;
    }


    public void setConfigurationFile(String configurationFile)
    {
        _configurationFile = configurationFile;
    }


    public Date getDateAdded()
    {
        return _dateAdded;
    }


    public void setDateAdded(Date dateAdded)
    {
        _dateAdded = dateAdded;
    }


    public String getConfigType()
    {
        return _configType;
    }


    public void setConfigType(String configType)
    {
        _configType = configType;
    }


    public int getClusterOperation()
    {
        return _clusterOperation;
    }


    public void setClusterOperation(int clusterOperation)
    {
        _clusterOperation = clusterOperation;
    }


    public long getNodeTypeId()
    {
        return _nodeTypeId;
    }


    public void setNodeTypeId(long nodeTypeId)
    {
        _nodeTypeId = nodeTypeId;
    }


    public String getUpdatingUser()
    {
        return _updatingUser;
    }


    public void setUpdatingUser(String updatingUser)
    {
        _updatingUser = updatingUser;
    }

    private long _companyId;
    private long _configId;
    private String _updatingHost;
    private String _operationIds;
    private long _confPathId;
    private String _configurationFile;
    private Date _dateAdded;
    private String _configType;
    private int _clusterOperation;
    private long _nodeTypeId;
    private String _updatingUser;
}