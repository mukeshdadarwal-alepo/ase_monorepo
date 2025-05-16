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

import com.alepo.se.crm.subscriber.model.FreezeRequests;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing FreezeRequests in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class FreezeRequestsCacheModel implements CacheModel<FreezeRequests>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof FreezeRequestsCacheModel))
        {
            return false;
        }
        FreezeRequestsCacheModel freezeRequestsCacheModel = (FreezeRequestsCacheModel) object;
        if (freezeRequestIndex == freezeRequestsCacheModel.freezeRequestIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, freezeRequestIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", freezeRequestIndex=");
        sb.append(freezeRequestIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", freezeRequestDate=");
        sb.append(freezeRequestDate);
        sb.append(", startFreezeDate=");
        sb.append(startFreezeDate);
        sb.append(", endFreezeDate=");
        sb.append(endFreezeDate);
        sb.append(", unFreezeRequestDate=");
        sb.append(unFreezeRequestDate);
        sb.append(", status=");
        sb.append(status);
        sb.append(", processingFee=");
        sb.append(processingFee);
        sb.append(", operationComments=");
        sb.append(operationComments);
        sb.append(", unFreezeComments=");
        sb.append(unFreezeComments);
        sb.append(", responseCode=");
        sb.append(responseCode);
        sb.append(", responseMessage=");
        sb.append(responseMessage);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public FreezeRequests toEntityModel()
    {
        FreezeRequestsImpl freezeRequestsImpl = new FreezeRequestsImpl();
        freezeRequestsImpl.setCompanyId(companyId);
        freezeRequestsImpl.setFreezeRequestIndex(freezeRequestIndex);
        freezeRequestsImpl.setSubscriberIndex(subscriberIndex);
        if (freezeRequestDate == Long.MIN_VALUE)
        {
            freezeRequestsImpl.setFreezeRequestDate(null);
        }
        else
        {
            freezeRequestsImpl.setFreezeRequestDate(new Date(freezeRequestDate));
        }
        if (startFreezeDate == Long.MIN_VALUE)
        {
            freezeRequestsImpl.setStartFreezeDate(null);
        }
        else
        {
            freezeRequestsImpl.setStartFreezeDate(new Date(startFreezeDate));
        }
        if (endFreezeDate == Long.MIN_VALUE)
        {
            freezeRequestsImpl.setEndFreezeDate(null);
        }
        else
        {
            freezeRequestsImpl.setEndFreezeDate(new Date(endFreezeDate));
        }
        if (unFreezeRequestDate == Long.MIN_VALUE)
        {
            freezeRequestsImpl.setUnFreezeRequestDate(null);
        }
        else
        {
            freezeRequestsImpl.setUnFreezeRequestDate(new Date(unFreezeRequestDate));
        }
        freezeRequestsImpl.setStatus(status);
        freezeRequestsImpl.setProcessingFee(processingFee);
        if (operationComments == null)
        {
            freezeRequestsImpl.setOperationComments("");
        }
        else
        {
            freezeRequestsImpl.setOperationComments(operationComments);
        }
        if (unFreezeComments == null)
        {
            freezeRequestsImpl.setUnFreezeComments("");
        }
        else
        {
            freezeRequestsImpl.setUnFreezeComments(unFreezeComments);
        }
        if (responseCode == null)
        {
            freezeRequestsImpl.setResponseCode("");
        }
        else
        {
            freezeRequestsImpl.setResponseCode(responseCode);
        }
        if (responseMessage == null)
        {
            freezeRequestsImpl.setResponseMessage("");
        }
        else
        {
            freezeRequestsImpl.setResponseMessage(responseMessage);
        }
        freezeRequestsImpl.resetOriginalValues();
        return freezeRequestsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        freezeRequestIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        freezeRequestDate = objectInput.readLong();
        startFreezeDate = objectInput.readLong();
        endFreezeDate = objectInput.readLong();
        unFreezeRequestDate = objectInput.readLong();
        status = objectInput.readInt();
        processingFee = objectInput.readDouble();
        operationComments = objectInput.readUTF();
        unFreezeComments = objectInput.readUTF();
        responseCode = objectInput.readUTF();
        responseMessage = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(freezeRequestIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(freezeRequestDate);
        objectOutput.writeLong(startFreezeDate);
        objectOutput.writeLong(endFreezeDate);
        objectOutput.writeLong(unFreezeRequestDate);
        objectOutput.writeInt(status);
        objectOutput.writeDouble(processingFee);
        if (operationComments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationComments);
        }
        if (unFreezeComments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(unFreezeComments);
        }
        if (responseCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseCode);
        }
        if (responseMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseMessage);
        }
    }

    public long companyId;
    public long freezeRequestIndex;
    public long subscriberIndex;
    public long freezeRequestDate;
    public long startFreezeDate;
    public long endFreezeDate;
    public long unFreezeRequestDate;
    public int status;
    public double processingFee;
    public String operationComments;
    public String unFreezeComments;
    public String responseCode;
    public String responseMessage;
}