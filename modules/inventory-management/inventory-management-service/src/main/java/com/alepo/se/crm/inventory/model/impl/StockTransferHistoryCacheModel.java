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

import com.alepo.se.crm.inventory.model.StockTransferHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing StockTransferHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferHistoryCacheModel implements CacheModel<StockTransferHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferHistoryCacheModel))
        {
            return false;
        }
        StockTransferHistoryCacheModel stockTransferHistoryCacheModel = (StockTransferHistoryCacheModel) object;
        if (id == stockTransferHistoryCacheModel.id)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, id);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", id=");
        sb.append(id);
        sb.append(", stockTransferId=");
        sb.append(stockTransferId);
        sb.append(", status=");
        sb.append(status);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public StockTransferHistory toEntityModel()
    {
        StockTransferHistoryImpl stockTransferHistoryImpl = new StockTransferHistoryImpl();
        stockTransferHistoryImpl.setCompanyId(companyId);
        stockTransferHistoryImpl.setId(id);
        stockTransferHistoryImpl.setStockTransferId(stockTransferId);
        stockTransferHistoryImpl.setStatus(status);
        if (transactionDate == Long.MIN_VALUE)
        {
            stockTransferHistoryImpl.setTransactionDate(null);
        }
        else
        {
            stockTransferHistoryImpl.setTransactionDate(new Date(transactionDate));
        }
        if (performedBy == null)
        {
            stockTransferHistoryImpl.setPerformedBy("");
        }
        else
        {
            stockTransferHistoryImpl.setPerformedBy(performedBy);
        }
        stockTransferHistoryImpl.resetOriginalValues();
        return stockTransferHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        id = objectInput.readLong();
        stockTransferId = objectInput.readLong();
        status = objectInput.readInt();
        transactionDate = objectInput.readLong();
        performedBy = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(id);
        objectOutput.writeLong(stockTransferId);
        objectOutput.writeInt(status);
        objectOutput.writeLong(transactionDate);
        if (performedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedBy);
        }
    }

    public long companyId;
    public long id;
    public long stockTransferId;
    public int status;
    public long transactionDate;
    public String performedBy;
}