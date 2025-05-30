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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RewardPointPolicies}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointPolicies
 * @generated
 */
public class RewardPointPoliciesWrapper extends BaseModelWrapper<RewardPointPolicies>
        implements
            ModelWrapper<RewardPointPolicies>,
            RewardPointPolicies
{

    public RewardPointPoliciesWrapper(RewardPointPolicies rewardPointPolicies)
    {
        super(rewardPointPolicies);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("rewardPointPolicyIndex", getRewardPointPolicyIndex());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("rewardPoints", getRewardPoints());
        attributes.put("amount", getAmount());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long rewardPointPolicyIndex = (Long) attributes.get("rewardPointPolicyIndex");
        if (rewardPointPolicyIndex != null)
        {
            setRewardPointPolicyIndex(rewardPointPolicyIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        Integer rewardPoints = (Integer) attributes.get("rewardPoints");
        if (rewardPoints != null)
        {
            setRewardPoints(rewardPoints);
        }
        Float amount = (Float) attributes.get("amount");
        if (amount != null)
        {
            setAmount(amount);
        }
    }


    /**
     * Returns the amount of this reward point policies.
     *
     * @return the amount of this reward point policies
     */
    @Override
    public float getAmount()
    {
        return model.getAmount();
    }


    /**
     * Returns the company ID of this reward point policies.
     *
     * @return the company ID of this reward point policies
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the plan index of this reward point policies.
     *
     * @return the plan index of this reward point policies
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this reward point policies.
     *
     * @return the primary key of this reward point policies
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reward point policy index of this reward point policies.
     *
     * @return the reward point policy index of this reward point policies
     */
    @Override
    public long getRewardPointPolicyIndex()
    {
        return model.getRewardPointPolicyIndex();
    }


    /**
     * Returns the reward points of this reward point policies.
     *
     * @return the reward points of this reward point policies
     */
    @Override
    public int getRewardPoints()
    {
        return model.getRewardPoints();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the amount of this reward point policies.
     *
     * @param amount the amount of this reward point policies
     */
    @Override
    public void setAmount(float amount)
    {
        model.setAmount(amount);
    }


    /**
     * Sets the company ID of this reward point policies.
     *
     * @param companyId the company ID of this reward point policies
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the plan index of this reward point policies.
     *
     * @param planIndex the plan index of this reward point policies
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this reward point policies.
     *
     * @param primaryKey the primary key of this reward point policies
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reward point policy index of this reward point policies.
     *
     * @param rewardPointPolicyIndex the reward point policy index of this reward point
     *            policies
     */
    @Override
    public void setRewardPointPolicyIndex(long rewardPointPolicyIndex)
    {
        model.setRewardPointPolicyIndex(rewardPointPolicyIndex);
    }


    /**
     * Sets the reward points of this reward point policies.
     *
     * @param rewardPoints the reward points of this reward point policies
     */
    @Override
    public void setRewardPoints(int rewardPoints)
    {
        model.setRewardPoints(rewardPoints);
    }


    @Override
    protected RewardPointPoliciesWrapper wrap(RewardPointPolicies rewardPointPolicies)
    {
        return new RewardPointPoliciesWrapper(rewardPointPolicies);
    }
}