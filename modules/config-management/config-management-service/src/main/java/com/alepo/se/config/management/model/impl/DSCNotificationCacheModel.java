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

import com.alepo.se.config.management.model.DSCNotification;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing DSCNotification in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class DSCNotificationCacheModel implements CacheModel<DSCNotification>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof DSCNotificationCacheModel))
        {
            return false;
        }
        DSCNotificationCacheModel dscNotificationCacheModel = (DSCNotificationCacheModel) object;
        if (recId == dscNotificationCacheModel.recId)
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
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", configurationId=");
        sb.append(configurationId);
        sb.append(", nodeId=");
        sb.append(nodeId);
        sb.append(", notifyPort=");
        sb.append(notifyPort);
        sb.append(", modifiedData=");
        sb.append(modifiedData);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public DSCNotification toEntityModel()
    {
        DSCNotificationImpl dscNotificationImpl = new DSCNotificationImpl();
        dscNotificationImpl.setCompanyId(companyId);
        dscNotificationImpl.setRecId(recId);
        dscNotificationImpl.setConfigurationId(configurationId);
        dscNotificationImpl.setNodeId(nodeId);
        if (notifyPort == null)
        {
            dscNotificationImpl.setNotifyPort("");
        }
        else
        {
            dscNotificationImpl.setNotifyPort(notifyPort);
        }
        if (modifiedData == null)
        {
            dscNotificationImpl.setModifiedData("");
        }
        else
        {
            dscNotificationImpl.setModifiedData(modifiedData);
        }
        dscNotificationImpl.resetOriginalValues();
        return dscNotificationImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        configurationId = objectInput.readLong();
        nodeId = objectInput.readLong();
        notifyPort = objectInput.readUTF();
        modifiedData = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        objectOutput.writeLong(configurationId);
        objectOutput.writeLong(nodeId);
        if (notifyPort == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(notifyPort);
        }
        if (modifiedData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(modifiedData);
        }
    }

    public long companyId;
    public long recId;
    public long configurationId;
    public long nodeId;
    public String notifyPort;
    public String modifiedData;
}