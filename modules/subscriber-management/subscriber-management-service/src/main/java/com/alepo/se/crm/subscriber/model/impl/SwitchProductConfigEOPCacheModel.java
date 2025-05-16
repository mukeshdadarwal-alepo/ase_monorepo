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

import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SwitchProductConfigEOP in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SwitchProductConfigEOPCacheModel implements CacheModel<SwitchProductConfigEOP>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SwitchProductConfigEOPCacheModel))
        {
            return false;
        }
        SwitchProductConfigEOPCacheModel switchProductConfigEOPCacheModel = (SwitchProductConfigEOPCacheModel) object;
        if (planChangeRequestIndex == switchProductConfigEOPCacheModel.planChangeRequestIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, planChangeRequestIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", planChangeRequestIndex=");
        sb.append(planChangeRequestIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", effectiveDate=");
        sb.append(effectiveDate);
        sb.append(", operationType=");
        sb.append(operationType);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SwitchProductConfigEOP toEntityModel()
    {
        SwitchProductConfigEOPImpl switchProductConfigEOPImpl = new SwitchProductConfigEOPImpl();
        switchProductConfigEOPImpl.setCompanyId(companyId);
        switchProductConfigEOPImpl.setPlanChangeRequestIndex(planChangeRequestIndex);
        switchProductConfigEOPImpl.setUserIndex(userIndex);
        switchProductConfigEOPImpl.setPlanIndex(planIndex);
        if (createDate == Long.MIN_VALUE)
        {
            switchProductConfigEOPImpl.setCreateDate(null);
        }
        else
        {
            switchProductConfigEOPImpl.setCreateDate(new Date(createDate));
        }
        if (effectiveDate == Long.MIN_VALUE)
        {
            switchProductConfigEOPImpl.setEffectiveDate(null);
        }
        else
        {
            switchProductConfigEOPImpl.setEffectiveDate(new Date(effectiveDate));
        }
        if (operationType == null)
        {
            switchProductConfigEOPImpl.setOperationType("");
        }
        else
        {
            switchProductConfigEOPImpl.setOperationType(operationType);
        }
        switchProductConfigEOPImpl.resetOriginalValues();
        return switchProductConfigEOPImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        planChangeRequestIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
        planIndex = objectInput.readLong();
        createDate = objectInput.readLong();
        effectiveDate = objectInput.readLong();
        operationType = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(planChangeRequestIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(planIndex);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(effectiveDate);
        if (operationType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationType);
        }
    }

    public long companyId;
    public long planChangeRequestIndex;
    public long userIndex;
    public long planIndex;
    public long createDate;
    public long effectiveDate;
    public String operationType;
}