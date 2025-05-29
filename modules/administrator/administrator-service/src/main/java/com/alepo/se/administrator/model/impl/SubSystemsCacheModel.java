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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.SubSystems;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SubSystems in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubSystemsCacheModel implements CacheModel<SubSystems>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubSystemsCacheModel))
        {
            return false;
        }
        SubSystemsCacheModel subSystemsCacheModel = (SubSystemsCacheModel) object;
        if (subSystemIndex == subSystemsCacheModel.subSystemIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, subSystemIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subSystemIndex=");
        sb.append(subSystemIndex);
        sb.append(", subSystemId=");
        sb.append(subSystemId);
        sb.append(", subSystemType=");
        sb.append(subSystemType);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubSystems toEntityModel()
    {
        SubSystemsImpl subSystemsImpl = new SubSystemsImpl();
        subSystemsImpl.setCompanyId(companyId);
        subSystemsImpl.setSubSystemIndex(subSystemIndex);
        if (subSystemId == null)
        {
            subSystemsImpl.setSubSystemId("");
        }
        else
        {
            subSystemsImpl.setSubSystemId(subSystemId);
        }
        if (subSystemType == null)
        {
            subSystemsImpl.setSubSystemType("");
        }
        else
        {
            subSystemsImpl.setSubSystemType(subSystemType);
        }
        subSystemsImpl.resetOriginalValues();
        return subSystemsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subSystemIndex = objectInput.readLong();
        subSystemId = objectInput.readUTF();
        subSystemType = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subSystemIndex);
        if (subSystemId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subSystemId);
        }
        if (subSystemType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subSystemType);
        }
    }

    public long companyId;
    public long subSystemIndex;
    public String subSystemId;
    public String subSystemType;
}