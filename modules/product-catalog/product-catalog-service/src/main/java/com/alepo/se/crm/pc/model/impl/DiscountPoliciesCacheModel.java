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

import com.alepo.se.crm.pc.model.DiscountPolicies;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing DiscountPolicies in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class DiscountPoliciesCacheModel implements CacheModel<DiscountPolicies>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof DiscountPoliciesCacheModel))
        {
            return false;
        }
        DiscountPoliciesCacheModel discountPoliciesCacheModel = (DiscountPoliciesCacheModel) object;
        if (discountPolicyIndex == discountPoliciesCacheModel.discountPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, discountPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(43);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", discountPolicyIndex=");
        sb.append(discountPolicyIndex);
        sb.append(", discountPolicyName=");
        sb.append(discountPolicyName);
        sb.append(", active=");
        sb.append(active);
        sb.append(", description=");
        sb.append(description);
        sb.append(", referralCount=");
        sb.append(referralCount);
        sb.append(", percentDiscount=");
        sb.append(percentDiscount);
        sb.append(", fixedDiscount=");
        sb.append(fixedDiscount);
        sb.append(", minReferralRevenue=");
        sb.append(minReferralRevenue);
        sb.append(", creditGlCode=");
        sb.append(creditGlCode);
        sb.append(", promotionOfferId=");
        sb.append(promotionOfferId);
        sb.append(", rule=");
        sb.append(rule);
        sb.append(", ignoreInvoiceTotal=");
        sb.append(ignoreInvoiceTotal);
        sb.append(", type=");
        sb.append(type);
        sb.append(", noOfRentals=");
        sb.append(noOfRentals);
        sb.append(", offerDetails=");
        sb.append(offerDetails);
        sb.append(", prorateFlatDiscount=");
        sb.append(prorateFlatDiscount);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", cap=");
        sb.append(cap);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", endDate=");
        sb.append(endDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public DiscountPolicies toEntityModel()
    {
        DiscountPoliciesImpl discountPoliciesImpl = new DiscountPoliciesImpl();
        discountPoliciesImpl.setCompanyId(companyId);
        discountPoliciesImpl.setDiscountPolicyIndex(discountPolicyIndex);
        if (discountPolicyName == null)
        {
            discountPoliciesImpl.setDiscountPolicyName("");
        }
        else
        {
            discountPoliciesImpl.setDiscountPolicyName(discountPolicyName);
        }
        discountPoliciesImpl.setActive(active);
        if (description == null)
        {
            discountPoliciesImpl.setDescription("");
        }
        else
        {
            discountPoliciesImpl.setDescription(description);
        }
        discountPoliciesImpl.setReferralCount(referralCount);
        discountPoliciesImpl.setPercentDiscount(percentDiscount);
        discountPoliciesImpl.setFixedDiscount(fixedDiscount);
        discountPoliciesImpl.setMinReferralRevenue(minReferralRevenue);
        discountPoliciesImpl.setCreditGlCode(creditGlCode);
        if (promotionOfferId == null)
        {
            discountPoliciesImpl.setPromotionOfferId("");
        }
        else
        {
            discountPoliciesImpl.setPromotionOfferId(promotionOfferId);
        }
        if (rule == null)
        {
            discountPoliciesImpl.setRule("");
        }
        else
        {
            discountPoliciesImpl.setRule(rule);
        }
        discountPoliciesImpl.setIgnoreInvoiceTotal(ignoreInvoiceTotal);
        discountPoliciesImpl.setType(type);
        discountPoliciesImpl.setNoOfRentals(noOfRentals);
        if (offerDetails == null)
        {
            discountPoliciesImpl.setOfferDetails("");
        }
        else
        {
            discountPoliciesImpl.setOfferDetails(offerDetails);
        }
        discountPoliciesImpl.setProrateFlatDiscount(prorateFlatDiscount);
        discountPoliciesImpl.setPriority(priority);
        discountPoliciesImpl.setCap(cap);
        if (startDate == Long.MIN_VALUE)
        {
            discountPoliciesImpl.setStartDate(null);
        }
        else
        {
            discountPoliciesImpl.setStartDate(new Date(startDate));
        }
        if (endDate == Long.MIN_VALUE)
        {
            discountPoliciesImpl.setEndDate(null);
        }
        else
        {
            discountPoliciesImpl.setEndDate(new Date(endDate));
        }
        discountPoliciesImpl.resetOriginalValues();
        return discountPoliciesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        discountPolicyIndex = objectInput.readLong();
        discountPolicyName = objectInput.readUTF();
        active = objectInput.readBoolean();
        description = objectInput.readUTF();
        referralCount = objectInput.readInt();
        percentDiscount = objectInput.readDouble();
        fixedDiscount = objectInput.readDouble();
        minReferralRevenue = objectInput.readInt();
        creditGlCode = objectInput.readInt();
        promotionOfferId = objectInput.readUTF();
        rule = objectInput.readUTF();
        ignoreInvoiceTotal = objectInput.readBoolean();
        type = objectInput.readInt();
        noOfRentals = objectInput.readInt();
        offerDetails = objectInput.readUTF();
        prorateFlatDiscount = objectInput.readBoolean();
        priority = objectInput.readInt();
        cap = objectInput.readDouble();
        startDate = objectInput.readLong();
        endDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(discountPolicyIndex);
        if (discountPolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(discountPolicyName);
        }
        objectOutput.writeBoolean(active);
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(referralCount);
        objectOutput.writeDouble(percentDiscount);
        objectOutput.writeDouble(fixedDiscount);
        objectOutput.writeInt(minReferralRevenue);
        objectOutput.writeInt(creditGlCode);
        if (promotionOfferId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(promotionOfferId);
        }
        if (rule == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rule);
        }
        objectOutput.writeBoolean(ignoreInvoiceTotal);
        objectOutput.writeInt(type);
        objectOutput.writeInt(noOfRentals);
        if (offerDetails == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(offerDetails);
        }
        objectOutput.writeBoolean(prorateFlatDiscount);
        objectOutput.writeInt(priority);
        objectOutput.writeDouble(cap);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(endDate);
    }

    public long companyId;
    public long discountPolicyIndex;
    public String discountPolicyName;
    public boolean active;
    public String description;
    public int referralCount;
    public double percentDiscount;
    public double fixedDiscount;
    public int minReferralRevenue;
    public int creditGlCode;
    public String promotionOfferId;
    public String rule;
    public boolean ignoreInvoiceTotal;
    public int type;
    public int noOfRentals;
    public String offerDetails;
    public boolean prorateFlatDiscount;
    public int priority;
    public double cap;
    public long startDate;
    public long endDate;
}