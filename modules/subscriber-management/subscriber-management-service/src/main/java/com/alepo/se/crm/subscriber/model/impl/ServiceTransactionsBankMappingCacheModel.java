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

import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ServiceTransactionsBankMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceTransactionsBankMappingCacheModel implements CacheModel<ServiceTransactionsBankMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceTransactionsBankMappingCacheModel))
        {
            return false;
        }
        ServiceTransactionsBankMappingCacheModel serviceTransactionsBankMappingCacheModel = (ServiceTransactionsBankMappingCacheModel) object;
        if (serviceTransactionBankIndex == serviceTransactionsBankMappingCacheModel.serviceTransactionBankIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceTransactionBankIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceTransactionBankIndex=");
        sb.append(serviceTransactionBankIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", bankInstanceIndex=");
        sb.append(bankInstanceIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceTransactionsBankMapping toEntityModel()
    {
        ServiceTransactionsBankMappingImpl serviceTransactionsBankMappingImpl = new ServiceTransactionsBankMappingImpl();
        serviceTransactionsBankMappingImpl.setCompanyId(companyId);
        serviceTransactionsBankMappingImpl.setServiceTransactionBankIndex(serviceTransactionBankIndex);
        serviceTransactionsBankMappingImpl.setServiceTransactionIndex(serviceTransactionIndex);
        serviceTransactionsBankMappingImpl.setBankInstanceIndex(bankInstanceIndex);
        serviceTransactionsBankMappingImpl.resetOriginalValues();
        return serviceTransactionsBankMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceTransactionBankIndex = objectInput.readLong();
        serviceTransactionIndex = objectInput.readLong();
        bankInstanceIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceTransactionBankIndex);
        objectOutput.writeLong(serviceTransactionIndex);
        objectOutput.writeLong(bankInstanceIndex);
    }

    public long companyId;
    public long serviceTransactionBankIndex;
    public long serviceTransactionIndex;
    public long bankInstanceIndex;
}