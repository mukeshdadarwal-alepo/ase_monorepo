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

import com.alepo.se.crm.rc.model.HolidayPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing HolidayPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class HolidayPolicyCacheModel implements CacheModel<HolidayPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof HolidayPolicyCacheModel))
        {
            return false;
        }
        HolidayPolicyCacheModel holidayPolicyCacheModel = (HolidayPolicyCacheModel) object;
        if (holidayPolicyIndex == holidayPolicyCacheModel.holidayPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, holidayPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", holidayPolicyIndex=");
        sb.append(holidayPolicyIndex);
        sb.append(", holidayPolicyName=");
        sb.append(holidayPolicyName);
        sb.append(", description=");
        sb.append(description);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public HolidayPolicy toEntityModel()
    {
        HolidayPolicyImpl holidayPolicyImpl = new HolidayPolicyImpl();
        holidayPolicyImpl.setCompanyId(companyId);
        holidayPolicyImpl.setHolidayPolicyIndex(holidayPolicyIndex);
        if (holidayPolicyName == null)
        {
            holidayPolicyImpl.setHolidayPolicyName("");
        }
        else
        {
            holidayPolicyImpl.setHolidayPolicyName(holidayPolicyName);
        }
        if (description == null)
        {
            holidayPolicyImpl.setDescription("");
        }
        else
        {
            holidayPolicyImpl.setDescription(description);
        }
        holidayPolicyImpl.resetOriginalValues();
        return holidayPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        holidayPolicyIndex = objectInput.readLong();
        holidayPolicyName = objectInput.readUTF();
        description = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(holidayPolicyIndex);
        if (holidayPolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(holidayPolicyName);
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
    public long holidayPolicyIndex;
    public String holidayPolicyName;
    public String description;
}