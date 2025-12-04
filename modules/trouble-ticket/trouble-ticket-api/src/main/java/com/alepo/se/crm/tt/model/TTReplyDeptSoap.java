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
 * {@link com.alepo.se.crm.tt.service.http.TTReplyDeptServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TTReplyDeptSoap implements Serializable
{

    public static TTReplyDeptSoap toSoapModel(TTReplyDept model)
    {
        TTReplyDeptSoap soapModel = new TTReplyDeptSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTtReplyDeptIndex(model.getTtReplyDeptIndex());
        soapModel.setTtStandardReplyIndex(model.getTtStandardReplyIndex());
        soapModel.setUserGroupIndex(model.getUserGroupIndex());
        return soapModel;
    }


    public static TTReplyDeptSoap[] toSoapModels(TTReplyDept[] models)
    {
        TTReplyDeptSoap[] soapModels = new TTReplyDeptSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TTReplyDeptSoap[][] toSoapModels(TTReplyDept[][] models)
    {
        TTReplyDeptSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TTReplyDeptSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TTReplyDeptSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TTReplyDeptSoap[] toSoapModels(List<TTReplyDept> models)
    {
        List<TTReplyDeptSoap> soapModels = new ArrayList<TTReplyDeptSoap>(models.size());
        for (TTReplyDept model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TTReplyDeptSoap[soapModels.size()]);
    }


    public TTReplyDeptSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ttReplyDeptIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTtReplyDeptIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTtReplyDeptIndex()
    {
        return _ttReplyDeptIndex;
    }


    public void setTtReplyDeptIndex(long ttReplyDeptIndex)
    {
        _ttReplyDeptIndex = ttReplyDeptIndex;
    }


    public long getTtStandardReplyIndex()
    {
        return _ttStandardReplyIndex;
    }


    public void setTtStandardReplyIndex(long ttStandardReplyIndex)
    {
        _ttStandardReplyIndex = ttStandardReplyIndex;
    }


    public long getUserGroupIndex()
    {
        return _userGroupIndex;
    }


    public void setUserGroupIndex(long userGroupIndex)
    {
        _userGroupIndex = userGroupIndex;
    }

    private long _companyId;
    private long _ttReplyDeptIndex;
    private long _ttStandardReplyIndex;
    private long _userGroupIndex;
}