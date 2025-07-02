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

import com.alepo.se.crm.provisioning.model.ProvisioningTargets;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ProvisioningTargets in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningTargetsCacheModel implements CacheModel<ProvisioningTargets>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProvisioningTargetsCacheModel))
        {
            return false;
        }
        ProvisioningTargetsCacheModel provisioningTargetsCacheModel = (ProvisioningTargetsCacheModel) object;
        if (provisioningTargetIndex == provisioningTargetsCacheModel.provisioningTargetIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, provisioningTargetIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", provisioningTargetName=");
        sb.append(provisioningTargetName);
        sb.append(", provisioningTargetLabel=");
        sb.append(provisioningTargetLabel);
        sb.append(", targetDescription=");
        sb.append(targetDescription);
        sb.append(", executionOrder=");
        sb.append(executionOrder);
        sb.append(", webServiceEndPoint=");
        sb.append(webServiceEndPoint);
        sb.append(", webServiceEndPointUser=");
        sb.append(webServiceEndPointUser);
        sb.append(", encryptedWebServiceEndPointPassword=");
        sb.append(encryptedWebServiceEndPointPassword);
        sb.append(", passwordEncryptionMethod=");
        sb.append(passwordEncryptionMethod);
        sb.append(", basicAuth=");
        sb.append(basicAuth);
        sb.append(", async=");
        sb.append(async);
        sb.append(", active=");
        sb.append(active);
        sb.append(", dateFormat=");
        sb.append(dateFormat);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProvisioningTargets toEntityModel()
    {
        ProvisioningTargetsImpl provisioningTargetsImpl = new ProvisioningTargetsImpl();
        provisioningTargetsImpl.setCompanyId(companyId);
        provisioningTargetsImpl.setProvisioningTargetIndex(provisioningTargetIndex);
        if (provisioningTargetName == null)
        {
            provisioningTargetsImpl.setProvisioningTargetName("");
        }
        else
        {
            provisioningTargetsImpl.setProvisioningTargetName(provisioningTargetName);
        }
        if (provisioningTargetLabel == null)
        {
            provisioningTargetsImpl.setProvisioningTargetLabel("");
        }
        else
        {
            provisioningTargetsImpl.setProvisioningTargetLabel(provisioningTargetLabel);
        }
        if (targetDescription == null)
        {
            provisioningTargetsImpl.setTargetDescription("");
        }
        else
        {
            provisioningTargetsImpl.setTargetDescription(targetDescription);
        }
        provisioningTargetsImpl.setExecutionOrder(executionOrder);
        if (webServiceEndPoint == null)
        {
            provisioningTargetsImpl.setWebServiceEndPoint("");
        }
        else
        {
            provisioningTargetsImpl.setWebServiceEndPoint(webServiceEndPoint);
        }
        if (webServiceEndPointUser == null)
        {
            provisioningTargetsImpl.setWebServiceEndPointUser("");
        }
        else
        {
            provisioningTargetsImpl.setWebServiceEndPointUser(webServiceEndPointUser);
        }
        if (encryptedWebServiceEndPointPassword == null)
        {
            provisioningTargetsImpl.setEncryptedWebServiceEndPointPassword("");
        }
        else
        {
            provisioningTargetsImpl.setEncryptedWebServiceEndPointPassword(encryptedWebServiceEndPointPassword);
        }
        provisioningTargetsImpl.setPasswordEncryptionMethod(passwordEncryptionMethod);
        provisioningTargetsImpl.setBasicAuth(basicAuth);
        provisioningTargetsImpl.setAsync(async);
        provisioningTargetsImpl.setActive(active);
        if (dateFormat == null)
        {
            provisioningTargetsImpl.setDateFormat("");
        }
        else
        {
            provisioningTargetsImpl.setDateFormat(dateFormat);
        }
        provisioningTargetsImpl.resetOriginalValues();
        return provisioningTargetsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        provisioningTargetIndex = objectInput.readLong();
        provisioningTargetName = objectInput.readUTF();
        provisioningTargetLabel = objectInput.readUTF();
        targetDescription = objectInput.readUTF();
        executionOrder = objectInput.readInt();
        webServiceEndPoint = objectInput.readUTF();
        webServiceEndPointUser = objectInput.readUTF();
        encryptedWebServiceEndPointPassword = objectInput.readUTF();
        passwordEncryptionMethod = objectInput.readInt();
        basicAuth = objectInput.readBoolean();
        async = objectInput.readBoolean();
        active = objectInput.readBoolean();
        dateFormat = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(provisioningTargetIndex);
        if (provisioningTargetName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(provisioningTargetName);
        }
        if (provisioningTargetLabel == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(provisioningTargetLabel);
        }
        if (targetDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(targetDescription);
        }
        objectOutput.writeInt(executionOrder);
        if (webServiceEndPoint == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(webServiceEndPoint);
        }
        if (webServiceEndPointUser == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(webServiceEndPointUser);
        }
        if (encryptedWebServiceEndPointPassword == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedWebServiceEndPointPassword);
        }
        objectOutput.writeInt(passwordEncryptionMethod);
        objectOutput.writeBoolean(basicAuth);
        objectOutput.writeBoolean(async);
        objectOutput.writeBoolean(active);
        if (dateFormat == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(dateFormat);
        }
    }

    public long companyId;
    public long provisioningTargetIndex;
    public String provisioningTargetName;
    public String provisioningTargetLabel;
    public String targetDescription;
    public int executionOrder;
    public String webServiceEndPoint;
    public String webServiceEndPointUser;
    public String encryptedWebServiceEndPointPassword;
    public int passwordEncryptionMethod;
    public boolean basicAuth;
    public boolean async;
    public boolean active;
    public String dateFormat;
}