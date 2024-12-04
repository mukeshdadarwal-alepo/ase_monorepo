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

import com.alepo.se.crm.rc.model.RatePlan;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing RatePlan in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RatePlanCacheModel implements CacheModel<RatePlan>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RatePlanCacheModel))
        {
            return false;
        }
        RatePlanCacheModel ratePlanCacheModel = (RatePlanCacheModel) object;
        if (ratePlanIndex == ratePlanCacheModel.ratePlanIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ratePlanIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(53);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ratePlanIndex=");
        sb.append(ratePlanIndex);
        sb.append(", name=");
        sb.append(name);
        sb.append(", ratingGroupIdentifier=");
        sb.append(ratingGroupIdentifier);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", serviceUnitType=");
        sb.append(serviceUnitType);
        sb.append(", quota=");
        sb.append(quota);
        sb.append(", quotaUnit=");
        sb.append(quotaUnit);
        sb.append(", quotaThreshold=");
        sb.append(quotaThreshold);
        sb.append(", quotaThresholdUnit=");
        sb.append(quotaThresholdUnit);
        sb.append(", ratingMethod=");
        sb.append(ratingMethod);
        sb.append(", isActive=");
        sb.append(isActive);
        sb.append(", balanceexpiryaction=");
        sb.append(balanceexpiryaction);
        sb.append(", redirectAddressType=");
        sb.append(redirectAddressType);
        sb.append(", redirectAddress=");
        sb.append(redirectAddress);
        sb.append(", restrictionFilterRule=");
        sb.append(restrictionFilterRule);
        sb.append(", restrictionFilterID=");
        sb.append(restrictionFilterID);
        sb.append(", description=");
        sb.append(description);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", chargeChild=");
        sb.append(chargeChild);
        sb.append(", chargeParent=");
        sb.append(chargeParent);
        sb.append(", timeQuota=");
        sb.append(timeQuota);
        sb.append(", timeQuotaThreshold=");
        sb.append(timeQuotaThreshold);
        sb.append(", volumeQuotaThreshold=");
        sb.append(volumeQuotaThreshold);
        sb.append(", volumeQuota=");
        sb.append(volumeQuota);
        sb.append(", isPcrf=");
        sb.append(isPcrf);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RatePlan toEntityModel()
    {
        RatePlanImpl ratePlanImpl = new RatePlanImpl();
        ratePlanImpl.setCompanyId(companyId);
        ratePlanImpl.setRatePlanIndex(ratePlanIndex);
        if (name == null)
        {
            ratePlanImpl.setName("");
        }
        else
        {
            ratePlanImpl.setName(name);
        }
        ratePlanImpl.setRatingGroupIdentifier(ratingGroupIdentifier);
        ratePlanImpl.setServiceIdentifier(serviceIdentifier);
        if (serviceUnitType == null)
        {
            ratePlanImpl.setServiceUnitType("");
        }
        else
        {
            ratePlanImpl.setServiceUnitType(serviceUnitType);
        }
        ratePlanImpl.setQuota(quota);
        ratePlanImpl.setQuotaUnit(quotaUnit);
        ratePlanImpl.setQuotaThreshold(quotaThreshold);
        ratePlanImpl.setQuotaThresholdUnit(quotaThresholdUnit);
        ratePlanImpl.setRatingMethod(ratingMethod);
        ratePlanImpl.setIsActive(isActive);
        ratePlanImpl.setBalanceexpiryaction(balanceexpiryaction);
        ratePlanImpl.setRedirectAddressType(redirectAddressType);
        if (redirectAddress == null)
        {
            ratePlanImpl.setRedirectAddress("");
        }
        else
        {
            ratePlanImpl.setRedirectAddress(redirectAddress);
        }
        if (restrictionFilterRule == null)
        {
            ratePlanImpl.setRestrictionFilterRule("");
        }
        else
        {
            ratePlanImpl.setRestrictionFilterRule(restrictionFilterRule);
        }
        if (restrictionFilterID == null)
        {
            ratePlanImpl.setRestrictionFilterID("");
        }
        else
        {
            ratePlanImpl.setRestrictionFilterID(restrictionFilterID);
        }
        if (description == null)
        {
            ratePlanImpl.setDescription("");
        }
        else
        {
            ratePlanImpl.setDescription(description);
        }
        ratePlanImpl.setAffiliateIndex(affiliateIndex);
        ratePlanImpl.setChargeChild(chargeChild);
        ratePlanImpl.setChargeParent(chargeParent);
        ratePlanImpl.setTimeQuota(timeQuota);
        ratePlanImpl.setTimeQuotaThreshold(timeQuotaThreshold);
        ratePlanImpl.setVolumeQuotaThreshold(volumeQuotaThreshold);
        ratePlanImpl.setVolumeQuota(volumeQuota);
        ratePlanImpl.setIsPcrf(isPcrf);
        ratePlanImpl.resetOriginalValues();
        return ratePlanImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ratePlanIndex = objectInput.readLong();
        name = objectInput.readUTF();
        ratingGroupIdentifier = objectInput.readInt();
        serviceIdentifier = objectInput.readInt();
        serviceUnitType = objectInput.readUTF();
        quota = objectInput.readDouble();
        quotaUnit = objectInput.readInt();
        quotaThreshold = objectInput.readDouble();
        quotaThresholdUnit = objectInput.readInt();
        ratingMethod = objectInput.readInt();
        isActive = objectInput.readInt();
        balanceexpiryaction = objectInput.readInt();
        redirectAddressType = objectInput.readInt();
        redirectAddress = objectInput.readUTF();
        restrictionFilterRule = objectInput.readUTF();
        restrictionFilterID = objectInput.readUTF();
        description = objectInput.readUTF();
        affiliateIndex = objectInput.readInt();
        chargeChild = objectInput.readBoolean();
        chargeParent = objectInput.readBoolean();
        timeQuota = objectInput.readInt();
        timeQuotaThreshold = objectInput.readInt();
        volumeQuotaThreshold = objectInput.readInt();
        volumeQuota = objectInput.readInt();
        isPcrf = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ratePlanIndex);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        objectOutput.writeInt(ratingGroupIdentifier);
        objectOutput.writeInt(serviceIdentifier);
        if (serviceUnitType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceUnitType);
        }
        objectOutput.writeDouble(quota);
        objectOutput.writeInt(quotaUnit);
        objectOutput.writeDouble(quotaThreshold);
        objectOutput.writeInt(quotaThresholdUnit);
        objectOutput.writeInt(ratingMethod);
        objectOutput.writeInt(isActive);
        objectOutput.writeInt(balanceexpiryaction);
        objectOutput.writeInt(redirectAddressType);
        if (redirectAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(redirectAddress);
        }
        if (restrictionFilterRule == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(restrictionFilterRule);
        }
        if (restrictionFilterID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(restrictionFilterID);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(affiliateIndex);
        objectOutput.writeBoolean(chargeChild);
        objectOutput.writeBoolean(chargeParent);
        objectOutput.writeInt(timeQuota);
        objectOutput.writeInt(timeQuotaThreshold);
        objectOutput.writeInt(volumeQuotaThreshold);
        objectOutput.writeInt(volumeQuota);
        objectOutput.writeInt(isPcrf);
    }

    public long companyId;
    public long ratePlanIndex;
    public String name;
    public int ratingGroupIdentifier;
    public int serviceIdentifier;
    public String serviceUnitType;
    public double quota;
    public int quotaUnit;
    public double quotaThreshold;
    public int quotaThresholdUnit;
    public int ratingMethod;
    public int isActive;
    public int balanceexpiryaction;
    public int redirectAddressType;
    public String redirectAddress;
    public String restrictionFilterRule;
    public String restrictionFilterID;
    public String description;
    public int affiliateIndex;
    public boolean chargeChild;
    public boolean chargeParent;
    public int timeQuota;
    public int timeQuotaThreshold;
    public int volumeQuotaThreshold;
    public int volumeQuota;
    public int isPcrf;
}