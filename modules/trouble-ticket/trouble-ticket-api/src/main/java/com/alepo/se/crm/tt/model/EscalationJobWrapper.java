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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link EscalationJob}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EscalationJob
 * @generated
 */
public class EscalationJobWrapper extends BaseModelWrapper<EscalationJob> implements EscalationJob, ModelWrapper<EscalationJob>
{

    public EscalationJobWrapper(EscalationJob escalationJob)
    {
        super(escalationJob);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("escalationJobIndex", getEscalationJobIndex());
        attributes.put("troubleTicketIndex", getTroubleTicketIndex());
        attributes.put("createDate", getCreateDate());
        attributes.put("createdBy", getCreatedBy());
        attributes.put("updateDate", getUpdateDate());
        attributes.put("escalationDate", getEscalationDate());
        attributes.put("troubleTicketEscalationRuleIndex", getTroubleTicketEscalationRuleIndex());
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
        Long escalationJobIndex = (Long) attributes.get("escalationJobIndex");
        if (escalationJobIndex != null)
        {
            setEscalationJobIndex(escalationJobIndex);
        }
        Long troubleTicketIndex = (Long) attributes.get("troubleTicketIndex");
        if (troubleTicketIndex != null)
        {
            setTroubleTicketIndex(troubleTicketIndex);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        String createdBy = (String) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
        Date updateDate = (Date) attributes.get("updateDate");
        if (updateDate != null)
        {
            setUpdateDate(updateDate);
        }
        Date escalationDate = (Date) attributes.get("escalationDate");
        if (escalationDate != null)
        {
            setEscalationDate(escalationDate);
        }
        Long troubleTicketEscalationRuleIndex = (Long) attributes.get("troubleTicketEscalationRuleIndex");
        if (troubleTicketEscalationRuleIndex != null)
        {
            setTroubleTicketEscalationRuleIndex(troubleTicketEscalationRuleIndex);
        }
    }


    /**
     * Returns the company ID of this escalation job.
     *
     * @return the company ID of this escalation job
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this escalation job.
     *
     * @return the create date of this escalation job
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the created by of this escalation job.
     *
     * @return the created by of this escalation job
     */
    @Override
    public String getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the escalation date of this escalation job.
     *
     * @return the escalation date of this escalation job
     */
    @Override
    public Date getEscalationDate()
    {
        return model.getEscalationDate();
    }


    /**
     * Returns the escalation job index of this escalation job.
     *
     * @return the escalation job index of this escalation job
     */
    @Override
    public long getEscalationJobIndex()
    {
        return model.getEscalationJobIndex();
    }


    /**
     * Returns the primary key of this escalation job.
     *
     * @return the primary key of this escalation job
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the trouble ticket escalation rule index of this escalation job.
     *
     * @return the trouble ticket escalation rule index of this escalation job
     */
    @Override
    public long getTroubleTicketEscalationRuleIndex()
    {
        return model.getTroubleTicketEscalationRuleIndex();
    }


    /**
     * Returns the trouble ticket index of this escalation job.
     *
     * @return the trouble ticket index of this escalation job
     */
    @Override
    public long getTroubleTicketIndex()
    {
        return model.getTroubleTicketIndex();
    }


    /**
     * Returns the update date of this escalation job.
     *
     * @return the update date of this escalation job
     */
    @Override
    public Date getUpdateDate()
    {
        return model.getUpdateDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this escalation job.
     *
     * @param companyId the company ID of this escalation job
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this escalation job.
     *
     * @param createDate the create date of this escalation job
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the created by of this escalation job.
     *
     * @param createdBy the created by of this escalation job
     */
    @Override
    public void setCreatedBy(String createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the escalation date of this escalation job.
     *
     * @param escalationDate the escalation date of this escalation job
     */
    @Override
    public void setEscalationDate(Date escalationDate)
    {
        model.setEscalationDate(escalationDate);
    }


    /**
     * Sets the escalation job index of this escalation job.
     *
     * @param escalationJobIndex the escalation job index of this escalation job
     */
    @Override
    public void setEscalationJobIndex(long escalationJobIndex)
    {
        model.setEscalationJobIndex(escalationJobIndex);
    }


    /**
     * Sets the primary key of this escalation job.
     *
     * @param primaryKey the primary key of this escalation job
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the trouble ticket escalation rule index of this escalation job.
     *
     * @param troubleTicketEscalationRuleIndex the trouble ticket escalation rule index of
     *            this escalation job
     */
    @Override
    public void setTroubleTicketEscalationRuleIndex(long troubleTicketEscalationRuleIndex)
    {
        model.setTroubleTicketEscalationRuleIndex(troubleTicketEscalationRuleIndex);
    }


    /**
     * Sets the trouble ticket index of this escalation job.
     *
     * @param troubleTicketIndex the trouble ticket index of this escalation job
     */
    @Override
    public void setTroubleTicketIndex(long troubleTicketIndex)
    {
        model.setTroubleTicketIndex(troubleTicketIndex);
    }


    /**
     * Sets the update date of this escalation job.
     *
     * @param updateDate the update date of this escalation job
     */
    @Override
    public void setUpdateDate(Date updateDate)
    {
        model.setUpdateDate(updateDate);
    }


    @Override
    protected EscalationJobWrapper wrap(EscalationJob escalationJob)
    {
        return new EscalationJobWrapper(escalationJob);
    }
}