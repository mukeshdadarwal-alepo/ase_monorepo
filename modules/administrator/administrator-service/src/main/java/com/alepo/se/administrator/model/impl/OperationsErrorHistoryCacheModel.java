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

import com.alepo.se.administrator.model.OperationsErrorHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing OperationsErrorHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class OperationsErrorHistoryCacheModel implements CacheModel<OperationsErrorHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof OperationsErrorHistoryCacheModel))
        {
            return false;
        }
        OperationsErrorHistoryCacheModel operationsErrorHistoryCacheModel = (OperationsErrorHistoryCacheModel) object;
        if (eventLogIndex == operationsErrorHistoryCacheModel.eventLogIndex)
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
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", eventDate=");
        sb.append(eventDate);
        sb.append(", operationErrorMessage=");
        sb.append(operationErrorMessage);
        sb.append(", operationErrorCode=");
        sb.append(operationErrorCode);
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
    public OperationsErrorHistory toEntityModel()
    {
        OperationsErrorHistoryImpl operationsErrorHistoryImpl = new OperationsErrorHistoryImpl();
        operationsErrorHistoryImpl.setCompanyId(companyId);
        operationsErrorHistoryImpl.setEventLogIndex(eventLogIndex);
        if (userId == null)
        {
            operationsErrorHistoryImpl.setUserId("");
        }
        else
        {
            operationsErrorHistoryImpl.setUserId(userId);
        }
        operationsErrorHistoryImpl.setOperationsEventIndex(operationsEventIndex);
        if (eventDate == Long.MIN_VALUE)
        {
            operationsErrorHistoryImpl.setEventDate(null);
        }
        else
        {
            operationsErrorHistoryImpl.setEventDate(new Date(eventDate));
        }
        if (operationErrorMessage == null)
        {
            operationsErrorHistoryImpl.setOperationErrorMessage("");
        }
        else
        {
            operationsErrorHistoryImpl.setOperationErrorMessage(operationErrorMessage);
        }
        if (operationErrorCode == null)
        {
            operationsErrorHistoryImpl.setOperationErrorCode("");
        }
        else
        {
            operationsErrorHistoryImpl.setOperationErrorCode(operationErrorCode);
        }
        if (operationComment == null)
        {
            operationsErrorHistoryImpl.setOperationComment("");
        }
        else
        {
            operationsErrorHistoryImpl.setOperationComment(operationComment);
        }
        if (source == null)
        {
            operationsErrorHistoryImpl.setSource("");
        }
        else
        {
            operationsErrorHistoryImpl.setSource(source);
        }
        if (operatorID == null)
        {
            operationsErrorHistoryImpl.setOperatorID("");
        }
        else
        {
            operationsErrorHistoryImpl.setOperatorID(operatorID);
        }
        if (transactionID == null)
        {
            operationsErrorHistoryImpl.setTransactionID("");
        }
        else
        {
            operationsErrorHistoryImpl.setTransactionID(transactionID);
        }
        if (channelId == null)
        {
            operationsErrorHistoryImpl.setChannelId("");
        }
        else
        {
            operationsErrorHistoryImpl.setChannelId(channelId);
        }
        if (instanceId == null)
        {
            operationsErrorHistoryImpl.setInstanceId("");
        }
        else
        {
            operationsErrorHistoryImpl.setInstanceId(instanceId);
        }
        operationsErrorHistoryImpl.resetOriginalValues();
        return operationsErrorHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        eventLogIndex = objectInput.readLong();
        userId = objectInput.readUTF();
        operationsEventIndex = objectInput.readLong();
        eventDate = objectInput.readLong();
        operationErrorMessage = objectInput.readUTF();
        operationErrorCode = objectInput.readUTF();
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
        if (userId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userId);
        }
        objectOutput.writeLong(operationsEventIndex);
        objectOutput.writeLong(eventDate);
        if (operationErrorMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationErrorMessage);
        }
        if (operationErrorCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationErrorCode);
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
    public String userId;
    public long operationsEventIndex;
    public long eventDate;
    public String operationErrorMessage;
    public String operationErrorCode;
    public String operationComment;
    public String source;
    public String operatorID;
    public String transactionID;
    public String channelId;
    public String instanceId;
}