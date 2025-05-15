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

import com.alepo.se.crm.pc.model.ServiceOptionsFees;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ServiceOptionsFees in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceOptionsFeesCacheModel implements CacheModel<ServiceOptionsFees>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceOptionsFeesCacheModel))
        {
            return false;
        }
        ServiceOptionsFeesCacheModel serviceOptionsFeesCacheModel = (ServiceOptionsFeesCacheModel) object;
        if (serviceOptionFeeIndex == serviceOptionsFeesCacheModel.serviceOptionFeeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceOptionFeeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceOptionFeeIndex=");
        sb.append(serviceOptionFeeIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", feeTypeIndex=");
        sb.append(feeTypeIndex);
        sb.append(", feeType=");
        sb.append(feeType);
        sb.append(", feeAmount=");
        sb.append(feeAmount);
        sb.append(", referenceColumn=");
        sb.append(referenceColumn);
        sb.append(", feeMultiplier=");
        sb.append(feeMultiplier);
        sb.append(", feeCategory=");
        sb.append(feeCategory);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceOptionsFees toEntityModel()
    {
        ServiceOptionsFeesImpl serviceOptionsFeesImpl = new ServiceOptionsFeesImpl();
        serviceOptionsFeesImpl.setCompanyId(companyId);
        serviceOptionsFeesImpl.setServiceOptionFeeIndex(serviceOptionFeeIndex);
        serviceOptionsFeesImpl.setServiceOptionIndex(serviceOptionIndex);
        serviceOptionsFeesImpl.setFeeTypeIndex(feeTypeIndex);
        serviceOptionsFeesImpl.setFeeType(feeType);
        serviceOptionsFeesImpl.setFeeAmount(feeAmount);
        if (referenceColumn == null)
        {
            serviceOptionsFeesImpl.setReferenceColumn("");
        }
        else
        {
            serviceOptionsFeesImpl.setReferenceColumn(referenceColumn);
        }
        serviceOptionsFeesImpl.setFeeMultiplier(feeMultiplier);
        serviceOptionsFeesImpl.setFeeCategory(feeCategory);
        serviceOptionsFeesImpl.resetOriginalValues();
        return serviceOptionsFeesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceOptionFeeIndex = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        feeTypeIndex = objectInput.readLong();
        feeType = objectInput.readBoolean();
        feeAmount = objectInput.readDouble();
        referenceColumn = objectInput.readUTF();
        feeMultiplier = objectInput.readDouble();
        feeCategory = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceOptionFeeIndex);
        objectOutput.writeLong(serviceOptionIndex);
        objectOutput.writeLong(feeTypeIndex);
        objectOutput.writeBoolean(feeType);
        objectOutput.writeDouble(feeAmount);
        if (referenceColumn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(referenceColumn);
        }
        objectOutput.writeDouble(feeMultiplier);
        objectOutput.writeInt(feeCategory);
    }

    public long companyId;
    public long serviceOptionFeeIndex;
    public long serviceOptionIndex;
    public long feeTypeIndex;
    public boolean feeType;
    public double feeAmount;
    public String referenceColumn;
    public double feeMultiplier;
    public int feeCategory;
}