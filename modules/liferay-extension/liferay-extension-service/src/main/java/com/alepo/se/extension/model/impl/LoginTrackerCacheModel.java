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
package com.alepo.se.extension.model.impl;

import com.alepo.se.extension.model.LoginTracker;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing LoginTracker in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LoginTrackerCacheModel implements CacheModel<LoginTracker>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof LoginTrackerCacheModel))
        {
            return false;
        }
        LoginTrackerCacheModel loginTrackerCacheModel = (LoginTrackerCacheModel) object;
        if (loginTrackerIndex == loginTrackerCacheModel.loginTrackerIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, loginTrackerIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", loginTrackerIndex=");
        sb.append(loginTrackerIndex);
        sb.append(", eventDate=");
        sb.append(eventDate);
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", host=");
        sb.append(host);
        sb.append(", status=");
        sb.append(status);
        sb.append(", comments=");
        sb.append(comments);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public LoginTracker toEntityModel()
    {
        LoginTrackerImpl loginTrackerImpl = new LoginTrackerImpl();
        loginTrackerImpl.setCompanyId(companyId);
        loginTrackerImpl.setLoginTrackerIndex(loginTrackerIndex);
        if (eventDate == Long.MIN_VALUE)
        {
            loginTrackerImpl.setEventDate(null);
        }
        else
        {
            loginTrackerImpl.setEventDate(new Date(eventDate));
        }
        if (userId == null)
        {
            loginTrackerImpl.setUserId("");
        }
        else
        {
            loginTrackerImpl.setUserId(userId);
        }
        if (host == null)
        {
            loginTrackerImpl.setHost("");
        }
        else
        {
            loginTrackerImpl.setHost(host);
        }
        loginTrackerImpl.setStatus(status);
        if (comments == null)
        {
            loginTrackerImpl.setComments("");
        }
        else
        {
            loginTrackerImpl.setComments(comments);
        }
        loginTrackerImpl.resetOriginalValues();
        return loginTrackerImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        loginTrackerIndex = objectInput.readLong();
        eventDate = objectInput.readLong();
        userId = objectInput.readUTF();
        host = objectInput.readUTF();
        status = objectInput.readInt();
        comments = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(loginTrackerIndex);
        objectOutput.writeLong(eventDate);
        if (userId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userId);
        }
        if (host == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(host);
        }
        objectOutput.writeInt(status);
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
    }

    public long companyId;
    public long loginTrackerIndex;
    public long eventDate;
    public String userId;
    public String host;
    public int status;
    public String comments;
}