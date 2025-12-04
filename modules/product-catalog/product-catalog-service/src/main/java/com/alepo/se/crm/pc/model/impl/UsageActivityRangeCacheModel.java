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

import com.alepo.se.crm.pc.model.UsageActivityRange;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing UsageActivityRange in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UsageActivityRangeCacheModel implements CacheModel<UsageActivityRange>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UsageActivityRangeCacheModel))
        {
            return false;
        }
        UsageActivityRangeCacheModel usageActivityRangeCacheModel = (UsageActivityRangeCacheModel) object;
        if (activityRangeID == usageActivityRangeCacheModel.activityRangeID)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, activityRangeID);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", activityRangeID=");
        sb.append(activityRangeID);
        sb.append(", activityID=");
        sb.append(activityID);
        sb.append(", activityRangePeriod=");
        sb.append(activityRangePeriod);
        sb.append(", lowUsageValue=");
        sb.append(lowUsageValue);
        sb.append(", normalUsageValue=");
        sb.append(normalUsageValue);
        sb.append(", heavyUsageValue=");
        sb.append(heavyUsageValue);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UsageActivityRange toEntityModel()
    {
        UsageActivityRangeImpl usageActivityRangeImpl = new UsageActivityRangeImpl();
        usageActivityRangeImpl.setCompanyId(companyId);
        usageActivityRangeImpl.setActivityRangeID(activityRangeID);
        usageActivityRangeImpl.setActivityID(activityID);
        if (activityRangePeriod == null)
        {
            usageActivityRangeImpl.setActivityRangePeriod("");
        }
        else
        {
            usageActivityRangeImpl.setActivityRangePeriod(activityRangePeriod);
        }
        usageActivityRangeImpl.setLowUsageValue(lowUsageValue);
        usageActivityRangeImpl.setNormalUsageValue(normalUsageValue);
        usageActivityRangeImpl.setHeavyUsageValue(heavyUsageValue);
        usageActivityRangeImpl.resetOriginalValues();
        return usageActivityRangeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        activityRangeID = objectInput.readLong();
        activityID = objectInput.readInt();
        activityRangePeriod = objectInput.readUTF();
        lowUsageValue = objectInput.readInt();
        normalUsageValue = objectInput.readInt();
        heavyUsageValue = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(activityRangeID);
        objectOutput.writeInt(activityID);
        if (activityRangePeriod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityRangePeriod);
        }
        objectOutput.writeInt(lowUsageValue);
        objectOutput.writeInt(normalUsageValue);
        objectOutput.writeInt(heavyUsageValue);
    }

    public long companyId;
    public long activityRangeID;
    public int activityID;
    public String activityRangePeriod;
    public int lowUsageValue;
    public int normalUsageValue;
    public int heavyUsageValue;
}