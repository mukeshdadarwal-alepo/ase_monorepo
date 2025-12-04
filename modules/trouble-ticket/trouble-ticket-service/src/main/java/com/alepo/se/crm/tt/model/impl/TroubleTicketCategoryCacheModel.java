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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.TroubleTicketCategory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TroubleTicketCategory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TroubleTicketCategoryCacheModel implements CacheModel<TroubleTicketCategory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TroubleTicketCategoryCacheModel))
        {
            return false;
        }
        TroubleTicketCategoryCacheModel troubleTicketCategoryCacheModel = (TroubleTicketCategoryCacheModel) object;
        if (ttCategoryIndex == troubleTicketCategoryCacheModel.ttCategoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ttCategoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", ttType=");
        sb.append(ttType);
        sb.append(", ttCategoryName=");
        sb.append(ttCategoryName);
        sb.append(", ttCategoryDescription=");
        sb.append(ttCategoryDescription);
        sb.append(", ttApplicableFor=");
        sb.append(ttApplicableFor);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TroubleTicketCategory toEntityModel()
    {
        TroubleTicketCategoryImpl troubleTicketCategoryImpl = new TroubleTicketCategoryImpl();
        troubleTicketCategoryImpl.setCompanyId(companyId);
        troubleTicketCategoryImpl.setTtCategoryIndex(ttCategoryIndex);
        if (ttType == null)
        {
            troubleTicketCategoryImpl.setTtType("");
        }
        else
        {
            troubleTicketCategoryImpl.setTtType(ttType);
        }
        if (ttCategoryName == null)
        {
            troubleTicketCategoryImpl.setTtCategoryName("");
        }
        else
        {
            troubleTicketCategoryImpl.setTtCategoryName(ttCategoryName);
        }
        if (ttCategoryDescription == null)
        {
            troubleTicketCategoryImpl.setTtCategoryDescription("");
        }
        else
        {
            troubleTicketCategoryImpl.setTtCategoryDescription(ttCategoryDescription);
        }
        if (ttApplicableFor == null)
        {
            troubleTicketCategoryImpl.setTtApplicableFor("");
        }
        else
        {
            troubleTicketCategoryImpl.setTtApplicableFor(ttApplicableFor);
        }
        troubleTicketCategoryImpl.resetOriginalValues();
        return troubleTicketCategoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ttCategoryIndex = objectInput.readLong();
        ttType = objectInput.readUTF();
        ttCategoryName = objectInput.readUTF();
        ttCategoryDescription = objectInput.readUTF();
        ttApplicableFor = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ttCategoryIndex);
        if (ttType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttType);
        }
        if (ttCategoryName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttCategoryName);
        }
        if (ttCategoryDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttCategoryDescription);
        }
        if (ttApplicableFor == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttApplicableFor);
        }
    }

    public long companyId;
    public long ttCategoryIndex;
    public String ttType;
    public String ttCategoryName;
    public String ttCategoryDescription;
    public String ttApplicableFor;
}