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

import com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ProvisioningRetryLogs in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningRetryLogsCacheModel implements CacheModel<ProvisioningRetryLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProvisioningRetryLogsCacheModel))
        {
            return false;
        }
        ProvisioningRetryLogsCacheModel provisioningRetryLogsCacheModel = (ProvisioningRetryLogsCacheModel) object;
        if (provisioningRetryLogIndex == provisioningRetryLogsCacheModel.provisioningRetryLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, provisioningRetryLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", provisioningRetryLogIndex=");
        sb.append(provisioningRetryLogIndex);
        sb.append(", provisioningLogIndex=");
        sb.append(provisioningLogIndex);
        sb.append(", command=");
        sb.append(command);
        sb.append(", dateOfProvisioning=");
        sb.append(dateOfProvisioning);
        sb.append(", retriedByUser=");
        sb.append(retriedByUser);
        sb.append(", errorMessage=");
        sb.append(errorMessage);
        sb.append(", errorCode=");
        sb.append(errorCode);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProvisioningRetryLogs toEntityModel()
    {
        ProvisioningRetryLogsImpl provisioningRetryLogsImpl = new ProvisioningRetryLogsImpl();
        provisioningRetryLogsImpl.setCompanyId(companyId);
        provisioningRetryLogsImpl.setProvisioningRetryLogIndex(provisioningRetryLogIndex);
        provisioningRetryLogsImpl.setProvisioningLogIndex(provisioningLogIndex);
        if (command == null)
        {
            provisioningRetryLogsImpl.setCommand("");
        }
        else
        {
            provisioningRetryLogsImpl.setCommand(command);
        }
        if (dateOfProvisioning == Long.MIN_VALUE)
        {
            provisioningRetryLogsImpl.setDateOfProvisioning(null);
        }
        else
        {
            provisioningRetryLogsImpl.setDateOfProvisioning(new Date(dateOfProvisioning));
        }
        provisioningRetryLogsImpl.setRetriedByUser(retriedByUser);
        if (errorMessage == null)
        {
            provisioningRetryLogsImpl.setErrorMessage("");
        }
        else
        {
            provisioningRetryLogsImpl.setErrorMessage(errorMessage);
        }
        if (errorCode == null)
        {
            provisioningRetryLogsImpl.setErrorCode("");
        }
        else
        {
            provisioningRetryLogsImpl.setErrorCode(errorCode);
        }
        provisioningRetryLogsImpl.resetOriginalValues();
        return provisioningRetryLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        provisioningRetryLogIndex = objectInput.readLong();
        provisioningLogIndex = objectInput.readLong();
        command = objectInput.readUTF();
        dateOfProvisioning = objectInput.readLong();
        retriedByUser = objectInput.readLong();
        errorMessage = objectInput.readUTF();
        errorCode = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(provisioningRetryLogIndex);
        objectOutput.writeLong(provisioningLogIndex);
        if (command == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(command);
        }
        objectOutput.writeLong(dateOfProvisioning);
        objectOutput.writeLong(retriedByUser);
        if (errorMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(errorMessage);
        }
        if (errorCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(errorCode);
        }
    }

    public long companyId;
    public long provisioningRetryLogIndex;
    public long provisioningLogIndex;
    public String command;
    public long dateOfProvisioning;
    public long retriedByUser;
    public String errorMessage;
    public String errorCode;
}