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

import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PaymentPromotionPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentPromotionPolicyCacheModel implements CacheModel<PaymentPromotionPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PaymentPromotionPolicyCacheModel))
        {
            return false;
        }
        PaymentPromotionPolicyCacheModel paymentPromotionPolicyCacheModel = (PaymentPromotionPolicyCacheModel) object;
        if (promotionIndex == paymentPromotionPolicyCacheModel.promotionIndex)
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
        sb.append(", paymentMethod=");
        sb.append(paymentMethod);
        sb.append(", description=");
        sb.append(description);
        sb.append(", availableFrom=");
        sb.append(availableFrom);
        sb.append(", availableUpto=");
        sb.append(availableUpto);
        sb.append(", promotionType=");
        sb.append(promotionType);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PaymentPromotionPolicy toEntityModel()
    {
        PaymentPromotionPolicyImpl paymentPromotionPolicyImpl = new PaymentPromotionPolicyImpl();
        paymentPromotionPolicyImpl.setCompanyId(companyId);
        paymentPromotionPolicyImpl.setPromotionIndex(promotionIndex);
        paymentPromotionPolicyImpl.setPaymentMethod(paymentMethod);
        if (description == null)
        {
            paymentPromotionPolicyImpl.setDescription("");
        }
        else
        {
            paymentPromotionPolicyImpl.setDescription(description);
        }
        if (availableFrom == Long.MIN_VALUE)
        {
            paymentPromotionPolicyImpl.setAvailableFrom(null);
        }
        else
        {
            paymentPromotionPolicyImpl.setAvailableFrom(new Date(availableFrom));
        }
        if (availableUpto == Long.MIN_VALUE)
        {
            paymentPromotionPolicyImpl.setAvailableUpto(null);
        }
        else
        {
            paymentPromotionPolicyImpl.setAvailableUpto(new Date(availableUpto));
        }
        paymentPromotionPolicyImpl.setPromotionType(promotionType);
        if (createDate == Long.MIN_VALUE)
        {
            paymentPromotionPolicyImpl.setCreateDate(null);
        }
        else
        {
            paymentPromotionPolicyImpl.setCreateDate(new Date(createDate));
        }
        paymentPromotionPolicyImpl.resetOriginalValues();
        return paymentPromotionPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        promotionIndex = objectInput.readLong();
        paymentMethod = objectInput.readLong();
        description = objectInput.readUTF();
        availableFrom = objectInput.readLong();
        availableUpto = objectInput.readLong();
        promotionType = objectInput.readInt();
        createDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(promotionIndex);
        objectOutput.writeLong(paymentMethod);
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeLong(availableFrom);
        objectOutput.writeLong(availableUpto);
        objectOutput.writeInt(promotionType);
        objectOutput.writeLong(createDate);
    }

    public long companyId;
    public long promotionIndex;
    public long paymentMethod;
    public String description;
    public long availableFrom;
    public long availableUpto;
    public int promotionType;
    public long createDate;
}