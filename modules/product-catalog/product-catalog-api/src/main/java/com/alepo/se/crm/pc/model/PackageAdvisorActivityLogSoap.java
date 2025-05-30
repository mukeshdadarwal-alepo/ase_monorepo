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
 * {@link com.alepo.se.crm.pc.service.http.PackageAdvisorActivityLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PackageAdvisorActivityLogSoap implements Serializable
{

    public static PackageAdvisorActivityLogSoap toSoapModel(PackageAdvisorActivityLog model)
    {
        PackageAdvisorActivityLogSoap soapModel = new PackageAdvisorActivityLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPackageAdvisorActivityLogID(model.getPackageAdvisorActivityLogID());
        soapModel.setPackageAdvisorLogIndex(model.getPackageAdvisorLogIndex());
        soapModel.setActivityName(model.getActivityName());
        soapModel.setActivityUsageValue(model.getActivityUsageValue());
        soapModel.setActivityUsagePeriod(model.getActivityUsagePeriod());
        return soapModel;
    }


    public static PackageAdvisorActivityLogSoap[] toSoapModels(PackageAdvisorActivityLog[] models)
    {
        PackageAdvisorActivityLogSoap[] soapModels = new PackageAdvisorActivityLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PackageAdvisorActivityLogSoap[][] toSoapModels(PackageAdvisorActivityLog[][] models)
    {
        PackageAdvisorActivityLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PackageAdvisorActivityLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PackageAdvisorActivityLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PackageAdvisorActivityLogSoap[] toSoapModels(List<PackageAdvisorActivityLog> models)
    {
        List<PackageAdvisorActivityLogSoap> soapModels = new ArrayList<PackageAdvisorActivityLogSoap>(models.size());
        for (PackageAdvisorActivityLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PackageAdvisorActivityLogSoap[soapModels.size()]);
    }


    public PackageAdvisorActivityLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _packageAdvisorActivityLogID;
    }


    public void setPrimaryKey(long pk)
    {
        setPackageAdvisorActivityLogID(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPackageAdvisorActivityLogID()
    {
        return _packageAdvisorActivityLogID;
    }


    public void setPackageAdvisorActivityLogID(long packageAdvisorActivityLogID)
    {
        _packageAdvisorActivityLogID = packageAdvisorActivityLogID;
    }


    public long getPackageAdvisorLogIndex()
    {
        return _packageAdvisorLogIndex;
    }


    public void setPackageAdvisorLogIndex(long packageAdvisorLogIndex)
    {
        _packageAdvisorLogIndex = packageAdvisorLogIndex;
    }


    public String getActivityName()
    {
        return _activityName;
    }


    public void setActivityName(String activityName)
    {
        _activityName = activityName;
    }


    public int getActivityUsageValue()
    {
        return _ActivityUsageValue;
    }


    public void setActivityUsageValue(int ActivityUsageValue)
    {
        _ActivityUsageValue = ActivityUsageValue;
    }


    public String getActivityUsagePeriod()
    {
        return _activityUsagePeriod;
    }


    public void setActivityUsagePeriod(String activityUsagePeriod)
    {
        _activityUsagePeriod = activityUsagePeriod;
    }

    private long _companyId;
    private long _packageAdvisorActivityLogID;
    private long _packageAdvisorLogIndex;
    private String _activityName;
    private int _ActivityUsageValue;
    private String _activityUsagePeriod;
}