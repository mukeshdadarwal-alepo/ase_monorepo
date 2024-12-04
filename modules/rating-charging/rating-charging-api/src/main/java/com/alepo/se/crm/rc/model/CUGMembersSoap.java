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
package com.alepo.se.crm.rc.model;

import com.alepo.se.crm.rc.service.persistence.CUGMembersPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.CUGMembersServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CUGMembersSoap implements Serializable
{

    public static CUGMembersSoap toSoapModel(CUGMembers model)
    {
        CUGMembersSoap soapModel = new CUGMembersSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCugId(model.getCugId());
        soapModel.setMsisdnNumber(model.getMsisdnNumber());
        return soapModel;
    }


    public static CUGMembersSoap[] toSoapModels(CUGMembers[] models)
    {
        CUGMembersSoap[] soapModels = new CUGMembersSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CUGMembersSoap[][] toSoapModels(CUGMembers[][] models)
    {
        CUGMembersSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CUGMembersSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CUGMembersSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CUGMembersSoap[] toSoapModels(List<CUGMembers> models)
    {
        List<CUGMembersSoap> soapModels = new ArrayList<CUGMembersSoap>(models.size());
        for (CUGMembers model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CUGMembersSoap[soapModels.size()]);
    }


    public CUGMembersSoap()
    {
    }


    public CUGMembersPK getPrimaryKey()
    {
        return new CUGMembersPK(_cugId, _msisdnNumber);
    }


    public void setPrimaryKey(CUGMembersPK pk)
    {
        setCugId(pk.cugId);
        setMsisdnNumber(pk.msisdnNumber);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getCugId()
    {
        return _cugId;
    }


    public void setCugId(String cugId)
    {
        _cugId = cugId;
    }


    public String getMsisdnNumber()
    {
        return _msisdnNumber;
    }


    public void setMsisdnNumber(String msisdnNumber)
    {
        _msisdnNumber = msisdnNumber;
    }

    private long _companyId;
    private String _cugId;
    private String _msisdnNumber;
}