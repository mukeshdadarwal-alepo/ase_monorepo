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

import com.alepo.se.crm.rc.model.TieredTariff;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TieredTariff in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TieredTariffCacheModel implements CacheModel<TieredTariff>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TieredTariffCacheModel))
        {
            return false;
        }
        TieredTariffCacheModel tieredTariffCacheModel = (TieredTariffCacheModel) object;
        if (tieredTariffIndex == tieredTariffCacheModel.tieredTariffIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, tieredTariffIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", tieredTariffIndex=");
        sb.append(tieredTariffIndex);
        sb.append(", tieredTariffPolicyIndex=");
        sb.append(tieredTariffPolicyIndex);
        sb.append(", timeOnline=");
        sb.append(timeOnline);
        sb.append(", tier=");
        sb.append(tier);
        sb.append(", tierUnit=");
        sb.append(tierUnit);
        sb.append(", ratePlanIndex=");
        sb.append(ratePlanIndex);
        sb.append(", fixedCharge=");
        sb.append(fixedCharge);
        sb.append(", bankForFixedCharge=");
        sb.append(bankForFixedCharge);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TieredTariff toEntityModel()
    {
        TieredTariffImpl tieredTariffImpl = new TieredTariffImpl();
        tieredTariffImpl.setCompanyId(companyId);
        tieredTariffImpl.setTieredTariffIndex(tieredTariffIndex);
        tieredTariffImpl.setTieredTariffPolicyIndex(tieredTariffPolicyIndex);
        tieredTariffImpl.setTimeOnline(timeOnline);
        tieredTariffImpl.setTier(tier);
        tieredTariffImpl.setTierUnit(tierUnit);
        tieredTariffImpl.setRatePlanIndex(ratePlanIndex);
        tieredTariffImpl.setFixedCharge(fixedCharge);
        tieredTariffImpl.setBankForFixedCharge(bankForFixedCharge);
        tieredTariffImpl.resetOriginalValues();
        return tieredTariffImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        tieredTariffIndex = objectInput.readLong();
        tieredTariffPolicyIndex = objectInput.readInt();
        timeOnline = objectInput.readInt();
        tier = objectInput.readDouble();
        tierUnit = objectInput.readInt();
        ratePlanIndex = objectInput.readInt();
        fixedCharge = objectInput.readDouble();
        bankForFixedCharge = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(tieredTariffIndex);
        objectOutput.writeInt(tieredTariffPolicyIndex);
        objectOutput.writeInt(timeOnline);
        objectOutput.writeDouble(tier);
        objectOutput.writeInt(tierUnit);
        objectOutput.writeInt(ratePlanIndex);
        objectOutput.writeDouble(fixedCharge);
        objectOutput.writeInt(bankForFixedCharge);
    }

    public long companyId;
    public long tieredTariffIndex;
    public int tieredTariffPolicyIndex;
    public int timeOnline;
    public double tier;
    public int tierUnit;
    public int ratePlanIndex;
    public double fixedCharge;
    public int bankForFixedCharge;
}