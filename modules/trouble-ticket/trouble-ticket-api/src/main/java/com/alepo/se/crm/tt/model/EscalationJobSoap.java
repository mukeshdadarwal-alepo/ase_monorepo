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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.EscalationJobServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EscalationJobSoap implements Serializable
{

    public static EscalationJobSoap toSoapModel(EscalationJob model)
    {
        EscalationJobSoap soapModel = new EscalationJobSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEscalationJobIndex(model.getEscalationJobIndex());
        soapModel.setTroubleTicketIndex(model.getTroubleTicketIndex());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setUpdateDate(model.getUpdateDate());
        soapModel.setEscalationDate(model.getEscalationDate());
        soapModel.setTroubleTicketEscalationRuleIndex(model.getTroubleTicketEscalationRuleIndex());
        return soapModel;
    }


    public static EscalationJobSoap[] toSoapModels(EscalationJob[] models)
    {
        EscalationJobSoap[] soapModels = new EscalationJobSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EscalationJobSoap[][] toSoapModels(EscalationJob[][] models)
    {
        EscalationJobSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EscalationJobSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EscalationJobSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EscalationJobSoap[] toSoapModels(List<EscalationJob> models)
    {
        List<EscalationJobSoap> soapModels = new ArrayList<EscalationJobSoap>(models.size());
        for (EscalationJob model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EscalationJobSoap[soapModels.size()]);
    }


    public EscalationJobSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _escalationJobIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setEscalationJobIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getEscalationJobIndex()
    {
        return _escalationJobIndex;
    }


    public void setEscalationJobIndex(long escalationJobIndex)
    {
        _escalationJobIndex = escalationJobIndex;
    }


    public long getTroubleTicketIndex()
    {
        return _troubleTicketIndex;
    }


    public void setTroubleTicketIndex(long troubleTicketIndex)
    {
        _troubleTicketIndex = troubleTicketIndex;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public String getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(String createdBy)
    {
        _createdBy = createdBy;
    }


    public Date getUpdateDate()
    {
        return _updateDate;
    }


    public void setUpdateDate(Date updateDate)
    {
        _updateDate = updateDate;
    }


    public Date getEscalationDate()
    {
        return _escalationDate;
    }


    public void setEscalationDate(Date escalationDate)
    {
        _escalationDate = escalationDate;
    }


    public long getTroubleTicketEscalationRuleIndex()
    {
        return _troubleTicketEscalationRuleIndex;
    }


    public void setTroubleTicketEscalationRuleIndex(long troubleTicketEscalationRuleIndex)
    {
        _troubleTicketEscalationRuleIndex = troubleTicketEscalationRuleIndex;
    }

    private long _companyId;
    private long _escalationJobIndex;
    private long _troubleTicketIndex;
    private Date _createDate;
    private String _createdBy;
    private Date _updateDate;
    private Date _escalationDate;
    private long _troubleTicketEscalationRuleIndex;
}