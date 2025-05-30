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
package com.alepo.se.notification.model.impl;

import com.alepo.se.notification.model.NotificationLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing NotificationLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class NotificationLogCacheModel implements CacheModel<NotificationLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof NotificationLogCacheModel))
        {
            return false;
        }
        NotificationLogCacheModel notificationLogCacheModel = (NotificationLogCacheModel) object;
        if (notificationLogId == notificationLogCacheModel.notificationLogId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, notificationLogId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", notificationLogId=");
        sb.append(notificationLogId);
        sb.append(", notificationId=");
        sb.append(notificationId);
        sb.append(", createdDate=");
        sb.append(createdDate);
        sb.append(", processDate=");
        sb.append(processDate);
        sb.append(", responseCode=");
        sb.append(responseCode);
        sb.append(", responseString=");
        sb.append(responseString);
        sb.append(", currentRetryCount=");
        sb.append(currentRetryCount);
        sb.append(", contents=");
        sb.append(contents);
        sb.append(", eventName=");
        sb.append(eventName);
        sb.append(", eventTypeIndex=");
        sb.append(eventTypeIndex);
        sb.append(", timeToLive=");
        sb.append(timeToLive);
        sb.append(", sync=");
        sb.append(sync);
        sb.append(", serializedObj=");
        sb.append(serializedObj);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public NotificationLog toEntityModel()
    {
        NotificationLogImpl notificationLogImpl = new NotificationLogImpl();
        notificationLogImpl.setCompanyId(companyId);
        notificationLogImpl.setNotificationLogId(notificationLogId);
        notificationLogImpl.setNotificationId(notificationId);
        if (createdDate == Long.MIN_VALUE)
        {
            notificationLogImpl.setCreatedDate(null);
        }
        else
        {
            notificationLogImpl.setCreatedDate(new Date(createdDate));
        }
        if (processDate == Long.MIN_VALUE)
        {
            notificationLogImpl.setProcessDate(null);
        }
        else
        {
            notificationLogImpl.setProcessDate(new Date(processDate));
        }
        notificationLogImpl.setResponseCode(responseCode);
        if (responseString == null)
        {
            notificationLogImpl.setResponseString("");
        }
        else
        {
            notificationLogImpl.setResponseString(responseString);
        }
        notificationLogImpl.setCurrentRetryCount(currentRetryCount);
        if (contents == null)
        {
            notificationLogImpl.setContents("");
        }
        else
        {
            notificationLogImpl.setContents(contents);
        }
        if (eventName == null)
        {
            notificationLogImpl.setEventName("");
        }
        else
        {
            notificationLogImpl.setEventName(eventName);
        }
        notificationLogImpl.setEventTypeIndex(eventTypeIndex);
        notificationLogImpl.setTimeToLive(timeToLive);
        notificationLogImpl.setSync(sync);
        if (serializedObj == null)
        {
            notificationLogImpl.setSerializedObj("");
        }
        else
        {
            notificationLogImpl.setSerializedObj(serializedObj);
        }
        notificationLogImpl.resetOriginalValues();
        return notificationLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        notificationLogId = objectInput.readLong();
        notificationId = objectInput.readLong();
        createdDate = objectInput.readLong();
        processDate = objectInput.readLong();
        responseCode = objectInput.readInt();
        responseString = objectInput.readUTF();
        currentRetryCount = objectInput.readInt();
        contents = objectInput.readUTF();
        eventName = objectInput.readUTF();
        eventTypeIndex = objectInput.readLong();
        timeToLive = objectInput.readLong();
        sync = objectInput.readBoolean();
        serializedObj = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(notificationLogId);
        objectOutput.writeLong(notificationId);
        objectOutput.writeLong(createdDate);
        objectOutput.writeLong(processDate);
        objectOutput.writeInt(responseCode);
        if (responseString == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseString);
        }
        objectOutput.writeInt(currentRetryCount);
        if (contents == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(contents);
        }
        if (eventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventName);
        }
        objectOutput.writeLong(eventTypeIndex);
        objectOutput.writeLong(timeToLive);
        objectOutput.writeBoolean(sync);
        if (serializedObj == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serializedObj);
        }
    }

    public long companyId;
    public long notificationLogId;
    public long notificationId;
    public long createdDate;
    public long processDate;
    public int responseCode;
    public String responseString;
    public int currentRetryCount;
    public String contents;
    public String eventName;
    public long eventTypeIndex;
    public long timeToLive;
    public boolean sync;
    public String serializedObj;
}