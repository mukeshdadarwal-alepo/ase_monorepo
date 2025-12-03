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

import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SubscriberRewardPoint in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberRewardPointCacheModel implements CacheModel<SubscriberRewardPoint>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberRewardPointCacheModel))
        {
            return false;
        }
        SubscriberRewardPointCacheModel subscriberRewardPointCacheModel = (SubscriberRewardPointCacheModel) object;
        if (rewardPointIndex == subscriberRewardPointCacheModel.rewardPointIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, rewardPointIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", rewardPointIndex=");
        sb.append(rewardPointIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", earnedDate=");
        sb.append(earnedDate);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", rewardPoint=");
        sb.append(rewardPoint);
        sb.append(", expired=");
        sb.append(expired);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberRewardPoint toEntityModel()
    {
        SubscriberRewardPointImpl subscriberRewardPointImpl = new SubscriberRewardPointImpl();
        subscriberRewardPointImpl.setCompanyId(companyId);
        subscriberRewardPointImpl.setRewardPointIndex(rewardPointIndex);
        subscriberRewardPointImpl.setSubscriberIndex(subscriberIndex);
        if (earnedDate == Long.MIN_VALUE)
        {
            subscriberRewardPointImpl.setEarnedDate(null);
        }
        else
        {
            subscriberRewardPointImpl.setEarnedDate(new Date(earnedDate));
        }
        if (expiryDate == Long.MIN_VALUE)
        {
            subscriberRewardPointImpl.setExpiryDate(null);
        }
        else
        {
            subscriberRewardPointImpl.setExpiryDate(new Date(expiryDate));
        }
        subscriberRewardPointImpl.setRewardPoint(rewardPoint);
        subscriberRewardPointImpl.setExpired(expired);
        subscriberRewardPointImpl.resetOriginalValues();
        return subscriberRewardPointImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        rewardPointIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        earnedDate = objectInput.readLong();
        expiryDate = objectInput.readLong();
        rewardPoint = objectInput.readLong();
        expired = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(rewardPointIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(earnedDate);
        objectOutput.writeLong(expiryDate);
        objectOutput.writeLong(rewardPoint);
        objectOutput.writeBoolean(expired);
    }

    public long companyId;
    public long rewardPointIndex;
    public long subscriberIndex;
    public long earnedDate;
    public long expiryDate;
    public long rewardPoint;
    public boolean expired;
}