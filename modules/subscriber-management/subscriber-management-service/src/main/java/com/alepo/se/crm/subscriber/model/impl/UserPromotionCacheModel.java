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

import com.alepo.se.crm.subscriber.model.UserPromotion;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing UserPromotion in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserPromotionCacheModel implements CacheModel<UserPromotion>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UserPromotionCacheModel))
        {
            return false;
        }
        UserPromotionCacheModel userPromotionCacheModel = (UserPromotionCacheModel) object;
        if (userPromotionIndex == userPromotionCacheModel.userPromotionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userPromotionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", userPromotionIndex=");
        sb.append(userPromotionIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", promotionOfferedDate=");
        sb.append(promotionOfferedDate);
        sb.append(", promotionalOfferIndex=");
        sb.append(promotionalOfferIndex);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", purchased=");
        sb.append(purchased);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UserPromotion toEntityModel()
    {
        UserPromotionImpl userPromotionImpl = new UserPromotionImpl();
        userPromotionImpl.setCompanyId(companyId);
        userPromotionImpl.setUserPromotionIndex(userPromotionIndex);
        userPromotionImpl.setUserIndex(userIndex);
        if (promotionOfferedDate == Long.MIN_VALUE)
        {
            userPromotionImpl.setPromotionOfferedDate(null);
        }
        else
        {
            userPromotionImpl.setPromotionOfferedDate(new Date(promotionOfferedDate));
        }
        userPromotionImpl.setPromotionalOfferIndex(promotionalOfferIndex);
        userPromotionImpl.setPriority(priority);
        userPromotionImpl.setPurchased(purchased);
        userPromotionImpl.resetOriginalValues();
        return userPromotionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        userPromotionIndex = objectInput.readLong();
        userIndex = objectInput.readInt();
        promotionOfferedDate = objectInput.readLong();
        promotionalOfferIndex = objectInput.readInt();
        priority = objectInput.readInt();
        purchased = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(userPromotionIndex);
        objectOutput.writeInt(userIndex);
        objectOutput.writeLong(promotionOfferedDate);
        objectOutput.writeInt(promotionalOfferIndex);
        objectOutput.writeInt(priority);
        objectOutput.writeInt(purchased);
    }

    public long companyId;
    public long userPromotionIndex;
    public int userIndex;
    public long promotionOfferedDate;
    public int promotionalOfferIndex;
    public int priority;
    public int purchased;
}