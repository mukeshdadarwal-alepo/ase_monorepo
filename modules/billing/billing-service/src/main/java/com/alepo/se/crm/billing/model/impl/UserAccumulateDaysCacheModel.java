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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.UserAccumulateDays;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing UserAccumulateDays in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserAccumulateDaysCacheModel implements CacheModel<UserAccumulateDays>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UserAccumulateDaysCacheModel))
        {
            return false;
        }
        UserAccumulateDaysCacheModel userAccumulateDaysCacheModel = (UserAccumulateDaysCacheModel) object;
        if (accumulateDaysIndex == userAccumulateDaysCacheModel.accumulateDaysIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, accumulateDaysIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", accumulateDaysIndex=");
        sb.append(accumulateDaysIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", adjustedOnDate=");
        sb.append(adjustedOnDate);
        sb.append(", days=");
        sb.append(days);
        sb.append(", months=");
        sb.append(months);
        sb.append(", minutes=");
        sb.append(minutes);
        sb.append(", transactionType=");
        sb.append(transactionType);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", adminUser=");
        sb.append(adminUser);
        sb.append(", operationEventIndex=");
        sb.append(operationEventIndex);
        sb.append(", bankName=");
        sb.append(bankName);
        sb.append(", bankCategory=");
        sb.append(bankCategory);
        sb.append(", serviceIndices=");
        sb.append(serviceIndices);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UserAccumulateDays toEntityModel()
    {
        UserAccumulateDaysImpl userAccumulateDaysImpl = new UserAccumulateDaysImpl();
        userAccumulateDaysImpl.setCompanyId(companyId);
        userAccumulateDaysImpl.setAccumulateDaysIndex(accumulateDaysIndex);
        userAccumulateDaysImpl.setUserIndex(userIndex);
        if (adjustedOnDate == Long.MIN_VALUE)
        {
            userAccumulateDaysImpl.setAdjustedOnDate(null);
        }
        else
        {
            userAccumulateDaysImpl.setAdjustedOnDate(new Date(adjustedOnDate));
        }
        userAccumulateDaysImpl.setDays(days);
        userAccumulateDaysImpl.setMonths(months);
        userAccumulateDaysImpl.setMinutes(minutes);
        userAccumulateDaysImpl.setTransactionType(transactionType);
        if (comments == null)
        {
            userAccumulateDaysImpl.setComments("");
        }
        else
        {
            userAccumulateDaysImpl.setComments(comments);
        }
        if (adminUser == null)
        {
            userAccumulateDaysImpl.setAdminUser("");
        }
        else
        {
            userAccumulateDaysImpl.setAdminUser(adminUser);
        }
        userAccumulateDaysImpl.setOperationEventIndex(operationEventIndex);
        if (bankName == null)
        {
            userAccumulateDaysImpl.setBankName("");
        }
        else
        {
            userAccumulateDaysImpl.setBankName(bankName);
        }
        userAccumulateDaysImpl.setBankCategory(bankCategory);
        if (serviceIndices == null)
        {
            userAccumulateDaysImpl.setServiceIndices("");
        }
        else
        {
            userAccumulateDaysImpl.setServiceIndices(serviceIndices);
        }
        if (serviceIdentifier == null)
        {
            userAccumulateDaysImpl.setServiceIdentifier("");
        }
        else
        {
            userAccumulateDaysImpl.setServiceIdentifier(serviceIdentifier);
        }
        userAccumulateDaysImpl.resetOriginalValues();
        return userAccumulateDaysImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        accumulateDaysIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
        adjustedOnDate = objectInput.readLong();
        days = objectInput.readInt();
        months = objectInput.readInt();
        minutes = objectInput.readInt();
        transactionType = objectInput.readInt();
        comments = objectInput.readUTF();
        adminUser = objectInput.readUTF();
        operationEventIndex = objectInput.readLong();
        bankName = objectInput.readUTF();
        bankCategory = objectInput.readInt();
        serviceIndices = objectInput.readUTF();
        serviceIdentifier = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(accumulateDaysIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(adjustedOnDate);
        objectOutput.writeInt(days);
        objectOutput.writeInt(months);
        objectOutput.writeInt(minutes);
        objectOutput.writeInt(transactionType);
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        if (adminUser == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(adminUser);
        }
        objectOutput.writeLong(operationEventIndex);
        if (bankName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankName);
        }
        objectOutput.writeInt(bankCategory);
        if (serviceIndices == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceIndices);
        }
        if (serviceIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceIdentifier);
        }
    }

    public long companyId;
    public long accumulateDaysIndex;
    public long userIndex;
    public long adjustedOnDate;
    public int days;
    public int months;
    public int minutes;
    public int transactionType;
    public String comments;
    public String adminUser;
    public long operationEventIndex;
    public String bankName;
    public int bankCategory;
    public String serviceIndices;
    public String serviceIdentifier;
}