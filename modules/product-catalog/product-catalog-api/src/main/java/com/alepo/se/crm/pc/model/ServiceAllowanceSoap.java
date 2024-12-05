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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ServiceAllowanceServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceAllowanceSoap implements Serializable
{

    public static ServiceAllowanceSoap toSoapModel(ServiceAllowance model)
    {
        ServiceAllowanceSoap soapModel = new ServiceAllowanceSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceAllowanceIndex(model.getServiceAllowanceIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setIsUnlimited(model.isIsUnlimited());
        soapModel.setCreditValue(model.getCreditValue());
        soapModel.setCreditLimit(model.getCreditLimit());
        soapModel.setValidity(model.getValidity());
        soapModel.setRollOverRule(model.getRollOverRule());
        soapModel.setRolloverpoliciesindex(model.getRolloverpoliciesindex());
        return soapModel;
    }


    public static ServiceAllowanceSoap[] toSoapModels(ServiceAllowance[] models)
    {
        ServiceAllowanceSoap[] soapModels = new ServiceAllowanceSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceAllowanceSoap[][] toSoapModels(ServiceAllowance[][] models)
    {
        ServiceAllowanceSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceAllowanceSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceAllowanceSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceAllowanceSoap[] toSoapModels(List<ServiceAllowance> models)
    {
        List<ServiceAllowanceSoap> soapModels = new ArrayList<ServiceAllowanceSoap>(models.size());
        for (ServiceAllowance model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceAllowanceSoap[soapModels.size()]);
    }


    public ServiceAllowanceSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ServiceAllowanceIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceAllowanceIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceAllowanceIndex()
    {
        return _ServiceAllowanceIndex;
    }


    public void setServiceAllowanceIndex(long ServiceAllowanceIndex)
    {
        _ServiceAllowanceIndex = ServiceAllowanceIndex;
    }


    public long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public boolean getIsUnlimited()
    {
        return _isUnlimited;
    }


    public boolean isIsUnlimited()
    {
        return _isUnlimited;
    }


    public void setIsUnlimited(boolean isUnlimited)
    {
        _isUnlimited = isUnlimited;
    }


    public long getCreditValue()
    {
        return _creditValue;
    }


    public void setCreditValue(long creditValue)
    {
        _creditValue = creditValue;
    }


    public long getCreditLimit()
    {
        return _creditLimit;
    }


    public void setCreditLimit(long creditLimit)
    {
        _creditLimit = creditLimit;
    }


    public long getValidity()
    {
        return _validity;
    }


    public void setValidity(long validity)
    {
        _validity = validity;
    }


    public String getRollOverRule()
    {
        return _rollOverRule;
    }


    public void setRollOverRule(String rollOverRule)
    {
        _rollOverRule = rollOverRule;
    }


    public long getRolloverpoliciesindex()
    {
        return _rolloverpoliciesindex;
    }


    public void setRolloverpoliciesindex(long rolloverpoliciesindex)
    {
        _rolloverpoliciesindex = rolloverpoliciesindex;
    }

    private long _companyId;
    private long _ServiceAllowanceIndex;
    private long _serviceOptionIndex;
    private long _bankTypeIndex;
    private boolean _isUnlimited;
    private long _creditValue;
    private long _creditLimit;
    private long _validity;
    private String _rollOverRule;
    private long _rolloverpoliciesindex;
}