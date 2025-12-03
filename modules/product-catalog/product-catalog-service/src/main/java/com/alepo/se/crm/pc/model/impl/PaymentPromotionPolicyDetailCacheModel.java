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

import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PaymentPromotionPolicyDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentPromotionPolicyDetailCacheModel implements CacheModel<PaymentPromotionPolicyDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PaymentPromotionPolicyDetailCacheModel))
        {
            return false;
        }
        PaymentPromotionPolicyDetailCacheModel paymentPromotionPolicyDetailCacheModel = (PaymentPromotionPolicyDetailCacheModel) object;
        if (promotionDetailIndex == paymentPromotionPolicyDetailCacheModel.promotionDetailIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, promotionDetailIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", promotionDetailIndex=");
        sb.append(promotionDetailIndex);
        sb.append(", promotionIndex=");
        sb.append(promotionIndex);
        sb.append(", minAmount=");
        sb.append(minAmount);
        sb.append(", maxAmount=");
        sb.append(maxAmount);
        sb.append(", cashback=");
        sb.append(cashback);
        sb.append(", cashbackType=");
        sb.append(cashbackType);
        sb.append(", rewardPoints=");
        sb.append(rewardPoints);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PaymentPromotionPolicyDetail toEntityModel()
    {
        PaymentPromotionPolicyDetailImpl paymentPromotionPolicyDetailImpl = new PaymentPromotionPolicyDetailImpl();
        paymentPromotionPolicyDetailImpl.setCompanyId(companyId);
        paymentPromotionPolicyDetailImpl.setPromotionDetailIndex(promotionDetailIndex);
        paymentPromotionPolicyDetailImpl.setPromotionIndex(promotionIndex);
        paymentPromotionPolicyDetailImpl.setMinAmount(minAmount);
        paymentPromotionPolicyDetailImpl.setMaxAmount(maxAmount);
        paymentPromotionPolicyDetailImpl.setCashback(cashback);
        paymentPromotionPolicyDetailImpl.setCashbackType(cashbackType);
        paymentPromotionPolicyDetailImpl.setRewardPoints(rewardPoints);
        paymentPromotionPolicyDetailImpl.resetOriginalValues();
        return paymentPromotionPolicyDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        promotionDetailIndex = objectInput.readLong();
        promotionIndex = objectInput.readLong();
        minAmount = objectInput.readDouble();
        maxAmount = objectInput.readDouble();
        cashback = objectInput.readDouble();
        cashbackType = objectInput.readInt();
        rewardPoints = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(promotionDetailIndex);
        objectOutput.writeLong(promotionIndex);
        objectOutput.writeDouble(minAmount);
        objectOutput.writeDouble(maxAmount);
        objectOutput.writeDouble(cashback);
        objectOutput.writeInt(cashbackType);
        objectOutput.writeInt(rewardPoints);
    }

    public long companyId;
    public long promotionDetailIndex;
    public long promotionIndex;
    public double minAmount;
    public double maxAmount;
    public double cashback;
    public int cashbackType;
    public int rewardPoints;
}