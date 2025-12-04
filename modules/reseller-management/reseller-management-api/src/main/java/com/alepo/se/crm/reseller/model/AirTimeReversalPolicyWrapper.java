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
package com.alepo.se.crm.reseller.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AirTimeReversalPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirTimeReversalPolicy
 * @generated
 */
public class AirTimeReversalPolicyWrapper extends BaseModelWrapper<AirTimeReversalPolicy>
        implements
            AirTimeReversalPolicy,
            ModelWrapper<AirTimeReversalPolicy>
{

    public AirTimeReversalPolicyWrapper(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        super(airTimeReversalPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("airtimeReversalPolicyIndex", getAirtimeReversalPolicyIndex());
        attributes.put("policyName", getPolicyName());
        attributes.put("description", getDescription());
        attributes.put("reversalTimeLimit", getReversalTimeLimit());
        attributes.put("reversalTimeUnit", getReversalTimeUnit());
        attributes.put("limitPerDay", getLimitPerDay());
        attributes.put("limitPerMonth", getLimitPerMonth());
        attributes.put("affiliateIndex", getAffiliateIndex());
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
        Long airtimeReversalPolicyIndex = (Long) attributes.get("airtimeReversalPolicyIndex");
        if (airtimeReversalPolicyIndex != null)
        {
            setAirtimeReversalPolicyIndex(airtimeReversalPolicyIndex);
        }
        String policyName = (String) attributes.get("policyName");
        if (policyName != null)
        {
            setPolicyName(policyName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Long reversalTimeLimit = (Long) attributes.get("reversalTimeLimit");
        if (reversalTimeLimit != null)
        {
            setReversalTimeLimit(reversalTimeLimit);
        }
        Integer reversalTimeUnit = (Integer) attributes.get("reversalTimeUnit");
        if (reversalTimeUnit != null)
        {
            setReversalTimeUnit(reversalTimeUnit);
        }
        Long limitPerDay = (Long) attributes.get("limitPerDay");
        if (limitPerDay != null)
        {
            setLimitPerDay(limitPerDay);
        }
        Long limitPerMonth = (Long) attributes.get("limitPerMonth");
        if (limitPerMonth != null)
        {
            setLimitPerMonth(limitPerMonth);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
    }


    /**
     * Returns the affiliate index of this air time reversal policy.
     *
     * @return the affiliate index of this air time reversal policy
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the airtime reversal policy index of this air time reversal policy.
     *
     * @return the airtime reversal policy index of this air time reversal policy
     */
    @Override
    public long getAirtimeReversalPolicyIndex()
    {
        return model.getAirtimeReversalPolicyIndex();
    }


    /**
     * Returns the company ID of this air time reversal policy.
     *
     * @return the company ID of this air time reversal policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this air time reversal policy.
     *
     * @return the description of this air time reversal policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the limit per day of this air time reversal policy.
     *
     * @return the limit per day of this air time reversal policy
     */
    @Override
    public long getLimitPerDay()
    {
        return model.getLimitPerDay();
    }


    /**
     * Returns the limit per month of this air time reversal policy.
     *
     * @return the limit per month of this air time reversal policy
     */
    @Override
    public long getLimitPerMonth()
    {
        return model.getLimitPerMonth();
    }


    /**
     * Returns the policy name of this air time reversal policy.
     *
     * @return the policy name of this air time reversal policy
     */
    @Override
    public String getPolicyName()
    {
        return model.getPolicyName();
    }


    /**
     * Returns the primary key of this air time reversal policy.
     *
     * @return the primary key of this air time reversal policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reversal time limit of this air time reversal policy.
     *
     * @return the reversal time limit of this air time reversal policy
     */
    @Override
    public long getReversalTimeLimit()
    {
        return model.getReversalTimeLimit();
    }


    /**
     * Returns the reversal time unit of this air time reversal policy.
     *
     * @return the reversal time unit of this air time reversal policy
     */
    @Override
    public int getReversalTimeUnit()
    {
        return model.getReversalTimeUnit();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this air time reversal policy.
     *
     * @param affiliateIndex the affiliate index of this air time reversal policy
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the airtime reversal policy index of this air time reversal policy.
     *
     * @param airtimeReversalPolicyIndex the airtime reversal policy index of this air
     *            time reversal policy
     */
    @Override
    public void setAirtimeReversalPolicyIndex(long airtimeReversalPolicyIndex)
    {
        model.setAirtimeReversalPolicyIndex(airtimeReversalPolicyIndex);
    }


    /**
     * Sets the company ID of this air time reversal policy.
     *
     * @param companyId the company ID of this air time reversal policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this air time reversal policy.
     *
     * @param description the description of this air time reversal policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the limit per day of this air time reversal policy.
     *
     * @param limitPerDay the limit per day of this air time reversal policy
     */
    @Override
    public void setLimitPerDay(long limitPerDay)
    {
        model.setLimitPerDay(limitPerDay);
    }


    /**
     * Sets the limit per month of this air time reversal policy.
     *
     * @param limitPerMonth the limit per month of this air time reversal policy
     */
    @Override
    public void setLimitPerMonth(long limitPerMonth)
    {
        model.setLimitPerMonth(limitPerMonth);
    }


    /**
     * Sets the policy name of this air time reversal policy.
     *
     * @param policyName the policy name of this air time reversal policy
     */
    @Override
    public void setPolicyName(String policyName)
    {
        model.setPolicyName(policyName);
    }


    /**
     * Sets the primary key of this air time reversal policy.
     *
     * @param primaryKey the primary key of this air time reversal policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reversal time limit of this air time reversal policy.
     *
     * @param reversalTimeLimit the reversal time limit of this air time reversal policy
     */
    @Override
    public void setReversalTimeLimit(long reversalTimeLimit)
    {
        model.setReversalTimeLimit(reversalTimeLimit);
    }


    /**
     * Sets the reversal time unit of this air time reversal policy.
     *
     * @param reversalTimeUnit the reversal time unit of this air time reversal policy
     */
    @Override
    public void setReversalTimeUnit(int reversalTimeUnit)
    {
        model.setReversalTimeUnit(reversalTimeUnit);
    }


    @Override
    protected AirTimeReversalPolicyWrapper wrap(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        return new AirTimeReversalPolicyWrapper(airTimeReversalPolicy);
    }
}