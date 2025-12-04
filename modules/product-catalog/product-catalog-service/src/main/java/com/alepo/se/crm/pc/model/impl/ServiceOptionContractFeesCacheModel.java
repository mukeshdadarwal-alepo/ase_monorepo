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

import com.alepo.se.crm.pc.model.ServiceOptionContractFees;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ServiceOptionContractFees in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceOptionContractFeesCacheModel implements CacheModel<ServiceOptionContractFees>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceOptionContractFeesCacheModel))
        {
            return false;
        }
        ServiceOptionContractFeesCacheModel serviceOptionContractFeesCacheModel = (ServiceOptionContractFeesCacheModel) object;
        if (serviceOptionContractFeeIndex == serviceOptionContractFeesCacheModel.serviceOptionContractFeeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceOptionContractFeeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceOptionContractFeeIndex=");
        sb.append(serviceOptionContractFeeIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append(", feeTypeIndex=");
        sb.append(feeTypeIndex);
        sb.append(", feeAmount=");
        sb.append(feeAmount);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceOptionContractFees toEntityModel()
    {
        ServiceOptionContractFeesImpl serviceOptionContractFeesImpl = new ServiceOptionContractFeesImpl();
        serviceOptionContractFeesImpl.setCompanyId(companyId);
        serviceOptionContractFeesImpl.setServiceOptionContractFeeIndex(serviceOptionContractFeeIndex);
        serviceOptionContractFeesImpl.setServiceOptionIndex(serviceOptionIndex);
        serviceOptionContractFeesImpl.setContractIndex(contractIndex);
        serviceOptionContractFeesImpl.setFeeTypeIndex(feeTypeIndex);
        serviceOptionContractFeesImpl.setFeeAmount(feeAmount);
        serviceOptionContractFeesImpl.resetOriginalValues();
        return serviceOptionContractFeesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceOptionContractFeeIndex = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        contractIndex = objectInput.readLong();
        feeTypeIndex = objectInput.readLong();
        feeAmount = objectInput.readDouble();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceOptionContractFeeIndex);
        objectOutput.writeLong(serviceOptionIndex);
        objectOutput.writeLong(contractIndex);
        objectOutput.writeLong(feeTypeIndex);
        objectOutput.writeDouble(feeAmount);
    }

    public long companyId;
    public long serviceOptionContractFeeIndex;
    public long serviceOptionIndex;
    public long contractIndex;
    public long feeTypeIndex;
    public double feeAmount;
}