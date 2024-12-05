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

import com.alepo.se.extension.model.UserGroupExtended;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing UserGroupExtended in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserGroupExtendedCacheModel implements CacheModel<UserGroupExtended>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UserGroupExtendedCacheModel))
        {
            return false;
        }
        UserGroupExtendedCacheModel userGroupExtendedCacheModel = (UserGroupExtendedCacheModel) object;
        if (userGroupId == userGroupExtendedCacheModel.userGroupId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userGroupId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(7);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", userGroupId=");
        sb.append(userGroupId);
        sb.append(", email=");
        sb.append(email);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UserGroupExtended toEntityModel()
    {
        UserGroupExtendedImpl userGroupExtendedImpl = new UserGroupExtendedImpl();
        userGroupExtendedImpl.setCompanyId(companyId);
        userGroupExtendedImpl.setUserGroupId(userGroupId);
        if (email == null)
        {
            userGroupExtendedImpl.setEmail("");
        }
        else
        {
            userGroupExtendedImpl.setEmail(email);
        }
        userGroupExtendedImpl.resetOriginalValues();
        return userGroupExtendedImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        userGroupId = objectInput.readLong();
        email = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(userGroupId);
        if (email == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(email);
        }
    }

    public long companyId;
    public long userGroupId;
    public String email;
}