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
 * {@link com.alepo.se.crm.rc.service.http.RatePlanServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RatePlanSoap implements Serializable
{

    public static RatePlanSoap toSoapModel(RatePlan model)
    {
        RatePlanSoap soapModel = new RatePlanSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRatePlanIndex(model.getRatePlanIndex());
        soapModel.setName(model.getName());
        soapModel.setRatingGroupIdentifier(model.getRatingGroupIdentifier());
        soapModel.setServiceIdentifier(model.getServiceIdentifier());
        soapModel.setServiceUnitType(model.getServiceUnitType());
        soapModel.setQuota(model.getQuota());
        soapModel.setQuotaUnit(model.getQuotaUnit());
        soapModel.setQuotaThreshold(model.getQuotaThreshold());
        soapModel.setQuotaThresholdUnit(model.getQuotaThresholdUnit());
        soapModel.setRatingMethod(model.getRatingMethod());
        soapModel.setIsActive(model.getIsActive());
        soapModel.setBalanceexpiryaction(model.getBalanceexpiryaction());
        soapModel.setRedirectAddressType(model.getRedirectAddressType());
        soapModel.setRedirectAddress(model.getRedirectAddress());
        soapModel.setRestrictionFilterRule(model.getRestrictionFilterRule());
        soapModel.setRestrictionFilterID(model.getRestrictionFilterID());
        soapModel.setDescription(model.getDescription());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setChargeChild(model.isChargeChild());
        soapModel.setChargeParent(model.isChargeParent());
        soapModel.setTimeQuota(model.getTimeQuota());
        soapModel.setTimeQuotaThreshold(model.getTimeQuotaThreshold());
        soapModel.setVolumeQuotaThreshold(model.getVolumeQuotaThreshold());
        soapModel.setVolumeQuota(model.getVolumeQuota());
        soapModel.setIsPcrf(model.getIsPcrf());
        return soapModel;
    }


    public static RatePlanSoap[] toSoapModels(RatePlan[] models)
    {
        RatePlanSoap[] soapModels = new RatePlanSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RatePlanSoap[][] toSoapModels(RatePlan[][] models)
    {
        RatePlanSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RatePlanSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RatePlanSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RatePlanSoap[] toSoapModels(List<RatePlan> models)
    {
        List<RatePlanSoap> soapModels = new ArrayList<RatePlanSoap>(models.size());
        for (RatePlan model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RatePlanSoap[soapModels.size()]);
    }


    public RatePlanSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ratePlanIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRatePlanIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRatePlanIndex()
    {
        return _ratePlanIndex;
    }


    public void setRatePlanIndex(long ratePlanIndex)
    {
        _ratePlanIndex = ratePlanIndex;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public Integer getRatingGroupIdentifier()
    {
        return _ratingGroupIdentifier;
    }


    public void setRatingGroupIdentifier(Integer ratingGroupIdentifier)
    {
        _ratingGroupIdentifier = ratingGroupIdentifier;
    }


    public Integer getServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public void setServiceIdentifier(Integer serviceIdentifier)
    {
        _serviceIdentifier = serviceIdentifier;
    }


    public String getServiceUnitType()
    {
        return _serviceUnitType;
    }


    public void setServiceUnitType(String serviceUnitType)
    {
        _serviceUnitType = serviceUnitType;
    }


    public double getQuota()
    {
        return _quota;
    }


    public void setQuota(double quota)
    {
        _quota = quota;
    }


    public int getQuotaUnit()
    {
        return _quotaUnit;
    }


    public void setQuotaUnit(int quotaUnit)
    {
        _quotaUnit = quotaUnit;
    }


    public double getQuotaThreshold()
    {
        return _quotaThreshold;
    }


    public void setQuotaThreshold(double quotaThreshold)
    {
        _quotaThreshold = quotaThreshold;
    }


    public int getQuotaThresholdUnit()
    {
        return _quotaThresholdUnit;
    }


    public void setQuotaThresholdUnit(int quotaThresholdUnit)
    {
        _quotaThresholdUnit = quotaThresholdUnit;
    }


    public int getRatingMethod()
    {
        return _ratingMethod;
    }


    public void setRatingMethod(int ratingMethod)
    {
        _ratingMethod = ratingMethod;
    }


    public int getIsActive()
    {
        return _isActive;
    }


    public void setIsActive(int isActive)
    {
        _isActive = isActive;
    }


    public int getBalanceexpiryaction()
    {
        return _balanceexpiryaction;
    }


    public void setBalanceexpiryaction(int balanceexpiryaction)
    {
        _balanceexpiryaction = balanceexpiryaction;
    }


    public int getRedirectAddressType()
    {
        return _redirectAddressType;
    }


    public void setRedirectAddressType(int redirectAddressType)
    {
        _redirectAddressType = redirectAddressType;
    }


    public String getRedirectAddress()
    {
        return _redirectAddress;
    }


    public void setRedirectAddress(String redirectAddress)
    {
        _redirectAddress = redirectAddress;
    }


    public String getRestrictionFilterRule()
    {
        return _restrictionFilterRule;
    }


    public void setRestrictionFilterRule(String restrictionFilterRule)
    {
        _restrictionFilterRule = restrictionFilterRule;
    }


    public String getRestrictionFilterID()
    {
        return _restrictionFilterID;
    }


    public void setRestrictionFilterID(String restrictionFilterID)
    {
        _restrictionFilterID = restrictionFilterID;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public Integer getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(Integer affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public boolean getChargeChild()
    {
        return _chargeChild;
    }


    public boolean isChargeChild()
    {
        return _chargeChild;
    }


    public void setChargeChild(boolean chargeChild)
    {
        _chargeChild = chargeChild;
    }


    public boolean getChargeParent()
    {
        return _chargeParent;
    }


    public boolean isChargeParent()
    {
        return _chargeParent;
    }


    public void setChargeParent(boolean chargeParent)
    {
        _chargeParent = chargeParent;
    }


    public int getTimeQuota()
    {
        return _timeQuota;
    }


    public void setTimeQuota(int timeQuota)
    {
        _timeQuota = timeQuota;
    }


    public int getTimeQuotaThreshold()
    {
        return _timeQuotaThreshold;
    }


    public void setTimeQuotaThreshold(int timeQuotaThreshold)
    {
        _timeQuotaThreshold = timeQuotaThreshold;
    }


    public int getVolumeQuotaThreshold()
    {
        return _volumeQuotaThreshold;
    }


    public void setVolumeQuotaThreshold(int volumeQuotaThreshold)
    {
        _volumeQuotaThreshold = volumeQuotaThreshold;
    }


    public int getVolumeQuota()
    {
        return _volumeQuota;
    }


    public void setVolumeQuota(int volumeQuota)
    {
        _volumeQuota = volumeQuota;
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
    private long _ratePlanIndex;
    private String _name;
    private Integer _ratingGroupIdentifier;
    private Integer _serviceIdentifier;
    private String _serviceUnitType;
    private double _quota;
    private int _quotaUnit;
    private double _quotaThreshold;
    private int _quotaThresholdUnit;
    private int _ratingMethod;
    private int _isActive;
    private int _balanceexpiryaction;
    private int _redirectAddressType;
    private String _redirectAddress;
    private String _restrictionFilterRule;
    private String _restrictionFilterID;
    private String _description;
    private Integer _affiliateIndex;
    private boolean _chargeChild;
    private boolean _chargeParent;
    private int _timeQuota;
    private int _timeQuotaThreshold;
    private int _volumeQuotaThreshold;
    private int _volumeQuota;
    private int _isPcrf;
}