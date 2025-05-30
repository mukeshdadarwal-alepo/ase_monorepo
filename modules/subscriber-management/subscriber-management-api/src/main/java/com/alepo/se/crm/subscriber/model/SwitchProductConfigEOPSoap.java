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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.SwitchProductConfigEOPServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SwitchProductConfigEOPSoap implements Serializable
{

    public static SwitchProductConfigEOPSoap toSoapModel(SwitchProductConfigEOP model)
    {
        SwitchProductConfigEOPSoap soapModel = new SwitchProductConfigEOPSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlanChangeRequestIndex(model.getPlanChangeRequestIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setEffectiveDate(model.getEffectiveDate());
        soapModel.setOperationType(model.getOperationType());
        return soapModel;
    }


    public static SwitchProductConfigEOPSoap[] toSoapModels(SwitchProductConfigEOP[] models)
    {
        SwitchProductConfigEOPSoap[] soapModels = new SwitchProductConfigEOPSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SwitchProductConfigEOPSoap[][] toSoapModels(SwitchProductConfigEOP[][] models)
    {
        SwitchProductConfigEOPSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SwitchProductConfigEOPSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SwitchProductConfigEOPSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SwitchProductConfigEOPSoap[] toSoapModels(List<SwitchProductConfigEOP> models)
    {
        List<SwitchProductConfigEOPSoap> soapModels = new ArrayList<SwitchProductConfigEOPSoap>(models.size());
        for (SwitchProductConfigEOP model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SwitchProductConfigEOPSoap[soapModels.size()]);
    }


    public SwitchProductConfigEOPSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _planChangeRequestIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPlanChangeRequestIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlanChangeRequestIndex()
    {
        return _planChangeRequestIndex;
    }


    public void setPlanChangeRequestIndex(long planChangeRequestIndex)
    {
        _planChangeRequestIndex = planChangeRequestIndex;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public Date getEffectiveDate()
    {
        return _effectiveDate;
    }


    public void setEffectiveDate(Date effectiveDate)
    {
        _effectiveDate = effectiveDate;
    }


    public String getOperationType()
    {
        return _operationType;
    }


    public void setOperationType(String operationType)
    {
        _operationType = operationType;
    }

    private long _companyId;
    private long _planChangeRequestIndex;
    private long _userIndex;
    private long _planIndex;
    private Date _createDate;
    private Date _effectiveDate;
    private String _operationType;
}