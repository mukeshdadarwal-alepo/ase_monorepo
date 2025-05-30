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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.InstalmentCharge;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing InstalmentCharge in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InstalmentChargeCacheModel implements CacheModel<InstalmentCharge>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InstalmentChargeCacheModel))
        {
            return false;
        }
        InstalmentChargeCacheModel instalmentChargeCacheModel = (InstalmentChargeCacheModel) object;
        if (instalmentChargeIndex == instalmentChargeCacheModel.instalmentChargeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, instalmentChargeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", instalmentChargeIndex=");
        sb.append(instalmentChargeIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", billed=");
        sb.append(billed);
        sb.append(", charge=");
        sb.append(charge);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", chargeDate=");
        sb.append(chargeDate);
        sb.append(", billDate=");
        sb.append(billDate);
        sb.append(", productIndex=");
        sb.append(productIndex);
        sb.append(", chargeType=");
        sb.append(chargeType);
        sb.append(", instalmentNumber=");
        sb.append(instalmentNumber);
        sb.append(", billIndex=");
        sb.append(billIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InstalmentCharge toEntityModel()
    {
        InstalmentChargeImpl instalmentChargeImpl = new InstalmentChargeImpl();
        instalmentChargeImpl.setCompanyId(companyId);
        instalmentChargeImpl.setInstalmentChargeIndex(instalmentChargeIndex);
        instalmentChargeImpl.setServiceOptionIndex(serviceOptionIndex);
        instalmentChargeImpl.setServiceIndex(serviceIndex);
        instalmentChargeImpl.setBilled(billed);
        instalmentChargeImpl.setCharge(charge);
        instalmentChargeImpl.setUserIndex(userIndex);
        if (chargeDate == Long.MIN_VALUE)
        {
            instalmentChargeImpl.setChargeDate(null);
        }
        else
        {
            instalmentChargeImpl.setChargeDate(new Date(chargeDate));
        }
        if (billDate == Long.MIN_VALUE)
        {
            instalmentChargeImpl.setBillDate(null);
        }
        else
        {
            instalmentChargeImpl.setBillDate(new Date(billDate));
        }
        instalmentChargeImpl.setProductIndex(productIndex);
        instalmentChargeImpl.setChargeType(chargeType);
        instalmentChargeImpl.setInstalmentNumber(instalmentNumber);
        instalmentChargeImpl.setBillIndex(billIndex);
        instalmentChargeImpl.resetOriginalValues();
        return instalmentChargeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        instalmentChargeIndex = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        serviceIndex = objectInput.readLong();
        billed = objectInput.readInt();
        charge = objectInput.readDouble();
        userIndex = objectInput.readLong();
        chargeDate = objectInput.readLong();
        billDate = objectInput.readLong();
        productIndex = objectInput.readLong();
        chargeType = objectInput.readInt();
        instalmentNumber = objectInput.readInt();
        billIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(instalmentChargeIndex);
        objectOutput.writeLong(serviceOptionIndex);
        objectOutput.writeLong(serviceIndex);
        objectOutput.writeInt(billed);
        objectOutput.writeDouble(charge);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(chargeDate);
        objectOutput.writeLong(billDate);
        objectOutput.writeLong(productIndex);
        objectOutput.writeInt(chargeType);
        objectOutput.writeInt(instalmentNumber);
        objectOutput.writeLong(billIndex);
    }

    public long companyId;
    public long instalmentChargeIndex;
    public long serviceOptionIndex;
    public long serviceIndex;
    public int billed;
    public double charge;
    public long userIndex;
    public long chargeDate;
    public long billDate;
    public long productIndex;
    public int chargeType;
    public int instalmentNumber;
    public long billIndex;
}