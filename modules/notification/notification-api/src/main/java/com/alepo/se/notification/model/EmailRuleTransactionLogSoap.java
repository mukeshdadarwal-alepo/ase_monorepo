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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.notification.service.http.EmailRuleTransactionLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EmailRuleTransactionLogSoap implements Serializable
{

    public static EmailRuleTransactionLogSoap toSoapModel(EmailRuleTransactionLog model)
    {
        EmailRuleTransactionLogSoap soapModel = new EmailRuleTransactionLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEmailRuleTransactionLogIndex(model.getEmailRuleTransactionLogIndex());
        soapModel.setEmailRuleLogIndex(model.getEmailRuleLogIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setEmailEvent(model.getEmailEvent());
        soapModel.setSmsEvent(model.getSmsEvent());
        soapModel.setFailureReason(model.getFailureReason());
        return soapModel;
    }


    public static EmailRuleTransactionLogSoap[] toSoapModels(EmailRuleTransactionLog[] models)
    {
        EmailRuleTransactionLogSoap[] soapModels = new EmailRuleTransactionLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EmailRuleTransactionLogSoap[][] toSoapModels(EmailRuleTransactionLog[][] models)
    {
        EmailRuleTransactionLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EmailRuleTransactionLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EmailRuleTransactionLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EmailRuleTransactionLogSoap[] toSoapModels(List<EmailRuleTransactionLog> models)
    {
        List<EmailRuleTransactionLogSoap> soapModels = new ArrayList<EmailRuleTransactionLogSoap>(models.size());
        for (EmailRuleTransactionLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EmailRuleTransactionLogSoap[soapModels.size()]);
    }


    public EmailRuleTransactionLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _emailRuleTransactionLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setEmailRuleTransactionLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getEmailRuleTransactionLogIndex()
    {
        return _emailRuleTransactionLogIndex;
    }


    public void setEmailRuleTransactionLogIndex(long emailRuleTransactionLogIndex)
    {
        _emailRuleTransactionLogIndex = emailRuleTransactionLogIndex;
    }


    public long getEmailRuleLogIndex()
    {
        return _emailRuleLogIndex;
    }


    public void setEmailRuleLogIndex(long emailRuleLogIndex)
    {
        _emailRuleLogIndex = emailRuleLogIndex;
    }


    public String getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(String userIndex)
    {
        _userIndex = userIndex;
    }


    public String getEmailEvent()
    {
        return _emailEvent;
    }


    public void setEmailEvent(String emailEvent)
    {
        _emailEvent = emailEvent;
    }


    public String getSmsEvent()
    {
        return _smsEvent;
    }


    public void setSmsEvent(String smsEvent)
    {
        _smsEvent = smsEvent;
    }


    public String getFailureReason()
    {
        return _failureReason;
    }


    public void setFailureReason(String failureReason)
    {
        _failureReason = failureReason;
    }

    private long _companyId;
    private long _emailRuleTransactionLogIndex;
    private long _emailRuleLogIndex;
    private String _userIndex;
    private String _emailEvent;
    private String _smsEvent;
    private String _failureReason;
}