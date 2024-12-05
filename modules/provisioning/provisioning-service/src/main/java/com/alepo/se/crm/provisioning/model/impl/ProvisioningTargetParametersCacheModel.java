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

import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ProvisioningTargetParameters in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningTargetParametersCacheModel implements CacheModel<ProvisioningTargetParameters>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProvisioningTargetParametersCacheModel))
        {
            return false;
        }
        ProvisioningTargetParametersCacheModel provisioningTargetParametersCacheModel = (ProvisioningTargetParametersCacheModel) object;
        if (targetParameterIndex == provisioningTargetParametersCacheModel.targetParameterIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, targetParameterIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", targetParameterIndex=");
        sb.append(targetParameterIndex);
        sb.append(", targetParameterName=");
        sb.append(targetParameterName);
        sb.append(", provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", parameterDescription=");
        sb.append(parameterDescription);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProvisioningTargetParameters toEntityModel()
    {
        ProvisioningTargetParametersImpl provisioningTargetParametersImpl = new ProvisioningTargetParametersImpl();
        provisioningTargetParametersImpl.setCompanyId(companyId);
        provisioningTargetParametersImpl.setTargetParameterIndex(targetParameterIndex);
        if (targetParameterName == null)
        {
            provisioningTargetParametersImpl.setTargetParameterName("");
        }
        else
        {
            provisioningTargetParametersImpl.setTargetParameterName(targetParameterName);
        }
        provisioningTargetParametersImpl.setProvisioningTargetIndex(provisioningTargetIndex);
        if (parameterDescription == null)
        {
            provisioningTargetParametersImpl.setParameterDescription("");
        }
        else
        {
            provisioningTargetParametersImpl.setParameterDescription(parameterDescription);
        }
        provisioningTargetParametersImpl.resetOriginalValues();
        return provisioningTargetParametersImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        targetParameterIndex = objectInput.readLong();
        targetParameterName = objectInput.readUTF();
        provisioningTargetIndex = objectInput.readLong();
        parameterDescription = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(targetParameterIndex);
        if (targetParameterName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(targetParameterName);
        }
        objectOutput.writeLong(provisioningTargetIndex);
        if (parameterDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(parameterDescription);
        }
    }

    public long companyId;
    public long targetParameterIndex;
    public String targetParameterName;
    public long provisioningTargetIndex;
    public String parameterDescription;
}