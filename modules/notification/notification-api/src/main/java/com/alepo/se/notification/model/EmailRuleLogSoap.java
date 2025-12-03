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
 * {@link com.alepo.se.notification.service.http.EmailRuleLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EmailRuleLogSoap implements Serializable
{

    public static EmailRuleLogSoap toSoapModel(EmailRuleLog model)
    {
        EmailRuleLogSoap soapModel = new EmailRuleLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEmailRuleLogIndex(model.getEmailRuleLogIndex());
        soapModel.setExecutionTime(model.getExecutionTime());
        soapModel.setRuleName(model.getRuleName());
        return soapModel;
    }


    public static EmailRuleLogSoap[] toSoapModels(EmailRuleLog[] models)
    {
        EmailRuleLogSoap[] soapModels = new EmailRuleLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EmailRuleLogSoap[][] toSoapModels(EmailRuleLog[][] models)
    {
        EmailRuleLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EmailRuleLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EmailRuleLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EmailRuleLogSoap[] toSoapModels(List<EmailRuleLog> models)
    {
        List<EmailRuleLogSoap> soapModels = new ArrayList<EmailRuleLogSoap>(models.size());
        for (EmailRuleLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EmailRuleLogSoap[soapModels.size()]);
    }


    public EmailRuleLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _emailRuleLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setEmailRuleLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getEmailRuleLogIndex()
    {
        return _emailRuleLogIndex;
    }


    public void setEmailRuleLogIndex(long emailRuleLogIndex)
    {
        _emailRuleLogIndex = emailRuleLogIndex;
    }


    public Date getExecutionTime()
    {
        return _executionTime;
    }


    public void setExecutionTime(Date executionTime)
    {
        _executionTime = executionTime;
    }


    public String getRuleName()
    {
        return _ruleName;
    }


    public void setRuleName(String ruleName)
    {
        _ruleName = ruleName;
    }

    private long _companyId;
    private long _emailRuleLogIndex;
    private Date _executionTime;
    private String _ruleName;
}