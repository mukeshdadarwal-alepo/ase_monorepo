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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link EmailRuleTransactionLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleTransactionLog
 * @generated
 */
public class EmailRuleTransactionLogWrapper extends BaseModelWrapper<EmailRuleTransactionLog>
        implements
            EmailRuleTransactionLog,
            ModelWrapper<EmailRuleTransactionLog>
{

    public EmailRuleTransactionLogWrapper(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        super(emailRuleTransactionLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("emailRuleTransactionLogIndex", getEmailRuleTransactionLogIndex());
        attributes.put("emailRuleLogIndex", getEmailRuleLogIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("emailEvent", getEmailEvent());
        attributes.put("smsEvent", getSmsEvent());
        attributes.put("failureReason", getFailureReason());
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
        Long emailRuleTransactionLogIndex = (Long) attributes.get("emailRuleTransactionLogIndex");
        if (emailRuleTransactionLogIndex != null)
        {
            setEmailRuleTransactionLogIndex(emailRuleTransactionLogIndex);
        }
        Long emailRuleLogIndex = (Long) attributes.get("emailRuleLogIndex");
        if (emailRuleLogIndex != null)
        {
            setEmailRuleLogIndex(emailRuleLogIndex);
        }
        String userIndex = (String) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        String emailEvent = (String) attributes.get("emailEvent");
        if (emailEvent != null)
        {
            setEmailEvent(emailEvent);
        }
        String smsEvent = (String) attributes.get("smsEvent");
        if (smsEvent != null)
        {
            setSmsEvent(smsEvent);
        }
        String failureReason = (String) attributes.get("failureReason");
        if (failureReason != null)
        {
            setFailureReason(failureReason);
        }
    }


    /**
     * Returns the company ID of this email rule transaction log.
     *
     * @return the company ID of this email rule transaction log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the email event of this email rule transaction log.
     *
     * @return the email event of this email rule transaction log
     */
    @Override
    public String getEmailEvent()
    {
        return model.getEmailEvent();
    }


    /**
     * Returns the email rule log index of this email rule transaction log.
     *
     * @return the email rule log index of this email rule transaction log
     */
    @Override
    public long getEmailRuleLogIndex()
    {
        return model.getEmailRuleLogIndex();
    }


    /**
     * Returns the email rule transaction log index of this email rule transaction log.
     *
     * @return the email rule transaction log index of this email rule transaction log
     */
    @Override
    public long getEmailRuleTransactionLogIndex()
    {
        return model.getEmailRuleTransactionLogIndex();
    }


    /**
     * Returns the failure reason of this email rule transaction log.
     *
     * @return the failure reason of this email rule transaction log
     */
    @Override
    public String getFailureReason()
    {
        return model.getFailureReason();
    }


    /**
     * Returns the primary key of this email rule transaction log.
     *
     * @return the primary key of this email rule transaction log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sms event of this email rule transaction log.
     *
     * @return the sms event of this email rule transaction log
     */
    @Override
    public String getSmsEvent()
    {
        return model.getSmsEvent();
    }


    /**
     * Returns the user index of this email rule transaction log.
     *
     * @return the user index of this email rule transaction log
     */
    @Override
    public String getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this email rule transaction log.
     *
     * @param companyId the company ID of this email rule transaction log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the email event of this email rule transaction log.
     *
     * @param emailEvent the email event of this email rule transaction log
     */
    @Override
    public void setEmailEvent(String emailEvent)
    {
        model.setEmailEvent(emailEvent);
    }


    /**
     * Sets the email rule log index of this email rule transaction log.
     *
     * @param emailRuleLogIndex the email rule log index of this email rule transaction
     *            log
     */
    @Override
    public void setEmailRuleLogIndex(long emailRuleLogIndex)
    {
        model.setEmailRuleLogIndex(emailRuleLogIndex);
    }


    /**
     * Sets the email rule transaction log index of this email rule transaction log.
     *
     * @param emailRuleTransactionLogIndex the email rule transaction log index of this
     *            email rule transaction log
     */
    @Override
    public void setEmailRuleTransactionLogIndex(long emailRuleTransactionLogIndex)
    {
        model.setEmailRuleTransactionLogIndex(emailRuleTransactionLogIndex);
    }


    /**
     * Sets the failure reason of this email rule transaction log.
     *
     * @param failureReason the failure reason of this email rule transaction log
     */
    @Override
    public void setFailureReason(String failureReason)
    {
        model.setFailureReason(failureReason);
    }


    /**
     * Sets the primary key of this email rule transaction log.
     *
     * @param primaryKey the primary key of this email rule transaction log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sms event of this email rule transaction log.
     *
     * @param smsEvent the sms event of this email rule transaction log
     */
    @Override
    public void setSmsEvent(String smsEvent)
    {
        model.setSmsEvent(smsEvent);
    }


    /**
     * Sets the user index of this email rule transaction log.
     *
     * @param userIndex the user index of this email rule transaction log
     */
    @Override
    public void setUserIndex(String userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected EmailRuleTransactionLogWrapper wrap(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        return new EmailRuleTransactionLogWrapper(emailRuleTransactionLog);
    }
}