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
 * {@link com.alepo.se.crm.pc.service.http.FreezeAccountPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class FreezeAccountPolicySoap implements Serializable
{

    public static FreezeAccountPolicySoap toSoapModel(FreezeAccountPolicy model)
    {
        FreezeAccountPolicySoap soapModel = new FreezeAccountPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setFreezeAccountPolicyIndex(model.getFreezeAccountPolicyIndex());
        soapModel.setFreezeAccountPolicyName(model.getFreezeAccountPolicyName());
        soapModel.setDescription(model.getDescription());
        soapModel.setMaxFreezePeriod(model.getMaxFreezePeriod());
        soapModel.setMinInterval(model.getMinInterval());
        soapModel.setMaxTimesInYear(model.getMaxTimesInYear());
        soapModel.setFixedFreezeFee(model.getFixedFreezeFee());
        soapModel.setGlCodeForFixedFreezeFee(model.getGlCodeForFixedFreezeFee());
        soapModel.setActive(model.isActive());
        soapModel.setFreezeFeePerBillingCycle(model.getFreezeFeePerBillingCycle());
        soapModel.setGlCodePerBillingCycle(model.getGlCodePerBillingCycle());
        return soapModel;
    }


    public static FreezeAccountPolicySoap[] toSoapModels(FreezeAccountPolicy[] models)
    {
        FreezeAccountPolicySoap[] soapModels = new FreezeAccountPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static FreezeAccountPolicySoap[][] toSoapModels(FreezeAccountPolicy[][] models)
    {
        FreezeAccountPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new FreezeAccountPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new FreezeAccountPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static FreezeAccountPolicySoap[] toSoapModels(List<FreezeAccountPolicy> models)
    {
        List<FreezeAccountPolicySoap> soapModels = new ArrayList<FreezeAccountPolicySoap>(models.size());
        for (FreezeAccountPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new FreezeAccountPolicySoap[soapModels.size()]);
    }


    public FreezeAccountPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _freezeAccountPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setFreezeAccountPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getFreezeAccountPolicyIndex()
    {
        return _freezeAccountPolicyIndex;
    }


    public void setFreezeAccountPolicyIndex(long freezeAccountPolicyIndex)
    {
        _freezeAccountPolicyIndex = freezeAccountPolicyIndex;
    }


    public String getFreezeAccountPolicyName()
    {
        return _freezeAccountPolicyName;
    }


    public void setFreezeAccountPolicyName(String freezeAccountPolicyName)
    {
        _freezeAccountPolicyName = freezeAccountPolicyName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getMaxFreezePeriod()
    {
        return _maxFreezePeriod;
    }


    public void setMaxFreezePeriod(int maxFreezePeriod)
    {
        _maxFreezePeriod = maxFreezePeriod;
    }


    public int getMinInterval()
    {
        return _minInterval;
    }


    public void setMinInterval(int minInterval)
    {
        _minInterval = minInterval;
    }


    public int getMaxTimesInYear()
    {
        return _maxTimesInYear;
    }


    public void setMaxTimesInYear(int maxTimesInYear)
    {
        _maxTimesInYear = maxTimesInYear;
    }


    public double getFixedFreezeFee()
    {
        return _fixedFreezeFee;
    }


    public void setFixedFreezeFee(double fixedFreezeFee)
    {
        _fixedFreezeFee = fixedFreezeFee;
    }


    public int getGlCodeForFixedFreezeFee()
    {
        return _glCodeForFixedFreezeFee;
    }


    public void setGlCodeForFixedFreezeFee(int glCodeForFixedFreezeFee)
    {
        _glCodeForFixedFreezeFee = glCodeForFixedFreezeFee;
    }


    public boolean getActive()
    {
        return _active;
    }


    public boolean isActive()
    {
        return _active;
    }


    public void setActive(boolean active)
    {
        _active = active;
    }


    public double getFreezeFeePerBillingCycle()
    {
        return _freezeFeePerBillingCycle;
    }


    public void setFreezeFeePerBillingCycle(double freezeFeePerBillingCycle)
    {
        _freezeFeePerBillingCycle = freezeFeePerBillingCycle;
    }


    public int getGlCodePerBillingCycle()
    {
        return _glCodePerBillingCycle;
    }


    public void setGlCodePerBillingCycle(int glCodePerBillingCycle)
    {
        _glCodePerBillingCycle = glCodePerBillingCycle;
    }

    private long _companyId;
    private long _freezeAccountPolicyIndex;
    private String _freezeAccountPolicyName;
    private String _description;
    private int _maxFreezePeriod;
    private int _minInterval;
    private int _maxTimesInYear;
    private double _fixedFreezeFee;
    private int _glCodeForFixedFreezeFee;
    private boolean _active;
    private double _freezeFeePerBillingCycle;
    private int _glCodePerBillingCycle;
}