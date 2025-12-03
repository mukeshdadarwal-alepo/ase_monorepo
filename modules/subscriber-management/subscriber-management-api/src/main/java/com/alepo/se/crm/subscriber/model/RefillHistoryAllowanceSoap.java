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
 * {@link com.alepo.se.crm.subscriber.service.http.RefillHistoryAllowanceServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RefillHistoryAllowanceSoap implements Serializable
{

    public static RefillHistoryAllowanceSoap toSoapModel(RefillHistoryAllowance model)
    {
        RefillHistoryAllowanceSoap soapModel = new RefillHistoryAllowanceSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRefillhistoryallowanceindex(model.getRefillhistoryallowanceindex());
        soapModel.setRefillhistoryindex(model.getRefillhistoryindex());
        soapModel.setAllowances(model.getAllowances());
        soapModel.setValidity(model.getValidity());
        soapModel.setBanktypeindex(model.getBanktypeindex());
        return soapModel;
    }


    public static RefillHistoryAllowanceSoap[] toSoapModels(RefillHistoryAllowance[] models)
    {
        RefillHistoryAllowanceSoap[] soapModels = new RefillHistoryAllowanceSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RefillHistoryAllowanceSoap[][] toSoapModels(RefillHistoryAllowance[][] models)
    {
        RefillHistoryAllowanceSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RefillHistoryAllowanceSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RefillHistoryAllowanceSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RefillHistoryAllowanceSoap[] toSoapModels(List<RefillHistoryAllowance> models)
    {
        List<RefillHistoryAllowanceSoap> soapModels = new ArrayList<RefillHistoryAllowanceSoap>(models.size());
        for (RefillHistoryAllowance model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RefillHistoryAllowanceSoap[soapModels.size()]);
    }


    public RefillHistoryAllowanceSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _refillhistoryallowanceindex;
    }


    public void setPrimaryKey(long pk)
    {
        setRefillhistoryallowanceindex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRefillhistoryallowanceindex()
    {
        return _refillhistoryallowanceindex;
    }


    public void setRefillhistoryallowanceindex(long refillhistoryallowanceindex)
    {
        _refillhistoryallowanceindex = refillhistoryallowanceindex;
    }


    public long getRefillhistoryindex()
    {
        return _refillhistoryindex;
    }


    public void setRefillhistoryindex(long refillhistoryindex)
    {
        _refillhistoryindex = refillhistoryindex;
    }


    public String getAllowances()
    {
        return _allowances;
    }


    public void setAllowances(String allowances)
    {
        _allowances = allowances;
    }


    public Date getValidity()
    {
        return _validity;
    }


    public void setValidity(Date validity)
    {
        _validity = validity;
    }


    public Long getBanktypeindex()
    {
        return _banktypeindex;
    }


    public void setBanktypeindex(Long banktypeindex)
    {
        _banktypeindex = banktypeindex;
    }

    private long _companyId;
    private long _refillhistoryallowanceindex;
    private long _refillhistoryindex;
    private String _allowances;
    private Date _validity;
    private Long _banktypeindex;
}