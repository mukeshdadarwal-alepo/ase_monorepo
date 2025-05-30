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

import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TroubleTicketSubcategory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TroubleTicketSubcategoryCacheModel implements CacheModel<TroubleTicketSubcategory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TroubleTicketSubcategoryCacheModel))
        {
            return false;
        }
        TroubleTicketSubcategoryCacheModel troubleTicketSubcategoryCacheModel = (TroubleTicketSubcategoryCacheModel) object;
        if (ttSubcategoryIndex == troubleTicketSubcategoryCacheModel.ttSubcategoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ttSubcategoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ttSubcategoryIndex=");
        sb.append(ttSubcategoryIndex);
        sb.append(", ttSubcategoryName=");
        sb.append(ttSubcategoryName);
        sb.append(", ttSubcategoryDescription=");
        sb.append(ttSubcategoryDescription);
        sb.append(", ttSubcategoryPriority=");
        sb.append(ttSubcategoryPriority);
        sb.append(", ttSubcategorySeverity=");
        sb.append(ttSubcategorySeverity);
        sb.append(", estimatedHoursToClose=");
        sb.append(estimatedHoursToClose);
        sb.append(", ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", availableFor=");
        sb.append(availableFor);
        sb.append(", additionalDetails=");
        sb.append(additionalDetails);
        sb.append(", assignToAffiliate=");
        sb.append(assignToAffiliate);
        sb.append(", ttApplicableFor=");
        sb.append(ttApplicableFor);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TroubleTicketSubcategory toEntityModel()
    {
        TroubleTicketSubcategoryImpl troubleTicketSubcategoryImpl = new TroubleTicketSubcategoryImpl();
        troubleTicketSubcategoryImpl.setCompanyId(companyId);
        troubleTicketSubcategoryImpl.setTtSubcategoryIndex(ttSubcategoryIndex);
        if (ttSubcategoryName == null)
        {
            troubleTicketSubcategoryImpl.setTtSubcategoryName("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setTtSubcategoryName(ttSubcategoryName);
        }
        if (ttSubcategoryDescription == null)
        {
            troubleTicketSubcategoryImpl.setTtSubcategoryDescription("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setTtSubcategoryDescription(ttSubcategoryDescription);
        }
        if (ttSubcategoryPriority == null)
        {
            troubleTicketSubcategoryImpl.setTtSubcategoryPriority("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setTtSubcategoryPriority(ttSubcategoryPriority);
        }
        if (ttSubcategorySeverity == null)
        {
            troubleTicketSubcategoryImpl.setTtSubcategorySeverity("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setTtSubcategorySeverity(ttSubcategorySeverity);
        }
        troubleTicketSubcategoryImpl.setEstimatedHoursToClose(estimatedHoursToClose);
        troubleTicketSubcategoryImpl.setTtCategoryIndex(ttCategoryIndex);
        if (availableFor == null)
        {
            troubleTicketSubcategoryImpl.setAvailableFor("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setAvailableFor(availableFor);
        }
        if (additionalDetails == null)
        {
            troubleTicketSubcategoryImpl.setAdditionalDetails("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setAdditionalDetails(additionalDetails);
        }
        troubleTicketSubcategoryImpl.setAssignToAffiliate(assignToAffiliate);
        if (ttApplicableFor == null)
        {
            troubleTicketSubcategoryImpl.setTtApplicableFor("");
        }
        else
        {
            troubleTicketSubcategoryImpl.setTtApplicableFor(ttApplicableFor);
        }
        troubleTicketSubcategoryImpl.resetOriginalValues();
        return troubleTicketSubcategoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ttSubcategoryIndex = objectInput.readLong();
        ttSubcategoryName = objectInput.readUTF();
        ttSubcategoryDescription = objectInput.readUTF();
        ttSubcategoryPriority = objectInput.readUTF();
        ttSubcategorySeverity = objectInput.readUTF();
        estimatedHoursToClose = objectInput.readInt();
        ttCategoryIndex = objectInput.readLong();
        availableFor = objectInput.readUTF();
        additionalDetails = objectInput.readUTF();
        assignToAffiliate = objectInput.readBoolean();
        ttApplicableFor = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ttSubcategoryIndex);
        if (ttSubcategoryName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttSubcategoryName);
        }
        if (ttSubcategoryDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttSubcategoryDescription);
        }
        if (ttSubcategoryPriority == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttSubcategoryPriority);
        }
        if (ttSubcategorySeverity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ttSubcategorySeverity);
        }
        objectOutput.writeInt(estimatedHoursToClose);
        objectOutput.writeLong(ttCategoryIndex);
        if (availableFor == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(availableFor);
        }
        if (additionalDetails == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(additionalDetails);
        }
        objectOutput.writeBoolean(assignToAffiliate);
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
    public long ttSubcategoryIndex;
    public String ttSubcategoryName;
    public String ttSubcategoryDescription;
    public String ttSubcategoryPriority;
    public String ttSubcategorySeverity;
    public int estimatedHoursToClose;
    public long ttCategoryIndex;
    public String availableFor;
    public String additionalDetails;
    public boolean assignToAffiliate;
    public String ttApplicableFor;
}