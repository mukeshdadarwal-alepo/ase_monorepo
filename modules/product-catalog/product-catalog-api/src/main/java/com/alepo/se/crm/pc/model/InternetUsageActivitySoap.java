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
 * {@link com.alepo.se.crm.pc.service.http.InternetUsageActivityServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class InternetUsageActivitySoap implements Serializable
{

    public static InternetUsageActivitySoap toSoapModel(InternetUsageActivity model)
    {
        InternetUsageActivitySoap soapModel = new InternetUsageActivitySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setActivityID(model.getActivityID());
        soapModel.setActivityGroupID(model.getActivityGroupID());
        soapModel.setActivityName(model.getActivityName());
        soapModel.setActivityUnitName(model.getActivityUnitName());
        soapModel.setActivityDescription(model.getActivityDescription());
        soapModel.setUsageCalcFactor(model.getUsageCalcFactor());
        soapModel.setCalcFactorDataUnit(model.getCalcFactorDataUnit());
        soapModel.setUsageCalcFactorInBytes(model.getUsageCalcFactorInBytes());
        soapModel.setIsActive(model.isIsActive());
        return soapModel;
    }


    public static InternetUsageActivitySoap[] toSoapModels(InternetUsageActivity[] models)
    {
        InternetUsageActivitySoap[] soapModels = new InternetUsageActivitySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static InternetUsageActivitySoap[][] toSoapModels(InternetUsageActivity[][] models)
    {
        InternetUsageActivitySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new InternetUsageActivitySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new InternetUsageActivitySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static InternetUsageActivitySoap[] toSoapModels(List<InternetUsageActivity> models)
    {
        List<InternetUsageActivitySoap> soapModels = new ArrayList<InternetUsageActivitySoap>(models.size());
        for (InternetUsageActivity model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new InternetUsageActivitySoap[soapModels.size()]);
    }


    public InternetUsageActivitySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _activityID;
    }


    public void setPrimaryKey(long pk)
    {
        setActivityID(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getActivityID()
    {
        return _activityID;
    }


    public void setActivityID(long activityID)
    {
        _activityID = activityID;
    }


    public String getActivityGroupID()
    {
        return _activityGroupID;
    }


    public void setActivityGroupID(String activityGroupID)
    {
        _activityGroupID = activityGroupID;
    }


    public String getActivityName()
    {
        return _activityName;
    }


    public void setActivityName(String activityName)
    {
        _activityName = activityName;
    }


    public String getActivityUnitName()
    {
        return _activityUnitName;
    }


    public void setActivityUnitName(String activityUnitName)
    {
        _activityUnitName = activityUnitName;
    }


    public String getActivityDescription()
    {
        return _activityDescription;
    }


    public void setActivityDescription(String activityDescription)
    {
        _activityDescription = activityDescription;
    }


    public int getUsageCalcFactor()
    {
        return _usageCalcFactor;
    }


    public void setUsageCalcFactor(int usageCalcFactor)
    {
        _usageCalcFactor = usageCalcFactor;
    }


    public String getCalcFactorDataUnit()
    {
        return _calcFactorDataUnit;
    }


    public void setCalcFactorDataUnit(String calcFactorDataUnit)
    {
        _calcFactorDataUnit = calcFactorDataUnit;
    }


    public long getUsageCalcFactorInBytes()
    {
        return _usageCalcFactorInBytes;
    }


    public void setUsageCalcFactorInBytes(long usageCalcFactorInBytes)
    {
        _usageCalcFactorInBytes = usageCalcFactorInBytes;
    }


    public boolean getIsActive()
    {
        return _isActive;
    }


    public boolean isIsActive()
    {
        return _isActive;
    }


    public void setIsActive(boolean isActive)
    {
        _isActive = isActive;
    }

    private long _companyId;
    private long _activityID;
    private String _activityGroupID;
    private String _activityName;
    private String _activityUnitName;
    private String _activityDescription;
    private int _usageCalcFactor;
    private String _calcFactorDataUnit;
    private long _usageCalcFactorInBytes;
    private boolean _isActive;
}