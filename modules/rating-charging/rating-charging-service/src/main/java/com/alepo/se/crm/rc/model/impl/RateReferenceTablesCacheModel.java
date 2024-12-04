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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.RateReferenceTables;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing RateReferenceTables in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RateReferenceTablesCacheModel implements CacheModel<RateReferenceTables>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RateReferenceTablesCacheModel))
        {
            return false;
        }
        RateReferenceTablesCacheModel rateReferenceTablesCacheModel = (RateReferenceTablesCacheModel) object;
        if (rateReferenceTableIndex == rateReferenceTablesCacheModel.rateReferenceTableIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, rateReferenceTableIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", rateReferenceTableIndex=");
        sb.append(rateReferenceTableIndex);
        sb.append(", referenceTableName=");
        sb.append(referenceTableName);
        sb.append(", description=");
        sb.append(description);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RateReferenceTables toEntityModel()
    {
        RateReferenceTablesImpl rateReferenceTablesImpl = new RateReferenceTablesImpl();
        rateReferenceTablesImpl.setCompanyId(companyId);
        rateReferenceTablesImpl.setRateReferenceTableIndex(rateReferenceTableIndex);
        if (referenceTableName == null)
        {
            rateReferenceTablesImpl.setReferenceTableName("");
        }
        else
        {
            rateReferenceTablesImpl.setReferenceTableName(referenceTableName);
        }
        if (description == null)
        {
            rateReferenceTablesImpl.setDescription("");
        }
        else
        {
            rateReferenceTablesImpl.setDescription(description);
        }
        rateReferenceTablesImpl.resetOriginalValues();
        return rateReferenceTablesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        rateReferenceTableIndex = objectInput.readLong();
        referenceTableName = objectInput.readUTF();
        description = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(rateReferenceTableIndex);
        if (referenceTableName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(referenceTableName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
    }

    public long companyId;
    public long rateReferenceTableIndex;
    public String referenceTableName;
    public String description;
}