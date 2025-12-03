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
package com.alepo.se.crm.archive.model.impl;

import com.alepo.se.crm.archive.model.BankInstancesHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BankInstancesHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BankInstancesHistoryCacheModel implements CacheModel<BankInstancesHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BankInstancesHistoryCacheModel))
        {
            return false;
        }
        BankInstancesHistoryCacheModel bankInstancesHistoryCacheModel = (BankInstancesHistoryCacheModel) object;
        if (bankInstanceIndex == bankInstancesHistoryCacheModel.bankInstanceIndex)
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
        StringBundler sb = new StringBundler(39);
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
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", validityDate=");
        sb.append(validityDate);
        sb.append(", accumulatedUsage=");
        sb.append(accumulatedUsage);
        sb.append(", creditLimit=");
        sb.append(creditLimit);
        sb.append(", creditLine=");
        sb.append(creditLine);
        sb.append(", associatedServices=");
        sb.append(associatedServices);
        sb.append(", isUnlimitedBank=");
        sb.append(isUnlimitedBank);
        sb.append(", reservedUnits=");
        sb.append(reservedUnits);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", features=");
        sb.append(features);
        sb.append(", previousBalance=");
        sb.append(previousBalance);
        sb.append(", recurringBalance=");
        sb.append(recurringBalance);
        sb.append(", historyDate=");
        sb.append(historyDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BankInstancesHistory toEntityModel()
    {
        BankInstancesHistoryImpl bankInstancesHistoryImpl = new BankInstancesHistoryImpl();
        bankInstancesHistoryImpl.setCompanyId(companyId);
        bankInstancesHistoryImpl.setBankInstanceIndex(bankInstanceIndex);
        bankInstancesHistoryImpl.setSubscriptionIndex(subscriptionIndex);
        bankInstancesHistoryImpl.setBankTypeIndex(bankTypeIndex);
        if (crmSystemId == null)
        {
            bankInstancesHistoryImpl.setCrmSystemId("");
        }
        else
        {
            bankInstancesHistoryImpl.setCrmSystemId(crmSystemId);
        }
        bankInstancesHistoryImpl.setBalance(balance);
        if (startDate == Long.MIN_VALUE)
        {
            bankInstancesHistoryImpl.setStartDate(null);
        }
        else
        {
            bankInstancesHistoryImpl.setStartDate(new Date(startDate));
        }
        if (validityDate == Long.MIN_VALUE)
        {
            bankInstancesHistoryImpl.setValidityDate(null);
        }
        else
        {
            bankInstancesHistoryImpl.setValidityDate(new Date(validityDate));
        }
        bankInstancesHistoryImpl.setAccumulatedUsage(accumulatedUsage);
        bankInstancesHistoryImpl.setCreditLimit(creditLimit);
        bankInstancesHistoryImpl.setCreditLine(creditLine);
        if (associatedServices == null)
        {
            bankInstancesHistoryImpl.setAssociatedServices("");
        }
        else
        {
            bankInstancesHistoryImpl.setAssociatedServices(associatedServices);
        }
        bankInstancesHistoryImpl.setIsUnlimitedBank(isUnlimitedBank);
        bankInstancesHistoryImpl.setReservedUnits(reservedUnits);
        bankInstancesHistoryImpl.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        if (features == null)
        {
            bankInstancesHistoryImpl.setFeatures("");
        }
        else
        {
            bankInstancesHistoryImpl.setFeatures(features);
        }
        bankInstancesHistoryImpl.setPreviousBalance(previousBalance);
        bankInstancesHistoryImpl.setRecurringBalance(recurringBalance);
        if (historyDate == Long.MIN_VALUE)
        {
            bankInstancesHistoryImpl.setHistoryDate(null);
        }
        else
        {
            bankInstancesHistoryImpl.setHistoryDate(new Date(historyDate));
        }
        bankInstancesHistoryImpl.resetOriginalValues();
        return bankInstancesHistoryImpl;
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
        startDate = objectInput.readLong();
        validityDate = objectInput.readLong();
        accumulatedUsage = objectInput.readDouble();
        creditLimit = objectInput.readDouble();
        creditLine = objectInput.readDouble();
        associatedServices = objectInput.readUTF();
        isUnlimitedBank = objectInput.readInt();
        reservedUnits = objectInput.readDouble();
        subscriptionIdentifierIndex = objectInput.readLong();
        features = objectInput.readUTF();
        previousBalance = objectInput.readFloat();
        recurringBalance = objectInput.readFloat();
        historyDate = objectInput.readLong();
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
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(validityDate);
        objectOutput.writeDouble(accumulatedUsage);
        objectOutput.writeDouble(creditLimit);
        objectOutput.writeDouble(creditLine);
        if (associatedServices == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(associatedServices);
        }
        objectOutput.writeInt(isUnlimitedBank);
        objectOutput.writeDouble(reservedUnits);
        objectOutput.writeLong(subscriptionIdentifierIndex);
        if (features == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(features);
        }
        objectOutput.writeFloat(previousBalance);
        objectOutput.writeFloat(recurringBalance);
        objectOutput.writeLong(historyDate);
    }

    public long companyId;
    public long bankInstanceIndex;
    public long subscriptionIndex;
    public long bankTypeIndex;
    public String crmSystemId;
    public double balance;
    public long startDate;
    public long validityDate;
    public double accumulatedUsage;
    public double creditLimit;
    public double creditLine;
    public String associatedServices;
    public int isUnlimitedBank;
    public double reservedUnits;
    public long subscriptionIdentifierIndex;
    public String features;
    public float previousBalance;
    public float recurringBalance;
    public long historyDate;
}