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

import com.alepo.se.crm.pc.model.Plan;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Plan in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PlanCacheModel implements CacheModel<Plan>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PlanCacheModel))
        {
            return false;
        }
        PlanCacheModel planCacheModel = (PlanCacheModel) object;
        if (planIndex == planCacheModel.planIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, planIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", planName=");
        sb.append(planName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", billingPolicyIndex=");
        sb.append(billingPolicyIndex);
        sb.append(", active=");
        sb.append(active);
        sb.append(", autoApprove=");
        sb.append(autoApprove);
        sb.append(", customInfo1=");
        sb.append(customInfo1);
        sb.append(", customInfo2=");
        sb.append(customInfo2);
        sb.append(", customInfo3=");
        sb.append(customInfo3);
        sb.append(", customInfo4=");
        sb.append(customInfo4);
        sb.append(", allowedRoles=");
        sb.append(allowedRoles);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", endDate=");
        sb.append(endDate);
        sb.append(", availableOnDays=");
        sb.append(availableOnDays);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Plan toEntityModel()
    {
        PlanImpl planImpl = new PlanImpl();
        planImpl.setCompanyId(companyId);
        planImpl.setPlanIndex(planIndex);
        if (planName == null)
        {
            planImpl.setPlanName("");
        }
        else
        {
            planImpl.setPlanName(planName);
        }
        if (description == null)
        {
            planImpl.setDescription("");
        }
        else
        {
            planImpl.setDescription(description);
        }
        planImpl.setBillingPolicyIndex(billingPolicyIndex);
        planImpl.setActive(active);
        planImpl.setAutoApprove(autoApprove);
        if (customInfo1 == null)
        {
            planImpl.setCustomInfo1("");
        }
        else
        {
            planImpl.setCustomInfo1(customInfo1);
        }
        if (customInfo2 == null)
        {
            planImpl.setCustomInfo2("");
        }
        else
        {
            planImpl.setCustomInfo2(customInfo2);
        }
        if (customInfo3 == null)
        {
            planImpl.setCustomInfo3("");
        }
        else
        {
            planImpl.setCustomInfo3(customInfo3);
        }
        if (customInfo4 == null)
        {
            planImpl.setCustomInfo4("");
        }
        else
        {
            planImpl.setCustomInfo4(customInfo4);
        }
        if (allowedRoles == null)
        {
            planImpl.setAllowedRoles("");
        }
        else
        {
            planImpl.setAllowedRoles(allowedRoles);
        }
        if (startDate == Long.MIN_VALUE)
        {
            planImpl.setStartDate(null);
        }
        else
        {
            planImpl.setStartDate(new Date(startDate));
        }
        if (endDate == Long.MIN_VALUE)
        {
            planImpl.setEndDate(null);
        }
        else
        {
            planImpl.setEndDate(new Date(endDate));
        }
        planImpl.setAvailableOnDays(availableOnDays);
        planImpl.resetOriginalValues();
        return planImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        planIndex = objectInput.readLong();
        planName = objectInput.readUTF();
        description = objectInput.readUTF();
        billingPolicyIndex = objectInput.readLong();
        active = objectInput.readBoolean();
        autoApprove = objectInput.readBoolean();
        customInfo1 = objectInput.readUTF();
        customInfo2 = objectInput.readUTF();
        customInfo3 = objectInput.readUTF();
        customInfo4 = objectInput.readUTF();
        allowedRoles = objectInput.readUTF();
        startDate = objectInput.readLong();
        endDate = objectInput.readLong();
        availableOnDays = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(planIndex);
        if (planName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(planName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeLong(billingPolicyIndex);
        objectOutput.writeBoolean(active);
        objectOutput.writeBoolean(autoApprove);
        if (customInfo1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo1);
        }
        if (customInfo2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo2);
        }
        if (customInfo3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo3);
        }
        if (customInfo4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo4);
        }
        if (allowedRoles == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(allowedRoles);
        }
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(endDate);
        objectOutput.writeInt(availableOnDays);
    }

    public long companyId;
    public long planIndex;
    public String planName;
    public String description;
    public long billingPolicyIndex;
    public boolean active;
    public boolean autoApprove;
    public String customInfo1;
    public String customInfo2;
    public String customInfo3;
    public String customInfo4;
    public String allowedRoles;
    public long startDate;
    public long endDate;
    public int availableOnDays;
}