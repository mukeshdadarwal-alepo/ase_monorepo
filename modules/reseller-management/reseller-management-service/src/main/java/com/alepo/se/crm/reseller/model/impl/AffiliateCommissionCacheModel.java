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
package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.reseller.model.AffiliateCommission;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing AffiliateCommission in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AffiliateCommissionCacheModel implements CacheModel<AffiliateCommission>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AffiliateCommissionCacheModel))
        {
            return false;
        }
        AffiliateCommissionCacheModel affiliateCommissionCacheModel = (AffiliateCommissionCacheModel) object;
        if (affiliateCommissionIndex == affiliateCommissionCacheModel.affiliateCommissionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, affiliateCommissionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", affiliateCommissionIndex=");
        sb.append(affiliateCommissionIndex);
        sb.append(", affiliateUserIndex=");
        sb.append(affiliateUserIndex);
        sb.append(", billIndex=");
        sb.append(billIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", commissionAmount=");
        sb.append(commissionAmount);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", commissionPer=");
        sb.append(commissionPer);
        sb.append(", locationId=");
        sb.append(locationId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AffiliateCommission toEntityModel()
    {
        AffiliateCommissionImpl affiliateCommissionImpl = new AffiliateCommissionImpl();
        affiliateCommissionImpl.setCompanyId(companyId);
        affiliateCommissionImpl.setAffiliateCommissionIndex(affiliateCommissionIndex);
        affiliateCommissionImpl.setAffiliateUserIndex(affiliateUserIndex);
        affiliateCommissionImpl.setBillIndex(billIndex);
        affiliateCommissionImpl.setUserIndex(userIndex);
        affiliateCommissionImpl.setCommissionAmount(commissionAmount);
        if (createDate == Long.MIN_VALUE)
        {
            affiliateCommissionImpl.setCreateDate(null);
        }
        else
        {
            affiliateCommissionImpl.setCreateDate(new Date(createDate));
        }
        affiliateCommissionImpl.setCommissionPer(commissionPer);
        affiliateCommissionImpl.setLocationId(locationId);
        affiliateCommissionImpl.resetOriginalValues();
        return affiliateCommissionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        affiliateCommissionIndex = objectInput.readLong();
        affiliateUserIndex = objectInput.readInt();
        billIndex = objectInput.readInt();
        userIndex = objectInput.readInt();
        commissionAmount = objectInput.readFloat();
        createDate = objectInput.readLong();
        commissionPer = objectInput.readInt();
        locationId = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(affiliateCommissionIndex);
        objectOutput.writeInt(affiliateUserIndex);
        objectOutput.writeInt(billIndex);
        objectOutput.writeInt(userIndex);
        objectOutput.writeFloat(commissionAmount);
        objectOutput.writeLong(createDate);
        objectOutput.writeInt(commissionPer);
        objectOutput.writeInt(locationId);
    }

    public long companyId;
    public long affiliateCommissionIndex;
    public int affiliateUserIndex;
    public int billIndex;
    public int userIndex;
    public float commissionAmount;
    public long createDate;
    public int commissionPer;
    public int locationId;
}