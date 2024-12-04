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

import com.alepo.se.crm.rc.model.TieredTariffPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TieredTariffPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TieredTariffPolicyCacheModel implements CacheModel<TieredTariffPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TieredTariffPolicyCacheModel))
        {
            return false;
        }
        TieredTariffPolicyCacheModel tieredTariffPolicyCacheModel = (TieredTariffPolicyCacheModel) object;
        if (tieredTariffPolicyIndex == tieredTariffPolicyCacheModel.tieredTariffPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, tieredTariffPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", tieredTariffPolicyIndex=");
        sb.append(tieredTariffPolicyIndex);
        sb.append(", name=");
        sb.append(name);
        sb.append(", description=");
        sb.append(description);
        sb.append(", countFreeTime=");
        sb.append(countFreeTime);
        sb.append(", accumulation=");
        sb.append(accumulation);
        sb.append(", nonAccumulated=");
        sb.append(nonAccumulated);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", ratingGroupidentifier=");
        sb.append(ratingGroupidentifier);
        sb.append(", isActive=");
        sb.append(isActive);
        sb.append(", usageAccumulator=");
        sb.append(usageAccumulator);
        sb.append(", serviceUnitType=");
        sb.append(serviceUnitType);
        sb.append(", isPcrf=");
        sb.append(isPcrf);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TieredTariffPolicy toEntityModel()
    {
        TieredTariffPolicyImpl tieredTariffPolicyImpl = new TieredTariffPolicyImpl();
        tieredTariffPolicyImpl.setCompanyId(companyId);
        tieredTariffPolicyImpl.setTieredTariffPolicyIndex(tieredTariffPolicyIndex);
        if (name == null)
        {
            tieredTariffPolicyImpl.setName("");
        }
        else
        {
            tieredTariffPolicyImpl.setName(name);
        }
        if (description == null)
        {
            tieredTariffPolicyImpl.setDescription("");
        }
        else
        {
            tieredTariffPolicyImpl.setDescription(description);
        }
        tieredTariffPolicyImpl.setCountFreeTime(countFreeTime);
        tieredTariffPolicyImpl.setAccumulation(accumulation);
        tieredTariffPolicyImpl.setNonAccumulated(nonAccumulated);
        tieredTariffPolicyImpl.setAffiliateIndex(affiliateIndex);
        tieredTariffPolicyImpl.setServiceIdentifier(serviceIdentifier);
        tieredTariffPolicyImpl.setRatingGroupidentifier(ratingGroupidentifier);
        tieredTariffPolicyImpl.setIsActive(isActive);
        if (usageAccumulator == null)
        {
            tieredTariffPolicyImpl.setUsageAccumulator("");
        }
        else
        {
            tieredTariffPolicyImpl.setUsageAccumulator(usageAccumulator);
        }
        if (serviceUnitType == null)
        {
            tieredTariffPolicyImpl.setServiceUnitType("");
        }
        else
        {
            tieredTariffPolicyImpl.setServiceUnitType(serviceUnitType);
        }
        tieredTariffPolicyImpl.setIsPcrf(isPcrf);
        tieredTariffPolicyImpl.resetOriginalValues();
        return tieredTariffPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        tieredTariffPolicyIndex = objectInput.readLong();
        name = objectInput.readUTF();
        description = objectInput.readUTF();
        countFreeTime = objectInput.readInt();
        accumulation = objectInput.readInt();
        nonAccumulated = objectInput.readBoolean();
        affiliateIndex = objectInput.readInt();
        serviceIdentifier = objectInput.readInt();
        ratingGroupidentifier = objectInput.readInt();
        isActive = objectInput.readInt();
        usageAccumulator = objectInput.readUTF();
        serviceUnitType = objectInput.readUTF();
        isPcrf = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(tieredTariffPolicyIndex);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(countFreeTime);
        objectOutput.writeInt(accumulation);
        objectOutput.writeBoolean(nonAccumulated);
        objectOutput.writeInt(affiliateIndex);
        objectOutput.writeInt(serviceIdentifier);
        objectOutput.writeInt(ratingGroupidentifier);
        objectOutput.writeInt(isActive);
        if (usageAccumulator == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(usageAccumulator);
        }
        if (serviceUnitType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceUnitType);
        }
        objectOutput.writeInt(isPcrf);
    }

    public long companyId;
    public long tieredTariffPolicyIndex;
    public String name;
    public String description;
    public int countFreeTime;
    public int accumulation;
    public boolean nonAccumulated;
    public int affiliateIndex;
    public int serviceIdentifier;
    public int ratingGroupidentifier;
    public int isActive;
    public String usageAccumulator;
    public String serviceUnitType;
    public int isPcrf;
}