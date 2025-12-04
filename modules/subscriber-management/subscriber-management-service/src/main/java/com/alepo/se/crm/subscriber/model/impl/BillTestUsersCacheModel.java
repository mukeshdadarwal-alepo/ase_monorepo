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

import com.alepo.se.crm.subscriber.model.BillTestUsers;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BillTestUsers in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillTestUsersCacheModel implements CacheModel<BillTestUsers>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BillTestUsersCacheModel))
        {
            return false;
        }
        BillTestUsersCacheModel billTestUsersCacheModel = (BillTestUsersCacheModel) object;
        if (id == billTestUsersCacheModel.id)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, id);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(39);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", id=");
        sb.append(id);
        sb.append(", billTestTargetIndex=");
        sb.append(billTestTargetIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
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
    public BillTestUsers toEntityModel()
    {
        BillTestUsersImpl billTestUsersImpl = new BillTestUsersImpl();
        billTestUsersImpl.setCompanyId(companyId);
        billTestUsersImpl.setId(id);
        billTestUsersImpl.setBillTestTargetIndex(billTestTargetIndex);
        billTestUsersImpl.setUserIndex(userIndex);
        if (customfield1 == null)
        {
            billTestUsersImpl.setCustomfield1("");
        }
        else
        {
            billTestUsersImpl.setCustomfield1(customfield1);
        }
        if (customfield2 == null)
        {
            billTestUsersImpl.setCustomfield2("");
        }
        else
        {
            billTestUsersImpl.setCustomfield2(customfield2);
        }
        if (customfield3 == null)
        {
            billTestUsersImpl.setCustomfield3("");
        }
        else
        {
            billTestUsersImpl.setCustomfield3(customfield3);
        }
        if (customfield4 == null)
        {
            billTestUsersImpl.setCustomfield4("");
        }
        else
        {
            billTestUsersImpl.setCustomfield4(customfield4);
        }
        if (customfield5 == null)
        {
            billTestUsersImpl.setCustomfield5("");
        }
        else
        {
            billTestUsersImpl.setCustomfield5(customfield5);
        }
        billTestUsersImpl.setCustomNumField1(customNumField1);
        billTestUsersImpl.setCustomNumField2(customNumField2);
        billTestUsersImpl.setCustomNumField3(customNumField3);
        billTestUsersImpl.setCustomNumField4(customNumField4);
        billTestUsersImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            billTestUsersImpl.setCustomDate1(null);
        }
        else
        {
            billTestUsersImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            billTestUsersImpl.setCustomDate2(null);
        }
        else
        {
            billTestUsersImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            billTestUsersImpl.setCustomDate3(null);
        }
        else
        {
            billTestUsersImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            billTestUsersImpl.setCustomDate4(null);
        }
        else
        {
            billTestUsersImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            billTestUsersImpl.setCustomDate5(null);
        }
        else
        {
            billTestUsersImpl.setCustomDate5(new Date(customDate5));
        }
        billTestUsersImpl.resetOriginalValues();
        return billTestUsersImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        id = objectInput.readLong();
        billTestTargetIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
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
        objectOutput.writeLong(id);
        objectOutput.writeLong(billTestTargetIndex);
        objectOutput.writeLong(userIndex);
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
    public long id;
    public long billTestTargetIndex;
    public long userIndex;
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