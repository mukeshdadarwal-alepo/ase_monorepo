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

import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing StockTransferNoteDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferNoteDetailCacheModel implements CacheModel<StockTransferNoteDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferNoteDetailCacheModel))
        {
            return false;
        }
        StockTransferNoteDetailCacheModel stockTransferNoteDetailCacheModel = (StockTransferNoteDetailCacheModel) object;
        if (stockTransferNoteDetailIndex == stockTransferNoteDetailCacheModel.stockTransferNoteDetailIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, stockTransferNoteDetailIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", stockTransferNoteDetailIndex=");
        sb.append(stockTransferNoteDetailIndex);
        sb.append(", noteIndex=");
        sb.append(noteIndex);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", quantity=");
        sb.append(quantity);
        sb.append(", cost=");
        sb.append(cost);
        sb.append(", tax=");
        sb.append(tax);
        sb.append(", calculatedTax=");
        sb.append(calculatedTax);
        sb.append(", discount=");
        sb.append(discount);
        sb.append(", calculatedDiscount=");
        sb.append(calculatedDiscount);
        sb.append(", taxExclusiveAmount=");
        sb.append(taxExclusiveAmount);
        sb.append(", discountType=");
        sb.append(discountType);
        sb.append(", total=");
        sb.append(total);
        sb.append(", totalWaiverAmount=");
        sb.append(totalWaiverAmount);
        sb.append(", taxTypeIndex=");
        sb.append(taxTypeIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public StockTransferNoteDetail toEntityModel()
    {
        StockTransferNoteDetailImpl stockTransferNoteDetailImpl = new StockTransferNoteDetailImpl();
        stockTransferNoteDetailImpl.setCompanyId(companyId);
        stockTransferNoteDetailImpl.setStockTransferNoteDetailIndex(stockTransferNoteDetailIndex);
        stockTransferNoteDetailImpl.setNoteIndex(noteIndex);
        stockTransferNoteDetailImpl.setInventoryTypeIndex(inventoryTypeIndex);
        stockTransferNoteDetailImpl.setQuantity(quantity);
        stockTransferNoteDetailImpl.setCost(cost);
        stockTransferNoteDetailImpl.setTax(tax);
        stockTransferNoteDetailImpl.setCalculatedTax(calculatedTax);
        stockTransferNoteDetailImpl.setDiscount(discount);
        stockTransferNoteDetailImpl.setCalculatedDiscount(calculatedDiscount);
        stockTransferNoteDetailImpl.setTaxExclusiveAmount(taxExclusiveAmount);
        stockTransferNoteDetailImpl.setDiscountType(discountType);
        stockTransferNoteDetailImpl.setTotal(total);
        stockTransferNoteDetailImpl.setTotalWaiverAmount(totalWaiverAmount);
        stockTransferNoteDetailImpl.setTaxTypeIndex(taxTypeIndex);
        stockTransferNoteDetailImpl.resetOriginalValues();
        return stockTransferNoteDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        stockTransferNoteDetailIndex = objectInput.readLong();
        noteIndex = objectInput.readLong();
        inventoryTypeIndex = objectInput.readLong();
        quantity = objectInput.readLong();
        cost = objectInput.readDouble();
        tax = objectInput.readDouble();
        calculatedTax = objectInput.readDouble();
        discount = objectInput.readDouble();
        calculatedDiscount = objectInput.readDouble();
        taxExclusiveAmount = objectInput.readDouble();
        discountType = objectInput.readInt();
        total = objectInput.readDouble();
        totalWaiverAmount = objectInput.readDouble();
        taxTypeIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(stockTransferNoteDetailIndex);
        objectOutput.writeLong(noteIndex);
        objectOutput.writeLong(inventoryTypeIndex);
        objectOutput.writeLong(quantity);
        objectOutput.writeDouble(cost);
        objectOutput.writeDouble(tax);
        objectOutput.writeDouble(calculatedTax);
        objectOutput.writeDouble(discount);
        objectOutput.writeDouble(calculatedDiscount);
        objectOutput.writeDouble(taxExclusiveAmount);
        objectOutput.writeInt(discountType);
        objectOutput.writeDouble(total);
        objectOutput.writeDouble(totalWaiverAmount);
        objectOutput.writeLong(taxTypeIndex);
    }

    public long companyId;
    public long stockTransferNoteDetailIndex;
    public long noteIndex;
    public long inventoryTypeIndex;
    public long quantity;
    public double cost;
    public double tax;
    public double calculatedTax;
    public double discount;
    public double calculatedDiscount;
    public double taxExclusiveAmount;
    public int discountType;
    public double total;
    public double totalWaiverAmount;
    public long taxTypeIndex;
}