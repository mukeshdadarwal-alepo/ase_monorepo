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
package com.alepo.se.crm.tt.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AppliedEscalationRule}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AppliedEscalationRule
 * @generated
 */
public class AppliedEscalationRuleWrapper extends BaseModelWrapper<AppliedEscalationRule>
        implements
            AppliedEscalationRule,
            ModelWrapper<AppliedEscalationRule>
{

    public AppliedEscalationRuleWrapper(AppliedEscalationRule appliedEscalationRule)
    {
        super(appliedEscalationRule);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("appliedEscalationRuleIndex", getAppliedEscalationRuleIndex());
        attributes.put("troubleTicketIndex", getTroubleTicketIndex());
        attributes.put("escalationRuleIndex", getEscalationRuleIndex());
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
        Long appliedEscalationRuleIndex = (Long) attributes.get("appliedEscalationRuleIndex");
        if (appliedEscalationRuleIndex != null)
        {
            setAppliedEscalationRuleIndex(appliedEscalationRuleIndex);
        }
        Long troubleTicketIndex = (Long) attributes.get("troubleTicketIndex");
        if (troubleTicketIndex != null)
        {
            setTroubleTicketIndex(troubleTicketIndex);
        }
        Long escalationRuleIndex = (Long) attributes.get("escalationRuleIndex");
        if (escalationRuleIndex != null)
        {
            setEscalationRuleIndex(escalationRuleIndex);
        }
    }


    /**
     * Returns the applied escalation rule index of this applied escalation rule.
     *
     * @return the applied escalation rule index of this applied escalation rule
     */
    @Override
    public long getAppliedEscalationRuleIndex()
    {
        return model.getAppliedEscalationRuleIndex();
    }


    /**
     * Returns the company ID of this applied escalation rule.
     *
     * @return the company ID of this applied escalation rule
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the escalation rule index of this applied escalation rule.
     *
     * @return the escalation rule index of this applied escalation rule
     */
    @Override
    public long getEscalationRuleIndex()
    {
        return model.getEscalationRuleIndex();
    }


    /**
     * Returns the primary key of this applied escalation rule.
     *
     * @return the primary key of this applied escalation rule
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the trouble ticket index of this applied escalation rule.
     *
     * @return the trouble ticket index of this applied escalation rule
     */
    @Override
    public long getTroubleTicketIndex()
    {
        return model.getTroubleTicketIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the applied escalation rule index of this applied escalation rule.
     *
     * @param appliedEscalationRuleIndex the applied escalation rule index of this applied
     *            escalation rule
     */
    @Override
    public void setAppliedEscalationRuleIndex(long appliedEscalationRuleIndex)
    {
        model.setAppliedEscalationRuleIndex(appliedEscalationRuleIndex);
    }


    /**
     * Sets the company ID of this applied escalation rule.
     *
     * @param companyId the company ID of this applied escalation rule
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the escalation rule index of this applied escalation rule.
     *
     * @param escalationRuleIndex the escalation rule index of this applied escalation
     *            rule
     */
    @Override
    public void setEscalationRuleIndex(long escalationRuleIndex)
    {
        model.setEscalationRuleIndex(escalationRuleIndex);
    }


    /**
     * Sets the primary key of this applied escalation rule.
     *
     * @param primaryKey the primary key of this applied escalation rule
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the trouble ticket index of this applied escalation rule.
     *
     * @param troubleTicketIndex the trouble ticket index of this applied escalation rule
     */
    @Override
    public void setTroubleTicketIndex(long troubleTicketIndex)
    {
        model.setTroubleTicketIndex(troubleTicketIndex);
    }


    @Override
    protected AppliedEscalationRuleWrapper wrap(AppliedEscalationRule appliedEscalationRule)
    {
        return new AppliedEscalationRuleWrapper(appliedEscalationRule);
    }
}