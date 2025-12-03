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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.notification.service.http.EmailRuleServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EmailRuleSoap implements Serializable
{

    public static EmailRuleSoap toSoapModel(EmailRule model)
    {
        EmailRuleSoap soapModel = new EmailRuleSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRuleIndex(model.getRuleIndex());
        soapModel.setRuleName(model.getRuleName());
        soapModel.setRun(model.getRun());
        soapModel.setRunSchedule(model.getRunSchedule());
        soapModel.setRunScheduleDescription(model.getRunScheduleDescription());
        soapModel.setEmailEventName(model.getEmailEventName());
        soapModel.setSmsEventName(model.getSmsEventName());
        soapModel.setDeliveryReports(model.getDeliveryReports());
        soapModel.setSendDeliveryReportTo(model.getSendDeliveryReportTo());
        soapModel.setSuccessfulEmails(model.getSuccessfulEmails());
        soapModel.setToSqlStatement(model.getToSqlStatement());
        soapModel.setTemplateIndex(model.getTemplateIndex());
        soapModel.setIsDisabled(model.getIsDisabled());
        soapModel.setStartDate(model.getStartDate());
        return soapModel;
    }


    public static EmailRuleSoap[] toSoapModels(EmailRule[] models)
    {
        EmailRuleSoap[] soapModels = new EmailRuleSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EmailRuleSoap[][] toSoapModels(EmailRule[][] models)
    {
        EmailRuleSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EmailRuleSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EmailRuleSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EmailRuleSoap[] toSoapModels(List<EmailRule> models)
    {
        List<EmailRuleSoap> soapModels = new ArrayList<EmailRuleSoap>(models.size());
        for (EmailRule model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EmailRuleSoap[soapModels.size()]);
    }


    public EmailRuleSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ruleIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRuleIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRuleIndex()
    {
        return _ruleIndex;
    }


    public void setRuleIndex(long ruleIndex)
    {
        _ruleIndex = ruleIndex;
    }


    public String getRuleName()
    {
        return _ruleName;
    }


    public void setRuleName(String ruleName)
    {
        _ruleName = ruleName;
    }


    public String getRun()
    {
        return _run;
    }


    public void setRun(String run)
    {
        _run = run;
    }


    public String getRunSchedule()
    {
        return _runSchedule;
    }


    public void setRunSchedule(String runSchedule)
    {
        _runSchedule = runSchedule;
    }


    public String getRunScheduleDescription()
    {
        return _runScheduleDescription;
    }


    public void setRunScheduleDescription(String runScheduleDescription)
    {
        _runScheduleDescription = runScheduleDescription;
    }


    public String getEmailEventName()
    {
        return _emailEventName;
    }


    public void setEmailEventName(String emailEventName)
    {
        _emailEventName = emailEventName;
    }


    public String getSmsEventName()
    {
        return _smsEventName;
    }


    public void setSmsEventName(String smsEventName)
    {
        _smsEventName = smsEventName;
    }


    public String getDeliveryReports()
    {
        return _deliveryReports;
    }


    public void setDeliveryReports(String deliveryReports)
    {
        _deliveryReports = deliveryReports;
    }


    public String getSendDeliveryReportTo()
    {
        return _sendDeliveryReportTo;
    }


    public void setSendDeliveryReportTo(String sendDeliveryReportTo)
    {
        _sendDeliveryReportTo = sendDeliveryReportTo;
    }


    public String getSuccessfulEmails()
    {
        return _successfulEmails;
    }


    public void setSuccessfulEmails(String successfulEmails)
    {
        _successfulEmails = successfulEmails;
    }


    public String getToSqlStatement()
    {
        return _toSqlStatement;
    }


    public void setToSqlStatement(String toSqlStatement)
    {
        _toSqlStatement = toSqlStatement;
    }


    public long getTemplateIndex()
    {
        return _templateIndex;
    }


    public void setTemplateIndex(long templateIndex)
    {
        _templateIndex = templateIndex;
    }


    public int getIsDisabled()
    {
        return _isDisabled;
    }


    public void setIsDisabled(int isDisabled)
    {
        _isDisabled = isDisabled;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }

    private long _companyId;
    private long _ruleIndex;
    private String _ruleName;
    private String _run;
    private String _runSchedule;
    private String _runScheduleDescription;
    private String _emailEventName;
    private String _smsEventName;
    private String _deliveryReports;
    private String _sendDeliveryReportTo;
    private String _successfulEmails;
    private String _toSqlStatement;
    private long _templateIndex;
    private int _isDisabled;
    private Date _startDate;
}