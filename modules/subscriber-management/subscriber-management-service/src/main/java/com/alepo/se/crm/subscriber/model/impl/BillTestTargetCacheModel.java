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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.BillTestTarget;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BillTestTarget in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillTestTargetCacheModel implements CacheModel<BillTestTarget>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BillTestTargetCacheModel))
        {
            return false;
        }
        BillTestTargetCacheModel billTestTargetCacheModel = (BillTestTargetCacheModel) object;
        if (billTestTargetIndex == billTestTargetCacheModel.billTestTargetIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, billTestTargetIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(47);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", billTestTargetIndex=");
        sb.append(billTestTargetIndex);
        sb.append(", billTestTargetName=");
        sb.append(billTestTargetName);
        sb.append(", billTestTargetDescription=");
        sb.append(billTestTargetDescription);
        sb.append(", createdDate=");
        sb.append(createdDate);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", updatedDate=");
        sb.append(updatedDate);
        sb.append(", updatedBy=");
        sb.append(updatedBy);
        sb.append(", customfield1=");
        sb.append(customfield1);
        sb.append(", customfield2=");
        sb.append(customfield2);
        sb.append(", customfield3=");
        sb.append(customfield3);
        sb.append(", customfield4=");
        sb.append(customfield4);
        sb.append(", customfield5=");
        sb.append(customfield5);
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
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BillTestTarget toEntityModel()
    {
        BillTestTargetImpl billTestTargetImpl = new BillTestTargetImpl();
        billTestTargetImpl.setCompanyId(companyId);
        billTestTargetImpl.setBillTestTargetIndex(billTestTargetIndex);
        if (billTestTargetName == null)
        {
            billTestTargetImpl.setBillTestTargetName("");
        }
        else
        {
            billTestTargetImpl.setBillTestTargetName(billTestTargetName);
        }
        if (billTestTargetDescription == null)
        {
            billTestTargetImpl.setBillTestTargetDescription("");
        }
        else
        {
            billTestTargetImpl.setBillTestTargetDescription(billTestTargetDescription);
        }
        if (createdDate == Long.MIN_VALUE)
        {
            billTestTargetImpl.setCreatedDate(null);
        }
        else
        {
            billTestTargetImpl.setCreatedDate(new Date(createdDate));
        }
        if (createdBy == null)
        {
            billTestTargetImpl.setCreatedBy("");
        }
        else
        {
            billTestTargetImpl.setCreatedBy(createdBy);
        }
        if (updatedDate == Long.MIN_VALUE)
        {
            billTestTargetImpl.setUpdatedDate(null);
        }
        else
        {
            billTestTargetImpl.setUpdatedDate(new Date(updatedDate));
        }
        if (updatedBy == null)
        {
            billTestTargetImpl.setUpdatedBy("");
        }
        else
        {
            billTestTargetImpl.setUpdatedBy(updatedBy);
        }
        if (customfield1 == null)
        {
            billTestTargetImpl.setCustomfield1("");
        }
        else
        {
            billTestTargetImpl.setCustomfield1(customfield1);
        }
        if (customfield2 == null)
        {
            billTestTargetImpl.setCustomfield2("");
        }
        else
        {
            billTestTargetImpl.setCustomfield2(customfield2);
        }
        if (customfield3 == null)
        {
            billTestTargetImpl.setCustomfield3("");
        }
        else
        {
            billTestTargetImpl.setCustomfield3(customfield3);
        }
        if (customfield4 == null)
        {
            billTestTargetImpl.setCustomfield4("");
        }
        else
        {
            billTestTargetImpl.setCustomfield4(customfield4);
        }
        if (customfield5 == null)
        {
            billTestTargetImpl.setCustomfield5("");
        }
        else
        {
            billTestTargetImpl.setCustomfield5(customfield5);
        }
        billTestTargetImpl.setCustomNumField1(customNumField1);
        billTestTargetImpl.setCustomNumField2(customNumField2);
        billTestTargetImpl.setCustomNumField3(customNumField3);
        billTestTargetImpl.setCustomNumField4(customNumField4);
        billTestTargetImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            billTestTargetImpl.setCustomDate1(null);
        }
        else
        {
            billTestTargetImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            billTestTargetImpl.setCustomDate2(null);
        }
        else
        {
            billTestTargetImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            billTestTargetImpl.setCustomDate3(null);
        }
        else
        {
            billTestTargetImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            billTestTargetImpl.setCustomDate4(null);
        }
        else
        {
            billTestTargetImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            billTestTargetImpl.setCustomDate5(null);
        }
        else
        {
            billTestTargetImpl.setCustomDate5(new Date(customDate5));
        }
        billTestTargetImpl.resetOriginalValues();
        return billTestTargetImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        billTestTargetIndex = objectInput.readLong();
        billTestTargetName = objectInput.readUTF();
        billTestTargetDescription = objectInput.readUTF();
        createdDate = objectInput.readLong();
        createdBy = objectInput.readUTF();
        updatedDate = objectInput.readLong();
        updatedBy = objectInput.readUTF();
        customfield1 = objectInput.readUTF();
        customfield2 = objectInput.readUTF();
        customfield3 = objectInput.readUTF();
        customfield4 = objectInput.readUTF();
        customfield5 = objectInput.readUTF();
        customNumField1 = objectInput.readLong();
        customNumField2 = objectInput.readLong();
        customNumField3 = objectInput.readLong();
        customNumField4 = objectInput.readLong();
        customNumField5 = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(billTestTargetIndex);
        if (billTestTargetName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(billTestTargetName);
        }
        if (billTestTargetDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(billTestTargetDescription);
        }
        objectOutput.writeLong(createdDate);
        if (createdBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(createdBy);
        }
        objectOutput.writeLong(updatedDate);
        if (updatedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updatedBy);
        }
        if (customfield1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customfield1);
        }
        if (customfield2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customfield2);
        }
        if (customfield3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customfield3);
        }
        if (customfield4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customfield4);
        }
        if (customfield5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customfield5);
        }
        objectOutput.writeLong(customNumField1);
        objectOutput.writeLong(customNumField2);
        objectOutput.writeLong(customNumField3);
        objectOutput.writeLong(customNumField4);
        objectOutput.writeLong(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
    }

    public long companyId;
    public long billTestTargetIndex;
    public String billTestTargetName;
    public String billTestTargetDescription;
    public long createdDate;
    public String createdBy;
    public long updatedDate;
    public String updatedBy;
    public String customfield1;
    public String customfield2;
    public String customfield3;
    public String customfield4;
    public String customfield5;
    public long customNumField1;
    public long customNumField2;
    public long customNumField3;
    public long customNumField4;
    public long customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
}