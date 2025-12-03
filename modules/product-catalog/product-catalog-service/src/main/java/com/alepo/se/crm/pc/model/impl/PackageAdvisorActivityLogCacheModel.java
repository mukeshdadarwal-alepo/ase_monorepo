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

import com.alepo.se.crm.pc.model.PackageAdvisorActivityLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PackageAdvisorActivityLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PackageAdvisorActivityLogCacheModel implements CacheModel<PackageAdvisorActivityLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PackageAdvisorActivityLogCacheModel))
        {
            return false;
        }
        PackageAdvisorActivityLogCacheModel packageAdvisorActivityLogCacheModel = (PackageAdvisorActivityLogCacheModel) object;
        if (packageAdvisorActivityLogID == packageAdvisorActivityLogCacheModel.packageAdvisorActivityLogID)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, packageAdvisorActivityLogID);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", packageAdvisorActivityLogID=");
        sb.append(packageAdvisorActivityLogID);
        sb.append(", packageAdvisorLogIndex=");
        sb.append(packageAdvisorLogIndex);
        sb.append(", activityName=");
        sb.append(activityName);
        sb.append(", ActivityUsageValue=");
        sb.append(ActivityUsageValue);
        sb.append(", activityUsagePeriod=");
        sb.append(activityUsagePeriod);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PackageAdvisorActivityLog toEntityModel()
    {
        PackageAdvisorActivityLogImpl packageAdvisorActivityLogImpl = new PackageAdvisorActivityLogImpl();
        packageAdvisorActivityLogImpl.setCompanyId(companyId);
        packageAdvisorActivityLogImpl.setPackageAdvisorActivityLogID(packageAdvisorActivityLogID);
        packageAdvisorActivityLogImpl.setPackageAdvisorLogIndex(packageAdvisorLogIndex);
        if (activityName == null)
        {
            packageAdvisorActivityLogImpl.setActivityName("");
        }
        else
        {
            packageAdvisorActivityLogImpl.setActivityName(activityName);
        }
        packageAdvisorActivityLogImpl.setActivityUsageValue(ActivityUsageValue);
        if (activityUsagePeriod == null)
        {
            packageAdvisorActivityLogImpl.setActivityUsagePeriod("");
        }
        else
        {
            packageAdvisorActivityLogImpl.setActivityUsagePeriod(activityUsagePeriod);
        }
        packageAdvisorActivityLogImpl.resetOriginalValues();
        return packageAdvisorActivityLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        packageAdvisorActivityLogID = objectInput.readLong();
        packageAdvisorLogIndex = objectInput.readLong();
        activityName = objectInput.readUTF();
        ActivityUsageValue = objectInput.readInt();
        activityUsagePeriod = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(packageAdvisorActivityLogID);
        objectOutput.writeLong(packageAdvisorLogIndex);
        if (activityName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityName);
        }
        objectOutput.writeInt(ActivityUsageValue);
        if (activityUsagePeriod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityUsagePeriod);
        }
    }

    public long companyId;
    public long packageAdvisorActivityLogID;
    public long packageAdvisorLogIndex;
    public String activityName;
    public int ActivityUsageValue;
    public String activityUsagePeriod;
}