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

import com.alepo.se.administrator.model.ActionLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ActionLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ActionLogCacheModel implements CacheModel<ActionLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ActionLogCacheModel))
        {
            return false;
        }
        ActionLogCacheModel actionLogCacheModel = (ActionLogCacheModel) object;
        if (actionLogIndex == actionLogCacheModel.actionLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, actionLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", actionLogIndex=");
        sb.append(actionLogIndex);
        sb.append(", actionTime=");
        sb.append(actionTime);
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", operation=");
        sb.append(operation);
        sb.append(", tableName=");
        sb.append(tableName);
        sb.append(", recordId=");
        sb.append(recordId);
        sb.append(", IPAddress=");
        sb.append(IPAddress);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", actionLogData=");
        sb.append(actionLogData);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(", sourceIp=");
        sb.append(sourceIp);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ActionLog toEntityModel()
    {
        ActionLogImpl actionLogImpl = new ActionLogImpl();
        actionLogImpl.setCompanyId(companyId);
        actionLogImpl.setActionLogIndex(actionLogIndex);
        if (actionTime == Long.MIN_VALUE)
        {
            actionLogImpl.setActionTime(null);
        }
        else
        {
            actionLogImpl.setActionTime(new Date(actionTime));
        }
        if (userId == null)
        {
            actionLogImpl.setUserId("");
        }
        else
        {
            actionLogImpl.setUserId(userId);
        }
        actionLogImpl.setOperation(operation);
        if (tableName == null)
        {
            actionLogImpl.setTableName("");
        }
        else
        {
            actionLogImpl.setTableName(tableName);
        }
        if (recordId == null)
        {
            actionLogImpl.setRecordId("");
        }
        else
        {
            actionLogImpl.setRecordId(recordId);
        }
        actionLogImpl.setIPAddress(IPAddress);
        if (comments == null)
        {
            actionLogImpl.setComments("");
        }
        else
        {
            actionLogImpl.setComments(comments);
        }
        if (actionLogData == null)
        {
            actionLogImpl.setActionLogData("");
        }
        else
        {
            actionLogImpl.setActionLogData(actionLogData);
        }
        if (reason == null)
        {
            actionLogImpl.setReason("");
        }
        else
        {
            actionLogImpl.setReason(reason);
        }
        if (sourceIp == null)
        {
            actionLogImpl.setSourceIp("");
        }
        else
        {
            actionLogImpl.setSourceIp(sourceIp);
        }
        actionLogImpl.resetOriginalValues();
        return actionLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        actionLogIndex = objectInput.readLong();
        actionTime = objectInput.readLong();
        userId = objectInput.readUTF();
        operation = objectInput.readInt();
        tableName = objectInput.readUTF();
        recordId = objectInput.readUTF();
        IPAddress = objectInput.readLong();
        comments = objectInput.readUTF();
        actionLogData = objectInput.readUTF();
        reason = objectInput.readUTF();
        sourceIp = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(actionLogIndex);
        objectOutput.writeLong(actionTime);
        if (userId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userId);
        }
        objectOutput.writeInt(operation);
        if (tableName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tableName);
        }
        if (recordId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(recordId);
        }
        objectOutput.writeLong(IPAddress);
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        if (actionLogData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(actionLogData);
        }
        if (reason == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(reason);
        }
        if (sourceIp == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sourceIp);
        }
    }

    public long companyId;
    public long actionLogIndex;
    public long actionTime;
    public String userId;
    public int operation;
    public String tableName;
    public String recordId;
    public long IPAddress;
    public String comments;
    public String actionLogData;
    public String reason;
    public String sourceIp;
}