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
package com.alepo.se.administrator.model;

import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SystemConfigurationsSoap implements Serializable
{

    public static SystemConfigurationsSoap toSoapModel(SystemConfigurations model)
    {
        SystemConfigurationsSoap soapModel = new SystemConfigurationsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSubSystemIndex(model.getSubSystemIndex());
        soapModel.setConfigGroup(model.getConfigGroup());
        soapModel.setConfigKey(model.getConfigKey());
        soapModel.setConfigValue(model.getConfigValue());
        soapModel.setValueType(model.getValueType());
        soapModel.setDescription(model.getDescription());
        soapModel.setListValue(model.getListValue());
        soapModel.setDisabled(model.isDisabled());
        soapModel.setWhoCanUpdate(model.getWhoCanUpdate());
        soapModel.setTags(model.getTags());
        return soapModel;
    }


    public static SystemConfigurationsSoap[] toSoapModels(SystemConfigurations[] models)
    {
        SystemConfigurationsSoap[] soapModels = new SystemConfigurationsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SystemConfigurationsSoap[][] toSoapModels(SystemConfigurations[][] models)
    {
        SystemConfigurationsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SystemConfigurationsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SystemConfigurationsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SystemConfigurationsSoap[] toSoapModels(List<SystemConfigurations> models)
    {
        List<SystemConfigurationsSoap> soapModels = new ArrayList<SystemConfigurationsSoap>(models.size());
        for (SystemConfigurations model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SystemConfigurationsSoap[soapModels.size()]);
    }


    public SystemConfigurationsSoap()
    {
    }


    public SystemConfigurationsPK getPrimaryKey()
    {
        return new SystemConfigurationsPK(_companyId, _subSystemIndex, _configGroup, _configKey);
    }


    public void setPrimaryKey(SystemConfigurationsPK pk)
    {
        setCompanyId(pk.companyId);
        setSubSystemIndex(pk.subSystemIndex);
        setConfigGroup(pk.configGroup);
        setConfigKey(pk.configKey);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSubSystemIndex()
    {
        return _subSystemIndex;
    }


    public void setSubSystemIndex(long subSystemIndex)
    {
        _subSystemIndex = subSystemIndex;
    }


    public String getConfigGroup()
    {
        return _configGroup;
    }


    public void setConfigGroup(String configGroup)
    {
        _configGroup = configGroup;
    }


    public String getConfigKey()
    {
        return _configKey;
    }


    public void setConfigKey(String configKey)
    {
        _configKey = configKey;
    }


    public String getConfigValue()
    {
        return _configValue;
    }


    public void setConfigValue(String configValue)
    {
        _configValue = configValue;
    }


    public String getValueType()
    {
        return _valueType;
    }


    public void setValueType(String valueType)
    {
        _valueType = valueType;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public String getListValue()
    {
        return _listValue;
    }


    public void setListValue(String listValue)
    {
        _listValue = listValue;
    }


    public boolean getDisabled()
    {
        return _disabled;
    }


    public boolean isDisabled()
    {
        return _disabled;
    }


    public void setDisabled(boolean disabled)
    {
        _disabled = disabled;
    }


    public int getWhoCanUpdate()
    {
        return _whoCanUpdate;
    }


    public void setWhoCanUpdate(int whoCanUpdate)
    {
        _whoCanUpdate = whoCanUpdate;
    }


    public String getTags()
    {
        return _tags;
    }


    public void setTags(String tags)
    {
        _tags = tags;
    }

    private long _companyId;
    private long _subSystemIndex;
    private String _configGroup;
    private String _configKey;
    private String _configValue;
    private String _valueType;
    private String _description;
    private String _listValue;
    private boolean _disabled;
    private int _whoCanUpdate;
    private String _tags;
}