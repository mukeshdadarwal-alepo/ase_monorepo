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

import com.alepo.se.crm.subscriber.model.PasswordHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PasswordHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PasswordHistoryCacheModel implements CacheModel<PasswordHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PasswordHistoryCacheModel))
        {
            return false;
        }
        PasswordHistoryCacheModel passwordHistoryCacheModel = (PasswordHistoryCacheModel) object;
        if (passwordHistoryIndex == passwordHistoryCacheModel.passwordHistoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, passwordHistoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", passwordHistoryIndex=");
        sb.append(passwordHistoryIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", password=");
        sb.append(password);
        sb.append(", updatedTimeStamp=");
        sb.append(updatedTimeStamp);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PasswordHistory toEntityModel()
    {
        PasswordHistoryImpl passwordHistoryImpl = new PasswordHistoryImpl();
        passwordHistoryImpl.setCompanyId(companyId);
        passwordHistoryImpl.setPasswordHistoryIndex(passwordHistoryIndex);
        passwordHistoryImpl.setSubscriberIndex(subscriberIndex);
        if (password == null)
        {
            passwordHistoryImpl.setPassword("");
        }
        else
        {
            passwordHistoryImpl.setPassword(password);
        }
        if (updatedTimeStamp == Long.MIN_VALUE)
        {
            passwordHistoryImpl.setUpdatedTimeStamp(null);
        }
        else
        {
            passwordHistoryImpl.setUpdatedTimeStamp(new Date(updatedTimeStamp));
        }
        passwordHistoryImpl.resetOriginalValues();
        return passwordHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        passwordHistoryIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        password = objectInput.readUTF();
        updatedTimeStamp = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(passwordHistoryIndex);
        objectOutput.writeLong(subscriberIndex);
        if (password == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(password);
        }
        objectOutput.writeLong(updatedTimeStamp);
    }

    public long companyId;
    public long passwordHistoryIndex;
    public long subscriberIndex;
    public String password;
    public long updatedTimeStamp;
}