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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.StockTransferItemsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StockTransferItemsSoap implements Serializable
{

    public static StockTransferItemsSoap toSoapModel(StockTransferItems model)
    {
        StockTransferItemsSoap soapModel = new StockTransferItemsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTransferItemIndex(model.getTransferItemIndex());
        soapModel.setItemIndex(model.getItemIndex());
        soapModel.setNoteIndex(model.getNoteIndex());
        return soapModel;
    }


    public static StockTransferItemsSoap[] toSoapModels(StockTransferItems[] models)
    {
        StockTransferItemsSoap[] soapModels = new StockTransferItemsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static StockTransferItemsSoap[][] toSoapModels(StockTransferItems[][] models)
    {
        StockTransferItemsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new StockTransferItemsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new StockTransferItemsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static StockTransferItemsSoap[] toSoapModels(List<StockTransferItems> models)
    {
        List<StockTransferItemsSoap> soapModels = new ArrayList<StockTransferItemsSoap>(models.size());
        for (StockTransferItems model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new StockTransferItemsSoap[soapModels.size()]);
    }


    public StockTransferItemsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _transferItemIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTransferItemIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTransferItemIndex()
    {
        return _transferItemIndex;
    }


    public void setTransferItemIndex(long transferItemIndex)
    {
        _transferItemIndex = transferItemIndex;
    }


    public long getItemIndex()
    {
        return _itemIndex;
    }


    public void setItemIndex(long itemIndex)
    {
        _itemIndex = itemIndex;
    }


    public long getNoteIndex()
    {
        return _noteIndex;
    }


    public void setNoteIndex(long noteIndex)
    {
        _noteIndex = noteIndex;
    }

    private long _companyId;
    private long _transferItemIndex;
    private long _itemIndex;
    private long _noteIndex;
}