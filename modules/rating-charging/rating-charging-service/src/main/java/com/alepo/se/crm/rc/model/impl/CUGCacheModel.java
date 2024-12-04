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

import com.alepo.se.crm.rc.model.CUG;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CUG in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CUGCacheModel implements CacheModel<CUG>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CUGCacheModel))
        {
            return false;
        }
        CUGCacheModel cugCacheModel = (CUGCacheModel) object;
        if (cugId.equals(cugCacheModel.cugId))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, cugId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", cugIndex=");
        sb.append(cugIndex);
        sb.append(", cugId=");
        sb.append(cugId);
        sb.append(", ratingIdentifier=");
        sb.append(ratingIdentifier);
        sb.append(", billingGroupId=");
        sb.append(billingGroupId);
        sb.append(", cugDescription=");
        sb.append(cugDescription);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CUG toEntityModel()
    {
        CUGImpl cugImpl = new CUGImpl();
        cugImpl.setCompanyId(companyId);
        cugImpl.setCugIndex(cugIndex);
        if (cugId == null)
        {
            cugImpl.setCugId("");
        }
        else
        {
            cugImpl.setCugId(cugId);
        }
        if (ratingIdentifier == null)
        {
            cugImpl.setRatingIdentifier("");
        }
        else
        {
            cugImpl.setRatingIdentifier(ratingIdentifier);
        }
        cugImpl.setBillingGroupId(billingGroupId);
        if (cugDescription == null)
        {
            cugImpl.setCugDescription("");
        }
        else
        {
            cugImpl.setCugDescription(cugDescription);
        }
        cugImpl.resetOriginalValues();
        return cugImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        cugIndex = objectInput.readLong();
        cugId = objectInput.readUTF();
        ratingIdentifier = objectInput.readUTF();
        billingGroupId = objectInput.readInt();
        cugDescription = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(cugIndex);
        if (cugId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cugId);
        }
        if (ratingIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ratingIdentifier);
        }
        objectOutput.writeInt(billingGroupId);
        if (cugDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cugDescription);
        }
    }

    public long companyId;
    public long cugIndex;
    public String cugId;
    public String ratingIdentifier;
    public int billingGroupId;
    public String cugDescription;
}