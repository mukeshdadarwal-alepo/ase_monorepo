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
package com.alepo.se.crm.reseller.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.reseller.service.http.AirTimeReversalPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AirTimeReversalPolicySoap implements Serializable
{

    public static AirTimeReversalPolicySoap toSoapModel(AirTimeReversalPolicy model)
    {
        AirTimeReversalPolicySoap soapModel = new AirTimeReversalPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAirtimeReversalPolicyIndex(model.getAirtimeReversalPolicyIndex());
        soapModel.setPolicyName(model.getPolicyName());
        soapModel.setDescription(model.getDescription());
        soapModel.setReversalTimeLimit(model.getReversalTimeLimit());
        soapModel.setReversalTimeUnit(model.getReversalTimeUnit());
        soapModel.setLimitPerDay(model.getLimitPerDay());
        soapModel.setLimitPerMonth(model.getLimitPerMonth());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        return soapModel;
    }


    public static AirTimeReversalPolicySoap[] toSoapModels(AirTimeReversalPolicy[] models)
    {
        AirTimeReversalPolicySoap[] soapModels = new AirTimeReversalPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AirTimeReversalPolicySoap[][] toSoapModels(AirTimeReversalPolicy[][] models)
    {
        AirTimeReversalPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AirTimeReversalPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AirTimeReversalPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AirTimeReversalPolicySoap[] toSoapModels(List<AirTimeReversalPolicy> models)
    {
        List<AirTimeReversalPolicySoap> soapModels = new ArrayList<AirTimeReversalPolicySoap>(models.size());
        for (AirTimeReversalPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AirTimeReversalPolicySoap[soapModels.size()]);
    }


    public AirTimeReversalPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _airtimeReversalPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAirtimeReversalPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAirtimeReversalPolicyIndex()
    {
        return _airtimeReversalPolicyIndex;
    }


    public void setAirtimeReversalPolicyIndex(long airtimeReversalPolicyIndex)
    {
        _airtimeReversalPolicyIndex = airtimeReversalPolicyIndex;
    }


    public String getPolicyName()
    {
        return _policyName;
    }


    public void setPolicyName(String policyName)
    {
        _policyName = policyName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public long getReversalTimeLimit()
    {
        return _reversalTimeLimit;
    }


    public void setReversalTimeLimit(long reversalTimeLimit)
    {
        _reversalTimeLimit = reversalTimeLimit;
    }


    public int getReversalTimeUnit()
    {
        return _reversalTimeUnit;
    }


    public void setReversalTimeUnit(int reversalTimeUnit)
    {
        _reversalTimeUnit = reversalTimeUnit;
    }


    public long getLimitPerDay()
    {
        return _limitPerDay;
    }


    public void setLimitPerDay(long limitPerDay)
    {
        _limitPerDay = limitPerDay;
    }


    public long getLimitPerMonth()
    {
        return _limitPerMonth;
    }


    public void setLimitPerMonth(long limitPerMonth)
    {
        _limitPerMonth = limitPerMonth;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }

    private long _companyId;
    private long _airtimeReversalPolicyIndex;
    private String _policyName;
    private String _description;
    private long _reversalTimeLimit;
    private int _reversalTimeUnit;
    private long _limitPerDay;
    private long _limitPerMonth;
    private long _affiliateIndex;
}