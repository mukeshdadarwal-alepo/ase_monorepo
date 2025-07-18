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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SystemConfigurations in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SystemConfigurationsCacheModel implements CacheModel<SystemConfigurations>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SystemConfigurationsCacheModel))
        {
            return false;
        }
        SystemConfigurationsCacheModel systemConfigurationsCacheModel = (SystemConfigurationsCacheModel) object;
        if (systemConfigurationsPK.equals(systemConfigurationsCacheModel.systemConfigurationsPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, systemConfigurationsPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(23);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subSystemIndex=");
        sb.append(subSystemIndex);
        sb.append(", configGroup=");
        sb.append(configGroup);
        sb.append(", configKey=");
        sb.append(configKey);
        sb.append(", configValue=");
        sb.append(configValue);
        sb.append(", valueType=");
        sb.append(valueType);
        sb.append(", description=");
        sb.append(description);
        sb.append(", listValue=");
        sb.append(listValue);
        sb.append(", disabled=");
        sb.append(disabled);
        sb.append(", whoCanUpdate=");
        sb.append(whoCanUpdate);
        sb.append(", tags=");
        sb.append(tags);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SystemConfigurations toEntityModel()
    {
        SystemConfigurationsImpl systemConfigurationsImpl = new SystemConfigurationsImpl();
        systemConfigurationsImpl.setCompanyId(companyId);
        systemConfigurationsImpl.setSubSystemIndex(subSystemIndex);
        if (configGroup == null)
        {
            systemConfigurationsImpl.setConfigGroup("");
        }
        else
        {
            systemConfigurationsImpl.setConfigGroup(configGroup);
        }
        if (configKey == null)
        {
            systemConfigurationsImpl.setConfigKey("");
        }
        else
        {
            systemConfigurationsImpl.setConfigKey(configKey);
        }
        if (configValue == null)
        {
            systemConfigurationsImpl.setConfigValue("");
        }
        else
        {
            systemConfigurationsImpl.setConfigValue(configValue);
        }
        if (valueType == null)
        {
            systemConfigurationsImpl.setValueType("");
        }
        else
        {
            systemConfigurationsImpl.setValueType(valueType);
        }
        if (description == null)
        {
            systemConfigurationsImpl.setDescription("");
        }
        else
        {
            systemConfigurationsImpl.setDescription(description);
        }
        if (listValue == null)
        {
            systemConfigurationsImpl.setListValue("");
        }
        else
        {
            systemConfigurationsImpl.setListValue(listValue);
        }
        systemConfigurationsImpl.setDisabled(disabled);
        systemConfigurationsImpl.setWhoCanUpdate(whoCanUpdate);
        if (tags == null)
        {
            systemConfigurationsImpl.setTags("");
        }
        else
        {
            systemConfigurationsImpl.setTags(tags);
        }
        systemConfigurationsImpl.resetOriginalValues();
        return systemConfigurationsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subSystemIndex = objectInput.readLong();
        configGroup = objectInput.readUTF();
        configKey = objectInput.readUTF();
        configValue = objectInput.readUTF();
        valueType = objectInput.readUTF();
        description = objectInput.readUTF();
        listValue = objectInput.readUTF();
        disabled = objectInput.readBoolean();
        whoCanUpdate = objectInput.readInt();
        tags = objectInput.readUTF();
        systemConfigurationsPK = new SystemConfigurationsPK(companyId, subSystemIndex, configGroup, configKey);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subSystemIndex);
        if (configGroup == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(configGroup);
        }
        if (configKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(configKey);
        }
        if (configValue == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(configValue);
        }
        if (valueType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(valueType);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        if (listValue == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(listValue);
        }
        objectOutput.writeBoolean(disabled);
        objectOutput.writeInt(whoCanUpdate);
        if (tags == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tags);
        }
    }

    public long companyId;
    public long subSystemIndex;
    public String configGroup;
    public String configKey;
    public String configValue;
    public String valueType;
    public String description;
    public String listValue;
    public boolean disabled;
    public int whoCanUpdate;
    public String tags;
    public transient SystemConfigurationsPK systemConfigurationsPK;
}