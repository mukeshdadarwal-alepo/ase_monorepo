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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing DunningNotificationLogs in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class DunningNotificationLogsCacheModel implements CacheModel<DunningNotificationLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof DunningNotificationLogsCacheModel))
        {
            return false;
        }
        DunningNotificationLogsCacheModel dunningNotificationLogsCacheModel = (DunningNotificationLogsCacheModel) object;
        if (notificationLogIndex == dunningNotificationLogsCacheModel.notificationLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, notificationLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", notificationLogIndex=");
        sb.append(notificationLogIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", hotLineStatus=");
        sb.append(hotLineStatus);
        sb.append(", timeStamp=");
        sb.append(timeStamp);
        sb.append(", isAcknowledged=");
        sb.append(isAcknowledged);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public DunningNotificationLogs toEntityModel()
    {
        DunningNotificationLogsImpl dunningNotificationLogsImpl = new DunningNotificationLogsImpl();
        dunningNotificationLogsImpl.setCompanyId(companyId);
        dunningNotificationLogsImpl.setNotificationLogIndex(notificationLogIndex);
        dunningNotificationLogsImpl.setUserIndex(userIndex);
        dunningNotificationLogsImpl.setHotLineStatus(hotLineStatus);
        if (timeStamp == Long.MIN_VALUE)
        {
            dunningNotificationLogsImpl.setTimeStamp(null);
        }
        else
        {
            dunningNotificationLogsImpl.setTimeStamp(new Date(timeStamp));
        }
        dunningNotificationLogsImpl.setIsAcknowledged(isAcknowledged);
        dunningNotificationLogsImpl.resetOriginalValues();
        return dunningNotificationLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        notificationLogIndex = objectInput.readLong();
        userIndex = objectInput.readInt();
        hotLineStatus = objectInput.readInt();
        timeStamp = objectInput.readLong();
        isAcknowledged = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(notificationLogIndex);
        objectOutput.writeInt(userIndex);
        objectOutput.writeInt(hotLineStatus);
        objectOutput.writeLong(timeStamp);
        objectOutput.writeInt(isAcknowledged);
    }

    public long companyId;
    public long notificationLogIndex;
    public int userIndex;
    public int hotLineStatus;
    public long timeStamp;
    public int isAcknowledged;
}