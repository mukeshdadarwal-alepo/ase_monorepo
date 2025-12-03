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

import com.alepo.se.config.management.model.ConfNode;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ConfNode in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ConfNodeCacheModel implements CacheModel<ConfNode>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ConfNodeCacheModel))
        {
            return false;
        }
        ConfNodeCacheModel confNodeCacheModel = (ConfNodeCacheModel) object;
        if (recId == confNodeCacheModel.recId)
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
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", nodeType=");
        sb.append(nodeType);
        sb.append(", host=");
        sb.append(host);
        sb.append(", hostAddress=");
        sb.append(hostAddress);
        sb.append(", jmxUri=");
        sb.append(jmxUri);
        sb.append(", jmxUser=");
        sb.append(jmxUser);
        sb.append(", jmxPassword=");
        sb.append(jmxPassword);
        sb.append(", isMaster=");
        sb.append(isMaster);
        sb.append(", port=");
        sb.append(port);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ConfNode toEntityModel()
    {
        ConfNodeImpl confNodeImpl = new ConfNodeImpl();
        confNodeImpl.setCompanyId(companyId);
        confNodeImpl.setRecId(recId);
        confNodeImpl.setNodeType(nodeType);
        if (host == null)
        {
            confNodeImpl.setHost("");
        }
        else
        {
            confNodeImpl.setHost(host);
        }
        if (hostAddress == null)
        {
            confNodeImpl.setHostAddress("");
        }
        else
        {
            confNodeImpl.setHostAddress(hostAddress);
        }
        if (jmxUri == null)
        {
            confNodeImpl.setJmxUri("");
        }
        else
        {
            confNodeImpl.setJmxUri(jmxUri);
        }
        if (jmxUser == null)
        {
            confNodeImpl.setJmxUser("");
        }
        else
        {
            confNodeImpl.setJmxUser(jmxUser);
        }
        if (jmxPassword == null)
        {
            confNodeImpl.setJmxPassword("");
        }
        else
        {
            confNodeImpl.setJmxPassword(jmxPassword);
        }
        confNodeImpl.setIsMaster(isMaster);
        confNodeImpl.setPort(port);
        confNodeImpl.resetOriginalValues();
        return confNodeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        nodeType = objectInput.readLong();
        host = objectInput.readUTF();
        hostAddress = objectInput.readUTF();
        jmxUri = objectInput.readUTF();
        jmxUser = objectInput.readUTF();
        jmxPassword = objectInput.readUTF();
        isMaster = objectInput.readInt();
        port = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        objectOutput.writeLong(nodeType);
        if (host == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(host);
        }
        if (hostAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hostAddress);
        }
        if (jmxUri == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(jmxUri);
        }
        if (jmxUser == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(jmxUser);
        }
        if (jmxPassword == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(jmxPassword);
        }
        objectOutput.writeInt(isMaster);
        objectOutput.writeInt(port);
    }

    public long companyId;
    public long recId;
    public long nodeType;
    public String host;
    public String hostAddress;
    public String jmxUri;
    public String jmxUser;
    public String jmxPassword;
    public int isMaster;
    public int port;
}