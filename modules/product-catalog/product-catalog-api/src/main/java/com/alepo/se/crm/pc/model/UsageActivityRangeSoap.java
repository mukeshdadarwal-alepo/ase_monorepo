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
 * {@link com.alepo.se.crm.pc.service.http.UsageActivityRangeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class UsageActivityRangeSoap implements Serializable
{

    public static UsageActivityRangeSoap toSoapModel(UsageActivityRange model)
    {
        UsageActivityRangeSoap soapModel = new UsageActivityRangeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setActivityRangeID(model.getActivityRangeID());
        soapModel.setActivityID(model.getActivityID());
        soapModel.setActivityRangePeriod(model.getActivityRangePeriod());
        soapModel.setLowUsageValue(model.getLowUsageValue());
        soapModel.setNormalUsageValue(model.getNormalUsageValue());
        soapModel.setHeavyUsageValue(model.getHeavyUsageValue());
        return soapModel;
    }


    public static UsageActivityRangeSoap[] toSoapModels(UsageActivityRange[] models)
    {
        UsageActivityRangeSoap[] soapModels = new UsageActivityRangeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UsageActivityRangeSoap[][] toSoapModels(UsageActivityRange[][] models)
    {
        UsageActivityRangeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UsageActivityRangeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UsageActivityRangeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UsageActivityRangeSoap[] toSoapModels(List<UsageActivityRange> models)
    {
        List<UsageActivityRangeSoap> soapModels = new ArrayList<UsageActivityRangeSoap>(models.size());
        for (UsageActivityRange model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UsageActivityRangeSoap[soapModels.size()]);
    }


    public UsageActivityRangeSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _activityRangeID;
    }


    public void setPrimaryKey(long pk)
    {
        setActivityRangeID(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getActivityRangeID()
    {
        return _activityRangeID;
    }


    public void setActivityRangeID(long activityRangeID)
    {
        _activityRangeID = activityRangeID;
    }


    public int getActivityID()
    {
        return _activityID;
    }


    public void setActivityID(int activityID)
    {
        _activityID = activityID;
    }


    public String getActivityRangePeriod()
    {
        return _activityRangePeriod;
    }


    public void setActivityRangePeriod(String activityRangePeriod)
    {
        _activityRangePeriod = activityRangePeriod;
    }


    public int getLowUsageValue()
    {
        return _lowUsageValue;
    }


    public void setLowUsageValue(int lowUsageValue)
    {
        _lowUsageValue = lowUsageValue;
    }


    public int getNormalUsageValue()
    {
        return _normalUsageValue;
    }


    public void setNormalUsageValue(int normalUsageValue)
    {
        _normalUsageValue = normalUsageValue;
    }


    public int getHeavyUsageValue()
    {
        return _heavyUsageValue;
    }


    public void setHeavyUsageValue(int heavyUsageValue)
    {
        _heavyUsageValue = heavyUsageValue;
    }

    private long _companyId;
    private long _activityRangeID;
    private int _activityID;
    private String _activityRangePeriod;
    private int _lowUsageValue;
    private int _normalUsageValue;
    private int _heavyUsageValue;
}