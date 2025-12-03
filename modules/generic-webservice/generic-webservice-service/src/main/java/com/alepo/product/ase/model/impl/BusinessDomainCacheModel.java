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
package com.alepo.product.ase.model.impl;

import com.alepo.product.ase.model.BusinessDomain;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing BusinessDomain in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BusinessDomainCacheModel implements CacheModel<BusinessDomain>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BusinessDomainCacheModel))
        {
            return false;
        }
        BusinessDomainCacheModel businessDomainCacheModel = (BusinessDomainCacheModel) object;
        if (webserivceIndex == businessDomainCacheModel.webserivceIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, webserivceIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(3);
        sb.append("{webserivceIndex=");
        sb.append(webserivceIndex);
        return sb.toString();
    }


    @Override
    public BusinessDomain toEntityModel()
    {
        BusinessDomainImpl businessDomainImpl = new BusinessDomainImpl();
        businessDomainImpl.setWebserivceIndex(webserivceIndex);
        businessDomainImpl.resetOriginalValues();
        return businessDomainImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        webserivceIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(webserivceIndex);
    }

    public long webserivceIndex;
}