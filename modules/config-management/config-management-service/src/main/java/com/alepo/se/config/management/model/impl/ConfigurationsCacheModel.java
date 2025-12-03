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
package com.alepo.se.config.management.model.impl;

import com.alepo.se.config.management.model.Configurations;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Configurations in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ConfigurationsCacheModel implements CacheModel<Configurations>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ConfigurationsCacheModel))
        {
            return false;
        }
        ConfigurationsCacheModel configurationsCacheModel = (ConfigurationsCacheModel) object;
        if (configId == configurationsCacheModel.configId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, configId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(23);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", configId=");
        sb.append(configId);
        sb.append(", updatingHost=");
        sb.append(updatingHost);
        sb.append(", operationIds=");
        sb.append(operationIds);
        sb.append(", confPathId=");
        sb.append(confPathId);
        sb.append(", configurationFile=");
        sb.append(configurationFile);
        sb.append(", dateAdded=");
        sb.append(dateAdded);
        sb.append(", configType=");
        sb.append(configType);
        sb.append(", clusterOperation=");
        sb.append(clusterOperation);
        sb.append(", nodeTypeId=");
        sb.append(nodeTypeId);
        sb.append(", updatingUser=");
        sb.append(updatingUser);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Configurations toEntityModel()
    {
        ConfigurationsImpl configurationsImpl = new ConfigurationsImpl();
        configurationsImpl.setCompanyId(companyId);
        configurationsImpl.setConfigId(configId);
        if (updatingHost == null)
        {
            configurationsImpl.setUpdatingHost("");
        }
        else
        {
            configurationsImpl.setUpdatingHost(updatingHost);
        }
        if (operationIds == null)
        {
            configurationsImpl.setOperationIds("");
        }
        else
        {
            configurationsImpl.setOperationIds(operationIds);
        }
        configurationsImpl.setConfPathId(confPathId);
        if (configurationFile == null)
        {
            configurationsImpl.setConfigurationFile("");
        }
        else
        {
            configurationsImpl.setConfigurationFile(configurationFile);
        }
        if (dateAdded == Long.MIN_VALUE)
        {
            configurationsImpl.setDateAdded(null);
        }
        else
        {
            configurationsImpl.setDateAdded(new Date(dateAdded));
        }
        if (configType == null)
        {
            configurationsImpl.setConfigType("");
        }
        else
        {
            configurationsImpl.setConfigType(configType);
        }
        configurationsImpl.setClusterOperation(clusterOperation);
        configurationsImpl.setNodeTypeId(nodeTypeId);
        if (updatingUser == null)
        {
            configurationsImpl.setUpdatingUser("");
        }
        else
        {
            configurationsImpl.setUpdatingUser(updatingUser);
        }
        configurationsImpl.resetOriginalValues();
        return configurationsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        configId = objectInput.readLong();
        updatingHost = objectInput.readUTF();
        operationIds = objectInput.readUTF();
        confPathId = objectInput.readLong();
        configurationFile = objectInput.readUTF();
        dateAdded = objectInput.readLong();
        configType = objectInput.readUTF();
        clusterOperation = objectInput.readInt();
        nodeTypeId = objectInput.readLong();
        updatingUser = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(configId);
        if (updatingHost == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updatingHost);
        }
        if (operationIds == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationIds);
        }
        objectOutput.writeLong(confPathId);
        if (configurationFile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(configurationFile);
        }
        objectOutput.writeLong(dateAdded);
        if (configType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(configType);
        }
        objectOutput.writeInt(clusterOperation);
        objectOutput.writeLong(nodeTypeId);
        if (updatingUser == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updatingUser);
        }
    }

    public long companyId;
    public long configId;
    public String updatingHost;
    public String operationIds;
    public long confPathId;
    public String configurationFile;
    public long dateAdded;
    public String configType;
    public int clusterOperation;
    public long nodeTypeId;
    public String updatingUser;
}