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

import com.alepo.se.notification.model.NotificationObj;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing NotificationObj in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class NotificationObjCacheModel implements CacheModel<NotificationObj>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof NotificationObjCacheModel))
        {
            return false;
        }
        NotificationObjCacheModel notificationObjCacheModel = (NotificationObjCacheModel) object;
        if (notificationId == notificationObjCacheModel.notificationId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, notificationId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", notificationId=");
        sb.append(notificationId);
        sb.append(", contents=");
        sb.append(contents);
        sb.append(", createdDate=");
        sb.append(createdDate);
        sb.append(", lastProcessDate=");
        sb.append(lastProcessDate);
        sb.append(", responseCode=");
        sb.append(responseCode);
        sb.append(", responseString=");
        sb.append(responseString);
        sb.append(", retryCount=");
        sb.append(retryCount);
        sb.append(", timetolive=");
        sb.append(timetolive);
        sb.append(", sync=");
        sb.append(sync);
        sb.append(", eventName=");
        sb.append(eventName);
        sb.append(", eventTypeIndex=");
        sb.append(eventTypeIndex);
        sb.append(", serializedObj=");
        sb.append(serializedObj);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public NotificationObj toEntityModel()
    {
        NotificationObjImpl notificationObjImpl = new NotificationObjImpl();
        notificationObjImpl.setCompanyId(companyId);
        notificationObjImpl.setNotificationId(notificationId);
        if (contents == null)
        {
            notificationObjImpl.setContents("");
        }
        else
        {
            notificationObjImpl.setContents(contents);
        }
        if (createdDate == Long.MIN_VALUE)
        {
            notificationObjImpl.setCreatedDate(null);
        }
        else
        {
            notificationObjImpl.setCreatedDate(new Date(createdDate));
        }
        if (lastProcessDate == Long.MIN_VALUE)
        {
            notificationObjImpl.setLastProcessDate(null);
        }
        else
        {
            notificationObjImpl.setLastProcessDate(new Date(lastProcessDate));
        }
        notificationObjImpl.setResponseCode(responseCode);
        if (responseString == null)
        {
            notificationObjImpl.setResponseString("");
        }
        else
        {
            notificationObjImpl.setResponseString(responseString);
        }
        notificationObjImpl.setRetryCount(retryCount);
        notificationObjImpl.setTimetolive(timetolive);
        notificationObjImpl.setSync(sync);
        if (eventName == null)
        {
            notificationObjImpl.setEventName("");
        }
        else
        {
            notificationObjImpl.setEventName(eventName);
        }
        notificationObjImpl.setEventTypeIndex(eventTypeIndex);
        if (serializedObj == null)
        {
            notificationObjImpl.setSerializedObj("");
        }
        else
        {
            notificationObjImpl.setSerializedObj(serializedObj);
        }
        notificationObjImpl.resetOriginalValues();
        return notificationObjImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        notificationId = objectInput.readLong();
        contents = objectInput.readUTF();
        createdDate = objectInput.readLong();
        lastProcessDate = objectInput.readLong();
        responseCode = objectInput.readInt();
        responseString = objectInput.readUTF();
        retryCount = objectInput.readInt();
        timetolive = objectInput.readLong();
        sync = objectInput.readBoolean();
        eventName = objectInput.readUTF();
        eventTypeIndex = objectInput.readLong();
        serializedObj = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(notificationId);
        if (contents == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(contents);
        }
        objectOutput.writeLong(createdDate);
        objectOutput.writeLong(lastProcessDate);
        objectOutput.writeInt(responseCode);
        if (responseString == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseString);
        }
        objectOutput.writeInt(retryCount);
        objectOutput.writeLong(timetolive);
        objectOutput.writeBoolean(sync);
        if (eventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventName);
        }
        objectOutput.writeLong(eventTypeIndex);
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
    public long notificationId;
    public String contents;
    public long createdDate;
    public long lastProcessDate;
    public int responseCode;
    public String responseString;
    public int retryCount;
    public long timetolive;
    public boolean sync;
    public String eventName;
    public long eventTypeIndex;
    public String serializedObj;
}