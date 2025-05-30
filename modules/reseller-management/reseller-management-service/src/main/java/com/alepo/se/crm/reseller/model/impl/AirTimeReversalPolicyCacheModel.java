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
package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.reseller.model.AirTimeReversalPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing AirTimeReversalPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AirTimeReversalPolicyCacheModel implements CacheModel<AirTimeReversalPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AirTimeReversalPolicyCacheModel))
        {
            return false;
        }
        AirTimeReversalPolicyCacheModel airTimeReversalPolicyCacheModel = (AirTimeReversalPolicyCacheModel) object;
        if (airtimeReversalPolicyIndex == airTimeReversalPolicyCacheModel.airtimeReversalPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, airtimeReversalPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", airtimeReversalPolicyIndex=");
        sb.append(airtimeReversalPolicyIndex);
        sb.append(", policyName=");
        sb.append(policyName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", reversalTimeLimit=");
        sb.append(reversalTimeLimit);
        sb.append(", reversalTimeUnit=");
        sb.append(reversalTimeUnit);
        sb.append(", limitPerDay=");
        sb.append(limitPerDay);
        sb.append(", limitPerMonth=");
        sb.append(limitPerMonth);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AirTimeReversalPolicy toEntityModel()
    {
        AirTimeReversalPolicyImpl airTimeReversalPolicyImpl = new AirTimeReversalPolicyImpl();
        airTimeReversalPolicyImpl.setCompanyId(companyId);
        airTimeReversalPolicyImpl.setAirtimeReversalPolicyIndex(airtimeReversalPolicyIndex);
        if (policyName == null)
        {
            airTimeReversalPolicyImpl.setPolicyName("");
        }
        else
        {
            airTimeReversalPolicyImpl.setPolicyName(policyName);
        }
        if (description == null)
        {
            airTimeReversalPolicyImpl.setDescription("");
        }
        else
        {
            airTimeReversalPolicyImpl.setDescription(description);
        }
        airTimeReversalPolicyImpl.setReversalTimeLimit(reversalTimeLimit);
        airTimeReversalPolicyImpl.setReversalTimeUnit(reversalTimeUnit);
        airTimeReversalPolicyImpl.setLimitPerDay(limitPerDay);
        airTimeReversalPolicyImpl.setLimitPerMonth(limitPerMonth);
        airTimeReversalPolicyImpl.setAffiliateIndex(affiliateIndex);
        airTimeReversalPolicyImpl.resetOriginalValues();
        return airTimeReversalPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        airtimeReversalPolicyIndex = objectInput.readLong();
        policyName = objectInput.readUTF();
        description = objectInput.readUTF();
        reversalTimeLimit = objectInput.readLong();
        reversalTimeUnit = objectInput.readInt();
        limitPerDay = objectInput.readLong();
        limitPerMonth = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(airtimeReversalPolicyIndex);
        if (policyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(policyName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeLong(reversalTimeLimit);
        objectOutput.writeInt(reversalTimeUnit);
        objectOutput.writeLong(limitPerDay);
        objectOutput.writeLong(limitPerMonth);
        objectOutput.writeLong(affiliateIndex);
    }

    public long companyId;
    public long airtimeReversalPolicyIndex;
    public String policyName;
    public String description;
    public long reversalTimeLimit;
    public int reversalTimeUnit;
    public long limitPerDay;
    public long limitPerMonth;
    public long affiliateIndex;
}