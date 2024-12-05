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

import com.alepo.se.crm.subscriber.model.RefillHistoryAllowance;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing RefillHistoryAllowance in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RefillHistoryAllowanceCacheModel implements CacheModel<RefillHistoryAllowance>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RefillHistoryAllowanceCacheModel))
        {
            return false;
        }
        RefillHistoryAllowanceCacheModel refillHistoryAllowanceCacheModel = (RefillHistoryAllowanceCacheModel) object;
        if (refillhistoryallowanceindex == refillHistoryAllowanceCacheModel.refillhistoryallowanceindex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, refillhistoryallowanceindex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", refillhistoryallowanceindex=");
        sb.append(refillhistoryallowanceindex);
        sb.append(", refillhistoryindex=");
        sb.append(refillhistoryindex);
        sb.append(", allowances=");
        sb.append(allowances);
        sb.append(", validity=");
        sb.append(validity);
        sb.append(", banktypeindex=");
        sb.append(banktypeindex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RefillHistoryAllowance toEntityModel()
    {
        RefillHistoryAllowanceImpl refillHistoryAllowanceImpl = new RefillHistoryAllowanceImpl();
        refillHistoryAllowanceImpl.setCompanyId(companyId);
        refillHistoryAllowanceImpl.setRefillhistoryallowanceindex(refillhistoryallowanceindex);
        refillHistoryAllowanceImpl.setRefillhistoryindex(refillhistoryindex);
        if (allowances == null)
        {
            refillHistoryAllowanceImpl.setAllowances("");
        }
        else
        {
            refillHistoryAllowanceImpl.setAllowances(allowances);
        }
        if (validity == Long.MIN_VALUE)
        {
            refillHistoryAllowanceImpl.setValidity(null);
        }
        else
        {
            refillHistoryAllowanceImpl.setValidity(new Date(validity));
        }
        refillHistoryAllowanceImpl.setBanktypeindex(banktypeindex);
        refillHistoryAllowanceImpl.resetOriginalValues();
        return refillHistoryAllowanceImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        refillhistoryallowanceindex = objectInput.readLong();
        refillhistoryindex = objectInput.readLong();
        allowances = objectInput.readUTF();
        validity = objectInput.readLong();
        banktypeindex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(refillhistoryallowanceindex);
        objectOutput.writeLong(refillhistoryindex);
        if (allowances == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(allowances);
        }
        objectOutput.writeLong(validity);
        objectOutput.writeLong(banktypeindex);
    }

    public long companyId;
    public long refillhistoryallowanceindex;
    public long refillhistoryindex;
    public String allowances;
    public long validity;
    public long banktypeindex;
}