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
package com.alepo.se.crm.inventory.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.StockTransferHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StockTransferHistorySoap implements Serializable
{

    public static StockTransferHistorySoap toSoapModel(StockTransferHistory model)
    {
        StockTransferHistorySoap soapModel = new StockTransferHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setId(model.getId());
        soapModel.setStockTransferId(model.getStockTransferId());
        soapModel.setStatus(model.getStatus());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setPerformedBy(model.getPerformedBy());
        return soapModel;
    }


    public static StockTransferHistorySoap[] toSoapModels(StockTransferHistory[] models)
    {
        StockTransferHistorySoap[] soapModels = new StockTransferHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static StockTransferHistorySoap[][] toSoapModels(StockTransferHistory[][] models)
    {
        StockTransferHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new StockTransferHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new StockTransferHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static StockTransferHistorySoap[] toSoapModels(List<StockTransferHistory> models)
    {
        List<StockTransferHistorySoap> soapModels = new ArrayList<StockTransferHistorySoap>(models.size());
        for (StockTransferHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new StockTransferHistorySoap[soapModels.size()]);
    }


    public StockTransferHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _id;
    }


    public void setPrimaryKey(long pk)
    {
        setId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getId()
    {
        return _id;
    }


    public void setId(long id)
    {
        _id = id;
    }


    public long getStockTransferId()
    {
        return _stockTransferId;
    }


    public void setStockTransferId(long stockTransferId)
    {
        _stockTransferId = stockTransferId;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public String getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(String performedBy)
    {
        _performedBy = performedBy;
    }

    private long _companyId;
    private long _id;
    private long _stockTransferId;
    private int _status;
    private Date _transactionDate;
    private String _performedBy;
}