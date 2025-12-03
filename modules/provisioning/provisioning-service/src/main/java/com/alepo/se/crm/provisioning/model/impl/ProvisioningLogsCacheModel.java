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

import com.alepo.se.crm.provisioning.model.ProvisioningLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ProvisioningLogs in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningLogsCacheModel implements CacheModel<ProvisioningLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProvisioningLogsCacheModel))
        {
            return false;
        }
        ProvisioningLogsCacheModel provisioningLogsCacheModel = (ProvisioningLogsCacheModel) object;
        if (provisioningLogIndex == provisioningLogsCacheModel.provisioningLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, provisioningLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(33);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", provisioningLogIndex=");
        sb.append(provisioningLogIndex);
        sb.append(", provisioningLogIdentifier=");
        sb.append(provisioningLogIdentifier);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", command=");
        sb.append(command);
        sb.append(", errorCode=");
        sb.append(errorCode);
        sb.append(", errorMessage=");
        sb.append(errorMessage);
        sb.append(", retryCount=");
        sb.append(retryCount);
        sb.append(", dateOfProvisioning=");
        sb.append(dateOfProvisioning);
        sb.append(", lastProvisionedDate=");
        sb.append(lastProvisionedDate);
        sb.append(", commandName=");
        sb.append(commandName);
        sb.append(", provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", provisioningTransactionId=");
        sb.append(provisioningTransactionId);
        sb.append(", operationName=");
        sb.append(operationName);
        sb.append(", jobName=");
        sb.append(jobName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProvisioningLogs toEntityModel()
    {
        ProvisioningLogsImpl provisioningLogsImpl = new ProvisioningLogsImpl();
        provisioningLogsImpl.setCompanyId(companyId);
        provisioningLogsImpl.setProvisioningLogIndex(provisioningLogIndex);
        if (provisioningLogIdentifier == null)
        {
            provisioningLogsImpl.setProvisioningLogIdentifier("");
        }
        else
        {
            provisioningLogsImpl.setProvisioningLogIdentifier(provisioningLogIdentifier);
        }
        provisioningLogsImpl.setUserIndex(userIndex);
        if (command == null)
        {
            provisioningLogsImpl.setCommand("");
        }
        else
        {
            provisioningLogsImpl.setCommand(command);
        }
        provisioningLogsImpl.setErrorCode(errorCode);
        if (errorMessage == null)
        {
            provisioningLogsImpl.setErrorMessage("");
        }
        else
        {
            provisioningLogsImpl.setErrorMessage(errorMessage);
        }
        provisioningLogsImpl.setRetryCount(retryCount);
        if (dateOfProvisioning == Long.MIN_VALUE)
        {
            provisioningLogsImpl.setDateOfProvisioning(null);
        }
        else
        {
            provisioningLogsImpl.setDateOfProvisioning(new Date(dateOfProvisioning));
        }
        if (lastProvisionedDate == Long.MIN_VALUE)
        {
            provisioningLogsImpl.setLastProvisionedDate(null);
        }
        else
        {
            provisioningLogsImpl.setLastProvisionedDate(new Date(lastProvisionedDate));
        }
        if (commandName == null)
        {
            provisioningLogsImpl.setCommandName("");
        }
        else
        {
            provisioningLogsImpl.setCommandName(commandName);
        }
        provisioningLogsImpl.setProvisioningTargetIndex(provisioningTargetIndex);
        provisioningLogsImpl.setServiceTransactionIndex(serviceTransactionIndex);
        if (provisioningTransactionId == null)
        {
            provisioningLogsImpl.setProvisioningTransactionId("");
        }
        else
        {
            provisioningLogsImpl.setProvisioningTransactionId(provisioningTransactionId);
        }
        if (operationName == null)
        {
            provisioningLogsImpl.setOperationName("");
        }
        else
        {
            provisioningLogsImpl.setOperationName(operationName);
        }
        if (jobName == null)
        {
            provisioningLogsImpl.setJobName("");
        }
        else
        {
            provisioningLogsImpl.setJobName(jobName);
        }
        provisioningLogsImpl.resetOriginalValues();
        return provisioningLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        provisioningLogIndex = objectInput.readLong();
        provisioningLogIdentifier = objectInput.readUTF();
        userIndex = objectInput.readLong();
        command = objectInput.readUTF();
        errorCode = objectInput.readInt();
        errorMessage = objectInput.readUTF();
        retryCount = objectInput.readInt();
        dateOfProvisioning = objectInput.readLong();
        lastProvisionedDate = objectInput.readLong();
        commandName = objectInput.readUTF();
        provisioningTargetIndex = objectInput.readLong();
        serviceTransactionIndex = objectInput.readLong();
        provisioningTransactionId = objectInput.readUTF();
        operationName = objectInput.readUTF();
        jobName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(provisioningLogIndex);
        if (provisioningLogIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(provisioningLogIdentifier);
        }
        objectOutput.writeLong(userIndex);
        if (command == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(command);
        }
        objectOutput.writeInt(errorCode);
        if (errorMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(errorMessage);
        }
        objectOutput.writeInt(retryCount);
        objectOutput.writeLong(dateOfProvisioning);
        objectOutput.writeLong(lastProvisionedDate);
        if (commandName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(commandName);
        }
        objectOutput.writeLong(provisioningTargetIndex);
        objectOutput.writeLong(serviceTransactionIndex);
        if (provisioningTransactionId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(provisioningTransactionId);
        }
        if (operationName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationName);
        }
        if (jobName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(jobName);
        }
    }

    public long companyId;
    public long provisioningLogIndex;
    public String provisioningLogIdentifier;
    public long userIndex;
    public String command;
    public int errorCode;
    public String errorMessage;
    public int retryCount;
    public long dateOfProvisioning;
    public long lastProvisionedDate;
    public String commandName;
    public long provisioningTargetIndex;
    public long serviceTransactionIndex;
    public String provisioningTransactionId;
    public String operationName;
    public String jobName;
}