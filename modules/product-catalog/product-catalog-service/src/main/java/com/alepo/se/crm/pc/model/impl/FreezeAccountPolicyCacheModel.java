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

import com.alepo.se.crm.pc.model.FreezeAccountPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing FreezeAccountPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class FreezeAccountPolicyCacheModel implements CacheModel<FreezeAccountPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof FreezeAccountPolicyCacheModel))
        {
            return false;
        }
        FreezeAccountPolicyCacheModel freezeAccountPolicyCacheModel = (FreezeAccountPolicyCacheModel) object;
        if (freezeAccountPolicyIndex == freezeAccountPolicyCacheModel.freezeAccountPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, freezeAccountPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", freezeAccountPolicyIndex=");
        sb.append(freezeAccountPolicyIndex);
        sb.append(", freezeAccountPolicyName=");
        sb.append(freezeAccountPolicyName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", maxFreezePeriod=");
        sb.append(maxFreezePeriod);
        sb.append(", minInterval=");
        sb.append(minInterval);
        sb.append(", maxTimesInYear=");
        sb.append(maxTimesInYear);
        sb.append(", fixedFreezeFee=");
        sb.append(fixedFreezeFee);
        sb.append(", glCodeForFixedFreezeFee=");
        sb.append(glCodeForFixedFreezeFee);
        sb.append(", active=");
        sb.append(active);
        sb.append(", freezeFeePerBillingCycle=");
        sb.append(freezeFeePerBillingCycle);
        sb.append(", glCodePerBillingCycle=");
        sb.append(glCodePerBillingCycle);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public FreezeAccountPolicy toEntityModel()
    {
        FreezeAccountPolicyImpl freezeAccountPolicyImpl = new FreezeAccountPolicyImpl();
        freezeAccountPolicyImpl.setCompanyId(companyId);
        freezeAccountPolicyImpl.setFreezeAccountPolicyIndex(freezeAccountPolicyIndex);
        if (freezeAccountPolicyName == null)
        {
            freezeAccountPolicyImpl.setFreezeAccountPolicyName("");
        }
        else
        {
            freezeAccountPolicyImpl.setFreezeAccountPolicyName(freezeAccountPolicyName);
        }
        if (description == null)
        {
            freezeAccountPolicyImpl.setDescription("");
        }
        else
        {
            freezeAccountPolicyImpl.setDescription(description);
        }
        freezeAccountPolicyImpl.setMaxFreezePeriod(maxFreezePeriod);
        freezeAccountPolicyImpl.setMinInterval(minInterval);
        freezeAccountPolicyImpl.setMaxTimesInYear(maxTimesInYear);
        freezeAccountPolicyImpl.setFixedFreezeFee(fixedFreezeFee);
        freezeAccountPolicyImpl.setGlCodeForFixedFreezeFee(glCodeForFixedFreezeFee);
        freezeAccountPolicyImpl.setActive(active);
        freezeAccountPolicyImpl.setFreezeFeePerBillingCycle(freezeFeePerBillingCycle);
        freezeAccountPolicyImpl.setGlCodePerBillingCycle(glCodePerBillingCycle);
        freezeAccountPolicyImpl.resetOriginalValues();
        return freezeAccountPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        freezeAccountPolicyIndex = objectInput.readLong();
        freezeAccountPolicyName = objectInput.readUTF();
        description = objectInput.readUTF();
        maxFreezePeriod = objectInput.readInt();
        minInterval = objectInput.readInt();
        maxTimesInYear = objectInput.readInt();
        fixedFreezeFee = objectInput.readDouble();
        glCodeForFixedFreezeFee = objectInput.readInt();
        active = objectInput.readBoolean();
        freezeFeePerBillingCycle = objectInput.readDouble();
        glCodePerBillingCycle = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(freezeAccountPolicyIndex);
        if (freezeAccountPolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(freezeAccountPolicyName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(maxFreezePeriod);
        objectOutput.writeInt(minInterval);
        objectOutput.writeInt(maxTimesInYear);
        objectOutput.writeDouble(fixedFreezeFee);
        objectOutput.writeInt(glCodeForFixedFreezeFee);
        objectOutput.writeBoolean(active);
        objectOutput.writeDouble(freezeFeePerBillingCycle);
        objectOutput.writeInt(glCodePerBillingCycle);
    }

    public long companyId;
    public long freezeAccountPolicyIndex;
    public String freezeAccountPolicyName;
    public String description;
    public int maxFreezePeriod;
    public int minInterval;
    public int maxTimesInYear;
    public double fixedFreezeFee;
    public int glCodeForFixedFreezeFee;
    public boolean active;
    public double freezeFeePerBillingCycle;
    public int glCodePerBillingCycle;
}