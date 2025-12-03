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

import com.alepo.se.config.management.model.TraceConfigurations;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TraceConfigurations in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TraceConfigurationsCacheModel implements CacheModel<TraceConfigurations>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TraceConfigurationsCacheModel))
        {
            return false;
        }
        TraceConfigurationsCacheModel traceConfigurationsCacheModel = (TraceConfigurationsCacheModel) object;
        if (recId == traceConfigurationsCacheModel.recId)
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
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", attributeName=");
        sb.append(attributeName);
        sb.append(", attributeValue=");
        sb.append(attributeValue);
        sb.append(", fileName=");
        sb.append(fileName);
        sb.append(", isGlobal=");
        sb.append(isGlobal);
        sb.append(", nodeType=");
        sb.append(nodeType);
        sb.append(", hostAddress=");
        sb.append(hostAddress);
        sb.append(", TraceFlag=");
        sb.append(TraceFlag);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TraceConfigurations toEntityModel()
    {
        TraceConfigurationsImpl traceConfigurationsImpl = new TraceConfigurationsImpl();
        traceConfigurationsImpl.setCompanyId(companyId);
        traceConfigurationsImpl.setRecId(recId);
        if (attributeName == null)
        {
            traceConfigurationsImpl.setAttributeName("");
        }
        else
        {
            traceConfigurationsImpl.setAttributeName(attributeName);
        }
        if (attributeValue == null)
        {
            traceConfigurationsImpl.setAttributeValue("");
        }
        else
        {
            traceConfigurationsImpl.setAttributeValue(attributeValue);
        }
        if (fileName == null)
        {
            traceConfigurationsImpl.setFileName("");
        }
        else
        {
            traceConfigurationsImpl.setFileName(fileName);
        }
        traceConfigurationsImpl.setIsGlobal(isGlobal);
        traceConfigurationsImpl.setNodeType(nodeType);
        if (hostAddress == null)
        {
            traceConfigurationsImpl.setHostAddress("");
        }
        else
        {
            traceConfigurationsImpl.setHostAddress(hostAddress);
        }
        traceConfigurationsImpl.setTraceFlag(TraceFlag);
        traceConfigurationsImpl.resetOriginalValues();
        return traceConfigurationsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        attributeName = objectInput.readUTF();
        attributeValue = objectInput.readUTF();
        fileName = objectInput.readUTF();
        isGlobal = objectInput.readInt();
        nodeType = objectInput.readLong();
        hostAddress = objectInput.readUTF();
        TraceFlag = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        if (attributeName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(attributeName);
        }
        if (attributeValue == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(attributeValue);
        }
        if (fileName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fileName);
        }
        objectOutput.writeInt(isGlobal);
        objectOutput.writeLong(nodeType);
        if (hostAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hostAddress);
        }
        objectOutput.writeBoolean(TraceFlag);
    }

    public long companyId;
    public long recId;
    public String attributeName;
    public String attributeValue;
    public String fileName;
    public int isGlobal;
    public long nodeType;
    public String hostAddress;
    public boolean TraceFlag;
}