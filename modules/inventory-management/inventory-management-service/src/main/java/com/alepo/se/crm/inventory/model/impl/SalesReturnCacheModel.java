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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.SalesReturn;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SalesReturn in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SalesReturnCacheModel implements CacheModel<SalesReturn>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SalesReturnCacheModel))
        {
            return false;
        }
        SalesReturnCacheModel salesReturnCacheModel = (SalesReturnCacheModel) object;
        if (returnIndex == salesReturnCacheModel.returnIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, returnIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", returnIndex=");
        sb.append(returnIndex);
        sb.append(", dispatchOrderIndex=");
        sb.append(dispatchOrderIndex);
        sb.append(", refundTotal=");
        sb.append(refundTotal);
        sb.append(", dateOfReturn=");
        sb.append(dateOfReturn);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append(", downloadFilePath=");
        sb.append(downloadFilePath);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SalesReturn toEntityModel()
    {
        SalesReturnImpl salesReturnImpl = new SalesReturnImpl();
        salesReturnImpl.setCompanyId(companyId);
        salesReturnImpl.setReturnIndex(returnIndex);
        salesReturnImpl.setDispatchOrderIndex(dispatchOrderIndex);
        salesReturnImpl.setRefundTotal(refundTotal);
        if (dateOfReturn == Long.MIN_VALUE)
        {
            salesReturnImpl.setDateOfReturn(null);
        }
        else
        {
            salesReturnImpl.setDateOfReturn(new Date(dateOfReturn));
        }
        salesReturnImpl.setPerformedBy(performedBy);
        if (downloadFilePath == null)
        {
            salesReturnImpl.setDownloadFilePath("");
        }
        else
        {
            salesReturnImpl.setDownloadFilePath(downloadFilePath);
        }
        salesReturnImpl.resetOriginalValues();
        return salesReturnImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        returnIndex = objectInput.readLong();
        dispatchOrderIndex = objectInput.readLong();
        refundTotal = objectInput.readDouble();
        dateOfReturn = objectInput.readLong();
        performedBy = objectInput.readLong();
        downloadFilePath = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(returnIndex);
        objectOutput.writeLong(dispatchOrderIndex);
        objectOutput.writeDouble(refundTotal);
        objectOutput.writeLong(dateOfReturn);
        objectOutput.writeLong(performedBy);
        if (downloadFilePath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(downloadFilePath);
        }
    }

    public long companyId;
    public long returnIndex;
    public long dispatchOrderIndex;
    public double refundTotal;
    public long dateOfReturn;
    public long performedBy;
    public String downloadFilePath;
}