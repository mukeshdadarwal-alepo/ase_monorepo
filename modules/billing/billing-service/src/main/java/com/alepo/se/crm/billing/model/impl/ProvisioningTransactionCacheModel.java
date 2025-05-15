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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.ProvisioningTransaction;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ProvisioningTransaction in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningTransactionCacheModel implements CacheModel<ProvisioningTransaction>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProvisioningTransactionCacheModel))
        {
            return false;
        }
        ProvisioningTransactionCacheModel provisioningTransactionCacheModel = (ProvisioningTransactionCacheModel) object;
        if (provisioningTransactionIndex == provisioningTransactionCacheModel.provisioningTransactionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, provisioningTransactionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", provisioningTransactionIndex=");
        sb.append(provisioningTransactionIndex);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", billIndex=");
        sb.append(billIndex);
        sb.append(", operationName=");
        sb.append(operationName);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", serviceOptionName=");
        sb.append(serviceOptionName);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProvisioningTransaction toEntityModel()
    {
        ProvisioningTransactionImpl provisioningTransactionImpl = new ProvisioningTransactionImpl();
        provisioningTransactionImpl.setCompanyId(companyId);
        provisioningTransactionImpl.setProvisioningTransactionIndex(provisioningTransactionIndex);
        if (createDate == Long.MIN_VALUE)
        {
            provisioningTransactionImpl.setCreateDate(null);
        }
        else
        {
            provisioningTransactionImpl.setCreateDate(new Date(createDate));
        }
        provisioningTransactionImpl.setBillIndex(billIndex);
        if (operationName == null)
        {
            provisioningTransactionImpl.setOperationName("");
        }
        else
        {
            provisioningTransactionImpl.setOperationName(operationName);
        }
        provisioningTransactionImpl.setServiceTransactionIndex(serviceTransactionIndex);
        provisioningTransactionImpl.setSubscriberIndex(subscriberIndex);
        provisioningTransactionImpl.setServiceOptionIndex(serviceOptionIndex);
        if (serviceOptionName == null)
        {
            provisioningTransactionImpl.setServiceOptionName("");
        }
        else
        {
            provisioningTransactionImpl.setServiceOptionName(serviceOptionName);
        }
        if (serviceIndex == null)
        {
            provisioningTransactionImpl.setServiceIndex("");
        }
        else
        {
            provisioningTransactionImpl.setServiceIndex(serviceIndex);
        }
        provisioningTransactionImpl.resetOriginalValues();
        return provisioningTransactionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        provisioningTransactionIndex = objectInput.readLong();
        createDate = objectInput.readLong();
        billIndex = objectInput.readLong();
        operationName = objectInput.readUTF();
        serviceTransactionIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        serviceOptionName = objectInput.readUTF();
        serviceIndex = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(provisioningTransactionIndex);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(billIndex);
        if (operationName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationName);
        }
        objectOutput.writeLong(serviceTransactionIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(serviceOptionIndex);
        if (serviceOptionName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceOptionName);
        }
        if (serviceIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceIndex);
        }
    }

    public long companyId;
    public long provisioningTransactionIndex;
    public long createDate;
    public long billIndex;
    public String operationName;
    public long serviceTransactionIndex;
    public long subscriberIndex;
    public long serviceOptionIndex;
    public String serviceOptionName;
    public String serviceIndex;
}