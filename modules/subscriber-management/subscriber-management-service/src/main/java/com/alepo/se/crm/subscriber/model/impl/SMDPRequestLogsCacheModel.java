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

import com.alepo.se.crm.subscriber.model.SMDPRequestLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SMDPRequestLogs in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SMDPRequestLogsCacheModel implements CacheModel<SMDPRequestLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SMDPRequestLogsCacheModel))
        {
            return false;
        }
        SMDPRequestLogsCacheModel smdpRequestLogsCacheModel = (SMDPRequestLogsCacheModel) object;
        if (smdpRequestLogIndex == smdpRequestLogsCacheModel.smdpRequestLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, smdpRequestLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", smdpRequestLogIndex=");
        sb.append(smdpRequestLogIndex);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", operationName=");
        sb.append(operationName);
        sb.append(", apiName=");
        sb.append(apiName);
        sb.append(", timestamp=");
        sb.append(timestamp);
        sb.append(", transactionId=");
        sb.append(transactionId);
        sb.append(", status=");
        sb.append(status);
        sb.append(", request=");
        sb.append(request);
        sb.append(", response=");
        sb.append(response);
        sb.append(", retryCount=");
        sb.append(retryCount);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SMDPRequestLogs toEntityModel()
    {
        SMDPRequestLogsImpl smdpRequestLogsImpl = new SMDPRequestLogsImpl();
        smdpRequestLogsImpl.setCompanyId(companyId);
        smdpRequestLogsImpl.setSmdpRequestLogIndex(smdpRequestLogIndex);
        if (subscriberId == null)
        {
            smdpRequestLogsImpl.setSubscriberId("");
        }
        else
        {
            smdpRequestLogsImpl.setSubscriberId(subscriberId);
        }
        smdpRequestLogsImpl.setSubscriberIndex(subscriberIndex);
        if (operationName == null)
        {
            smdpRequestLogsImpl.setOperationName("");
        }
        else
        {
            smdpRequestLogsImpl.setOperationName(operationName);
        }
        if (apiName == null)
        {
            smdpRequestLogsImpl.setApiName("");
        }
        else
        {
            smdpRequestLogsImpl.setApiName(apiName);
        }
        if (timestamp == Long.MIN_VALUE)
        {
            smdpRequestLogsImpl.setTimestamp(null);
        }
        else
        {
            smdpRequestLogsImpl.setTimestamp(new Date(timestamp));
        }
        if (transactionId == null)
        {
            smdpRequestLogsImpl.setTransactionId("");
        }
        else
        {
            smdpRequestLogsImpl.setTransactionId(transactionId);
        }
        smdpRequestLogsImpl.setStatus(status);
        if (request == null)
        {
            smdpRequestLogsImpl.setRequest("");
        }
        else
        {
            smdpRequestLogsImpl.setRequest(request);
        }
        if (response == null)
        {
            smdpRequestLogsImpl.setResponse("");
        }
        else
        {
            smdpRequestLogsImpl.setResponse(response);
        }
        smdpRequestLogsImpl.setRetryCount(retryCount);
        smdpRequestLogsImpl.resetOriginalValues();
        return smdpRequestLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        smdpRequestLogIndex = objectInput.readLong();
        subscriberId = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        operationName = objectInput.readUTF();
        apiName = objectInput.readUTF();
        timestamp = objectInput.readLong();
        transactionId = objectInput.readUTF();
        status = objectInput.readInt();
        request = objectInput.readUTF();
        response = objectInput.readUTF();
        retryCount = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(smdpRequestLogIndex);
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
        if (apiName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(apiName);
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
        if (request == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(request);
        }
        if (response == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(response);
        }
        objectOutput.writeInt(retryCount);
    }

    public long companyId;
    public long smdpRequestLogIndex;
    public String subscriberId;
    public long subscriberIndex;
    public String operationName;
    public String apiName;
    public long timestamp;
    public String transactionId;
    public int status;
    public String request;
    public String response;
    public int retryCount;
}