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
package com.alepo.se.notification.model.impl;

import com.alepo.se.notification.model.EmailRule;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing EmailRule in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EmailRuleCacheModel implements CacheModel<EmailRule>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EmailRuleCacheModel))
        {
            return false;
        }
        EmailRuleCacheModel emailRuleCacheModel = (EmailRuleCacheModel) object;
        if (ruleIndex == emailRuleCacheModel.ruleIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ruleIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ruleIndex=");
        sb.append(ruleIndex);
        sb.append(", ruleName=");
        sb.append(ruleName);
        sb.append(", run=");
        sb.append(run);
        sb.append(", runSchedule=");
        sb.append(runSchedule);
        sb.append(", runScheduleDescription=");
        sb.append(runScheduleDescription);
        sb.append(", emailEventName=");
        sb.append(emailEventName);
        sb.append(", smsEventName=");
        sb.append(smsEventName);
        sb.append(", deliveryReports=");
        sb.append(deliveryReports);
        sb.append(", sendDeliveryReportTo=");
        sb.append(sendDeliveryReportTo);
        sb.append(", successfulEmails=");
        sb.append(successfulEmails);
        sb.append(", toSqlStatement=");
        sb.append(toSqlStatement);
        sb.append(", templateIndex=");
        sb.append(templateIndex);
        sb.append(", isDisabled=");
        sb.append(isDisabled);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EmailRule toEntityModel()
    {
        EmailRuleImpl emailRuleImpl = new EmailRuleImpl();
        emailRuleImpl.setCompanyId(companyId);
        emailRuleImpl.setRuleIndex(ruleIndex);
        if (ruleName == null)
        {
            emailRuleImpl.setRuleName("");
        }
        else
        {
            emailRuleImpl.setRuleName(ruleName);
        }
        if (run == null)
        {
            emailRuleImpl.setRun("");
        }
        else
        {
            emailRuleImpl.setRun(run);
        }
        if (runSchedule == null)
        {
            emailRuleImpl.setRunSchedule("");
        }
        else
        {
            emailRuleImpl.setRunSchedule(runSchedule);
        }
        if (runScheduleDescription == null)
        {
            emailRuleImpl.setRunScheduleDescription("");
        }
        else
        {
            emailRuleImpl.setRunScheduleDescription(runScheduleDescription);
        }
        if (emailEventName == null)
        {
            emailRuleImpl.setEmailEventName("");
        }
        else
        {
            emailRuleImpl.setEmailEventName(emailEventName);
        }
        if (smsEventName == null)
        {
            emailRuleImpl.setSmsEventName("");
        }
        else
        {
            emailRuleImpl.setSmsEventName(smsEventName);
        }
        if (deliveryReports == null)
        {
            emailRuleImpl.setDeliveryReports("");
        }
        else
        {
            emailRuleImpl.setDeliveryReports(deliveryReports);
        }
        if (sendDeliveryReportTo == null)
        {
            emailRuleImpl.setSendDeliveryReportTo("");
        }
        else
        {
            emailRuleImpl.setSendDeliveryReportTo(sendDeliveryReportTo);
        }
        if (successfulEmails == null)
        {
            emailRuleImpl.setSuccessfulEmails("");
        }
        else
        {
            emailRuleImpl.setSuccessfulEmails(successfulEmails);
        }
        if (toSqlStatement == null)
        {
            emailRuleImpl.setToSqlStatement("");
        }
        else
        {
            emailRuleImpl.setToSqlStatement(toSqlStatement);
        }
        emailRuleImpl.setTemplateIndex(templateIndex);
        emailRuleImpl.setIsDisabled(isDisabled);
        if (startDate == Long.MIN_VALUE)
        {
            emailRuleImpl.setStartDate(null);
        }
        else
        {
            emailRuleImpl.setStartDate(new Date(startDate));
        }
        emailRuleImpl.resetOriginalValues();
        return emailRuleImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ruleIndex = objectInput.readLong();
        ruleName = objectInput.readUTF();
        run = objectInput.readUTF();
        runSchedule = objectInput.readUTF();
        runScheduleDescription = objectInput.readUTF();
        emailEventName = objectInput.readUTF();
        smsEventName = objectInput.readUTF();
        deliveryReports = objectInput.readUTF();
        sendDeliveryReportTo = objectInput.readUTF();
        successfulEmails = objectInput.readUTF();
        toSqlStatement = objectInput.readUTF();
        templateIndex = objectInput.readLong();
        isDisabled = objectInput.readInt();
        startDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ruleIndex);
        if (ruleName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleName);
        }
        if (run == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(run);
        }
        if (runSchedule == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(runSchedule);
        }
        if (runScheduleDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(runScheduleDescription);
        }
        if (emailEventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(emailEventName);
        }
        if (smsEventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(smsEventName);
        }
        if (deliveryReports == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deliveryReports);
        }
        if (sendDeliveryReportTo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sendDeliveryReportTo);
        }
        if (successfulEmails == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(successfulEmails);
        }
        if (toSqlStatement == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(toSqlStatement);
        }
        objectOutput.writeLong(templateIndex);
        objectOutput.writeInt(isDisabled);
        objectOutput.writeLong(startDate);
    }

    public long companyId;
    public long ruleIndex;
    public String ruleName;
    public String run;
    public String runSchedule;
    public String runScheduleDescription;
    public String emailEventName;
    public String smsEventName;
    public String deliveryReports;
    public String sendDeliveryReportTo;
    public String successfulEmails;
    public String toSqlStatement;
    public long templateIndex;
    public int isDisabled;
    public long startDate;
}