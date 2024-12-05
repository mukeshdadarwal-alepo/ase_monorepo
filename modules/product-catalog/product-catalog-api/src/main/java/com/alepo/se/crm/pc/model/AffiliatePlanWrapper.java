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
 * This class is a wrapper for {@link AffiliatePlan}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatePlan
 * @generated
 */
public class AffiliatePlanWrapper extends BaseModelWrapper<AffiliatePlan> implements AffiliatePlan, ModelWrapper<AffiliatePlan>
{

    public AffiliatePlanWrapper(AffiliatePlan affiliatePlan)
    {
        super(affiliatePlan);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("affiliatePlanIndex", getAffiliatePlanIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("planIndex", getPlanIndex());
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
        Long affiliatePlanIndex = (Long) attributes.get("affiliatePlanIndex");
        if (affiliatePlanIndex != null)
        {
            setAffiliatePlanIndex(affiliatePlanIndex);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
    }


    /**
     * Returns the affiliate index of this affiliate plan.
     *
     * @return the affiliate index of this affiliate plan
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the affiliate plan index of this affiliate plan.
     *
     * @return the affiliate plan index of this affiliate plan
     */
    @Override
    public long getAffiliatePlanIndex()
    {
        return model.getAffiliatePlanIndex();
    }


    /**
     * Returns the company ID of this affiliate plan.
     *
     * @return the company ID of this affiliate plan
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the plan index of this affiliate plan.
     *
     * @return the plan index of this affiliate plan
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this affiliate plan.
     *
     * @return the primary key of this affiliate plan
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this affiliate plan.
     *
     * @param affiliateIndex the affiliate index of this affiliate plan
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the affiliate plan index of this affiliate plan.
     *
     * @param affiliatePlanIndex the affiliate plan index of this affiliate plan
     */
    @Override
    public void setAffiliatePlanIndex(long affiliatePlanIndex)
    {
        model.setAffiliatePlanIndex(affiliatePlanIndex);
    }


    /**
     * Sets the company ID of this affiliate plan.
     *
     * @param companyId the company ID of this affiliate plan
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the plan index of this affiliate plan.
     *
     * @param planIndex the plan index of this affiliate plan
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this affiliate plan.
     *
     * @param primaryKey the primary key of this affiliate plan
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected AffiliatePlanWrapper wrap(AffiliatePlan affiliatePlan)
    {
        return new AffiliatePlanWrapper(affiliatePlan);
    }
}