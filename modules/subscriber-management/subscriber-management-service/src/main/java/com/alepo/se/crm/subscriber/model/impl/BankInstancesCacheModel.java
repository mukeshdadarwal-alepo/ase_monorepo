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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.BankInstances;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BankInstances in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BankInstancesCacheModel implements CacheModel<BankInstances>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BankInstancesCacheModel))
        {
            return false;
        }
        BankInstancesCacheModel bankInstancesCacheModel = (BankInstancesCacheModel) object;
        if (bankInstanceIndex == bankInstancesCacheModel.bankInstanceIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, bankInstanceIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(47);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", bankInstanceIndex=");
        sb.append(bankInstanceIndex);
        sb.append(", subscriptionIndex=");
        sb.append(subscriptionIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", balance=");
        sb.append(balance);
        sb.append(", accumulatedUsage=");
        sb.append(accumulatedUsage);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", validityDate=");
        sb.append(validityDate);
        sb.append(", associatedServices=");
        sb.append(associatedServices);
        sb.append(", creditLimit=");
        sb.append(creditLimit);
        sb.append(", creditLine=");
        sb.append(creditLine);
        sb.append(", isUnlimitedBank=");
        sb.append(isUnlimitedBank);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", features=");
        sb.append(features);
        sb.append(", previousBalance=");
        sb.append(previousBalance);
        sb.append(", recurringBalance=");
        sb.append(recurringBalance);
        sb.append(", reservedUnits=");
        sb.append(reservedUnits);
        sb.append(", priorityLevel=");
        sb.append(priorityLevel);
        sb.append(", activationStatus=");
        sb.append(activationStatus);
        sb.append(", validityDays=");
        sb.append(validityDays);
        sb.append(", originalBal=");
        sb.append(originalBal);
        sb.append(", pcOfferName=");
        sb.append(pcOfferName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BankInstances toEntityModel()
    {
        BankInstancesImpl bankInstancesImpl = new BankInstancesImpl();
        bankInstancesImpl.setCompanyId(companyId);
        bankInstancesImpl.setBankInstanceIndex(bankInstanceIndex);
        bankInstancesImpl.setSubscriptionIndex(subscriptionIndex);
        bankInstancesImpl.setBankTypeIndex(bankTypeIndex);
        if (crmSystemId == null)
        {
            bankInstancesImpl.setCrmSystemId("");
        }
        else
        {
            bankInstancesImpl.setCrmSystemId(crmSystemId);
        }
        bankInstancesImpl.setBalance(balance);
        bankInstancesImpl.setAccumulatedUsage(accumulatedUsage);
        if (startDate == Long.MIN_VALUE)
        {
            bankInstancesImpl.setStartDate(null);
        }
        else
        {
            bankInstancesImpl.setStartDate(new Date(startDate));
        }
        if (validityDate == Long.MIN_VALUE)
        {
            bankInstancesImpl.setValidityDate(null);
        }
        else
        {
            bankInstancesImpl.setValidityDate(new Date(validityDate));
        }
        if (associatedServices == null)
        {
            bankInstancesImpl.setAssociatedServices("");
        }
        else
        {
            bankInstancesImpl.setAssociatedServices(associatedServices);
        }
        bankInstancesImpl.setCreditLimit(creditLimit);
        bankInstancesImpl.setCreditLine(creditLine);
        bankInstancesImpl.setIsUnlimitedBank(isUnlimitedBank);
        bankInstancesImpl.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        if (features == null)
        {
            bankInstancesImpl.setFeatures("");
        }
        else
        {
            bankInstancesImpl.setFeatures(features);
        }
        bankInstancesImpl.setPreviousBalance(previousBalance);
        bankInstancesImpl.setRecurringBalance(recurringBalance);
        bankInstancesImpl.setReservedUnits(reservedUnits);
        bankInstancesImpl.setPriorityLevel(priorityLevel);
        bankInstancesImpl.setActivationStatus(activationStatus);
        bankInstancesImpl.setValidityDays(validityDays);
        bankInstancesImpl.setOriginalBal(originalBal);
        if (pcOfferName == null)
        {
            bankInstancesImpl.setPcOfferName("");
        }
        else
        {
            bankInstancesImpl.setPcOfferName(pcOfferName);
        }
        bankInstancesImpl.resetOriginalValues();
        return bankInstancesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        bankInstanceIndex = objectInput.readLong();
        subscriptionIndex = objectInput.readLong();
        bankTypeIndex = objectInput.readLong();
        crmSystemId = objectInput.readUTF();
        balance = objectInput.readDouble();
        accumulatedUsage = objectInput.readDouble();
        startDate = objectInput.readLong();
        validityDate = objectInput.readLong();
        associatedServices = objectInput.readUTF();
        creditLimit = objectInput.readDouble();
        creditLine = objectInput.readDouble();
        isUnlimitedBank = objectInput.readInt();
        subscriptionIdentifierIndex = objectInput.readLong();
        features = objectInput.readUTF();
        previousBalance = objectInput.readDouble();
        recurringBalance = objectInput.readDouble();
        reservedUnits = objectInput.readDouble();
        priorityLevel = objectInput.readInt();
        activationStatus = objectInput.readInt();
        validityDays = objectInput.readInt();
        originalBal = objectInput.readDouble();
        pcOfferName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(bankInstanceIndex);
        objectOutput.writeLong(subscriptionIndex);
        objectOutput.writeLong(bankTypeIndex);
        if (crmSystemId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(crmSystemId);
        }
        objectOutput.writeDouble(balance);
        objectOutput.writeDouble(accumulatedUsage);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(validityDate);
        if (associatedServices == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(associatedServices);
        }
        objectOutput.writeDouble(creditLimit);
        objectOutput.writeDouble(creditLine);
        objectOutput.writeInt(isUnlimitedBank);
        objectOutput.writeLong(subscriptionIdentifierIndex);
        if (features == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(features);
        }
        objectOutput.writeDouble(previousBalance);
        objectOutput.writeDouble(recurringBalance);
        objectOutput.writeDouble(reservedUnits);
        objectOutput.writeInt(priorityLevel);
        objectOutput.writeInt(activationStatus);
        objectOutput.writeInt(validityDays);
        objectOutput.writeDouble(originalBal);
        if (pcOfferName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pcOfferName);
        }
    }

    public long companyId;
    public long bankInstanceIndex;
    public long subscriptionIndex;
    public long bankTypeIndex;
    public String crmSystemId;
    public double balance;
    public double accumulatedUsage;
    public long startDate;
    public long validityDate;
    public String associatedServices;
    public double creditLimit;
    public double creditLine;
    public int isUnlimitedBank;
    public long subscriptionIdentifierIndex;
    public String features;
    public double previousBalance;
    public double recurringBalance;
    public double reservedUnits;
    public int priorityLevel;
    public int activationStatus;
    public int validityDays;
    public double originalBal;
    public String pcOfferName;
}