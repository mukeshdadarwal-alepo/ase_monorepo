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
package com.alepo.se.notification.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link EmailRuleLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleLog
 * @generated
 */
public class EmailRuleLogWrapper extends BaseModelWrapper<EmailRuleLog> implements EmailRuleLog, ModelWrapper<EmailRuleLog>
{

    public EmailRuleLogWrapper(EmailRuleLog emailRuleLog)
    {
        super(emailRuleLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("emailRuleLogIndex", getEmailRuleLogIndex());
        attributes.put("executionTime", getExecutionTime());
        attributes.put("ruleName", getRuleName());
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
        Long emailRuleLogIndex = (Long) attributes.get("emailRuleLogIndex");
        if (emailRuleLogIndex != null)
        {
            setEmailRuleLogIndex(emailRuleLogIndex);
        }
        Date executionTime = (Date) attributes.get("executionTime");
        if (executionTime != null)
        {
            setExecutionTime(executionTime);
        }
        String ruleName = (String) attributes.get("ruleName");
        if (ruleName != null)
        {
            setRuleName(ruleName);
        }
    }


    /**
     * Returns the company ID of this email rule log.
     *
     * @return the company ID of this email rule log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the email rule log index of this email rule log.
     *
     * @return the email rule log index of this email rule log
     */
    @Override
    public long getEmailRuleLogIndex()
    {
        return model.getEmailRuleLogIndex();
    }


    /**
     * Returns the execution time of this email rule log.
     *
     * @return the execution time of this email rule log
     */
    @Override
    public Date getExecutionTime()
    {
        return model.getExecutionTime();
    }


    /**
     * Returns the primary key of this email rule log.
     *
     * @return the primary key of this email rule log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rule name of this email rule log.
     *
     * @return the rule name of this email rule log
     */
    @Override
    public String getRuleName()
    {
        return model.getRuleName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this email rule log.
     *
     * @param companyId the company ID of this email rule log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the email rule log index of this email rule log.
     *
     * @param emailRuleLogIndex the email rule log index of this email rule log
     */
    @Override
    public void setEmailRuleLogIndex(long emailRuleLogIndex)
    {
        model.setEmailRuleLogIndex(emailRuleLogIndex);
    }


    /**
     * Sets the execution time of this email rule log.
     *
     * @param executionTime the execution time of this email rule log
     */
    @Override
    public void setExecutionTime(Date executionTime)
    {
        model.setExecutionTime(executionTime);
    }


    /**
     * Sets the primary key of this email rule log.
     *
     * @param primaryKey the primary key of this email rule log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rule name of this email rule log.
     *
     * @param ruleName the rule name of this email rule log
     */
    @Override
    public void setRuleName(String ruleName)
    {
        model.setRuleName(ruleName);
    }


    @Override
    protected EmailRuleLogWrapper wrap(EmailRuleLog emailRuleLog)
    {
        return new EmailRuleLogWrapper(emailRuleLog);
    }
}