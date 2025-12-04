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

import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing StockTransferPolicyDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferPolicyDetailCacheModel implements CacheModel<StockTransferPolicyDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferPolicyDetailCacheModel))
        {
            return false;
        }
        StockTransferPolicyDetailCacheModel stockTransferPolicyDetailCacheModel = (StockTransferPolicyDetailCacheModel) object;
        if (stockTransferPolicyDetailPK.equals(stockTransferPolicyDetailCacheModel.stockTransferPolicyDetailPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, stockTransferPolicyDetailPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", policyDetailIndex=");
        sb.append(policyDetailIndex);
        sb.append(", policyIndex=");
        sb.append(policyIndex);
        sb.append(", taxTypeIndex=");
        sb.append(taxTypeIndex);
        sb.append(", discountType=");
        sb.append(discountType);
        sb.append(", discount=");
        sb.append(discount);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", cost=");
        sb.append(cost);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public StockTransferPolicyDetail toEntityModel()
    {
        StockTransferPolicyDetailImpl stockTransferPolicyDetailImpl = new StockTransferPolicyDetailImpl();
        stockTransferPolicyDetailImpl.setCompanyId(companyId);
        stockTransferPolicyDetailImpl.setPolicyDetailIndex(policyDetailIndex);
        stockTransferPolicyDetailImpl.setPolicyIndex(policyIndex);
        stockTransferPolicyDetailImpl.setTaxTypeIndex(taxTypeIndex);
        stockTransferPolicyDetailImpl.setDiscountType(discountType);
        stockTransferPolicyDetailImpl.setDiscount(discount);
        stockTransferPolicyDetailImpl.setInventoryTypeIndex(inventoryTypeIndex);
        stockTransferPolicyDetailImpl.setCost(cost);
        stockTransferPolicyDetailImpl.resetOriginalValues();
        return stockTransferPolicyDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        policyDetailIndex = objectInput.readLong();
        policyIndex = objectInput.readLong();
        taxTypeIndex = objectInput.readLong();
        discountType = objectInput.readInt();
        discount = objectInput.readDouble();
        inventoryTypeIndex = objectInput.readLong();
        cost = objectInput.readDouble();
        stockTransferPolicyDetailPK = new StockTransferPolicyDetailPK(policyDetailIndex, inventoryTypeIndex);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(policyDetailIndex);
        objectOutput.writeLong(policyIndex);
        objectOutput.writeLong(taxTypeIndex);
        objectOutput.writeInt(discountType);
        objectOutput.writeDouble(discount);
        objectOutput.writeLong(inventoryTypeIndex);
        objectOutput.writeDouble(cost);
    }

    public long companyId;
    public long policyDetailIndex;
    public long policyIndex;
    public long taxTypeIndex;
    public int discountType;
    public double discount;
    public long inventoryTypeIndex;
    public double cost;
    public transient StockTransferPolicyDetailPK stockTransferPolicyDetailPK;
}