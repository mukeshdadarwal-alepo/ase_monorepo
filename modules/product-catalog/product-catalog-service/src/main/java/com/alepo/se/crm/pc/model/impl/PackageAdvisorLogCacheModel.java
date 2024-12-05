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

import com.alepo.se.crm.pc.model.PackageAdvisorLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PackageAdvisorLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PackageAdvisorLogCacheModel implements CacheModel<PackageAdvisorLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PackageAdvisorLogCacheModel))
        {
            return false;
        }
        PackageAdvisorLogCacheModel packageAdvisorLogCacheModel = (PackageAdvisorLogCacheModel) object;
        if (packageAdvisorLogIndex == packageAdvisorLogCacheModel.packageAdvisorLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, packageAdvisorLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", packageAdvisorLogIndex=");
        sb.append(packageAdvisorLogIndex);
        sb.append(", sessionID=");
        sb.append(sessionID);
        sb.append(", userID=");
        sb.append(userID);
        sb.append(", totalUsage=");
        sb.append(totalUsage);
        sb.append(", inputPlanPeriod=");
        sb.append(inputPlanPeriod);
        sb.append(", inputBillType=");
        sb.append(inputBillType);
        sb.append(", timestamp=");
        sb.append(timestamp);
        sb.append(", suggestedPlanList=");
        sb.append(suggestedPlanList);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PackageAdvisorLog toEntityModel()
    {
        PackageAdvisorLogImpl packageAdvisorLogImpl = new PackageAdvisorLogImpl();
        packageAdvisorLogImpl.setCompanyId(companyId);
        packageAdvisorLogImpl.setPackageAdvisorLogIndex(packageAdvisorLogIndex);
        if (sessionID == null)
        {
            packageAdvisorLogImpl.setSessionID("");
        }
        else
        {
            packageAdvisorLogImpl.setSessionID(sessionID);
        }
        packageAdvisorLogImpl.setUserID(userID);
        packageAdvisorLogImpl.setTotalUsage(totalUsage);
        if (inputPlanPeriod == null)
        {
            packageAdvisorLogImpl.setInputPlanPeriod("");
        }
        else
        {
            packageAdvisorLogImpl.setInputPlanPeriod(inputPlanPeriod);
        }
        if (inputBillType == null)
        {
            packageAdvisorLogImpl.setInputBillType("");
        }
        else
        {
            packageAdvisorLogImpl.setInputBillType(inputBillType);
        }
        if (timestamp == Long.MIN_VALUE)
        {
            packageAdvisorLogImpl.setTimestamp(null);
        }
        else
        {
            packageAdvisorLogImpl.setTimestamp(new Date(timestamp));
        }
        if (suggestedPlanList == null)
        {
            packageAdvisorLogImpl.setSuggestedPlanList("");
        }
        else
        {
            packageAdvisorLogImpl.setSuggestedPlanList(suggestedPlanList);
        }
        packageAdvisorLogImpl.resetOriginalValues();
        return packageAdvisorLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        packageAdvisorLogIndex = objectInput.readLong();
        sessionID = objectInput.readUTF();
        userID = objectInput.readInt();
        totalUsage = objectInput.readInt();
        inputPlanPeriod = objectInput.readUTF();
        inputBillType = objectInput.readUTF();
        timestamp = objectInput.readLong();
        suggestedPlanList = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(packageAdvisorLogIndex);
        if (sessionID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sessionID);
        }
        objectOutput.writeInt(userID);
        objectOutput.writeInt(totalUsage);
        if (inputPlanPeriod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputPlanPeriod);
        }
        if (inputBillType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputBillType);
        }
        objectOutput.writeLong(timestamp);
        if (suggestedPlanList == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(suggestedPlanList);
        }
    }

    public long companyId;
    public long packageAdvisorLogIndex;
    public String sessionID;
    public int userID;
    public int totalUsage;
    public String inputPlanPeriod;
    public String inputBillType;
    public long timestamp;
    public String suggestedPlanList;
}