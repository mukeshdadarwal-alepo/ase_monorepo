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

import com.alepo.se.crm.subscriber.model.UserBankLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing UserBankLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserBankLogCacheModel implements CacheModel<UserBankLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UserBankLogCacheModel))
        {
            return false;
        }
        UserBankLogCacheModel userBankLogCacheModel = (UserBankLogCacheModel) object;
        if (userBanklogIndex == userBankLogCacheModel.userBanklogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userBanklogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", userBanklogIndex=");
        sb.append(userBanklogIndex);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", type=");
        sb.append(type);
        sb.append(", creator=");
        sb.append(creator);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", transactionValue=");
        sb.append(transactionValue);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UserBankLog toEntityModel()
    {
        UserBankLogImpl userBankLogImpl = new UserBankLogImpl();
        userBankLogImpl.setCompanyId(companyId);
        userBankLogImpl.setUserBanklogIndex(userBanklogIndex);
        if (createDate == Long.MIN_VALUE)
        {
            userBankLogImpl.setCreateDate(null);
        }
        else
        {
            userBankLogImpl.setCreateDate(new Date(createDate));
        }
        userBankLogImpl.setUserIndex(userIndex);
        userBankLogImpl.setType(type);
        userBankLogImpl.setCreator(creator);
        if (remark == null)
        {
            userBankLogImpl.setRemark("");
        }
        else
        {
            userBankLogImpl.setRemark(remark);
        }
        userBankLogImpl.setBankTypeIndex(bankTypeIndex);
        userBankLogImpl.setTransactionValue(transactionValue);
        userBankLogImpl.setOperationsEventIndex(operationsEventIndex);
        userBankLogImpl.resetOriginalValues();
        return userBankLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        userBanklogIndex = objectInput.readLong();
        createDate = objectInput.readLong();
        userIndex = objectInput.readInt();
        type = objectInput.readInt();
        creator = objectInput.readInt();
        remark = objectInput.readUTF();
        bankTypeIndex = objectInput.readInt();
        transactionValue = objectInput.readDouble();
        operationsEventIndex = objectInput.readDouble();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(userBanklogIndex);
        objectOutput.writeLong(createDate);
        objectOutput.writeInt(userIndex);
        objectOutput.writeInt(type);
        objectOutput.writeInt(creator);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        objectOutput.writeInt(bankTypeIndex);
        objectOutput.writeDouble(transactionValue);
        objectOutput.writeDouble(operationsEventIndex);
    }

    public long companyId;
    public long userBanklogIndex;
    public long createDate;
    public int userIndex;
    public int type;
    public int creator;
    public String remark;
    public int bankTypeIndex;
    public double transactionValue;
    public double operationsEventIndex;
}