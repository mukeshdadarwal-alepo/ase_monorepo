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

import com.alepo.se.administrator.model.OperationsHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing OperationsHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class OperationsHistoryCacheModel implements CacheModel<OperationsHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof OperationsHistoryCacheModel))
        {
            return false;
        }
        OperationsHistoryCacheModel operationsHistoryCacheModel = (OperationsHistoryCacheModel) object;
        if (eventLogIndex == operationsHistoryCacheModel.eventLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, eventLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", eventLogIndex=");
        sb.append(eventLogIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", sourceIp=");
        sb.append(sourceIp);
        sb.append(", eventDate=");
        sb.append(eventDate);
        sb.append(", updateSummary=");
        sb.append(updateSummary);
        sb.append(", operationComment=");
        sb.append(operationComment);
        sb.append(", source=");
        sb.append(source);
        sb.append(", operatorID=");
        sb.append(operatorID);
        sb.append(", transactionID=");
        sb.append(transactionID);
        sb.append(", channelId=");
        sb.append(channelId);
        sb.append(", instanceId=");
        sb.append(instanceId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public OperationsHistory toEntityModel()
    {
        OperationsHistoryImpl operationsHistoryImpl = new OperationsHistoryImpl();
        operationsHistoryImpl.setCompanyId(companyId);
        operationsHistoryImpl.setEventLogIndex(eventLogIndex);
        operationsHistoryImpl.setUserIndex(userIndex);
        operationsHistoryImpl.setOperationsEventIndex(operationsEventIndex);
        operationsHistoryImpl.setSourceIp(sourceIp);
        if (eventDate == Long.MIN_VALUE)
        {
            operationsHistoryImpl.setEventDate(null);
        }
        else
        {
            operationsHistoryImpl.setEventDate(new Date(eventDate));
        }
        if (updateSummary == null)
        {
            operationsHistoryImpl.setUpdateSummary("");
        }
        else
        {
            operationsHistoryImpl.setUpdateSummary(updateSummary);
        }
        if (operationComment == null)
        {
            operationsHistoryImpl.setOperationComment("");
        }
        else
        {
            operationsHistoryImpl.setOperationComment(operationComment);
        }
        if (source == null)
        {
            operationsHistoryImpl.setSource("");
        }
        else
        {
            operationsHistoryImpl.setSource(source);
        }
        if (operatorID == null)
        {
            operationsHistoryImpl.setOperatorID("");
        }
        else
        {
            operationsHistoryImpl.setOperatorID(operatorID);
        }
        if (transactionID == null)
        {
            operationsHistoryImpl.setTransactionID("");
        }
        else
        {
            operationsHistoryImpl.setTransactionID(transactionID);
        }
        if (channelId == null)
        {
            operationsHistoryImpl.setChannelId("");
        }
        else
        {
            operationsHistoryImpl.setChannelId(channelId);
        }
        if (instanceId == null)
        {
            operationsHistoryImpl.setInstanceId("");
        }
        else
        {
            operationsHistoryImpl.setInstanceId(instanceId);
        }
        operationsHistoryImpl.resetOriginalValues();
        return operationsHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        eventLogIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
        operationsEventIndex = objectInput.readLong();
        sourceIp = objectInput.readLong();
        eventDate = objectInput.readLong();
        updateSummary = objectInput.readUTF();
        operationComment = objectInput.readUTF();
        source = objectInput.readUTF();
        operatorID = objectInput.readUTF();
        transactionID = objectInput.readUTF();
        channelId = objectInput.readUTF();
        instanceId = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(eventLogIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(operationsEventIndex);
        objectOutput.writeLong(sourceIp);
        objectOutput.writeLong(eventDate);
        if (updateSummary == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updateSummary);
        }
        if (operationComment == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationComment);
        }
        if (source == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(source);
        }
        if (operatorID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operatorID);
        }
        if (transactionID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionID);
        }
        if (channelId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(channelId);
        }
        if (instanceId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(instanceId);
        }
    }

    public long companyId;
    public long eventLogIndex;
    public long userIndex;
    public long operationsEventIndex;
    public long sourceIp;
    public long eventDate;
    public String updateSummary;
    public String operationComment;
    public String source;
    public String operatorID;
    public String transactionID;
    public String channelId;
    public String instanceId;
}