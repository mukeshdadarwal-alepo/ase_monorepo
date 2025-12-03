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

import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing TroubleTicketEscalationRule in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TroubleTicketEscalationRuleCacheModel implements CacheModel<TroubleTicketEscalationRule>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TroubleTicketEscalationRuleCacheModel))
        {
            return false;
        }
        TroubleTicketEscalationRuleCacheModel troubleTicketEscalationRuleCacheModel = (TroubleTicketEscalationRuleCacheModel) object;
        if (troubleTicketEscalationRuleIndex == troubleTicketEscalationRuleCacheModel.troubleTicketEscalationRuleIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, troubleTicketEscalationRuleIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(51);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", troubleTicketEscalationRuleIndex=");
        sb.append(troubleTicketEscalationRuleIndex);
        sb.append(", categoryIndex=");
        sb.append(categoryIndex);
        sb.append(", subCategoryIndex=");
        sb.append(subCategoryIndex);
        sb.append(", escalationTime=");
        sb.append(escalationTime);
        sb.append(", autoAssignTo=");
        sb.append(autoAssignTo);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", active=");
        sb.append(active);
        sb.append(", userRoleNames=");
        sb.append(userRoleNames);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append(", customNumField3=");
        sb.append(customNumField3);
        sb.append(", customNumField4=");
        sb.append(customNumField4);
        sb.append(", customNumField5=");
        sb.append(customNumField5);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append(", assignedTo=");
        sb.append(assignedTo);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TroubleTicketEscalationRule toEntityModel()
    {
        TroubleTicketEscalationRuleImpl troubleTicketEscalationRuleImpl = new TroubleTicketEscalationRuleImpl();
        troubleTicketEscalationRuleImpl.setCompanyId(companyId);
        troubleTicketEscalationRuleImpl.setTroubleTicketEscalationRuleIndex(troubleTicketEscalationRuleIndex);
        troubleTicketEscalationRuleImpl.setCategoryIndex(categoryIndex);
        troubleTicketEscalationRuleImpl.setSubCategoryIndex(subCategoryIndex);
        troubleTicketEscalationRuleImpl.setEscalationTime(escalationTime);
        if (autoAssignTo == null)
        {
            troubleTicketEscalationRuleImpl.setAutoAssignTo("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setAutoAssignTo(autoAssignTo);
        }
        if (createDate == Long.MIN_VALUE)
        {
            troubleTicketEscalationRuleImpl.setCreateDate(null);
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCreateDate(new Date(createDate));
        }
        troubleTicketEscalationRuleImpl.setActive(active);
        if (userRoleNames == null)
        {
            troubleTicketEscalationRuleImpl.setUserRoleNames("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setUserRoleNames(userRoleNames);
        }
        if (customField1 == null)
        {
            troubleTicketEscalationRuleImpl.setCustomField1("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            troubleTicketEscalationRuleImpl.setCustomField2("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            troubleTicketEscalationRuleImpl.setCustomField3("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            troubleTicketEscalationRuleImpl.setCustomField4("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            troubleTicketEscalationRuleImpl.setCustomField5("");
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomField5(customField5);
        }
        troubleTicketEscalationRuleImpl.setCustomNumField1(customNumField1);
        troubleTicketEscalationRuleImpl.setCustomNumField2(customNumField2);
        troubleTicketEscalationRuleImpl.setCustomNumField3(customNumField3);
        troubleTicketEscalationRuleImpl.setCustomNumField4(customNumField4);
        troubleTicketEscalationRuleImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            troubleTicketEscalationRuleImpl.setCustomDate1(null);
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            troubleTicketEscalationRuleImpl.setCustomDate2(null);
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            troubleTicketEscalationRuleImpl.setCustomDate3(null);
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            troubleTicketEscalationRuleImpl.setCustomDate4(null);
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            troubleTicketEscalationRuleImpl.setCustomDate5(null);
        }
        else
        {
            troubleTicketEscalationRuleImpl.setCustomDate5(new Date(customDate5));
        }
        troubleTicketEscalationRuleImpl.setAssignedTo(assignedTo);
        troubleTicketEscalationRuleImpl.resetOriginalValues();
        return troubleTicketEscalationRuleImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        troubleTicketEscalationRuleIndex = objectInput.readLong();
        categoryIndex = objectInput.readLong();
        subCategoryIndex = objectInput.readLong();
        escalationTime = objectInput.readInt();
        autoAssignTo = objectInput.readUTF();
        createDate = objectInput.readLong();
        active = objectInput.readBoolean();
        userRoleNames = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readDouble();
        customNumField2 = objectInput.readDouble();
        customNumField3 = objectInput.readDouble();
        customNumField4 = objectInput.readDouble();
        customNumField5 = objectInput.readDouble();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
        assignedTo = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(troubleTicketEscalationRuleIndex);
        objectOutput.writeLong(categoryIndex);
        objectOutput.writeLong(subCategoryIndex);
        objectOutput.writeInt(escalationTime);
        if (autoAssignTo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(autoAssignTo);
        }
        objectOutput.writeLong(createDate);
        objectOutput.writeBoolean(active);
        if (userRoleNames == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userRoleNames);
        }
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        objectOutput.writeDouble(customNumField1);
        objectOutput.writeDouble(customNumField2);
        objectOutput.writeDouble(customNumField3);
        objectOutput.writeDouble(customNumField4);
        objectOutput.writeDouble(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
        objectOutput.writeBoolean(assignedTo);
    }

    public long companyId;
    public long troubleTicketEscalationRuleIndex;
    public long categoryIndex;
    public long subCategoryIndex;
    public int escalationTime;
    public String autoAssignTo;
    public long createDate;
    public boolean active;
    public String userRoleNames;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public double customNumField1;
    public double customNumField2;
    public double customNumField3;
    public double customNumField4;
    public double customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
    public boolean assignedTo;
}