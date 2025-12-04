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

import com.alepo.se.crm.pc.model.PackageAdvisor;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PackageAdvisor in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PackageAdvisorCacheModel implements CacheModel<PackageAdvisor>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PackageAdvisorCacheModel))
        {
            return false;
        }
        PackageAdvisorCacheModel packageAdvisorCacheModel = (PackageAdvisorCacheModel) object;
        if (packageAdvisorID == packageAdvisorCacheModel.packageAdvisorID)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, packageAdvisorID);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", packageAdvisorID=");
        sb.append(packageAdvisorID);
        sb.append(", planID=");
        sb.append(planID);
        sb.append(", minUsageIndicator=");
        sb.append(minUsageIndicator);
        sb.append(", maxUsageIndicator=");
        sb.append(maxUsageIndicator);
        sb.append(", usageIndicatorUnit=");
        sb.append(usageIndicatorUnit);
        sb.append(", minBandwidthIndicator=");
        sb.append(minBandwidthIndicator);
        sb.append(", maxBandwidthIndicator=");
        sb.append(maxBandwidthIndicator);
        sb.append(", bandwidthUnit=");
        sb.append(bandwidthUnit);
        sb.append(", SuitablePlanPeriod=");
        sb.append(SuitablePlanPeriod);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PackageAdvisor toEntityModel()
    {
        PackageAdvisorImpl packageAdvisorImpl = new PackageAdvisorImpl();
        packageAdvisorImpl.setCompanyId(companyId);
        packageAdvisorImpl.setPackageAdvisorID(packageAdvisorID);
        packageAdvisorImpl.setPlanID(planID);
        packageAdvisorImpl.setMinUsageIndicator(minUsageIndicator);
        packageAdvisorImpl.setMaxUsageIndicator(maxUsageIndicator);
        if (usageIndicatorUnit == null)
        {
            packageAdvisorImpl.setUsageIndicatorUnit("");
        }
        else
        {
            packageAdvisorImpl.setUsageIndicatorUnit(usageIndicatorUnit);
        }
        packageAdvisorImpl.setMinBandwidthIndicator(minBandwidthIndicator);
        packageAdvisorImpl.setMaxBandwidthIndicator(maxBandwidthIndicator);
        if (bandwidthUnit == null)
        {
            packageAdvisorImpl.setBandwidthUnit("");
        }
        else
        {
            packageAdvisorImpl.setBandwidthUnit(bandwidthUnit);
        }
        if (SuitablePlanPeriod == null)
        {
            packageAdvisorImpl.setSuitablePlanPeriod("");
        }
        else
        {
            packageAdvisorImpl.setSuitablePlanPeriod(SuitablePlanPeriod);
        }
        packageAdvisorImpl.resetOriginalValues();
        return packageAdvisorImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        packageAdvisorID = objectInput.readLong();
        planID = objectInput.readInt();
        minUsageIndicator = objectInput.readDouble();
        maxUsageIndicator = objectInput.readDouble();
        usageIndicatorUnit = objectInput.readUTF();
        minBandwidthIndicator = objectInput.readInt();
        maxBandwidthIndicator = objectInput.readInt();
        bandwidthUnit = objectInput.readUTF();
        SuitablePlanPeriod = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(packageAdvisorID);
        objectOutput.writeInt(planID);
        objectOutput.writeDouble(minUsageIndicator);
        objectOutput.writeDouble(maxUsageIndicator);
        if (usageIndicatorUnit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(usageIndicatorUnit);
        }
        objectOutput.writeInt(minBandwidthIndicator);
        objectOutput.writeInt(maxBandwidthIndicator);
        if (bandwidthUnit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bandwidthUnit);
        }
        if (SuitablePlanPeriod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(SuitablePlanPeriod);
        }
    }

    public long companyId;
    public long packageAdvisorID;
    public int planID;
    public double minUsageIndicator;
    public double maxUsageIndicator;
    public String usageIndicatorUnit;
    public int minBandwidthIndicator;
    public int maxBandwidthIndicator;
    public String bandwidthUnit;
    public String SuitablePlanPeriod;
}