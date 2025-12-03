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
 * {@link com.alepo.se.config.management.service.http.ConfigurationNodesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConfigurationNodesSoap implements Serializable
{

    public static ConfigurationNodesSoap toSoapModel(ConfigurationNodes model)
    {
        ConfigurationNodesSoap soapModel = new ConfigurationNodesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setNodeId(model.getNodeId());
        soapModel.setSvnVersion(model.getSvnVersion());
        soapModel.setConfigId(model.getConfigId());
        soapModel.setIsProcessed(model.getIsProcessed());
        soapModel.setUpdatedDate(model.getUpdatedDate());
        return soapModel;
    }


    public static ConfigurationNodesSoap[] toSoapModels(ConfigurationNodes[] models)
    {
        ConfigurationNodesSoap[] soapModels = new ConfigurationNodesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ConfigurationNodesSoap[][] toSoapModels(ConfigurationNodes[][] models)
    {
        ConfigurationNodesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ConfigurationNodesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ConfigurationNodesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ConfigurationNodesSoap[] toSoapModels(List<ConfigurationNodes> models)
    {
        List<ConfigurationNodesSoap> soapModels = new ArrayList<ConfigurationNodesSoap>(models.size());
        for (ConfigurationNodes model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ConfigurationNodesSoap[soapModels.size()]);
    }


    public ConfigurationNodesSoap()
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


    public long getNodeId()
    {
        return _nodeId;
    }


    public void setNodeId(long nodeId)
    {
        _nodeId = nodeId;
    }


    public long getSvnVersion()
    {
        return _svnVersion;
    }


    public void setSvnVersion(long svnVersion)
    {
        _svnVersion = svnVersion;
    }


    public long getConfigId()
    {
        return _configId;
    }


    public void setConfigId(long configId)
    {
        _configId = configId;
    }


    public int getIsProcessed()
    {
        return _isProcessed;
    }


    public void setIsProcessed(int isProcessed)
    {
        _isProcessed = isProcessed;
    }


    public Date getUpdatedDate()
    {
        return _updatedDate;
    }


    public void setUpdatedDate(Date updatedDate)
    {
        _updatedDate = updatedDate;
    }

    private long _companyId;
    private long _recId;
    private long _nodeId;
    private long _svnVersion;
    private long _configId;
    private int _isProcessed;
    private Date _updatedDate;
}