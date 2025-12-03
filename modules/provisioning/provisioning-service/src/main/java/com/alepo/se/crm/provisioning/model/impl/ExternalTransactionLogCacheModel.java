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
package com.alepo.se.crm.provisioning.model.impl;

import com.alepo.se.crm.provisioning.model.ExternalTransactionLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ExternalTransactionLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ExternalTransactionLogCacheModel implements CacheModel<ExternalTransactionLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ExternalTransactionLogCacheModel))
        {
            return false;
        }
        ExternalTransactionLogCacheModel externalTransactionLogCacheModel = (ExternalTransactionLogCacheModel) object;
        if (transactionLogIndex == externalTransactionLogCacheModel.transactionLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, transactionLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", transactionLogIndex=");
        sb.append(transactionLogIndex);
        sb.append(", transactionTime=");
        sb.append(transactionTime);
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", transactionType=");
        sb.append(transactionType);
        sb.append(", transactionData=");
        sb.append(transactionData);
        sb.append(", externalSystem=");
        sb.append(externalSystem);
        sb.append(", transactionResult=");
        sb.append(transactionResult);
        sb.append(", responseCode=");
        sb.append(responseCode);
        sb.append(", requestType=");
        sb.append(requestType);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ExternalTransactionLog toEntityModel()
    {
        ExternalTransactionLogImpl externalTransactionLogImpl = new ExternalTransactionLogImpl();
        externalTransactionLogImpl.setCompanyId(companyId);
        externalTransactionLogImpl.setTransactionLogIndex(transactionLogIndex);
        if (transactionTime == Long.MIN_VALUE)
        {
            externalTransactionLogImpl.setTransactionTime(null);
        }
        else
        {
            externalTransactionLogImpl.setTransactionTime(new Date(transactionTime));
        }
        if (userId == null)
        {
            externalTransactionLogImpl.setUserId("");
        }
        else
        {
            externalTransactionLogImpl.setUserId(userId);
        }
        externalTransactionLogImpl.setTransactionType(transactionType);
        if (transactionData == null)
        {
            externalTransactionLogImpl.setTransactionData("");
        }
        else
        {
            externalTransactionLogImpl.setTransactionData(transactionData);
        }
        externalTransactionLogImpl.setExternalSystem(externalSystem);
        externalTransactionLogImpl.setTransactionResult(transactionResult);
        externalTransactionLogImpl.setResponseCode(responseCode);
        externalTransactionLogImpl.setRequestType(requestType);
        externalTransactionLogImpl.resetOriginalValues();
        return externalTransactionLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        transactionLogIndex = objectInput.readInt();
        transactionTime = objectInput.readLong();
        userId = objectInput.readUTF();
        transactionType = objectInput.readInt();
        transactionData = objectInput.readUTF();
        externalSystem = objectInput.readInt();
        transactionResult = objectInput.readInt();
        responseCode = objectInput.readInt();
        requestType = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeInt(transactionLogIndex);
        objectOutput.writeLong(transactionTime);
        if (userId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userId);
        }
        objectOutput.writeInt(transactionType);
        if (transactionData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionData);
        }
        objectOutput.writeInt(externalSystem);
        objectOutput.writeInt(transactionResult);
        objectOutput.writeInt(responseCode);
        objectOutput.writeInt(requestType);
    }

    public long companyId;
    public int transactionLogIndex;
    public long transactionTime;
    public String userId;
    public int transactionType;
    public String transactionData;
    public int externalSystem;
    public int transactionResult;
    public int responseCode;
    public int requestType;
}