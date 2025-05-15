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

import com.alepo.se.crm.pc.model.InternetUsageActivity;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing InternetUsageActivity in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InternetUsageActivityCacheModel implements CacheModel<InternetUsageActivity>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InternetUsageActivityCacheModel))
        {
            return false;
        }
        InternetUsageActivityCacheModel internetUsageActivityCacheModel = (InternetUsageActivityCacheModel) object;
        if (activityID == internetUsageActivityCacheModel.activityID)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, activityID);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", activityID=");
        sb.append(activityID);
        sb.append(", activityGroupID=");
        sb.append(activityGroupID);
        sb.append(", activityName=");
        sb.append(activityName);
        sb.append(", activityUnitName=");
        sb.append(activityUnitName);
        sb.append(", activityDescription=");
        sb.append(activityDescription);
        sb.append(", usageCalcFactor=");
        sb.append(usageCalcFactor);
        sb.append(", calcFactorDataUnit=");
        sb.append(calcFactorDataUnit);
        sb.append(", usageCalcFactorInBytes=");
        sb.append(usageCalcFactorInBytes);
        sb.append(", isActive=");
        sb.append(isActive);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InternetUsageActivity toEntityModel()
    {
        InternetUsageActivityImpl internetUsageActivityImpl = new InternetUsageActivityImpl();
        internetUsageActivityImpl.setCompanyId(companyId);
        internetUsageActivityImpl.setActivityID(activityID);
        if (activityGroupID == null)
        {
            internetUsageActivityImpl.setActivityGroupID("");
        }
        else
        {
            internetUsageActivityImpl.setActivityGroupID(activityGroupID);
        }
        if (activityName == null)
        {
            internetUsageActivityImpl.setActivityName("");
        }
        else
        {
            internetUsageActivityImpl.setActivityName(activityName);
        }
        if (activityUnitName == null)
        {
            internetUsageActivityImpl.setActivityUnitName("");
        }
        else
        {
            internetUsageActivityImpl.setActivityUnitName(activityUnitName);
        }
        if (activityDescription == null)
        {
            internetUsageActivityImpl.setActivityDescription("");
        }
        else
        {
            internetUsageActivityImpl.setActivityDescription(activityDescription);
        }
        internetUsageActivityImpl.setUsageCalcFactor(usageCalcFactor);
        if (calcFactorDataUnit == null)
        {
            internetUsageActivityImpl.setCalcFactorDataUnit("");
        }
        else
        {
            internetUsageActivityImpl.setCalcFactorDataUnit(calcFactorDataUnit);
        }
        internetUsageActivityImpl.setUsageCalcFactorInBytes(usageCalcFactorInBytes);
        internetUsageActivityImpl.setIsActive(isActive);
        internetUsageActivityImpl.resetOriginalValues();
        return internetUsageActivityImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        activityID = objectInput.readLong();
        activityGroupID = objectInput.readUTF();
        activityName = objectInput.readUTF();
        activityUnitName = objectInput.readUTF();
        activityDescription = objectInput.readUTF();
        usageCalcFactor = objectInput.readInt();
        calcFactorDataUnit = objectInput.readUTF();
        usageCalcFactorInBytes = objectInput.readLong();
        isActive = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(activityID);
        if (activityGroupID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityGroupID);
        }
        if (activityName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityName);
        }
        if (activityUnitName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityUnitName);
        }
        if (activityDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(activityDescription);
        }
        objectOutput.writeInt(usageCalcFactor);
        if (calcFactorDataUnit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(calcFactorDataUnit);
        }
        objectOutput.writeLong(usageCalcFactorInBytes);
        objectOutput.writeBoolean(isActive);
    }

    public long companyId;
    public long activityID;
    public String activityGroupID;
    public String activityName;
    public String activityUnitName;
    public String activityDescription;
    public int usageCalcFactor;
    public String calcFactorDataUnit;
    public long usageCalcFactorInBytes;
    public boolean isActive;
}