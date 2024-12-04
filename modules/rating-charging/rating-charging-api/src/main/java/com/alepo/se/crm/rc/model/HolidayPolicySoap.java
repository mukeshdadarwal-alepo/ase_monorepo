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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.HolidayPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class HolidayPolicySoap implements Serializable
{

    public static HolidayPolicySoap toSoapModel(HolidayPolicy model)
    {
        HolidayPolicySoap soapModel = new HolidayPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setHolidayPolicyIndex(model.getHolidayPolicyIndex());
        soapModel.setHolidayPolicyName(model.getHolidayPolicyName());
        soapModel.setDescription(model.getDescription());
        return soapModel;
    }


    public static HolidayPolicySoap[] toSoapModels(HolidayPolicy[] models)
    {
        HolidayPolicySoap[] soapModels = new HolidayPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static HolidayPolicySoap[][] toSoapModels(HolidayPolicy[][] models)
    {
        HolidayPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new HolidayPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new HolidayPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static HolidayPolicySoap[] toSoapModels(List<HolidayPolicy> models)
    {
        List<HolidayPolicySoap> soapModels = new ArrayList<HolidayPolicySoap>(models.size());
        for (HolidayPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new HolidayPolicySoap[soapModels.size()]);
    }


    public HolidayPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _holidayPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setHolidayPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getHolidayPolicyIndex()
    {
        return _holidayPolicyIndex;
    }


    public void setHolidayPolicyIndex(long holidayPolicyIndex)
    {
        _holidayPolicyIndex = holidayPolicyIndex;
    }


    public String getHolidayPolicyName()
    {
        return _holidayPolicyName;
    }


    public void setHolidayPolicyName(String holidayPolicyName)
    {
        _holidayPolicyName = holidayPolicyName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }

    private long _companyId;
    private long _holidayPolicyIndex;
    private String _holidayPolicyName;
    private String _description;
}