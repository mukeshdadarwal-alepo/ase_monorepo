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

import com.alepo.se.crm.pc.model.RewardPointPolicies;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing RewardPointPolicies in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RewardPointPoliciesCacheModel implements CacheModel<RewardPointPolicies>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RewardPointPoliciesCacheModel))
        {
            return false;
        }
        RewardPointPoliciesCacheModel rewardPointPoliciesCacheModel = (RewardPointPoliciesCacheModel) object;
        if (rewardPointPolicyIndex == rewardPointPoliciesCacheModel.rewardPointPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, rewardPointPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", rewardPointPolicyIndex=");
        sb.append(rewardPointPolicyIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", rewardPoints=");
        sb.append(rewardPoints);
        sb.append(", amount=");
        sb.append(amount);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RewardPointPolicies toEntityModel()
    {
        RewardPointPoliciesImpl rewardPointPoliciesImpl = new RewardPointPoliciesImpl();
        rewardPointPoliciesImpl.setCompanyId(companyId);
        rewardPointPoliciesImpl.setRewardPointPolicyIndex(rewardPointPolicyIndex);
        rewardPointPoliciesImpl.setPlanIndex(planIndex);
        rewardPointPoliciesImpl.setRewardPoints(rewardPoints);
        rewardPointPoliciesImpl.setAmount(amount);
        rewardPointPoliciesImpl.resetOriginalValues();
        return rewardPointPoliciesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        rewardPointPolicyIndex = objectInput.readLong();
        planIndex = objectInput.readLong();
        rewardPoints = objectInput.readInt();
        amount = objectInput.readFloat();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(rewardPointPolicyIndex);
        objectOutput.writeLong(planIndex);
        objectOutput.writeInt(rewardPoints);
        objectOutput.writeFloat(amount);
    }

    public long companyId;
    public long rewardPointPolicyIndex;
    public long planIndex;
    public int rewardPoints;
    public float amount;
}