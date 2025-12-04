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

import com.alepo.se.crm.pc.model.ServiceAllowance;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ServiceAllowance in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceAllowanceCacheModel implements CacheModel<ServiceAllowance>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceAllowanceCacheModel))
        {
            return false;
        }
        ServiceAllowanceCacheModel serviceAllowanceCacheModel = (ServiceAllowanceCacheModel) object;
        if (ServiceAllowanceIndex == serviceAllowanceCacheModel.ServiceAllowanceIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ServiceAllowanceIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ServiceAllowanceIndex=");
        sb.append(ServiceAllowanceIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", isUnlimited=");
        sb.append(isUnlimited);
        sb.append(", creditValue=");
        sb.append(creditValue);
        sb.append(", creditLimit=");
        sb.append(creditLimit);
        sb.append(", validity=");
        sb.append(validity);
        sb.append(", rollOverRule=");
        sb.append(rollOverRule);
        sb.append(", rolloverpoliciesindex=");
        sb.append(rolloverpoliciesindex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceAllowance toEntityModel()
    {
        ServiceAllowanceImpl serviceAllowanceImpl = new ServiceAllowanceImpl();
        serviceAllowanceImpl.setCompanyId(companyId);
        serviceAllowanceImpl.setServiceAllowanceIndex(ServiceAllowanceIndex);
        serviceAllowanceImpl.setServiceOptionIndex(serviceOptionIndex);
        serviceAllowanceImpl.setBankTypeIndex(bankTypeIndex);
        serviceAllowanceImpl.setIsUnlimited(isUnlimited);
        serviceAllowanceImpl.setCreditValue(creditValue);
        serviceAllowanceImpl.setCreditLimit(creditLimit);
        serviceAllowanceImpl.setValidity(validity);
        if (rollOverRule == null)
        {
            serviceAllowanceImpl.setRollOverRule("");
        }
        else
        {
            serviceAllowanceImpl.setRollOverRule(rollOverRule);
        }
        serviceAllowanceImpl.setRolloverpoliciesindex(rolloverpoliciesindex);
        serviceAllowanceImpl.resetOriginalValues();
        return serviceAllowanceImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ServiceAllowanceIndex = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        bankTypeIndex = objectInput.readLong();
        isUnlimited = objectInput.readBoolean();
        creditValue = objectInput.readLong();
        creditLimit = objectInput.readLong();
        validity = objectInput.readLong();
        rollOverRule = objectInput.readUTF();
        rolloverpoliciesindex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ServiceAllowanceIndex);
        objectOutput.writeLong(serviceOptionIndex);
        objectOutput.writeLong(bankTypeIndex);
        objectOutput.writeBoolean(isUnlimited);
        objectOutput.writeLong(creditValue);
        objectOutput.writeLong(creditLimit);
        objectOutput.writeLong(validity);
        if (rollOverRule == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rollOverRule);
        }
        objectOutput.writeLong(rolloverpoliciesindex);
    }

    public long companyId;
    public long ServiceAllowanceIndex;
    public long serviceOptionIndex;
    public long bankTypeIndex;
    public boolean isUnlimited;
    public long creditValue;
    public long creditLimit;
    public long validity;
    public String rollOverRule;
    public long rolloverpoliciesindex;
}