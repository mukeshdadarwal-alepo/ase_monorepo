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

import com.alepo.se.crm.pc.model.ServiceParameters;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ServiceParameters in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceParametersCacheModel implements CacheModel<ServiceParameters>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceParametersCacheModel))
        {
            return false;
        }
        ServiceParametersCacheModel serviceParametersCacheModel = (ServiceParametersCacheModel) object;
        if (serviceParameterIndex == serviceParametersCacheModel.serviceParameterIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceParameterIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(45);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceParameterIndex=");
        sb.append(serviceParameterIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", parameterName=");
        sb.append(parameterName);
        sb.append(", accessMode=");
        sb.append(accessMode);
        sb.append(", value=");
        sb.append(value);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", actionLink=");
        sb.append(actionLink);
        sb.append(", subscriptionColumn=");
        sb.append(subscriptionColumn);
        sb.append(", serviceTransactionColumn=");
        sb.append(serviceTransactionColumn);
        sb.append(", valueInputControl=");
        sb.append(valueInputControl);
        sb.append(", mapstoUsersColumn=");
        sb.append(mapstoUsersColumn);
        sb.append(", displayOrder=");
        sb.append(displayOrder);
        sb.append(", displayType=");
        sb.append(displayType);
        sb.append(", validation=");
        sb.append(validation);
        sb.append(", externalProcessor=");
        sb.append(externalProcessor);
        sb.append(", storeValueIn=");
        sb.append(storeValueIn);
        sb.append(", regex=");
        sb.append(regex);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", packageName=");
        sb.append(packageName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceParameters toEntityModel()
    {
        ServiceParametersImpl serviceParametersImpl = new ServiceParametersImpl();
        serviceParametersImpl.setCompanyId(companyId);
        serviceParametersImpl.setServiceParameterIndex(serviceParameterIndex);
        serviceParametersImpl.setServiceIndex(serviceIndex);
        serviceParametersImpl.setServiceOptionIndex(serviceOptionIndex);
        serviceParametersImpl.setEventType(eventType);
        if (parameterName == null)
        {
            serviceParametersImpl.setParameterName("");
        }
        else
        {
            serviceParametersImpl.setParameterName(parameterName);
        }
        if (accessMode == null)
        {
            serviceParametersImpl.setAccessMode("");
        }
        else
        {
            serviceParametersImpl.setAccessMode(accessMode);
        }
        if (value == null)
        {
            serviceParametersImpl.setValue("");
        }
        else
        {
            serviceParametersImpl.setValue(value);
        }
        serviceParametersImpl.setInventoryTypeIndex(inventoryTypeIndex);
        if (actionLink == null)
        {
            serviceParametersImpl.setActionLink("");
        }
        else
        {
            serviceParametersImpl.setActionLink(actionLink);
        }
        if (subscriptionColumn == null)
        {
            serviceParametersImpl.setSubscriptionColumn("");
        }
        else
        {
            serviceParametersImpl.setSubscriptionColumn(subscriptionColumn);
        }
        if (serviceTransactionColumn == null)
        {
            serviceParametersImpl.setServiceTransactionColumn("");
        }
        else
        {
            serviceParametersImpl.setServiceTransactionColumn(serviceTransactionColumn);
        }
        serviceParametersImpl.setValueInputControl(valueInputControl);
        if (mapstoUsersColumn == null)
        {
            serviceParametersImpl.setMapstoUsersColumn("");
        }
        else
        {
            serviceParametersImpl.setMapstoUsersColumn(mapstoUsersColumn);
        }
        serviceParametersImpl.setDisplayOrder(displayOrder);
        serviceParametersImpl.setDisplayType(displayType);
        if (validation == null)
        {
            serviceParametersImpl.setValidation("");
        }
        else
        {
            serviceParametersImpl.setValidation(validation);
        }
        if (externalProcessor == null)
        {
            serviceParametersImpl.setExternalProcessor("");
        }
        else
        {
            serviceParametersImpl.setExternalProcessor(externalProcessor);
        }
        if (storeValueIn == null)
        {
            serviceParametersImpl.setStoreValueIn("");
        }
        else
        {
            serviceParametersImpl.setStoreValueIn(storeValueIn);
        }
        if (regex == null)
        {
            serviceParametersImpl.setRegex("");
        }
        else
        {
            serviceParametersImpl.setRegex(regex);
        }
        serviceParametersImpl.setServiceIdentifier(serviceIdentifier);
        if (packageName == null)
        {
            serviceParametersImpl.setPackageName("");
        }
        else
        {
            serviceParametersImpl.setPackageName(packageName);
        }
        serviceParametersImpl.resetOriginalValues();
        return serviceParametersImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceParameterIndex = objectInput.readLong();
        serviceIndex = objectInput.readInt();
        serviceOptionIndex = objectInput.readInt();
        eventType = objectInput.readInt();
        parameterName = objectInput.readUTF();
        accessMode = objectInput.readUTF();
        value = objectInput.readUTF();
        inventoryTypeIndex = objectInput.readInt();
        actionLink = objectInput.readUTF();
        subscriptionColumn = objectInput.readUTF();
        serviceTransactionColumn = objectInput.readUTF();
        valueInputControl = objectInput.readInt();
        mapstoUsersColumn = objectInput.readUTF();
        displayOrder = objectInput.readInt();
        displayType = objectInput.readInt();
        validation = objectInput.readUTF();
        externalProcessor = objectInput.readUTF();
        storeValueIn = objectInput.readUTF();
        regex = objectInput.readUTF();
        serviceIdentifier = objectInput.readBoolean();
        packageName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceParameterIndex);
        objectOutput.writeInt(serviceIndex);
        objectOutput.writeInt(serviceOptionIndex);
        objectOutput.writeInt(eventType);
        if (parameterName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(parameterName);
        }
        if (accessMode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(accessMode);
        }
        if (value == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(value);
        }
        objectOutput.writeInt(inventoryTypeIndex);
        if (actionLink == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(actionLink);
        }
        if (subscriptionColumn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriptionColumn);
        }
        if (serviceTransactionColumn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceTransactionColumn);
        }
        objectOutput.writeInt(valueInputControl);
        if (mapstoUsersColumn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(mapstoUsersColumn);
        }
        objectOutput.writeInt(displayOrder);
        objectOutput.writeInt(displayType);
        if (validation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(validation);
        }
        if (externalProcessor == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(externalProcessor);
        }
        if (storeValueIn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(storeValueIn);
        }
        if (regex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(regex);
        }
        objectOutput.writeBoolean(serviceIdentifier);
        if (packageName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(packageName);
        }
    }

    public long companyId;
    public long serviceParameterIndex;
    public int serviceIndex;
    public int serviceOptionIndex;
    public int eventType;
    public String parameterName;
    public String accessMode;
    public String value;
    public int inventoryTypeIndex;
    public String actionLink;
    public String subscriptionColumn;
    public String serviceTransactionColumn;
    public int valueInputControl;
    public String mapstoUsersColumn;
    public int displayOrder;
    public int displayType;
    public String validation;
    public String externalProcessor;
    public String storeValueIn;
    public String regex;
    public boolean serviceIdentifier;
    public String packageName;
}