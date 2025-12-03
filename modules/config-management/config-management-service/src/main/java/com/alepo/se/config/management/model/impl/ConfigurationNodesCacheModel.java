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

import com.alepo.se.config.management.model.ConfigurationNodes;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ConfigurationNodes in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ConfigurationNodesCacheModel implements CacheModel<ConfigurationNodes>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ConfigurationNodesCacheModel))
        {
            return false;
        }
        ConfigurationNodesCacheModel configurationNodesCacheModel = (ConfigurationNodesCacheModel) object;
        if (recId == configurationNodesCacheModel.recId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, recId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", nodeId=");
        sb.append(nodeId);
        sb.append(", svnVersion=");
        sb.append(svnVersion);
        sb.append(", configId=");
        sb.append(configId);
        sb.append(", isProcessed=");
        sb.append(isProcessed);
        sb.append(", updatedDate=");
        sb.append(updatedDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ConfigurationNodes toEntityModel()
    {
        ConfigurationNodesImpl configurationNodesImpl = new ConfigurationNodesImpl();
        configurationNodesImpl.setCompanyId(companyId);
        configurationNodesImpl.setRecId(recId);
        configurationNodesImpl.setNodeId(nodeId);
        configurationNodesImpl.setSvnVersion(svnVersion);
        configurationNodesImpl.setConfigId(configId);
        configurationNodesImpl.setIsProcessed(isProcessed);
        if (updatedDate == Long.MIN_VALUE)
        {
            configurationNodesImpl.setUpdatedDate(null);
        }
        else
        {
            configurationNodesImpl.setUpdatedDate(new Date(updatedDate));
        }
        configurationNodesImpl.resetOriginalValues();
        return configurationNodesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        nodeId = objectInput.readLong();
        svnVersion = objectInput.readLong();
        configId = objectInput.readLong();
        isProcessed = objectInput.readInt();
        updatedDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        objectOutput.writeLong(nodeId);
        objectOutput.writeLong(svnVersion);
        objectOutput.writeLong(configId);
        objectOutput.writeInt(isProcessed);
        objectOutput.writeLong(updatedDate);
    }

    public long companyId;
    public long recId;
    public long nodeId;
    public long svnVersion;
    public long configId;
    public int isProcessed;
    public long updatedDate;
}