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

import com.alepo.se.extension.model.UserGroupOwner;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing UserGroupOwner in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserGroupOwnerCacheModel implements CacheModel<UserGroupOwner>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UserGroupOwnerCacheModel))
        {
            return false;
        }
        UserGroupOwnerCacheModel userGroupOwnerCacheModel = (UserGroupOwnerCacheModel) object;
        if (userGroupIdIndex == userGroupOwnerCacheModel.userGroupIdIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userGroupIdIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", userGroupIdIndex=");
        sb.append(userGroupIdIndex);
        sb.append(", userGroupId=");
        sb.append(userGroupId);
        sb.append(", userId=");
        sb.append(userId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UserGroupOwner toEntityModel()
    {
        UserGroupOwnerImpl userGroupOwnerImpl = new UserGroupOwnerImpl();
        userGroupOwnerImpl.setCompanyId(companyId);
        userGroupOwnerImpl.setUserGroupIdIndex(userGroupIdIndex);
        userGroupOwnerImpl.setUserGroupId(userGroupId);
        userGroupOwnerImpl.setUserId(userId);
        userGroupOwnerImpl.resetOriginalValues();
        return userGroupOwnerImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        userGroupIdIndex = objectInput.readLong();
        userGroupId = objectInput.readLong();
        userId = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(userGroupIdIndex);
        objectOutput.writeLong(userGroupId);
        objectOutput.writeLong(userId);
    }

    public long companyId;
    public long userGroupIdIndex;
    public long userGroupId;
    public long userId;
}