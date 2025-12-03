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

import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SubscriberOTPLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberOTPLogCacheModel implements CacheModel<SubscriberOTPLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberOTPLogCacheModel))
        {
            return false;
        }
        SubscriberOTPLogCacheModel subscriberOTPLogCacheModel = (SubscriberOTPLogCacheModel) object;
        if (logIndex == subscriberOTPLogCacheModel.logIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, logIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", logIndex=");
        sb.append(logIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", emailOrMobile=");
        sb.append(emailOrMobile);
        sb.append(", eventDate=");
        sb.append(eventDate);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", resendAttempts=");
        sb.append(resendAttempts);
        sb.append(", invalidAttempts=");
        sb.append(invalidAttempts);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberOTPLog toEntityModel()
    {
        SubscriberOTPLogImpl subscriberOTPLogImpl = new SubscriberOTPLogImpl();
        subscriberOTPLogImpl.setCompanyId(companyId);
        subscriberOTPLogImpl.setLogIndex(logIndex);
        subscriberOTPLogImpl.setSubscriberIndex(subscriberIndex);
        if (emailOrMobile == null)
        {
            subscriberOTPLogImpl.setEmailOrMobile("");
        }
        else
        {
            subscriberOTPLogImpl.setEmailOrMobile(emailOrMobile);
        }
        if (eventDate == Long.MIN_VALUE)
        {
            subscriberOTPLogImpl.setEventDate(null);
        }
        else
        {
            subscriberOTPLogImpl.setEventDate(new Date(eventDate));
        }
        if (expiryDate == Long.MIN_VALUE)
        {
            subscriberOTPLogImpl.setExpiryDate(null);
        }
        else
        {
            subscriberOTPLogImpl.setExpiryDate(new Date(expiryDate));
        }
        subscriberOTPLogImpl.setResendAttempts(resendAttempts);
        subscriberOTPLogImpl.setInvalidAttempts(invalidAttempts);
        subscriberOTPLogImpl.resetOriginalValues();
        return subscriberOTPLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        logIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        emailOrMobile = objectInput.readUTF();
        eventDate = objectInput.readLong();
        expiryDate = objectInput.readLong();
        resendAttempts = objectInput.readInt();
        invalidAttempts = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(logIndex);
        objectOutput.writeLong(subscriberIndex);
        if (emailOrMobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(emailOrMobile);
        }
        objectOutput.writeLong(eventDate);
        objectOutput.writeLong(expiryDate);
        objectOutput.writeInt(resendAttempts);
        objectOutput.writeInt(invalidAttempts);
    }

    public long companyId;
    public long logIndex;
    public long subscriberIndex;
    public String emailOrMobile;
    public long eventDate;
    public long expiryDate;
    public int resendAttempts;
    public int invalidAttempts;
}