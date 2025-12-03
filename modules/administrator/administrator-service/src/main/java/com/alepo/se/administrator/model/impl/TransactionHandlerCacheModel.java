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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.TransactionHandler;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TransactionHandler in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TransactionHandlerCacheModel implements CacheModel<TransactionHandler>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TransactionHandlerCacheModel))
        {
            return false;
        }
        TransactionHandlerCacheModel transactionHandlerCacheModel = (TransactionHandlerCacheModel) object;
        if (queryId == transactionHandlerCacheModel.queryId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, queryId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(5);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", queryId=");
        sb.append(queryId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TransactionHandler toEntityModel()
    {
        TransactionHandlerImpl transactionHandlerImpl = new TransactionHandlerImpl();
        transactionHandlerImpl.setCompanyId(companyId);
        transactionHandlerImpl.setQueryId(queryId);
        transactionHandlerImpl.resetOriginalValues();
        return transactionHandlerImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        queryId = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(queryId);
    }

    public long companyId;
    public long queryId;
}