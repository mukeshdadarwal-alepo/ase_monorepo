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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.TTReplyDept;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TTReplyDept in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TTReplyDeptCacheModel implements CacheModel<TTReplyDept>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TTReplyDeptCacheModel))
        {
            return false;
        }
        TTReplyDeptCacheModel ttReplyDeptCacheModel = (TTReplyDeptCacheModel) object;
        if (ttReplyDeptIndex == ttReplyDeptCacheModel.ttReplyDeptIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ttReplyDeptIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ttReplyDeptIndex=");
        sb.append(ttReplyDeptIndex);
        sb.append(", ttStandardReplyIndex=");
        sb.append(ttStandardReplyIndex);
        sb.append(", userGroupIndex=");
        sb.append(userGroupIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TTReplyDept toEntityModel()
    {
        TTReplyDeptImpl ttReplyDeptImpl = new TTReplyDeptImpl();
        ttReplyDeptImpl.setCompanyId(companyId);
        ttReplyDeptImpl.setTtReplyDeptIndex(ttReplyDeptIndex);
        ttReplyDeptImpl.setTtStandardReplyIndex(ttStandardReplyIndex);
        ttReplyDeptImpl.setUserGroupIndex(userGroupIndex);
        ttReplyDeptImpl.resetOriginalValues();
        return ttReplyDeptImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ttReplyDeptIndex = objectInput.readLong();
        ttStandardReplyIndex = objectInput.readLong();
        userGroupIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ttReplyDeptIndex);
        objectOutput.writeLong(ttStandardReplyIndex);
        objectOutput.writeLong(userGroupIndex);
    }

    public long companyId;
    public long ttReplyDeptIndex;
    public long ttStandardReplyIndex;
    public long userGroupIndex;
}