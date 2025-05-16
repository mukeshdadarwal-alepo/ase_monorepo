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

import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BillingAllowancePromotion in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillingAllowancePromotionCacheModel implements CacheModel<BillingAllowancePromotion>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BillingAllowancePromotionCacheModel))
        {
            return false;
        }
        BillingAllowancePromotionCacheModel billingAllowancePromotionCacheModel = (BillingAllowancePromotionCacheModel) object;
        if (promotionIndex == billingAllowancePromotionCacheModel.promotionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, promotionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", promotionIndex=");
        sb.append(promotionIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", offerId=");
        sb.append(offerId);
        sb.append(", promotionDate=");
        sb.append(promotionDate);
        sb.append(", promotionApplied=");
        sb.append(promotionApplied);
        sb.append(", promotionappliedDate=");
        sb.append(promotionappliedDate);
        sb.append(", retryCount=");
        sb.append(retryCount);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BillingAllowancePromotion toEntityModel()
    {
        BillingAllowancePromotionImpl billingAllowancePromotionImpl = new BillingAllowancePromotionImpl();
        billingAllowancePromotionImpl.setCompanyId(companyId);
        billingAllowancePromotionImpl.setPromotionIndex(promotionIndex);
        billingAllowancePromotionImpl.setSubscriberIndex(subscriberIndex);
        if (offerId == null)
        {
            billingAllowancePromotionImpl.setOfferId("");
        }
        else
        {
            billingAllowancePromotionImpl.setOfferId(offerId);
        }
        if (promotionDate == Long.MIN_VALUE)
        {
            billingAllowancePromotionImpl.setPromotionDate(null);
        }
        else
        {
            billingAllowancePromotionImpl.setPromotionDate(new Date(promotionDate));
        }
        billingAllowancePromotionImpl.setPromotionApplied(promotionApplied);
        if (promotionappliedDate == Long.MIN_VALUE)
        {
            billingAllowancePromotionImpl.setPromotionappliedDate(null);
        }
        else
        {
            billingAllowancePromotionImpl.setPromotionappliedDate(new Date(promotionappliedDate));
        }
        billingAllowancePromotionImpl.setRetryCount(retryCount);
        billingAllowancePromotionImpl.resetOriginalValues();
        return billingAllowancePromotionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        promotionIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        offerId = objectInput.readUTF();
        promotionDate = objectInput.readLong();
        promotionApplied = objectInput.readBoolean();
        promotionappliedDate = objectInput.readLong();
        retryCount = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(promotionIndex);
        objectOutput.writeLong(subscriberIndex);
        if (offerId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(offerId);
        }
        objectOutput.writeLong(promotionDate);
        objectOutput.writeBoolean(promotionApplied);
        objectOutput.writeLong(promotionappliedDate);
        objectOutput.writeInt(retryCount);
    }

    public long companyId;
    public long promotionIndex;
    public long subscriberIndex;
    public String offerId;
    public long promotionDate;
    public boolean promotionApplied;
    public long promotionappliedDate;
    public int retryCount;
}