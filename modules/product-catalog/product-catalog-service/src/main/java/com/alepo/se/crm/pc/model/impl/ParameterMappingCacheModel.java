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

import com.alepo.se.crm.pc.model.ParameterMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ParameterMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ParameterMappingCacheModel implements CacheModel<ParameterMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ParameterMappingCacheModel))
        {
            return false;
        }
        ParameterMappingCacheModel parameterMappingCacheModel = (ParameterMappingCacheModel) object;
        if (parameterMappingIndex == parameterMappingCacheModel.parameterMappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, parameterMappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", parameterMappingIndex=");
        sb.append(parameterMappingIndex);
        sb.append(", provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", serviceParameterIndex=");
        sb.append(serviceParameterIndex);
        sb.append(", targetParameterIndex=");
        sb.append(targetParameterIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ParameterMapping toEntityModel()
    {
        ParameterMappingImpl parameterMappingImpl = new ParameterMappingImpl();
        parameterMappingImpl.setCompanyId(companyId);
        parameterMappingImpl.setParameterMappingIndex(parameterMappingIndex);
        parameterMappingImpl.setProvisioningTargetIndex(provisioningTargetIndex);
        parameterMappingImpl.setServiceParameterIndex(serviceParameterIndex);
        parameterMappingImpl.setTargetParameterIndex(targetParameterIndex);
        parameterMappingImpl.resetOriginalValues();
        return parameterMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        parameterMappingIndex = objectInput.readLong();
        provisioningTargetIndex = objectInput.readLong();
        serviceParameterIndex = objectInput.readLong();
        targetParameterIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(parameterMappingIndex);
        objectOutput.writeLong(provisioningTargetIndex);
        objectOutput.writeLong(serviceParameterIndex);
        objectOutput.writeLong(targetParameterIndex);
    }

    public long companyId;
    public long parameterMappingIndex;
    public long provisioningTargetIndex;
    public long serviceParameterIndex;
    public long targetParameterIndex;
}