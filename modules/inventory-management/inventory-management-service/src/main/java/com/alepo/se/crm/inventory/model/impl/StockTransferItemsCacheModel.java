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

import com.alepo.se.crm.inventory.model.StockTransferItems;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing StockTransferItems in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferItemsCacheModel implements CacheModel<StockTransferItems>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferItemsCacheModel))
        {
            return false;
        }
        StockTransferItemsCacheModel stockTransferItemsCacheModel = (StockTransferItemsCacheModel) object;
        if (transferItemIndex == stockTransferItemsCacheModel.transferItemIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, transferItemIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", transferItemIndex=");
        sb.append(transferItemIndex);
        sb.append(", itemIndex=");
        sb.append(itemIndex);
        sb.append(", noteIndex=");
        sb.append(noteIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public StockTransferItems toEntityModel()
    {
        StockTransferItemsImpl stockTransferItemsImpl = new StockTransferItemsImpl();
        stockTransferItemsImpl.setCompanyId(companyId);
        stockTransferItemsImpl.setTransferItemIndex(transferItemIndex);
        stockTransferItemsImpl.setItemIndex(itemIndex);
        stockTransferItemsImpl.setNoteIndex(noteIndex);
        stockTransferItemsImpl.resetOriginalValues();
        return stockTransferItemsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        transferItemIndex = objectInput.readLong();
        itemIndex = objectInput.readLong();
        noteIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(transferItemIndex);
        objectOutput.writeLong(itemIndex);
        objectOutput.writeLong(noteIndex);
    }

    public long companyId;
    public long transferItemIndex;
    public long itemIndex;
    public long noteIndex;
}