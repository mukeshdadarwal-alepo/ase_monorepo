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

import com.alepo.se.crm.tt.model.TTSubcategoryDept;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TTSubcategoryDept in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TTSubcategoryDeptCacheModel implements CacheModel<TTSubcategoryDept>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TTSubcategoryDeptCacheModel))
        {
            return false;
        }
        TTSubcategoryDeptCacheModel ttSubcategoryDeptCacheModel = (TTSubcategoryDeptCacheModel) object;
        if (ttSubcategoryDeptIndex == ttSubcategoryDeptCacheModel.ttSubcategoryDeptIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ttSubcategoryDeptIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ttSubcategoryDeptIndex=");
        sb.append(ttSubcategoryDeptIndex);
        sb.append(", ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", ttSubcategoryIndex=");
        sb.append(ttSubcategoryIndex);
        sb.append(", ttUserGroupIndex=");
        sb.append(ttUserGroupIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TTSubcategoryDept toEntityModel()
    {
        TTSubcategoryDeptImpl ttSubcategoryDeptImpl = new TTSubcategoryDeptImpl();
        ttSubcategoryDeptImpl.setCompanyId(companyId);
        ttSubcategoryDeptImpl.setTtSubcategoryDeptIndex(ttSubcategoryDeptIndex);
        ttSubcategoryDeptImpl.setTtCategoryIndex(ttCategoryIndex);
        ttSubcategoryDeptImpl.setTtSubcategoryIndex(ttSubcategoryIndex);
        ttSubcategoryDeptImpl.setTtUserGroupIndex(ttUserGroupIndex);
        ttSubcategoryDeptImpl.resetOriginalValues();
        return ttSubcategoryDeptImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ttSubcategoryDeptIndex = objectInput.readLong();
        ttCategoryIndex = objectInput.readLong();
        ttSubcategoryIndex = objectInput.readLong();
        ttUserGroupIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ttSubcategoryDeptIndex);
        objectOutput.writeLong(ttCategoryIndex);
        objectOutput.writeLong(ttSubcategoryIndex);
        objectOutput.writeLong(ttUserGroupIndex);
    }

    public long companyId;
    public long ttSubcategoryDeptIndex;
    public long ttCategoryIndex;
    public long ttSubcategoryIndex;
    public long ttUserGroupIndex;
}