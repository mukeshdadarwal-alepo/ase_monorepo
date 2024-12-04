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

import com.alepo.se.crm.rc.model.PublicHolidays;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PublicHolidays in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PublicHolidaysCacheModel implements CacheModel<PublicHolidays>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PublicHolidaysCacheModel))
        {
            return false;
        }
        PublicHolidaysCacheModel publicHolidaysCacheModel = (PublicHolidaysCacheModel) object;
        if (publicHolidayIndex == publicHolidaysCacheModel.publicHolidayIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, publicHolidayIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", publicHolidayIndex=");
        sb.append(publicHolidayIndex);
        sb.append(", holidayTitle=");
        sb.append(holidayTitle);
        sb.append(", holidayDate=");
        sb.append(holidayDate);
        sb.append(", holidayPolicyIndex=");
        sb.append(holidayPolicyIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PublicHolidays toEntityModel()
    {
        PublicHolidaysImpl publicHolidaysImpl = new PublicHolidaysImpl();
        publicHolidaysImpl.setCompanyId(companyId);
        publicHolidaysImpl.setPublicHolidayIndex(publicHolidayIndex);
        if (holidayTitle == null)
        {
            publicHolidaysImpl.setHolidayTitle("");
        }
        else
        {
            publicHolidaysImpl.setHolidayTitle(holidayTitle);
        }
        if (holidayDate == Long.MIN_VALUE)
        {
            publicHolidaysImpl.setHolidayDate(null);
        }
        else
        {
            publicHolidaysImpl.setHolidayDate(new Date(holidayDate));
        }
        publicHolidaysImpl.setHolidayPolicyIndex(holidayPolicyIndex);
        publicHolidaysImpl.resetOriginalValues();
        return publicHolidaysImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        publicHolidayIndex = objectInput.readLong();
        holidayTitle = objectInput.readUTF();
        holidayDate = objectInput.readLong();
        holidayPolicyIndex = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(publicHolidayIndex);
        if (holidayTitle == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(holidayTitle);
        }
        objectOutput.writeLong(holidayDate);
        objectOutput.writeInt(holidayPolicyIndex);
    }

    public long companyId;
    public long publicHolidayIndex;
    public String holidayTitle;
    public long holidayDate;
    public int holidayPolicyIndex;
}