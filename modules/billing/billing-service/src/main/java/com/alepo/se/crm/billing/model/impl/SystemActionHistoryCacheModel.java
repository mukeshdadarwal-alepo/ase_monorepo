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

import com.alepo.se.crm.billing.model.SystemActionHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SystemActionHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SystemActionHistoryCacheModel implements CacheModel<SystemActionHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SystemActionHistoryCacheModel))
        {
            return false;
        }
        SystemActionHistoryCacheModel systemActionHistoryCacheModel = (SystemActionHistoryCacheModel) object;
        if (actionType == systemActionHistoryCacheModel.actionType)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, actionType);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", actionType=");
        sb.append(actionType);
        sb.append(", actionDate=");
        sb.append(actionDate);
        sb.append(", startTime=");
        sb.append(startTime);
        sb.append(", endTime=");
        sb.append(endTime);
        sb.append(", status=");
        sb.append(status);
        sb.append(", maxBillingErrorAllowed=");
        sb.append(maxBillingErrorAllowed);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SystemActionHistory toEntityModel()
    {
        SystemActionHistoryImpl systemActionHistoryImpl = new SystemActionHistoryImpl();
        systemActionHistoryImpl.setCompanyId(companyId);
        systemActionHistoryImpl.setActionType(actionType);
        if (actionDate == Long.MIN_VALUE)
        {
            systemActionHistoryImpl.setActionDate(null);
        }
        else
        {
            systemActionHistoryImpl.setActionDate(new Date(actionDate));
        }
        if (startTime == Long.MIN_VALUE)
        {
            systemActionHistoryImpl.setStartTime(null);
        }
        else
        {
            systemActionHistoryImpl.setStartTime(new Date(startTime));
        }
        if (endTime == Long.MIN_VALUE)
        {
            systemActionHistoryImpl.setEndTime(null);
        }
        else
        {
            systemActionHistoryImpl.setEndTime(new Date(endTime));
        }
        if (status == null)
        {
            systemActionHistoryImpl.setStatus("");
        }
        else
        {
            systemActionHistoryImpl.setStatus(status);
        }
        systemActionHistoryImpl.setMaxBillingErrorAllowed(maxBillingErrorAllowed);
        systemActionHistoryImpl.resetOriginalValues();
        return systemActionHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        actionType = objectInput.readInt();
        actionDate = objectInput.readLong();
        startTime = objectInput.readLong();
        endTime = objectInput.readLong();
        status = objectInput.readUTF();
        maxBillingErrorAllowed = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeInt(actionType);
        objectOutput.writeLong(actionDate);
        objectOutput.writeLong(startTime);
        objectOutput.writeLong(endTime);
        if (status == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(status);
        }
        objectOutput.writeInt(maxBillingErrorAllowed);
    }

    public long companyId;
    public int actionType;
    public long actionDate;
    public long startTime;
    public long endTime;
    public String status;
    public int maxBillingErrorAllowed;
}