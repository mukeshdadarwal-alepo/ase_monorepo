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

import com.alepo.se.crm.pc.model.RolloverPolicies;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing RolloverPolicies in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RolloverPoliciesCacheModel implements CacheModel<RolloverPolicies>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RolloverPoliciesCacheModel))
        {
            return false;
        }
        RolloverPoliciesCacheModel rolloverPoliciesCacheModel = (RolloverPoliciesCacheModel) object;
        if (rolloverPolicyIndex == rolloverPoliciesCacheModel.rolloverPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, rolloverPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", rolloverPolicyIndex=");
        sb.append(rolloverPolicyIndex);
        sb.append(", rolloverPolicyName=");
        sb.append(rolloverPolicyName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", bankCategory=");
        sb.append(bankCategory);
        sb.append(", rolloverAmountType=");
        sb.append(rolloverAmountType);
        sb.append(", rolloverAmount=");
        sb.append(rolloverAmount);
        sb.append(", carryForwardRolloverAmountInto=");
        sb.append(carryForwardRolloverAmountInto);
        sb.append(", rolloverBank=");
        sb.append(rolloverBank);
        sb.append(", maxBankLimit=");
        sb.append(maxBankLimit);
        sb.append(", validFor=");
        sb.append(validFor);
        sb.append(", carryForwardAcrossCycles=");
        sb.append(carryForwardAcrossCycles);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RolloverPolicies toEntityModel()
    {
        RolloverPoliciesImpl rolloverPoliciesImpl = new RolloverPoliciesImpl();
        rolloverPoliciesImpl.setCompanyId(companyId);
        rolloverPoliciesImpl.setRolloverPolicyIndex(rolloverPolicyIndex);
        if (rolloverPolicyName == null)
        {
            rolloverPoliciesImpl.setRolloverPolicyName("");
        }
        else
        {
            rolloverPoliciesImpl.setRolloverPolicyName(rolloverPolicyName);
        }
        if (description == null)
        {
            rolloverPoliciesImpl.setDescription("");
        }
        else
        {
            rolloverPoliciesImpl.setDescription(description);
        }
        rolloverPoliciesImpl.setBankCategory(bankCategory);
        rolloverPoliciesImpl.setRolloverAmountType(rolloverAmountType);
        rolloverPoliciesImpl.setRolloverAmount(rolloverAmount);
        rolloverPoliciesImpl.setCarryForwardRolloverAmountInto(carryForwardRolloverAmountInto);
        rolloverPoliciesImpl.setRolloverBank(rolloverBank);
        rolloverPoliciesImpl.setMaxBankLimit(maxBankLimit);
        rolloverPoliciesImpl.setValidFor(validFor);
        rolloverPoliciesImpl.setCarryForwardAcrossCycles(carryForwardAcrossCycles);
        rolloverPoliciesImpl.resetOriginalValues();
        return rolloverPoliciesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        rolloverPolicyIndex = objectInput.readLong();
        rolloverPolicyName = objectInput.readUTF();
        description = objectInput.readUTF();
        bankCategory = objectInput.readLong();
        rolloverAmountType = objectInput.readInt();
        rolloverAmount = objectInput.readLong();
        carryForwardRolloverAmountInto = objectInput.readInt();
        rolloverBank = objectInput.readLong();
        maxBankLimit = objectInput.readLong();
        validFor = objectInput.readLong();
        carryForwardAcrossCycles = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(rolloverPolicyIndex);
        if (rolloverPolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rolloverPolicyName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeLong(bankCategory);
        objectOutput.writeInt(rolloverAmountType);
        objectOutput.writeLong(rolloverAmount);
        objectOutput.writeInt(carryForwardRolloverAmountInto);
        objectOutput.writeLong(rolloverBank);
        objectOutput.writeLong(maxBankLimit);
        objectOutput.writeLong(validFor);
        objectOutput.writeBoolean(carryForwardAcrossCycles);
    }

    public long companyId;
    public long rolloverPolicyIndex;
    public String rolloverPolicyName;
    public String description;
    public long bankCategory;
    public int rolloverAmountType;
    public long rolloverAmount;
    public int carryForwardRolloverAmountInto;
    public long rolloverBank;
    public long maxBankLimit;
    public long validFor;
    public boolean carryForwardAcrossCycles;
}