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

import com.alepo.product.ase.model.FunctionalDomain;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing FunctionalDomain in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class FunctionalDomainCacheModel implements CacheModel<FunctionalDomain>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof FunctionalDomainCacheModel))
        {
            return false;
        }
        FunctionalDomainCacheModel functionalDomainCacheModel = (FunctionalDomainCacheModel) object;
        if (WebserivceIndex == functionalDomainCacheModel.WebserivceIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, WebserivceIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(3);
        sb.append("{WebserivceIndex=");
        sb.append(WebserivceIndex);
        return sb.toString();
    }


    @Override
    public FunctionalDomain toEntityModel()
    {
        FunctionalDomainImpl functionalDomainImpl = new FunctionalDomainImpl();
        functionalDomainImpl.setWebserivceIndex(WebserivceIndex);
        functionalDomainImpl.resetOriginalValues();
        return functionalDomainImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        WebserivceIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(WebserivceIndex);
    }

    public long WebserivceIndex;
}