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

import com.alepo.se.crm.inventory.model.SalesOrder;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SalesOrder in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SalesOrderCacheModel implements CacheModel<SalesOrder>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SalesOrderCacheModel))
        {
            return false;
        }
        SalesOrderCacheModel salesOrderCacheModel = (SalesOrderCacheModel) object;
        if (salesOrderIndex == salesOrderCacheModel.salesOrderIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, salesOrderIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", salesOrderIndex=");
        sb.append(salesOrderIndex);
        sb.append(", salesOrderDate=");
        sb.append(salesOrderDate);
        sb.append(", customerName=");
        sb.append(customerName);
        sb.append(", customerMobile=");
        sb.append(customerMobile);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", systemUserIndex=");
        sb.append(systemUserIndex);
        sb.append(", dispatched=");
        sb.append(dispatched);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SalesOrder toEntityModel()
    {
        SalesOrderImpl salesOrderImpl = new SalesOrderImpl();
        salesOrderImpl.setCompanyId(companyId);
        salesOrderImpl.setSalesOrderIndex(salesOrderIndex);
        if (salesOrderDate == Long.MIN_VALUE)
        {
            salesOrderImpl.setSalesOrderDate(null);
        }
        else
        {
            salesOrderImpl.setSalesOrderDate(new Date(salesOrderDate));
        }
        if (customerName == null)
        {
            salesOrderImpl.setCustomerName("");
        }
        else
        {
            salesOrderImpl.setCustomerName(customerName);
        }
        if (customerMobile == null)
        {
            salesOrderImpl.setCustomerMobile("");
        }
        else
        {
            salesOrderImpl.setCustomerMobile(customerMobile);
        }
        salesOrderImpl.setAffiliateIndex(affiliateIndex);
        salesOrderImpl.setSystemUserIndex(systemUserIndex);
        salesOrderImpl.setDispatched(dispatched);
        salesOrderImpl.resetOriginalValues();
        return salesOrderImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        salesOrderIndex = objectInput.readLong();
        salesOrderDate = objectInput.readLong();
        customerName = objectInput.readUTF();
        customerMobile = objectInput.readUTF();
        affiliateIndex = objectInput.readLong();
        systemUserIndex = objectInput.readLong();
        dispatched = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(salesOrderIndex);
        objectOutput.writeLong(salesOrderDate);
        if (customerName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customerName);
        }
        if (customerMobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customerMobile);
        }
        objectOutput.writeLong(affiliateIndex);
        objectOutput.writeLong(systemUserIndex);
        objectOutput.writeBoolean(dispatched);
    }

    public long companyId;
    public long salesOrderIndex;
    public long salesOrderDate;
    public String customerName;
    public String customerMobile;
    public long affiliateIndex;
    public long systemUserIndex;
    public boolean dispatched;
}