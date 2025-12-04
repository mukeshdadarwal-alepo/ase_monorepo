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

import com.alepo.se.crm.pc.model.PromotionalOffer;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PromotionalOffer in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PromotionalOfferCacheModel implements CacheModel<PromotionalOffer>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PromotionalOfferCacheModel))
        {
            return false;
        }
        PromotionalOfferCacheModel promotionalOfferCacheModel = (PromotionalOfferCacheModel) object;
        if (promotionalOfferIndex == promotionalOfferCacheModel.promotionalOfferIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, promotionalOfferIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(23);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", promotionalOfferIndex=");
        sb.append(promotionalOfferIndex);
        sb.append(", promotionalOfferName=");
        sb.append(promotionalOfferName);
        sb.append(", offerDescription=");
        sb.append(offerDescription);
        sb.append(", offerStartDate=");
        sb.append(offerStartDate);
        sb.append(", offerEndDate=");
        sb.append(offerEndDate);
        sb.append(", sqlQuery=");
        sb.append(sqlQuery);
        sb.append(", imageName=");
        sb.append(imageName);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", products=");
        sb.append(products);
        sb.append(", promotionType=");
        sb.append(promotionType);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PromotionalOffer toEntityModel()
    {
        PromotionalOfferImpl promotionalOfferImpl = new PromotionalOfferImpl();
        promotionalOfferImpl.setCompanyId(companyId);
        promotionalOfferImpl.setPromotionalOfferIndex(promotionalOfferIndex);
        if (promotionalOfferName == null)
        {
            promotionalOfferImpl.setPromotionalOfferName("");
        }
        else
        {
            promotionalOfferImpl.setPromotionalOfferName(promotionalOfferName);
        }
        if (offerDescription == null)
        {
            promotionalOfferImpl.setOfferDescription("");
        }
        else
        {
            promotionalOfferImpl.setOfferDescription(offerDescription);
        }
        if (offerStartDate == Long.MIN_VALUE)
        {
            promotionalOfferImpl.setOfferStartDate(null);
        }
        else
        {
            promotionalOfferImpl.setOfferStartDate(new Date(offerStartDate));
        }
        if (offerEndDate == Long.MIN_VALUE)
        {
            promotionalOfferImpl.setOfferEndDate(null);
        }
        else
        {
            promotionalOfferImpl.setOfferEndDate(new Date(offerEndDate));
        }
        if (sqlQuery == null)
        {
            promotionalOfferImpl.setSqlQuery("");
        }
        else
        {
            promotionalOfferImpl.setSqlQuery(sqlQuery);
        }
        if (imageName == null)
        {
            promotionalOfferImpl.setImageName("");
        }
        else
        {
            promotionalOfferImpl.setImageName(imageName);
        }
        promotionalOfferImpl.setPriority(priority);
        if (products == null)
        {
            promotionalOfferImpl.setProducts("");
        }
        else
        {
            promotionalOfferImpl.setProducts(products);
        }
        promotionalOfferImpl.setPromotionType(promotionType);
        promotionalOfferImpl.resetOriginalValues();
        return promotionalOfferImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        promotionalOfferIndex = objectInput.readLong();
        promotionalOfferName = objectInput.readUTF();
        offerDescription = objectInput.readUTF();
        offerStartDate = objectInput.readLong();
        offerEndDate = objectInput.readLong();
        sqlQuery = objectInput.readUTF();
        imageName = objectInput.readUTF();
        priority = objectInput.readInt();
        products = objectInput.readUTF();
        promotionType = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(promotionalOfferIndex);
        if (promotionalOfferName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(promotionalOfferName);
        }
        if (offerDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(offerDescription);
        }
        objectOutput.writeLong(offerStartDate);
        objectOutput.writeLong(offerEndDate);
        if (sqlQuery == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sqlQuery);
        }
        if (imageName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(imageName);
        }
        objectOutput.writeInt(priority);
        if (products == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(products);
        }
        objectOutput.writeInt(promotionType);
    }

    public long companyId;
    public long promotionalOfferIndex;
    public String promotionalOfferName;
    public String offerDescription;
    public long offerStartDate;
    public long offerEndDate;
    public String sqlQuery;
    public String imageName;
    public int priority;
    public String products;
    public int promotionType;
}