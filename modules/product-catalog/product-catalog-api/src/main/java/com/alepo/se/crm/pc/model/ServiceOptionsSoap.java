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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ServiceOptionsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceOptionsSoap implements Serializable
{

    public static ServiceOptionsSoap toSoapModel(ServiceOptions model)
    {
        ServiceOptionsSoap soapModel = new ServiceOptionsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setServiceIndex(model.getServiceIndex());
        soapModel.setActive(model.isActive());
        soapModel.setAutoRenew(model.isAutoRenew());
        soapModel.setPurchaseOption(model.getPurchaseOption());
        soapModel.setPurchaseCount(model.getPurchaseCount());
        soapModel.setRecurringFeeCycle(model.getRecurringFeeCycle());
        soapModel.setServiceOptionName(model.getServiceOptionName());
        soapModel.setServiceOptionDisplayName(model.getServiceOptionDisplayName());
        soapModel.setProvidesTokens(model.getProvidesTokens());
        soapModel.setRequiredTokens(model.getRequiredTokens());
        soapModel.setDisallowedTokens(model.getDisallowedTokens());
        soapModel.setValidityDays(model.getValidityDays());
        soapModel.setValidityHours(model.getValidityHours());
        soapModel.setExpiresAfterCycles(model.getExpiresAfterCycles());
        soapModel.setPerpetual(model.isPerpetual());
        soapModel.setRatingTokens(model.getRatingTokens());
        soapModel.setDescription(model.getDescription());
        soapModel.setReactivationAfterDays(model.getReactivationAfterDays());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setEndDate(model.getEndDate());
        soapModel.setCancelAllowed(model.isCancelAllowed());
        soapModel.setCancelAllowedAfterDays(model.getCancelAllowedAfterDays());
        soapModel.setBlockAllowed(model.isBlockAllowed());
        soapModel.setRewardPoint(model.getRewardPoint());
        soapModel.setSetupFeeInstalmentPeriod(model.getSetupFeeInstalmentPeriod());
        soapModel.setTaxPolicyIndex(model.getTaxPolicyIndex());
        soapModel.setCurrency(model.getCurrency());
        soapModel.setUpdateAllowed(model.isUpdateAllowed());
        soapModel.setDriveAccountValidity(model.isDriveAccountValidity());
        soapModel.setAutoTopUp(model.isAutoTopUp());
        soapModel.setRewardPointsOnRenewal(model.getRewardPointsOnRenewal());
        soapModel.setIsPlanLevelTaxApplied(model.isIsPlanLevelTaxApplied());
        soapModel.setIsPlanLevelDiscountApplied(model.isIsPlanLevelDiscountApplied());
        soapModel.setDiscountPolicyIndexes(model.getDiscountPolicyIndexes());
        soapModel.setCommitmentPeriod(model.getCommitmentPeriod());
        return soapModel;
    }


    public static ServiceOptionsSoap[] toSoapModels(ServiceOptions[] models)
    {
        ServiceOptionsSoap[] soapModels = new ServiceOptionsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceOptionsSoap[][] toSoapModels(ServiceOptions[][] models)
    {
        ServiceOptionsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceOptionsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceOptionsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceOptionsSoap[] toSoapModels(List<ServiceOptions> models)
    {
        List<ServiceOptionsSoap> soapModels = new ArrayList<ServiceOptionsSoap>(models.size());
        for (ServiceOptions model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceOptionsSoap[soapModels.size()]);
    }


    public ServiceOptionsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceOptionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceOptionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public int getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(int serviceIndex)
    {
        _serviceIndex = serviceIndex;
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


    public boolean getAutoRenew()
    {
        return _autoRenew;
    }


    public boolean isAutoRenew()
    {
        return _autoRenew;
    }


    public void setAutoRenew(boolean autoRenew)
    {
        _autoRenew = autoRenew;
    }


    public int getPurchaseOption()
    {
        return _purchaseOption;
    }


    public void setPurchaseOption(int purchaseOption)
    {
        _purchaseOption = purchaseOption;
    }


    public Integer getPurchaseCount()
    {
        return _purchaseCount;
    }


    public void setPurchaseCount(Integer purchaseCount)
    {
        _purchaseCount = purchaseCount;
    }


    public int getRecurringFeeCycle()
    {
        return _recurringFeeCycle;
    }


    public void setRecurringFeeCycle(int recurringFeeCycle)
    {
        _recurringFeeCycle = recurringFeeCycle;
    }


    public String getServiceOptionName()
    {
        return _serviceOptionName;
    }


    public void setServiceOptionName(String serviceOptionName)
    {
        _serviceOptionName = serviceOptionName;
    }


    public String getServiceOptionDisplayName()
    {
        return _serviceOptionDisplayName;
    }


    public void setServiceOptionDisplayName(String serviceOptionDisplayName)
    {
        _serviceOptionDisplayName = serviceOptionDisplayName;
    }


    public String getProvidesTokens()
    {
        return _providesTokens;
    }


    public void setProvidesTokens(String providesTokens)
    {
        _providesTokens = providesTokens;
    }


    public String getRequiredTokens()
    {
        return _requiredTokens;
    }


    public void setRequiredTokens(String requiredTokens)
    {
        _requiredTokens = requiredTokens;
    }


    public String getDisallowedTokens()
    {
        return _disallowedTokens;
    }


    public void setDisallowedTokens(String disallowedTokens)
    {
        _disallowedTokens = disallowedTokens;
    }


    public int getValidityDays()
    {
        return _validityDays;
    }


    public void setValidityDays(int validityDays)
    {
        _validityDays = validityDays;
    }


    public int getValidityHours()
    {
        return _validityHours;
    }


    public void setValidityHours(int validityHours)
    {
        _validityHours = validityHours;
    }


    public int getExpiresAfterCycles()
    {
        return _expiresAfterCycles;
    }


    public void setExpiresAfterCycles(int expiresAfterCycles)
    {
        _expiresAfterCycles = expiresAfterCycles;
    }


    public boolean getPerpetual()
    {
        return _perpetual;
    }


    public boolean isPerpetual()
    {
        return _perpetual;
    }


    public void setPerpetual(boolean perpetual)
    {
        _perpetual = perpetual;
    }


    public String getRatingTokens()
    {
        return _ratingTokens;
    }


    public void setRatingTokens(String ratingTokens)
    {
        _ratingTokens = ratingTokens;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getReactivationAfterDays()
    {
        return _reactivationAfterDays;
    }


    public void setReactivationAfterDays(int reactivationAfterDays)
    {
        _reactivationAfterDays = reactivationAfterDays;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getEndDate()
    {
        return _endDate;
    }


    public void setEndDate(Date endDate)
    {
        _endDate = endDate;
    }


    public boolean getCancelAllowed()
    {
        return _cancelAllowed;
    }


    public boolean isCancelAllowed()
    {
        return _cancelAllowed;
    }


    public void setCancelAllowed(boolean cancelAllowed)
    {
        _cancelAllowed = cancelAllowed;
    }


    public int getCancelAllowedAfterDays()
    {
        return _cancelAllowedAfterDays;
    }


    public void setCancelAllowedAfterDays(int cancelAllowedAfterDays)
    {
        _cancelAllowedAfterDays = cancelAllowedAfterDays;
    }


    public boolean getBlockAllowed()
    {
        return _blockAllowed;
    }


    public boolean isBlockAllowed()
    {
        return _blockAllowed;
    }


    public void setBlockAllowed(boolean blockAllowed)
    {
        _blockAllowed = blockAllowed;
    }


    public long getRewardPoint()
    {
        return _rewardPoint;
    }


    public void setRewardPoint(long rewardPoint)
    {
        _rewardPoint = rewardPoint;
    }


    public int getSetupFeeInstalmentPeriod()
    {
        return _setupFeeInstalmentPeriod;
    }


    public void setSetupFeeInstalmentPeriod(int setupFeeInstalmentPeriod)
    {
        _setupFeeInstalmentPeriod = setupFeeInstalmentPeriod;
    }


    public int getTaxPolicyIndex()
    {
        return _taxPolicyIndex;
    }


    public void setTaxPolicyIndex(int taxPolicyIndex)
    {
        _taxPolicyIndex = taxPolicyIndex;
    }


    public String getCurrency()
    {
        return _currency;
    }


    public void setCurrency(String currency)
    {
        _currency = currency;
    }


    public boolean getUpdateAllowed()
    {
        return _updateAllowed;
    }


    public boolean isUpdateAllowed()
    {
        return _updateAllowed;
    }


    public void setUpdateAllowed(boolean updateAllowed)
    {
        _updateAllowed = updateAllowed;
    }


    public boolean getDriveAccountValidity()
    {
        return _driveAccountValidity;
    }


    public boolean isDriveAccountValidity()
    {
        return _driveAccountValidity;
    }


    public void setDriveAccountValidity(boolean driveAccountValidity)
    {
        _driveAccountValidity = driveAccountValidity;
    }


    public boolean getAutoTopUp()
    {
        return _autoTopUp;
    }


    public boolean isAutoTopUp()
    {
        return _autoTopUp;
    }


    public void setAutoTopUp(boolean autoTopUp)
    {
        _autoTopUp = autoTopUp;
    }


    public long getRewardPointsOnRenewal()
    {
        return _rewardPointsOnRenewal;
    }


    public void setRewardPointsOnRenewal(long rewardPointsOnRenewal)
    {
        _rewardPointsOnRenewal = rewardPointsOnRenewal;
    }


    public boolean getIsPlanLevelTaxApplied()
    {
        return _isPlanLevelTaxApplied;
    }


    public boolean isIsPlanLevelTaxApplied()
    {
        return _isPlanLevelTaxApplied;
    }


    public void setIsPlanLevelTaxApplied(boolean isPlanLevelTaxApplied)
    {
        _isPlanLevelTaxApplied = isPlanLevelTaxApplied;
    }


    public boolean getIsPlanLevelDiscountApplied()
    {
        return _isPlanLevelDiscountApplied;
    }


    public boolean isIsPlanLevelDiscountApplied()
    {
        return _isPlanLevelDiscountApplied;
    }


    public void setIsPlanLevelDiscountApplied(boolean isPlanLevelDiscountApplied)
    {
        _isPlanLevelDiscountApplied = isPlanLevelDiscountApplied;
    }


    public String getDiscountPolicyIndexes()
    {
        return _discountPolicyIndexes;
    }


    public void setDiscountPolicyIndexes(String discountPolicyIndexes)
    {
        _discountPolicyIndexes = discountPolicyIndexes;
    }


    public int getCommitmentPeriod()
    {
        return _commitmentPeriod;
    }


    public void setCommitmentPeriod(int commitmentPeriod)
    {
        _commitmentPeriod = commitmentPeriod;
    }

    private long _companyId;
    private long _serviceOptionIndex;
    private int _serviceIndex;
    private boolean _active;
    private boolean _autoRenew;
    private int _purchaseOption;
    private Integer _purchaseCount;
    private int _recurringFeeCycle;
    private String _serviceOptionName;
    private String _serviceOptionDisplayName;
    private String _providesTokens;
    private String _requiredTokens;
    private String _disallowedTokens;
    private int _validityDays;
    private int _validityHours;
    private int _expiresAfterCycles;
    private boolean _perpetual;
    private String _ratingTokens;
    private String _description;
    private int _reactivationAfterDays;
    private Date _startDate;
    private Date _endDate;
    private boolean _cancelAllowed;
    private int _cancelAllowedAfterDays;
    private boolean _blockAllowed;
    private long _rewardPoint;
    private int _setupFeeInstalmentPeriod;
    private int _taxPolicyIndex;
    private String _currency;
    private boolean _updateAllowed;
    private boolean _driveAccountValidity;
    private boolean _autoTopUp;
    private long _rewardPointsOnRenewal;
    private boolean _isPlanLevelTaxApplied;
    private boolean _isPlanLevelDiscountApplied;
    private String _discountPolicyIndexes;
    private int _commitmentPeriod;
}