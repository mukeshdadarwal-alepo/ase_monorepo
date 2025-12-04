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

import com.alepo.se.crm.inventory.model.SalesReturnDetail;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SalesReturnDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SalesReturnDetailCacheModel implements CacheModel<SalesReturnDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SalesReturnDetailCacheModel))
        {
            return false;
        }
        SalesReturnDetailCacheModel salesReturnDetailCacheModel = (SalesReturnDetailCacheModel) object;
        if (returnDetailIndex == salesReturnDetailCacheModel.returnDetailIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, returnDetailIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", returnDetailIndex=");
        sb.append(returnDetailIndex);
        sb.append(", returnIndex=");
        sb.append(returnIndex);
        sb.append(", dispatchOrderItemIndex=");
        sb.append(dispatchOrderItemIndex);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", refund=");
        sb.append(refund);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SalesReturnDetail toEntityModel()
    {
        SalesReturnDetailImpl salesReturnDetailImpl = new SalesReturnDetailImpl();
        salesReturnDetailImpl.setCompanyId(companyId);
        salesReturnDetailImpl.setReturnDetailIndex(returnDetailIndex);
        salesReturnDetailImpl.setReturnIndex(returnIndex);
        salesReturnDetailImpl.setDispatchOrderItemIndex(dispatchOrderItemIndex);
        if (reason == null)
        {
            salesReturnDetailImpl.setReason("");
        }
        else
        {
            salesReturnDetailImpl.setReason(reason);
        }
        if (remark == null)
        {
            salesReturnDetailImpl.setRemark("");
        }
        else
        {
            salesReturnDetailImpl.setRemark(remark);
        }
        salesReturnDetailImpl.setRefund(refund);
        salesReturnDetailImpl.resetOriginalValues();
        return salesReturnDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        returnDetailIndex = objectInput.readLong();
        returnIndex = objectInput.readLong();
        dispatchOrderItemIndex = objectInput.readLong();
        reason = objectInput.readUTF();
        remark = objectInput.readUTF();
        refund = objectInput.readDouble();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(returnDetailIndex);
        objectOutput.writeLong(returnIndex);
        objectOutput.writeLong(dispatchOrderItemIndex);
        if (reason == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(reason);
        }
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        objectOutput.writeDouble(refund);
    }

    public long companyId;
    public long returnDetailIndex;
    public long returnIndex;
    public long dispatchOrderItemIndex;
    public String reason;
    public String remark;
    public double refund;
}