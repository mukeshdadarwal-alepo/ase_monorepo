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

import com.alepo.se.crm.pc.model.FeesType;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing FeesType in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class FeesTypeCacheModel implements CacheModel<FeesType>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof FeesTypeCacheModel))
        {
            return false;
        }
        FeesTypeCacheModel feesTypeCacheModel = (FeesTypeCacheModel) object;
        if (feeTypeIndex == feesTypeCacheModel.feeTypeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, feeTypeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", feeTypeIndex=");
        sb.append(feeTypeIndex);
        sb.append(", name=");
        sb.append(name);
        sb.append(", description=");
        sb.append(description);
        sb.append(", glCode=");
        sb.append(glCode);
        sb.append(", feeCategory=");
        sb.append(feeCategory);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public FeesType toEntityModel()
    {
        FeesTypeImpl feesTypeImpl = new FeesTypeImpl();
        feesTypeImpl.setCompanyId(companyId);
        feesTypeImpl.setFeeTypeIndex(feeTypeIndex);
        if (name == null)
        {
            feesTypeImpl.setName("");
        }
        else
        {
            feesTypeImpl.setName(name);
        }
        if (description == null)
        {
            feesTypeImpl.setDescription("");
        }
        else
        {
            feesTypeImpl.setDescription(description);
        }
        feesTypeImpl.setGlCode(glCode);
        feesTypeImpl.setFeeCategory(feeCategory);
        feesTypeImpl.resetOriginalValues();
        return feesTypeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        feeTypeIndex = objectInput.readLong();
        name = objectInput.readUTF();
        description = objectInput.readUTF();
        glCode = objectInput.readInt();
        feeCategory = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(feeTypeIndex);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(glCode);
        objectOutput.writeInt(feeCategory);
    }

    public long companyId;
    public long feeTypeIndex;
    public String name;
    public String description;
    public int glCode;
    public int feeCategory;
}