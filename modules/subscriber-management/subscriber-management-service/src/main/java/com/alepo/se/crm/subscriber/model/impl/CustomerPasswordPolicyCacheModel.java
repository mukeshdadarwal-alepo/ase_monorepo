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

import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CustomerPasswordPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CustomerPasswordPolicyCacheModel implements CacheModel<CustomerPasswordPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CustomerPasswordPolicyCacheModel))
        {
            return false;
        }
        CustomerPasswordPolicyCacheModel customerPasswordPolicyCacheModel = (CustomerPasswordPolicyCacheModel) object;
        if (policyIndex == customerPasswordPolicyCacheModel.policyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, policyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", policyIndex=");
        sb.append(policyIndex);
        sb.append(", pattern=");
        sb.append(pattern);
        sb.append(", uniquePasswordCount=");
        sb.append(uniquePasswordCount);
        sb.append(", validity=");
        sb.append(validity);
        sb.append(", validityUnit=");
        sb.append(validityUnit);
        sb.append(", lockout=");
        sb.append(lockout);
        sb.append(", retryAttempts=");
        sb.append(retryAttempts);
        sb.append(", lockoutDuration=");
        sb.append(lockoutDuration);
        sb.append(", lockoutDurationUnit=");
        sb.append(lockoutDurationUnit);
        sb.append(", notificationEnabled=");
        sb.append(notificationEnabled);
        sb.append(", notificationPeriod=");
        sb.append(notificationPeriod);
        sb.append(", notificationPeriodUnit=");
        sb.append(notificationPeriodUnit);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CustomerPasswordPolicy toEntityModel()
    {
        CustomerPasswordPolicyImpl customerPasswordPolicyImpl = new CustomerPasswordPolicyImpl();
        customerPasswordPolicyImpl.setCompanyId(companyId);
        customerPasswordPolicyImpl.setPolicyIndex(policyIndex);
        if (pattern == null)
        {
            customerPasswordPolicyImpl.setPattern("");
        }
        else
        {
            customerPasswordPolicyImpl.setPattern(pattern);
        }
        customerPasswordPolicyImpl.setUniquePasswordCount(uniquePasswordCount);
        customerPasswordPolicyImpl.setValidity(validity);
        customerPasswordPolicyImpl.setValidityUnit(validityUnit);
        customerPasswordPolicyImpl.setLockout(lockout);
        customerPasswordPolicyImpl.setRetryAttempts(retryAttempts);
        customerPasswordPolicyImpl.setLockoutDuration(lockoutDuration);
        customerPasswordPolicyImpl.setLockoutDurationUnit(lockoutDurationUnit);
        customerPasswordPolicyImpl.setNotificationEnabled(notificationEnabled);
        customerPasswordPolicyImpl.setNotificationPeriod(notificationPeriod);
        customerPasswordPolicyImpl.setNotificationPeriodUnit(notificationPeriodUnit);
        customerPasswordPolicyImpl.resetOriginalValues();
        return customerPasswordPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        policyIndex = objectInput.readLong();
        pattern = objectInput.readUTF();
        uniquePasswordCount = objectInput.readInt();
        validity = objectInput.readInt();
        validityUnit = objectInput.readInt();
        lockout = objectInput.readBoolean();
        retryAttempts = objectInput.readInt();
        lockoutDuration = objectInput.readInt();
        lockoutDurationUnit = objectInput.readInt();
        notificationEnabled = objectInput.readBoolean();
        notificationPeriod = objectInput.readInt();
        notificationPeriodUnit = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(policyIndex);
        if (pattern == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pattern);
        }
        objectOutput.writeInt(uniquePasswordCount);
        objectOutput.writeInt(validity);
        objectOutput.writeInt(validityUnit);
        objectOutput.writeBoolean(lockout);
        objectOutput.writeInt(retryAttempts);
        objectOutput.writeInt(lockoutDuration);
        objectOutput.writeInt(lockoutDurationUnit);
        objectOutput.writeBoolean(notificationEnabled);
        objectOutput.writeInt(notificationPeriod);
        objectOutput.writeInt(notificationPeriodUnit);
    }

    public long companyId;
    public long policyIndex;
    public String pattern;
    public int uniquePasswordCount;
    public int validity;
    public int validityUnit;
    public boolean lockout;
    public int retryAttempts;
    public int lockoutDuration;
    public int lockoutDurationUnit;
    public boolean notificationEnabled;
    public int notificationPeriod;
    public int notificationPeriodUnit;
}