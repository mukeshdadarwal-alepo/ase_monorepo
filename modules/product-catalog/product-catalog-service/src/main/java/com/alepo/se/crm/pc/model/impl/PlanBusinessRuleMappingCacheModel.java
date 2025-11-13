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

import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PlanBusinessRuleMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PlanBusinessRuleMappingCacheModel implements CacheModel<PlanBusinessRuleMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PlanBusinessRuleMappingCacheModel))
        {
            return false;
        }
        PlanBusinessRuleMappingCacheModel planBusinessRuleMappingCacheModel = (PlanBusinessRuleMappingCacheModel) object;
        if (planRuleMappingIndex == planBusinessRuleMappingCacheModel.planRuleMappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, planRuleMappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", planRuleMappingIndex=");
        sb.append(planRuleMappingIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", businessRuleIndex=");
        sb.append(businessRuleIndex);
        sb.append(", ruleCombinationLogic=");
        sb.append(ruleCombinationLogic);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PlanBusinessRuleMapping toEntityModel()
    {
        PlanBusinessRuleMappingImpl planBusinessRuleMappingImpl = new PlanBusinessRuleMappingImpl();
        planBusinessRuleMappingImpl.setCompanyId(companyId);
        planBusinessRuleMappingImpl.setPlanRuleMappingIndex(planRuleMappingIndex);
        planBusinessRuleMappingImpl.setPlanIndex(planIndex);
        planBusinessRuleMappingImpl.setBusinessRuleIndex(businessRuleIndex);
        if (ruleCombinationLogic == null)
        {
            planBusinessRuleMappingImpl.setRuleCombinationLogic("");
        }
        else
        {
            planBusinessRuleMappingImpl.setRuleCombinationLogic(ruleCombinationLogic);
        }
        planBusinessRuleMappingImpl.setPriority(priority);
        if (createDate == Long.MIN_VALUE)
        {
            planBusinessRuleMappingImpl.setCreateDate(null);
        }
        else
        {
            planBusinessRuleMappingImpl.setCreateDate(new Date(createDate));
        }
        planBusinessRuleMappingImpl.resetOriginalValues();
        return planBusinessRuleMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        planRuleMappingIndex = objectInput.readLong();
        planIndex = objectInput.readLong();
        businessRuleIndex = objectInput.readLong();
        ruleCombinationLogic = objectInput.readUTF();
        priority = objectInput.readInt();
        createDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(planRuleMappingIndex);
        objectOutput.writeLong(planIndex);
        objectOutput.writeLong(businessRuleIndex);
        if (ruleCombinationLogic == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleCombinationLogic);
        }
        objectOutput.writeInt(priority);
        objectOutput.writeLong(createDate);
    }

    public long companyId;
    public long planRuleMappingIndex;
    public long planIndex;
    public long businessRuleIndex;
    public String ruleCombinationLogic;
    public int priority;
    public long createDate;
}