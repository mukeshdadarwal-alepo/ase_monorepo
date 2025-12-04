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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.AppliedEscalationRuleServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AppliedEscalationRuleSoap implements Serializable
{

    public static AppliedEscalationRuleSoap toSoapModel(AppliedEscalationRule model)
    {
        AppliedEscalationRuleSoap soapModel = new AppliedEscalationRuleSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAppliedEscalationRuleIndex(model.getAppliedEscalationRuleIndex());
        soapModel.setTroubleTicketIndex(model.getTroubleTicketIndex());
        soapModel.setEscalationRuleIndex(model.getEscalationRuleIndex());
        return soapModel;
    }


    public static AppliedEscalationRuleSoap[] toSoapModels(AppliedEscalationRule[] models)
    {
        AppliedEscalationRuleSoap[] soapModels = new AppliedEscalationRuleSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AppliedEscalationRuleSoap[][] toSoapModels(AppliedEscalationRule[][] models)
    {
        AppliedEscalationRuleSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AppliedEscalationRuleSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AppliedEscalationRuleSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AppliedEscalationRuleSoap[] toSoapModels(List<AppliedEscalationRule> models)
    {
        List<AppliedEscalationRuleSoap> soapModels = new ArrayList<AppliedEscalationRuleSoap>(models.size());
        for (AppliedEscalationRule model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AppliedEscalationRuleSoap[soapModels.size()]);
    }


    public AppliedEscalationRuleSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _appliedEscalationRuleIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAppliedEscalationRuleIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAppliedEscalationRuleIndex()
    {
        return _appliedEscalationRuleIndex;
    }


    public void setAppliedEscalationRuleIndex(long appliedEscalationRuleIndex)
    {
        _appliedEscalationRuleIndex = appliedEscalationRuleIndex;
    }


    public long getTroubleTicketIndex()
    {
        return _troubleTicketIndex;
    }


    public void setTroubleTicketIndex(long troubleTicketIndex)
    {
        _troubleTicketIndex = troubleTicketIndex;
    }


    public long getEscalationRuleIndex()
    {
        return _escalationRuleIndex;
    }


    public void setEscalationRuleIndex(long escalationRuleIndex)
    {
        _escalationRuleIndex = escalationRuleIndex;
    }

    private long _companyId;
    private long _appliedEscalationRuleIndex;
    private long _troubleTicketIndex;
    private long _escalationRuleIndex;
}