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

import com.alepo.se.crm.pc.model.CreditTransferPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CreditTransferPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CreditTransferPolicyCacheModel implements CacheModel<CreditTransferPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CreditTransferPolicyCacheModel))
        {
            return false;
        }
        CreditTransferPolicyCacheModel creditTransferPolicyCacheModel = (CreditTransferPolicyCacheModel) object;
        if (creditTransferPolicyIndex == creditTransferPolicyCacheModel.creditTransferPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, creditTransferPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", creditTransferPolicyIndex=");
        sb.append(creditTransferPolicyIndex);
        sb.append(", policyName=");
        sb.append(policyName);
        sb.append(", allowedPlanIndex=");
        sb.append(allowedPlanIndex);
        sb.append(", destPlanIndex=");
        sb.append(destPlanIndex);
        sb.append(", allowedTransfer=");
        sb.append(allowedTransfer);
        sb.append(", dataCommissionUnit=");
        sb.append(dataCommissionUnit);
        sb.append(", chargeAmount=");
        sb.append(chargeAmount);
        sb.append(", dataCommission=");
        sb.append(dataCommission);
        sb.append(", chargeAmountType=");
        sb.append(chargeAmountType);
        sb.append(", dataCommissionType=");
        sb.append(dataCommissionType);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", endDate=");
        sb.append(endDate);
        sb.append(", description=");
        sb.append(description);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CreditTransferPolicy toEntityModel()
    {
        CreditTransferPolicyImpl creditTransferPolicyImpl = new CreditTransferPolicyImpl();
        creditTransferPolicyImpl.setCompanyId(companyId);
        creditTransferPolicyImpl.setCreditTransferPolicyIndex(creditTransferPolicyIndex);
        if (policyName == null)
        {
            creditTransferPolicyImpl.setPolicyName("");
        }
        else
        {
            creditTransferPolicyImpl.setPolicyName(policyName);
        }
        if (allowedPlanIndex == null)
        {
            creditTransferPolicyImpl.setAllowedPlanIndex("");
        }
        else
        {
            creditTransferPolicyImpl.setAllowedPlanIndex(allowedPlanIndex);
        }
        if (destPlanIndex == null)
        {
            creditTransferPolicyImpl.setDestPlanIndex("");
        }
        else
        {
            creditTransferPolicyImpl.setDestPlanIndex(destPlanIndex);
        }
        if (allowedTransfer == null)
        {
            creditTransferPolicyImpl.setAllowedTransfer("");
        }
        else
        {
            creditTransferPolicyImpl.setAllowedTransfer(allowedTransfer);
        }
        if (dataCommissionUnit == null)
        {
            creditTransferPolicyImpl.setDataCommissionUnit("");
        }
        else
        {
            creditTransferPolicyImpl.setDataCommissionUnit(dataCommissionUnit);
        }
        creditTransferPolicyImpl.setChargeAmount(chargeAmount);
        creditTransferPolicyImpl.setDataCommission(dataCommission);
        creditTransferPolicyImpl.setChargeAmountType(chargeAmountType);
        creditTransferPolicyImpl.setDataCommissionType(dataCommissionType);
        if (startDate == Long.MIN_VALUE)
        {
            creditTransferPolicyImpl.setStartDate(null);
        }
        else
        {
            creditTransferPolicyImpl.setStartDate(new Date(startDate));
        }
        if (endDate == Long.MIN_VALUE)
        {
            creditTransferPolicyImpl.setEndDate(null);
        }
        else
        {
            creditTransferPolicyImpl.setEndDate(new Date(endDate));
        }
        if (description == null)
        {
            creditTransferPolicyImpl.setDescription("");
        }
        else
        {
            creditTransferPolicyImpl.setDescription(description);
        }
        creditTransferPolicyImpl.resetOriginalValues();
        return creditTransferPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        creditTransferPolicyIndex = objectInput.readLong();
        policyName = objectInput.readUTF();
        allowedPlanIndex = objectInput.readUTF();
        destPlanIndex = objectInput.readUTF();
        allowedTransfer = objectInput.readUTF();
        dataCommissionUnit = objectInput.readUTF();
        chargeAmount = objectInput.readDouble();
        dataCommission = objectInput.readDouble();
        chargeAmountType = objectInput.readInt();
        dataCommissionType = objectInput.readInt();
        startDate = objectInput.readLong();
        endDate = objectInput.readLong();
        description = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(creditTransferPolicyIndex);
        if (policyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(policyName);
        }
        if (allowedPlanIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(allowedPlanIndex);
        }
        if (destPlanIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(destPlanIndex);
        }
        if (allowedTransfer == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(allowedTransfer);
        }
        if (dataCommissionUnit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(dataCommissionUnit);
        }
        objectOutput.writeDouble(chargeAmount);
        objectOutput.writeDouble(dataCommission);
        objectOutput.writeInt(chargeAmountType);
        objectOutput.writeInt(dataCommissionType);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(endDate);
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
    }

    public long companyId;
    public long creditTransferPolicyIndex;
    public String policyName;
    public String allowedPlanIndex;
    public String destPlanIndex;
    public String allowedTransfer;
    public String dataCommissionUnit;
    public double chargeAmount;
    public double dataCommission;
    public int chargeAmountType;
    public int dataCommissionType;
    public long startDate;
    public long endDate;
    public String description;
}