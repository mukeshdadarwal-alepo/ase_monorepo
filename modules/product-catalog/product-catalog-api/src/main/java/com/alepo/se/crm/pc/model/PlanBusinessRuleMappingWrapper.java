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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PlanBusinessRuleMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMapping
 * @generated
 */
public class PlanBusinessRuleMappingWrapper extends BaseModelWrapper<PlanBusinessRuleMapping>
        implements
            ModelWrapper<PlanBusinessRuleMapping>,
            PlanBusinessRuleMapping
{

    public PlanBusinessRuleMappingWrapper(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        super(planBusinessRuleMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("planRuleMappingIndex", getPlanRuleMappingIndex());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("businessRuleIndex", getBusinessRuleIndex());
        attributes.put("ruleCombinationLogic", getRuleCombinationLogic());
        attributes.put("priority", getPriority());
        attributes.put("createDate", getCreateDate());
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
        Long planRuleMappingIndex = (Long) attributes.get("planRuleMappingIndex");
        if (planRuleMappingIndex != null)
        {
            setPlanRuleMappingIndex(planRuleMappingIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        Long businessRuleIndex = (Long) attributes.get("businessRuleIndex");
        if (businessRuleIndex != null)
        {
            setBusinessRuleIndex(businessRuleIndex);
        }
        String ruleCombinationLogic = (String) attributes.get("ruleCombinationLogic");
        if (ruleCombinationLogic != null)
        {
            setRuleCombinationLogic(ruleCombinationLogic);
        }
        Integer priority = (Integer) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
    }


    /**
     * Returns the business rule index of this plan business rule mapping.
     *
     * @return the business rule index of this plan business rule mapping
     */
    @Override
    public long getBusinessRuleIndex()
    {
        return model.getBusinessRuleIndex();
    }


    /**
     * Returns the company ID of this plan business rule mapping.
     *
     * @return the company ID of this plan business rule mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this plan business rule mapping.
     *
     * @return the create date of this plan business rule mapping
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the plan index of this plan business rule mapping.
     *
     * @return the plan index of this plan business rule mapping
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the plan rule mapping index of this plan business rule mapping.
     *
     * @return the plan rule mapping index of this plan business rule mapping
     */
    @Override
    public long getPlanRuleMappingIndex()
    {
        return model.getPlanRuleMappingIndex();
    }


    /**
     * Returns the primary key of this plan business rule mapping.
     *
     * @return the primary key of this plan business rule mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this plan business rule mapping.
     *
     * @return the priority of this plan business rule mapping
     */
    @Override
    public int getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns the rule combination logic of this plan business rule mapping.
     *
     * @return the rule combination logic of this plan business rule mapping
     */
    @Override
    public String getRuleCombinationLogic()
    {
        return model.getRuleCombinationLogic();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the business rule index of this plan business rule mapping.
     *
     * @param businessRuleIndex the business rule index of this plan business rule mapping
     */
    @Override
    public void setBusinessRuleIndex(long businessRuleIndex)
    {
        model.setBusinessRuleIndex(businessRuleIndex);
    }


    /**
     * Sets the company ID of this plan business rule mapping.
     *
     * @param companyId the company ID of this plan business rule mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this plan business rule mapping.
     *
     * @param createDate the create date of this plan business rule mapping
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the plan index of this plan business rule mapping.
     *
     * @param planIndex the plan index of this plan business rule mapping
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the plan rule mapping index of this plan business rule mapping.
     *
     * @param planRuleMappingIndex the plan rule mapping index of this plan business rule
     *            mapping
     */
    @Override
    public void setPlanRuleMappingIndex(long planRuleMappingIndex)
    {
        model.setPlanRuleMappingIndex(planRuleMappingIndex);
    }


    /**
     * Sets the primary key of this plan business rule mapping.
     *
     * @param primaryKey the primary key of this plan business rule mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this plan business rule mapping.
     *
     * @param priority the priority of this plan business rule mapping
     */
    @Override
    public void setPriority(int priority)
    {
        model.setPriority(priority);
    }


    /**
     * Sets the rule combination logic of this plan business rule mapping.
     *
     * @param ruleCombinationLogic the rule combination logic of this plan business rule
     *            mapping
     */
    @Override
    public void setRuleCombinationLogic(String ruleCombinationLogic)
    {
        model.setRuleCombinationLogic(ruleCombinationLogic);
    }


    @Override
    protected PlanBusinessRuleMappingWrapper wrap(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return new PlanBusinessRuleMappingWrapper(planBusinessRuleMapping);
    }
}