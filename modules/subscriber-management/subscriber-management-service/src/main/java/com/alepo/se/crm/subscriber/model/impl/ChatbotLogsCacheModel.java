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

import com.alepo.se.crm.subscriber.model.ChatbotLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ChatbotLogs in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ChatbotLogsCacheModel implements CacheModel<ChatbotLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ChatbotLogsCacheModel))
        {
            return false;
        }
        ChatbotLogsCacheModel chatbotLogsCacheModel = (ChatbotLogsCacheModel) object;
        if (chatbotLogIndex == chatbotLogsCacheModel.chatbotLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, chatbotLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", chatbotLogIndex=");
        sb.append(chatbotLogIndex);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", operationName=");
        sb.append(operationName);
        sb.append(", timestamp=");
        sb.append(timestamp);
        sb.append(", transactionId=");
        sb.append(transactionId);
        sb.append(", status=");
        sb.append(status);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ChatbotLogs toEntityModel()
    {
        ChatbotLogsImpl chatbotLogsImpl = new ChatbotLogsImpl();
        chatbotLogsImpl.setCompanyId(companyId);
        chatbotLogsImpl.setChatbotLogIndex(chatbotLogIndex);
        if (subscriberId == null)
        {
            chatbotLogsImpl.setSubscriberId("");
        }
        else
        {
            chatbotLogsImpl.setSubscriberId(subscriberId);
        }
        chatbotLogsImpl.setSubscriberIndex(subscriberIndex);
        if (operationName == null)
        {
            chatbotLogsImpl.setOperationName("");
        }
        else
        {
            chatbotLogsImpl.setOperationName(operationName);
        }
        if (timestamp == Long.MIN_VALUE)
        {
            chatbotLogsImpl.setTimestamp(null);
        }
        else
        {
            chatbotLogsImpl.setTimestamp(new Date(timestamp));
        }
        if (transactionId == null)
        {
            chatbotLogsImpl.setTransactionId("");
        }
        else
        {
            chatbotLogsImpl.setTransactionId(transactionId);
        }
        chatbotLogsImpl.setStatus(status);
        chatbotLogsImpl.resetOriginalValues();
        return chatbotLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        chatbotLogIndex = objectInput.readLong();
        subscriberId = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        operationName = objectInput.readUTF();
        timestamp = objectInput.readLong();
        transactionId = objectInput.readUTF();
        status = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(chatbotLogIndex);
        if (subscriberId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberId);
        }
        objectOutput.writeLong(subscriberIndex);
        if (operationName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationName);
        }
        objectOutput.writeLong(timestamp);
        if (transactionId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionId);
        }
        objectOutput.writeInt(status);
    }

    public long companyId;
    public long chatbotLogIndex;
    public String subscriberId;
    public long subscriberIndex;
    public String operationName;
    public long timestamp;
    public String transactionId;
    public int status;
}