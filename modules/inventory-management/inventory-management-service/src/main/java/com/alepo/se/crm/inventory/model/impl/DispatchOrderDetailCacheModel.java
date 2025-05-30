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

import com.alepo.se.crm.inventory.model.DispatchOrderDetail;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing DispatchOrderDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class DispatchOrderDetailCacheModel implements CacheModel<DispatchOrderDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof DispatchOrderDetailCacheModel))
        {
            return false;
        }
        DispatchOrderDetailCacheModel dispatchOrderDetailCacheModel = (DispatchOrderDetailCacheModel) object;
        if (dispatchOrderDetailIndex == dispatchOrderDetailCacheModel.dispatchOrderDetailIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, dispatchOrderDetailIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(35);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", dispatchOrderDetailIndex=");
        sb.append(dispatchOrderDetailIndex);
        sb.append(", dispatchOrderIndex=");
        sb.append(dispatchOrderIndex);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", deviceType=");
        sb.append(deviceType);
        sb.append(", quantity=");
        sb.append(quantity);
        sb.append(", cost=");
        sb.append(cost);
        sb.append(", serialNumber=");
        sb.append(serialNumber);
        sb.append(", taxPercent=");
        sb.append(taxPercent);
        sb.append(", taxTotal=");
        sb.append(taxTotal);
        sb.append(", discountPercent=");
        sb.append(discountPercent);
        sb.append(", discountTotal=");
        sb.append(discountTotal);
        sb.append(", itemTotal=");
        sb.append(itemTotal);
        sb.append(", isReturned=");
        sb.append(isReturned);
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
    public DispatchOrderDetail toEntityModel()
    {
        DispatchOrderDetailImpl dispatchOrderDetailImpl = new DispatchOrderDetailImpl();
        dispatchOrderDetailImpl.setCompanyId(companyId);
        dispatchOrderDetailImpl.setDispatchOrderDetailIndex(dispatchOrderDetailIndex);
        dispatchOrderDetailImpl.setDispatchOrderIndex(dispatchOrderIndex);
        dispatchOrderDetailImpl.setInventoryTypeIndex(inventoryTypeIndex);
        if (deviceType == null)
        {
            dispatchOrderDetailImpl.setDeviceType("");
        }
        else
        {
            dispatchOrderDetailImpl.setDeviceType(deviceType);
        }
        dispatchOrderDetailImpl.setQuantity(quantity);
        dispatchOrderDetailImpl.setCost(cost);
        if (serialNumber == null)
        {
            dispatchOrderDetailImpl.setSerialNumber("");
        }
        else
        {
            dispatchOrderDetailImpl.setSerialNumber(serialNumber);
        }
        dispatchOrderDetailImpl.setTaxPercent(taxPercent);
        dispatchOrderDetailImpl.setTaxTotal(taxTotal);
        dispatchOrderDetailImpl.setDiscountPercent(discountPercent);
        dispatchOrderDetailImpl.setDiscountTotal(discountTotal);
        dispatchOrderDetailImpl.setItemTotal(itemTotal);
        dispatchOrderDetailImpl.setIsReturned(isReturned);
        dispatchOrderDetailImpl.setDiscountFlat(discountFlat);
        dispatchOrderDetailImpl.setTaxExclusiveAmount(taxExclusiveAmount);
        dispatchOrderDetailImpl.setTaxTypeIndex(taxTypeIndex);
        dispatchOrderDetailImpl.resetOriginalValues();
        return dispatchOrderDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        dispatchOrderDetailIndex = objectInput.readLong();
        dispatchOrderIndex = objectInput.readLong();
        inventoryTypeIndex = objectInput.readLong();
        deviceType = objectInput.readUTF();
        quantity = objectInput.readLong();
        cost = objectInput.readDouble();
        serialNumber = objectInput.readUTF();
        taxPercent = objectInput.readDouble();
        taxTotal = objectInput.readDouble();
        discountPercent = objectInput.readDouble();
        discountTotal = objectInput.readDouble();
        itemTotal = objectInput.readDouble();
        isReturned = objectInput.readBoolean();
        discountFlat = objectInput.readDouble();
        taxExclusiveAmount = objectInput.readDouble();
        taxTypeIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(dispatchOrderDetailIndex);
        objectOutput.writeLong(dispatchOrderIndex);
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
        if (serialNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serialNumber);
        }
        objectOutput.writeDouble(taxPercent);
        objectOutput.writeDouble(taxTotal);
        objectOutput.writeDouble(discountPercent);
        objectOutput.writeDouble(discountTotal);
        objectOutput.writeDouble(itemTotal);
        objectOutput.writeBoolean(isReturned);
        objectOutput.writeDouble(discountFlat);
        objectOutput.writeDouble(taxExclusiveAmount);
        objectOutput.writeLong(taxTypeIndex);
    }

    public long companyId;
    public long dispatchOrderDetailIndex;
    public long dispatchOrderIndex;
    public long inventoryTypeIndex;
    public String deviceType;
    public long quantity;
    public double cost;
    public String serialNumber;
    public double taxPercent;
    public double taxTotal;
    public double discountPercent;
    public double discountTotal;
    public double itemTotal;
    public boolean isReturned;
    public double discountFlat;
    public double taxExclusiveAmount;
    public long taxTypeIndex;
}