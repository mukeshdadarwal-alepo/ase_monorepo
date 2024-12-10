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

import com.alepo.se.crm.inventory.model.SalesOrderDetail;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SalesOrderDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SalesOrderDetailCacheModel implements CacheModel<SalesOrderDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SalesOrderDetailCacheModel))
        {
            return false;
        }
        SalesOrderDetailCacheModel salesOrderDetailCacheModel = (SalesOrderDetailCacheModel) object;
        if (salesOrderDetailIndex == salesOrderDetailCacheModel.salesOrderDetailIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, salesOrderDetailIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", salesOrderDetailIndex=");
        sb.append(salesOrderDetailIndex);
        sb.append(", salesOrderIndex=");
        sb.append(salesOrderIndex);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", deviceType=");
        sb.append(deviceType);
        sb.append(", quantity=");
        sb.append(quantity);
        sb.append(", cost=");
        sb.append(cost);
        sb.append(", taxPercent=");
        sb.append(taxPercent);
        sb.append(", discountPercent=");
        sb.append(discountPercent);
        sb.append(", serialNumber=");
        sb.append(serialNumber);
        sb.append(", discountFlat=");
        sb.append(discountFlat);
        sb.append(", taxExclusiveAmount=");
        sb.append(taxExclusiveAmount);
        sb.append(", taxTypeIndex=");
        sb.append(taxTypeIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SalesOrderDetail toEntityModel()
    {
        SalesOrderDetailImpl salesOrderDetailImpl = new SalesOrderDetailImpl();
        salesOrderDetailImpl.setCompanyId(companyId);
        salesOrderDetailImpl.setSalesOrderDetailIndex(salesOrderDetailIndex);
        salesOrderDetailImpl.setSalesOrderIndex(salesOrderIndex);
        salesOrderDetailImpl.setInventoryTypeIndex(inventoryTypeIndex);
        if (deviceType == null)
        {
            salesOrderDetailImpl.setDeviceType("");
        }
        else
        {
            salesOrderDetailImpl.setDeviceType(deviceType);
        }
        salesOrderDetailImpl.setQuantity(quantity);
        salesOrderDetailImpl.setCost(cost);
        salesOrderDetailImpl.setTaxPercent(taxPercent);
        salesOrderDetailImpl.setDiscountPercent(discountPercent);
        if (serialNumber == null)
        {
            salesOrderDetailImpl.setSerialNumber("");
        }
        else
        {
            salesOrderDetailImpl.setSerialNumber(serialNumber);
        }
        salesOrderDetailImpl.setDiscountFlat(discountFlat);
        salesOrderDetailImpl.setTaxExclusiveAmount(taxExclusiveAmount);
        salesOrderDetailImpl.setTaxTypeIndex(taxTypeIndex);
        salesOrderDetailImpl.resetOriginalValues();
        return salesOrderDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        salesOrderDetailIndex = objectInput.readLong();
        salesOrderIndex = objectInput.readLong();
        inventoryTypeIndex = objectInput.readLong();
        deviceType = objectInput.readUTF();
        quantity = objectInput.readLong();
        cost = objectInput.readDouble();
        taxPercent = objectInput.readDouble();
        discountPercent = objectInput.readDouble();
        serialNumber = objectInput.readUTF();
        discountFlat = objectInput.readDouble();
        taxExclusiveAmount = objectInput.readDouble();
        taxTypeIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(salesOrderDetailIndex);
        objectOutput.writeLong(salesOrderIndex);
        objectOutput.writeLong(inventoryTypeIndex);
        if (deviceType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deviceType);
        }
        objectOutput.writeLong(quantity);
        objectOutput.writeDouble(cost);
        objectOutput.writeDouble(taxPercent);
        objectOutput.writeDouble(discountPercent);
        if (serialNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serialNumber);
        }
        objectOutput.writeDouble(discountFlat);
        objectOutput.writeDouble(taxExclusiveAmount);
        objectOutput.writeLong(taxTypeIndex);
    }

    public long companyId;
    public long salesOrderDetailIndex;
    public long salesOrderIndex;
    public long inventoryTypeIndex;
    public String deviceType;
    public long quantity;
    public double cost;
    public double taxPercent;
    public double discountPercent;
    public String serialNumber;
    public double discountFlat;
    public double taxExclusiveAmount;
    public long taxTypeIndex;
}