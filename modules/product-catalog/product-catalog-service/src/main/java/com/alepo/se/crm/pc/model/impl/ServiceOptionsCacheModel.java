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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.ServiceOptions;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ServiceOptions in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceOptionsCacheModel implements CacheModel<ServiceOptions>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceOptionsCacheModel))
        {
            return false;
        }
        ServiceOptionsCacheModel serviceOptionsCacheModel = (ServiceOptionsCacheModel) object;
        if (serviceOptionIndex == serviceOptionsCacheModel.serviceOptionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceOptionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(75);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", active=");
        sb.append(active);
        sb.append(", autoRenew=");
        sb.append(autoRenew);
        sb.append(", purchaseOption=");
        sb.append(purchaseOption);
        sb.append(", purchaseCount=");
        sb.append(purchaseCount);
        sb.append(", recurringFeeCycle=");
        sb.append(recurringFeeCycle);
        sb.append(", serviceOptionName=");
        sb.append(serviceOptionName);
        sb.append(", serviceOptionDisplayName=");
        sb.append(serviceOptionDisplayName);
        sb.append(", providesTokens=");
        sb.append(providesTokens);
        sb.append(", requiredTokens=");
        sb.append(requiredTokens);
        sb.append(", disallowedTokens=");
        sb.append(disallowedTokens);
        sb.append(", validityDays=");
        sb.append(validityDays);
        sb.append(", validityHours=");
        sb.append(validityHours);
        sb.append(", expiresAfterCycles=");
        sb.append(expiresAfterCycles);
        sb.append(", perpetual=");
        sb.append(perpetual);
        sb.append(", ratingTokens=");
        sb.append(ratingTokens);
        sb.append(", description=");
        sb.append(description);
        sb.append(", reactivationAfterDays=");
        sb.append(reactivationAfterDays);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", endDate=");
        sb.append(endDate);
        sb.append(", cancelAllowed=");
        sb.append(cancelAllowed);
        sb.append(", cancelAllowedAfterDays=");
        sb.append(cancelAllowedAfterDays);
        sb.append(", blockAllowed=");
        sb.append(blockAllowed);
        sb.append(", rewardPoint=");
        sb.append(rewardPoint);
        sb.append(", setupFeeInstalmentPeriod=");
        sb.append(setupFeeInstalmentPeriod);
        sb.append(", taxPolicyIndex=");
        sb.append(taxPolicyIndex);
        sb.append(", currency=");
        sb.append(currency);
        sb.append(", updateAllowed=");
        sb.append(updateAllowed);
        sb.append(", driveAccountValidity=");
        sb.append(driveAccountValidity);
        sb.append(", autoTopUp=");
        sb.append(autoTopUp);
        sb.append(", rewardPointsOnRenewal=");
        sb.append(rewardPointsOnRenewal);
        sb.append(", isPlanLevelTaxApplied=");
        sb.append(isPlanLevelTaxApplied);
        sb.append(", isPlanLevelDiscountApplied=");
        sb.append(isPlanLevelDiscountApplied);
        sb.append(", discountPolicyIndexes=");
        sb.append(discountPolicyIndexes);
        sb.append(", commitmentPeriod=");
        sb.append(commitmentPeriod);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceOptions toEntityModel()
    {
        ServiceOptionsImpl serviceOptionsImpl = new ServiceOptionsImpl();
        serviceOptionsImpl.setCompanyId(companyId);
        serviceOptionsImpl.setServiceOptionIndex(serviceOptionIndex);
        serviceOptionsImpl.setServiceIndex(serviceIndex);
        serviceOptionsImpl.setActive(active);
        serviceOptionsImpl.setAutoRenew(autoRenew);
        serviceOptionsImpl.setPurchaseOption(purchaseOption);
        serviceOptionsImpl.setPurchaseCount(purchaseCount);
        serviceOptionsImpl.setRecurringFeeCycle(recurringFeeCycle);
        if (serviceOptionName == null)
        {
            serviceOptionsImpl.setServiceOptionName("");
        }
        else
        {
            serviceOptionsImpl.setServiceOptionName(serviceOptionName);
        }
        if (serviceOptionDisplayName == null)
        {
            serviceOptionsImpl.setServiceOptionDisplayName("");
        }
        else
        {
            serviceOptionsImpl.setServiceOptionDisplayName(serviceOptionDisplayName);
        }
        if (providesTokens == null)
        {
            serviceOptionsImpl.setProvidesTokens("");
        }
        else
        {
            serviceOptionsImpl.setProvidesTokens(providesTokens);
        }
        if (requiredTokens == null)
        {
            serviceOptionsImpl.setRequiredTokens("");
        }
        else
        {
            serviceOptionsImpl.setRequiredTokens(requiredTokens);
        }
        if (disallowedTokens == null)
        {
            serviceOptionsImpl.setDisallowedTokens("");
        }
        else
        {
            serviceOptionsImpl.setDisallowedTokens(disallowedTokens);
        }
        serviceOptionsImpl.setValidityDays(validityDays);
        serviceOptionsImpl.setValidityHours(validityHours);
        serviceOptionsImpl.setExpiresAfterCycles(expiresAfterCycles);
        serviceOptionsImpl.setPerpetual(perpetual);
        if (ratingTokens == null)
        {
            serviceOptionsImpl.setRatingTokens("");
        }
        else
        {
            serviceOptionsImpl.setRatingTokens(ratingTokens);
        }
        if (description == null)
        {
            serviceOptionsImpl.setDescription("");
        }
        else
        {
            serviceOptionsImpl.setDescription(description);
        }
        serviceOptionsImpl.setReactivationAfterDays(reactivationAfterDays);
        if (startDate == Long.MIN_VALUE)
        {
            serviceOptionsImpl.setStartDate(null);
        }
        else
        {
            serviceOptionsImpl.setStartDate(new Date(startDate));
        }
        if (endDate == Long.MIN_VALUE)
        {
            serviceOptionsImpl.setEndDate(null);
        }
        else
        {
            serviceOptionsImpl.setEndDate(new Date(endDate));
        }
        serviceOptionsImpl.setCancelAllowed(cancelAllowed);
        serviceOptionsImpl.setCancelAllowedAfterDays(cancelAllowedAfterDays);
        serviceOptionsImpl.setBlockAllowed(blockAllowed);
        serviceOptionsImpl.setRewardPoint(rewardPoint);
        serviceOptionsImpl.setSetupFeeInstalmentPeriod(setupFeeInstalmentPeriod);
        serviceOptionsImpl.setTaxPolicyIndex(taxPolicyIndex);
        if (currency == null)
        {
            serviceOptionsImpl.setCurrency("");
        }
        else
        {
            serviceOptionsImpl.setCurrency(currency);
        }
        serviceOptionsImpl.setUpdateAllowed(updateAllowed);
        serviceOptionsImpl.setDriveAccountValidity(driveAccountValidity);
        serviceOptionsImpl.setAutoTopUp(autoTopUp);
        serviceOptionsImpl.setRewardPointsOnRenewal(rewardPointsOnRenewal);
        serviceOptionsImpl.setIsPlanLevelTaxApplied(isPlanLevelTaxApplied);
        serviceOptionsImpl.setIsPlanLevelDiscountApplied(isPlanLevelDiscountApplied);
        if (discountPolicyIndexes == null)
        {
            serviceOptionsImpl.setDiscountPolicyIndexes("");
        }
        else
        {
            serviceOptionsImpl.setDiscountPolicyIndexes(discountPolicyIndexes);
        }
        serviceOptionsImpl.setCommitmentPeriod(commitmentPeriod);
        serviceOptionsImpl.resetOriginalValues();
        return serviceOptionsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        serviceIndex = objectInput.readInt();
        active = objectInput.readBoolean();
        autoRenew = objectInput.readBoolean();
        purchaseOption = objectInput.readInt();
        purchaseCount = objectInput.readInt();
        recurringFeeCycle = objectInput.readInt();
        serviceOptionName = objectInput.readUTF();
        serviceOptionDisplayName = objectInput.readUTF();
        providesTokens = objectInput.readUTF();
        requiredTokens = objectInput.readUTF();
        disallowedTokens = objectInput.readUTF();
        validityDays = objectInput.readInt();
        validityHours = objectInput.readInt();
        expiresAfterCycles = objectInput.readInt();
        perpetual = objectInput.readBoolean();
        ratingTokens = objectInput.readUTF();
        description = objectInput.readUTF();
        reactivationAfterDays = objectInput.readInt();
        startDate = objectInput.readLong();
        endDate = objectInput.readLong();
        cancelAllowed = objectInput.readBoolean();
        cancelAllowedAfterDays = objectInput.readInt();
        blockAllowed = objectInput.readBoolean();
        rewardPoint = objectInput.readLong();
        setupFeeInstalmentPeriod = objectInput.readInt();
        taxPolicyIndex = objectInput.readInt();
        currency = objectInput.readUTF();
        updateAllowed = objectInput.readBoolean();
        driveAccountValidity = objectInput.readBoolean();
        autoTopUp = objectInput.readBoolean();
        rewardPointsOnRenewal = objectInput.readLong();
        isPlanLevelTaxApplied = objectInput.readBoolean();
        isPlanLevelDiscountApplied = objectInput.readBoolean();
        discountPolicyIndexes = objectInput.readUTF();
        commitmentPeriod = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceOptionIndex);
        objectOutput.writeInt(serviceIndex);
        objectOutput.writeBoolean(active);
        objectOutput.writeBoolean(autoRenew);
        objectOutput.writeInt(purchaseOption);
        objectOutput.writeInt(purchaseCount);
        objectOutput.writeInt(recurringFeeCycle);
        if (serviceOptionName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceOptionName);
        }
        if (serviceOptionDisplayName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceOptionDisplayName);
        }
        if (providesTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(providesTokens);
        }
        if (requiredTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(requiredTokens);
        }
        if (disallowedTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(disallowedTokens);
        }
        objectOutput.writeInt(validityDays);
        objectOutput.writeInt(validityHours);
        objectOutput.writeInt(expiresAfterCycles);
        objectOutput.writeBoolean(perpetual);
        if (ratingTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ratingTokens);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(reactivationAfterDays);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(endDate);
        objectOutput.writeBoolean(cancelAllowed);
        objectOutput.writeInt(cancelAllowedAfterDays);
        objectOutput.writeBoolean(blockAllowed);
        objectOutput.writeLong(rewardPoint);
        objectOutput.writeInt(setupFeeInstalmentPeriod);
        objectOutput.writeInt(taxPolicyIndex);
        if (currency == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(currency);
        }
        objectOutput.writeBoolean(updateAllowed);
        objectOutput.writeBoolean(driveAccountValidity);
        objectOutput.writeBoolean(autoTopUp);
        objectOutput.writeLong(rewardPointsOnRenewal);
        objectOutput.writeBoolean(isPlanLevelTaxApplied);
        objectOutput.writeBoolean(isPlanLevelDiscountApplied);
        if (discountPolicyIndexes == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(discountPolicyIndexes);
        }
        objectOutput.writeInt(commitmentPeriod);
    }

    public long companyId;
    public long serviceOptionIndex;
    public int serviceIndex;
    public boolean active;
    public boolean autoRenew;
    public int purchaseOption;
    public int purchaseCount;
    public int recurringFeeCycle;
    public String serviceOptionName;
    public String serviceOptionDisplayName;
    public String providesTokens;
    public String requiredTokens;
    public String disallowedTokens;
    public int validityDays;
    public int validityHours;
    public int expiresAfterCycles;
    public boolean perpetual;
    public String ratingTokens;
    public String description;
    public int reactivationAfterDays;
    public long startDate;
    public long endDate;
    public boolean cancelAllowed;
    public int cancelAllowedAfterDays;
    public boolean blockAllowed;
    public long rewardPoint;
    public int setupFeeInstalmentPeriod;
    public int taxPolicyIndex;
    public String currency;
    public boolean updateAllowed;
    public boolean driveAccountValidity;
    public boolean autoTopUp;
    public long rewardPointsOnRenewal;
    public boolean isPlanLevelTaxApplied;
    public boolean isPlanLevelDiscountApplied;
    public String discountPolicyIndexes;
    public int commitmentPeriod;
}