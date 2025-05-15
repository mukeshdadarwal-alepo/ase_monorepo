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
 * {@link com.alepo.se.crm.pc.service.http.PackageAdvisorServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PackageAdvisorSoap implements Serializable
{

    public static PackageAdvisorSoap toSoapModel(PackageAdvisor model)
    {
        PackageAdvisorSoap soapModel = new PackageAdvisorSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPackageAdvisorID(model.getPackageAdvisorID());
        soapModel.setPlanID(model.getPlanID());
        soapModel.setMinUsageIndicator(model.getMinUsageIndicator());
        soapModel.setMaxUsageIndicator(model.getMaxUsageIndicator());
        soapModel.setUsageIndicatorUnit(model.getUsageIndicatorUnit());
        soapModel.setMinBandwidthIndicator(model.getMinBandwidthIndicator());
        soapModel.setMaxBandwidthIndicator(model.getMaxBandwidthIndicator());
        soapModel.setBandwidthUnit(model.getBandwidthUnit());
        soapModel.setSuitablePlanPeriod(model.getSuitablePlanPeriod());
        return soapModel;
    }


    public static PackageAdvisorSoap[] toSoapModels(PackageAdvisor[] models)
    {
        PackageAdvisorSoap[] soapModels = new PackageAdvisorSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PackageAdvisorSoap[][] toSoapModels(PackageAdvisor[][] models)
    {
        PackageAdvisorSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PackageAdvisorSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PackageAdvisorSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PackageAdvisorSoap[] toSoapModels(List<PackageAdvisor> models)
    {
        List<PackageAdvisorSoap> soapModels = new ArrayList<PackageAdvisorSoap>(models.size());
        for (PackageAdvisor model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PackageAdvisorSoap[soapModels.size()]);
    }


    public PackageAdvisorSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _packageAdvisorID;
    }


    public void setPrimaryKey(long pk)
    {
        setPackageAdvisorID(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPackageAdvisorID()
    {
        return _packageAdvisorID;
    }


    public void setPackageAdvisorID(long packageAdvisorID)
    {
        _packageAdvisorID = packageAdvisorID;
    }


    public int getPlanID()
    {
        return _planID;
    }


    public void setPlanID(int planID)
    {
        _planID = planID;
    }


    public double getMinUsageIndicator()
    {
        return _minUsageIndicator;
    }


    public void setMinUsageIndicator(double minUsageIndicator)
    {
        _minUsageIndicator = minUsageIndicator;
    }


    public double getMaxUsageIndicator()
    {
        return _maxUsageIndicator;
    }


    public void setMaxUsageIndicator(double maxUsageIndicator)
    {
        _maxUsageIndicator = maxUsageIndicator;
    }


    public String getUsageIndicatorUnit()
    {
        return _usageIndicatorUnit;
    }


    public void setUsageIndicatorUnit(String usageIndicatorUnit)
    {
        _usageIndicatorUnit = usageIndicatorUnit;
    }


    public int getMinBandwidthIndicator()
    {
        return _minBandwidthIndicator;
    }


    public void setMinBandwidthIndicator(int minBandwidthIndicator)
    {
        _minBandwidthIndicator = minBandwidthIndicator;
    }


    public int getMaxBandwidthIndicator()
    {
        return _maxBandwidthIndicator;
    }


    public void setMaxBandwidthIndicator(int maxBandwidthIndicator)
    {
        _maxBandwidthIndicator = maxBandwidthIndicator;
    }


    public String getBandwidthUnit()
    {
        return _bandwidthUnit;
    }


    public void setBandwidthUnit(String bandwidthUnit)
    {
        _bandwidthUnit = bandwidthUnit;
    }


    public String getSuitablePlanPeriod()
    {
        return _SuitablePlanPeriod;
    }


    public void setSuitablePlanPeriod(String SuitablePlanPeriod)
    {
        _SuitablePlanPeriod = SuitablePlanPeriod;
    }

    private long _companyId;
    private long _packageAdvisorID;
    private int _planID;
    private double _minUsageIndicator;
    private double _maxUsageIndicator;
    private String _usageIndicatorUnit;
    private int _minBandwidthIndicator;
    private int _maxBandwidthIndicator;
    private String _bandwidthUnit;
    private String _SuitablePlanPeriod;
}