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
 * This class is a wrapper for {@link EmailRule}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRule
 * @generated
 */
public class EmailRuleWrapper extends BaseModelWrapper<EmailRule> implements EmailRule, ModelWrapper<EmailRule>
{

    public EmailRuleWrapper(EmailRule emailRule)
    {
        super(emailRule);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ruleIndex", getRuleIndex());
        attributes.put("ruleName", getRuleName());
        attributes.put("run", getRun());
        attributes.put("runSchedule", getRunSchedule());
        attributes.put("runScheduleDescription", getRunScheduleDescription());
        attributes.put("emailEventName", getEmailEventName());
        attributes.put("smsEventName", getSmsEventName());
        attributes.put("deliveryReports", getDeliveryReports());
        attributes.put("sendDeliveryReportTo", getSendDeliveryReportTo());
        attributes.put("successfulEmails", getSuccessfulEmails());
        attributes.put("toSqlStatement", getToSqlStatement());
        attributes.put("templateIndex", getTemplateIndex());
        attributes.put("isDisabled", getIsDisabled());
        attributes.put("startDate", getStartDate());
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
        Long ruleIndex = (Long) attributes.get("ruleIndex");
        if (ruleIndex != null)
        {
            setRuleIndex(ruleIndex);
        }
        String ruleName = (String) attributes.get("ruleName");
        if (ruleName != null)
        {
            setRuleName(ruleName);
        }
        String run = (String) attributes.get("run");
        if (run != null)
        {
            setRun(run);
        }
        String runSchedule = (String) attributes.get("runSchedule");
        if (runSchedule != null)
        {
            setRunSchedule(runSchedule);
        }
        String runScheduleDescription = (String) attributes.get("runScheduleDescription");
        if (runScheduleDescription != null)
        {
            setRunScheduleDescription(runScheduleDescription);
        }
        String emailEventName = (String) attributes.get("emailEventName");
        if (emailEventName != null)
        {
            setEmailEventName(emailEventName);
        }
        String smsEventName = (String) attributes.get("smsEventName");
        if (smsEventName != null)
        {
            setSmsEventName(smsEventName);
        }
        String deliveryReports = (String) attributes.get("deliveryReports");
        if (deliveryReports != null)
        {
            setDeliveryReports(deliveryReports);
        }
        String sendDeliveryReportTo = (String) attributes.get("sendDeliveryReportTo");
        if (sendDeliveryReportTo != null)
        {
            setSendDeliveryReportTo(sendDeliveryReportTo);
        }
        String successfulEmails = (String) attributes.get("successfulEmails");
        if (successfulEmails != null)
        {
            setSuccessfulEmails(successfulEmails);
        }
        String toSqlStatement = (String) attributes.get("toSqlStatement");
        if (toSqlStatement != null)
        {
            setToSqlStatement(toSqlStatement);
        }
        Long templateIndex = (Long) attributes.get("templateIndex");
        if (templateIndex != null)
        {
            setTemplateIndex(templateIndex);
        }
        Integer isDisabled = (Integer) attributes.get("isDisabled");
        if (isDisabled != null)
        {
            setIsDisabled(isDisabled);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
    }


    /**
     * Returns the company ID of this email rule.
     *
     * @return the company ID of this email rule
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the delivery reports of this email rule.
     *
     * @return the delivery reports of this email rule
     */
    @Override
    public String getDeliveryReports()
    {
        return model.getDeliveryReports();
    }


    /**
     * Returns the email event name of this email rule.
     *
     * @return the email event name of this email rule
     */
    @Override
    public String getEmailEventName()
    {
        return model.getEmailEventName();
    }


    /**
     * Returns the is disabled of this email rule.
     *
     * @return the is disabled of this email rule
     */
    @Override
    public int getIsDisabled()
    {
        return model.getIsDisabled();
    }


    /**
     * Returns the primary key of this email rule.
     *
     * @return the primary key of this email rule
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rule index of this email rule.
     *
     * @return the rule index of this email rule
     */
    @Override
    public long getRuleIndex()
    {
        return model.getRuleIndex();
    }


    /**
     * Returns the rule name of this email rule.
     *
     * @return the rule name of this email rule
     */
    @Override
    public String getRuleName()
    {
        return model.getRuleName();
    }


    /**
     * Returns the run of this email rule.
     *
     * @return the run of this email rule
     */
    @Override
    public String getRun()
    {
        return model.getRun();
    }


    /**
     * Returns the run schedule of this email rule.
     *
     * @return the run schedule of this email rule
     */
    @Override
    public String getRunSchedule()
    {
        return model.getRunSchedule();
    }


    /**
     * Returns the run schedule description of this email rule.
     *
     * @return the run schedule description of this email rule
     */
    @Override
    public String getRunScheduleDescription()
    {
        return model.getRunScheduleDescription();
    }


    /**
     * Returns the send delivery report to of this email rule.
     *
     * @return the send delivery report to of this email rule
     */
    @Override
    public String getSendDeliveryReportTo()
    {
        return model.getSendDeliveryReportTo();
    }


    /**
     * Returns the sms event name of this email rule.
     *
     * @return the sms event name of this email rule
     */
    @Override
    public String getSmsEventName()
    {
        return model.getSmsEventName();
    }


    /**
     * Returns the start date of this email rule.
     *
     * @return the start date of this email rule
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the successful emails of this email rule.
     *
     * @return the successful emails of this email rule
     */
    @Override
    public String getSuccessfulEmails()
    {
        return model.getSuccessfulEmails();
    }


    /**
     * Returns the template index of this email rule.
     *
     * @return the template index of this email rule
     */
    @Override
    public long getTemplateIndex()
    {
        return model.getTemplateIndex();
    }


    /**
     * Returns the to sql statement of this email rule.
     *
     * @return the to sql statement of this email rule
     */
    @Override
    public String getToSqlStatement()
    {
        return model.getToSqlStatement();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this email rule.
     *
     * @param companyId the company ID of this email rule
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the delivery reports of this email rule.
     *
     * @param deliveryReports the delivery reports of this email rule
     */
    @Override
    public void setDeliveryReports(String deliveryReports)
    {
        model.setDeliveryReports(deliveryReports);
    }


    /**
     * Sets the email event name of this email rule.
     *
     * @param emailEventName the email event name of this email rule
     */
    @Override
    public void setEmailEventName(String emailEventName)
    {
        model.setEmailEventName(emailEventName);
    }


    /**
     * Sets the is disabled of this email rule.
     *
     * @param isDisabled the is disabled of this email rule
     */
    @Override
    public void setIsDisabled(int isDisabled)
    {
        model.setIsDisabled(isDisabled);
    }


    /**
     * Sets the primary key of this email rule.
     *
     * @param primaryKey the primary key of this email rule
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rule index of this email rule.
     *
     * @param ruleIndex the rule index of this email rule
     */
    @Override
    public void setRuleIndex(long ruleIndex)
    {
        model.setRuleIndex(ruleIndex);
    }


    /**
     * Sets the rule name of this email rule.
     *
     * @param ruleName the rule name of this email rule
     */
    @Override
    public void setRuleName(String ruleName)
    {
        model.setRuleName(ruleName);
    }


    /**
     * Sets the run of this email rule.
     *
     * @param run the run of this email rule
     */
    @Override
    public void setRun(String run)
    {
        model.setRun(run);
    }


    /**
     * Sets the run schedule of this email rule.
     *
     * @param runSchedule the run schedule of this email rule
     */
    @Override
    public void setRunSchedule(String runSchedule)
    {
        model.setRunSchedule(runSchedule);
    }


    /**
     * Sets the run schedule description of this email rule.
     *
     * @param runScheduleDescription the run schedule description of this email rule
     */
    @Override
    public void setRunScheduleDescription(String runScheduleDescription)
    {
        model.setRunScheduleDescription(runScheduleDescription);
    }


    /**
     * Sets the send delivery report to of this email rule.
     *
     * @param sendDeliveryReportTo the send delivery report to of this email rule
     */
    @Override
    public void setSendDeliveryReportTo(String sendDeliveryReportTo)
    {
        model.setSendDeliveryReportTo(sendDeliveryReportTo);
    }


    /**
     * Sets the sms event name of this email rule.
     *
     * @param smsEventName the sms event name of this email rule
     */
    @Override
    public void setSmsEventName(String smsEventName)
    {
        model.setSmsEventName(smsEventName);
    }


    /**
     * Sets the start date of this email rule.
     *
     * @param startDate the start date of this email rule
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the successful emails of this email rule.
     *
     * @param successfulEmails the successful emails of this email rule
     */
    @Override
    public void setSuccessfulEmails(String successfulEmails)
    {
        model.setSuccessfulEmails(successfulEmails);
    }


    /**
     * Sets the template index of this email rule.
     *
     * @param templateIndex the template index of this email rule
     */
    @Override
    public void setTemplateIndex(long templateIndex)
    {
        model.setTemplateIndex(templateIndex);
    }


    /**
     * Sets the to sql statement of this email rule.
     *
     * @param toSqlStatement the to sql statement of this email rule
     */
    @Override
    public void setToSqlStatement(String toSqlStatement)
    {
        model.setToSqlStatement(toSqlStatement);
    }


    @Override
    protected EmailRuleWrapper wrap(EmailRule emailRule)
    {
        return new EmailRuleWrapper(emailRule);
    }
}