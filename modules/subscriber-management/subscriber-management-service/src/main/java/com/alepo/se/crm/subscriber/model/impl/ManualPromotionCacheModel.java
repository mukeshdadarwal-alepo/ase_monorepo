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

import com.alepo.se.crm.subscriber.model.ManualPromotion;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ManualPromotion in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ManualPromotionCacheModel implements CacheModel<ManualPromotion>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ManualPromotionCacheModel))
        {
            return false;
        }
        ManualPromotionCacheModel manualPromotionCacheModel = (ManualPromotionCacheModel) object;
        if (manualPromotionIndex == manualPromotionCacheModel.manualPromotionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, manualPromotionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", manualPromotionIndex=");
        sb.append(manualPromotionIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", promotionalOfferIndex=");
        sb.append(promotionalOfferIndex);
        sb.append(", offerGivenBy=");
        sb.append(offerGivenBy);
        sb.append(", offerGivenDate=");
        sb.append(offerGivenDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ManualPromotion toEntityModel()
    {
        ManualPromotionImpl manualPromotionImpl = new ManualPromotionImpl();
        manualPromotionImpl.setCompanyId(companyId);
        manualPromotionImpl.setManualPromotionIndex(manualPromotionIndex);
        manualPromotionImpl.setUserIndex(userIndex);
        manualPromotionImpl.setPromotionalOfferIndex(promotionalOfferIndex);
        manualPromotionImpl.setOfferGivenBy(offerGivenBy);
        if (offerGivenDate == Long.MIN_VALUE)
        {
            manualPromotionImpl.setOfferGivenDate(null);
        }
        else
        {
            manualPromotionImpl.setOfferGivenDate(new Date(offerGivenDate));
        }
        manualPromotionImpl.resetOriginalValues();
        return manualPromotionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        manualPromotionIndex = objectInput.readLong();
        userIndex = objectInput.readInt();
        promotionalOfferIndex = objectInput.readInt();
        offerGivenBy = objectInput.readInt();
        offerGivenDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(manualPromotionIndex);
        objectOutput.writeInt(userIndex);
        objectOutput.writeInt(promotionalOfferIndex);
        objectOutput.writeInt(offerGivenBy);
        objectOutput.writeLong(offerGivenDate);
    }

    public long companyId;
    public long manualPromotionIndex;
    public int userIndex;
    public int promotionalOfferIndex;
    public int offerGivenBy;
    public long offerGivenDate;
}