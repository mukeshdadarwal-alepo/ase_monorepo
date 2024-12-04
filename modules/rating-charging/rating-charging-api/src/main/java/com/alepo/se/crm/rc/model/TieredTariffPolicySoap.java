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
 * {@link com.alepo.se.crm.rc.service.http.TieredTariffPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TieredTariffPolicySoap implements Serializable
{

    public static TieredTariffPolicySoap toSoapModel(TieredTariffPolicy model)
    {
        TieredTariffPolicySoap soapModel = new TieredTariffPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTieredTariffPolicyIndex(model.getTieredTariffPolicyIndex());
        soapModel.setName(model.getName());
        soapModel.setDescription(model.getDescription());
        soapModel.setCountFreeTime(model.getCountFreeTime());
        soapModel.setAccumulation(model.getAccumulation());
        soapModel.setNonAccumulated(model.isNonAccumulated());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setServiceIdentifier(model.getServiceIdentifier());
        soapModel.setRatingGroupidentifier(model.getRatingGroupidentifier());
        soapModel.setIsActive(model.getIsActive());
        soapModel.setUsageAccumulator(model.getUsageAccumulator());
        soapModel.setServiceUnitType(model.getServiceUnitType());
        soapModel.setIsPcrf(model.getIsPcrf());
        return soapModel;
    }


    public static TieredTariffPolicySoap[] toSoapModels(TieredTariffPolicy[] models)
    {
        TieredTariffPolicySoap[] soapModels = new TieredTariffPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TieredTariffPolicySoap[][] toSoapModels(TieredTariffPolicy[][] models)
    {
        TieredTariffPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TieredTariffPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TieredTariffPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TieredTariffPolicySoap[] toSoapModels(List<TieredTariffPolicy> models)
    {
        List<TieredTariffPolicySoap> soapModels = new ArrayList<TieredTariffPolicySoap>(models.size());
        for (TieredTariffPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TieredTariffPolicySoap[soapModels.size()]);
    }


    public TieredTariffPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _tieredTariffPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTieredTariffPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTieredTariffPolicyIndex()
    {
        return _tieredTariffPolicyIndex;
    }


    public void setTieredTariffPolicyIndex(long tieredTariffPolicyIndex)
    {
        _tieredTariffPolicyIndex = tieredTariffPolicyIndex;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getCountFreeTime()
    {
        return _countFreeTime;
    }


    public void setCountFreeTime(int countFreeTime)
    {
        _countFreeTime = countFreeTime;
    }


    public int getAccumulation()
    {
        return _accumulation;
    }


    public void setAccumulation(int accumulation)
    {
        _accumulation = accumulation;
    }


    public boolean getNonAccumulated()
    {
        return _nonAccumulated;
    }


    public boolean isNonAccumulated()
    {
        return _nonAccumulated;
    }


    public void setNonAccumulated(boolean nonAccumulated)
    {
        _nonAccumulated = nonAccumulated;
    }


    public int getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(int affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public Integer getServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public void setServiceIdentifier(Integer serviceIdentifier)
    {
        _serviceIdentifier = serviceIdentifier;
    }


    public Integer getRatingGroupidentifier()
    {
        return _ratingGroupidentifier;
    }


    public void setRatingGroupidentifier(Integer ratingGroupidentifier)
    {
        _ratingGroupidentifier = ratingGroupidentifier;
    }


    public int getIsActive()
    {
        return _isActive;
    }


    public void setIsActive(int isActive)
    {
        _isActive = isActive;
    }


    public String getUsageAccumulator()
    {
        return _usageAccumulator;
    }


    public void setUsageAccumulator(String usageAccumulator)
    {
        _usageAccumulator = usageAccumulator;
    }


    public String getServiceUnitType()
    {
        return _serviceUnitType;
    }


    public void setServiceUnitType(String serviceUnitType)
    {
        _serviceUnitType = serviceUnitType;
    }


    public int getIsPcrf()
    {
        return _isPcrf;
    }


    public void setIsPcrf(int isPcrf)
    {
        _isPcrf = isPcrf;
    }

    private long _companyId;
    private long _tieredTariffPolicyIndex;
    private String _name;
    private String _description;
    private int _countFreeTime;
    private int _accumulation;
    private boolean _nonAccumulated;
    private int _affiliateIndex;
    private Integer _serviceIdentifier;
    private Integer _ratingGroupidentifier;
    private int _isActive;
    private String _usageAccumulator;
    private String _serviceUnitType;
    private int _isPcrf;
}