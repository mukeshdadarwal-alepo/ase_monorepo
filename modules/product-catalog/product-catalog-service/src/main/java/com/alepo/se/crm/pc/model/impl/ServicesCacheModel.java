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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.Services;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing Services in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServicesCacheModel implements CacheModel<Services>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServicesCacheModel))
        {
            return false;
        }
        ServicesCacheModel servicesCacheModel = (ServicesCacheModel) object;
        if (serviceIndex == servicesCacheModel.serviceIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceName=");
        sb.append(serviceName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", serviceType=");
        sb.append(serviceType);
        sb.append(", onAddCommand=");
        sb.append(onAddCommand);
        sb.append(", onUpdateCommand=");
        sb.append(onUpdateCommand);
        sb.append(", onRemoveCommand=");
        sb.append(onRemoveCommand);
        sb.append(", subscriptionType=");
        sb.append(subscriptionType);
        sb.append(", serviceDisplayName=");
        sb.append(serviceDisplayName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Services toEntityModel()
    {
        ServicesImpl servicesImpl = new ServicesImpl();
        servicesImpl.setCompanyId(companyId);
        servicesImpl.setServiceIndex(serviceIndex);
        if (serviceName == null)
        {
            servicesImpl.setServiceName("");
        }
        else
        {
            servicesImpl.setServiceName(serviceName);
        }
        if (description == null)
        {
            servicesImpl.setDescription("");
        }
        else
        {
            servicesImpl.setDescription(description);
        }
        servicesImpl.setServiceType(serviceType);
        if (onAddCommand == null)
        {
            servicesImpl.setOnAddCommand("");
        }
        else
        {
            servicesImpl.setOnAddCommand(onAddCommand);
        }
        if (onUpdateCommand == null)
        {
            servicesImpl.setOnUpdateCommand("");
        }
        else
        {
            servicesImpl.setOnUpdateCommand(onUpdateCommand);
        }
        if (onRemoveCommand == null)
        {
            servicesImpl.setOnRemoveCommand("");
        }
        else
        {
            servicesImpl.setOnRemoveCommand(onRemoveCommand);
        }
        if (subscriptionType == null)
        {
            servicesImpl.setSubscriptionType("");
        }
        else
        {
            servicesImpl.setSubscriptionType(subscriptionType);
        }
        if (serviceDisplayName == null)
        {
            servicesImpl.setServiceDisplayName("");
        }
        else
        {
            servicesImpl.setServiceDisplayName(serviceDisplayName);
        }
        servicesImpl.resetOriginalValues();
        return servicesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceIndex = objectInput.readLong();
        serviceName = objectInput.readUTF();
        description = objectInput.readUTF();
        serviceType = objectInput.readInt();
        onAddCommand = objectInput.readUTF();
        onUpdateCommand = objectInput.readUTF();
        onRemoveCommand = objectInput.readUTF();
        subscriptionType = objectInput.readUTF();
        serviceDisplayName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceIndex);
        if (serviceName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(serviceType);
        if (onAddCommand == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(onAddCommand);
        }
        if (onUpdateCommand == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(onUpdateCommand);
        }
        if (onRemoveCommand == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(onRemoveCommand);
        }
        if (subscriptionType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriptionType);
        }
        if (serviceDisplayName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceDisplayName);
        }
    }

    public long companyId;
    public long serviceIndex;
    public String serviceName;
    public String description;
    public int serviceType;
    public String onAddCommand;
    public String onUpdateCommand;
    public String onRemoveCommand;
    public String subscriptionType;
    public String serviceDisplayName;
}