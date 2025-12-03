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
package com.alepo.se.extension.model.impl;

import com.alepo.se.extension.model.RoleMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing RoleMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RoleMappingCacheModel implements CacheModel<RoleMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RoleMappingCacheModel))
        {
            return false;
        }
        RoleMappingCacheModel roleMappingCacheModel = (RoleMappingCacheModel) object;
        if (mappingIndex == roleMappingCacheModel.mappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, mappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", mappingIndex=");
        sb.append(mappingIndex);
        sb.append(", parentRole=");
        sb.append(parentRole);
        sb.append(", childRole=");
        sb.append(childRole);
        sb.append(", otpEnabled=");
        sb.append(otpEnabled);
        sb.append(", otpMethod=");
        sb.append(otpMethod);
        sb.append(", ipBindingType=");
        sb.append(ipBindingType);
        sb.append(", ipBindingFrom=");
        sb.append(ipBindingFrom);
        sb.append(", ipBindingTo=");
        sb.append(ipBindingTo);
        sb.append(", staticIps=");
        sb.append(staticIps);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RoleMapping toEntityModel()
    {
        RoleMappingImpl roleMappingImpl = new RoleMappingImpl();
        roleMappingImpl.setCompanyId(companyId);
        roleMappingImpl.setMappingIndex(mappingIndex);
        if (parentRole == null)
        {
            roleMappingImpl.setParentRole("");
        }
        else
        {
            roleMappingImpl.setParentRole(parentRole);
        }
        if (childRole == null)
        {
            roleMappingImpl.setChildRole("");
        }
        else
        {
            roleMappingImpl.setChildRole(childRole);
        }
        roleMappingImpl.setOtpEnabled(otpEnabled);
        if (otpMethod == null)
        {
            roleMappingImpl.setOtpMethod("");
        }
        else
        {
            roleMappingImpl.setOtpMethod(otpMethod);
        }
        if (ipBindingType == null)
        {
            roleMappingImpl.setIpBindingType("");
        }
        else
        {
            roleMappingImpl.setIpBindingType(ipBindingType);
        }
        roleMappingImpl.setIpBindingFrom(ipBindingFrom);
        roleMappingImpl.setIpBindingTo(ipBindingTo);
        if (staticIps == null)
        {
            roleMappingImpl.setStaticIps("");
        }
        else
        {
            roleMappingImpl.setStaticIps(staticIps);
        }
        roleMappingImpl.resetOriginalValues();
        return roleMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        mappingIndex = objectInput.readLong();
        parentRole = objectInput.readUTF();
        childRole = objectInput.readUTF();
        otpEnabled = objectInput.readBoolean();
        otpMethod = objectInput.readUTF();
        ipBindingType = objectInput.readUTF();
        ipBindingFrom = objectInput.readLong();
        ipBindingTo = objectInput.readLong();
        staticIps = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(mappingIndex);
        if (parentRole == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(parentRole);
        }
        if (childRole == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(childRole);
        }
        objectOutput.writeBoolean(otpEnabled);
        if (otpMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(otpMethod);
        }
        if (ipBindingType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ipBindingType);
        }
        objectOutput.writeLong(ipBindingFrom);
        objectOutput.writeLong(ipBindingTo);
        if (staticIps == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(staticIps);
        }
    }

    public long companyId;
    public long mappingIndex;
    public String parentRole;
    public String childRole;
    public boolean otpEnabled;
    public String otpMethod;
    public String ipBindingType;
    public long ipBindingFrom;
    public long ipBindingTo;
    public String staticIps;
}