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
 * {@link com.alepo.se.crm.inventory.service.http.StockTransferNoteDetailServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StockTransferNoteDetailSoap implements Serializable
{

    public static StockTransferNoteDetailSoap toSoapModel(StockTransferNoteDetail model)
    {
        StockTransferNoteDetailSoap soapModel = new StockTransferNoteDetailSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setStockTransferNoteDetailIndex(model.getStockTransferNoteDetailIndex());
        soapModel.setNoteIndex(model.getNoteIndex());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setQuantity(model.getQuantity());
        soapModel.setCost(model.getCost());
        soapModel.setTax(model.getTax());
        soapModel.setCalculatedTax(model.getCalculatedTax());
        soapModel.setDiscount(model.getDiscount());
        soapModel.setCalculatedDiscount(model.getCalculatedDiscount());
        soapModel.setTaxExclusiveAmount(model.getTaxExclusiveAmount());
        soapModel.setDiscountType(model.getDiscountType());
        soapModel.setTotal(model.getTotal());
        soapModel.setTotalWaiverAmount(model.getTotalWaiverAmount());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        return soapModel;
    }


    public static StockTransferNoteDetailSoap[] toSoapModels(StockTransferNoteDetail[] models)
    {
        StockTransferNoteDetailSoap[] soapModels = new StockTransferNoteDetailSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static StockTransferNoteDetailSoap[][] toSoapModels(StockTransferNoteDetail[][] models)
    {
        StockTransferNoteDetailSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new StockTransferNoteDetailSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new StockTransferNoteDetailSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static StockTransferNoteDetailSoap[] toSoapModels(List<StockTransferNoteDetail> models)
    {
        List<StockTransferNoteDetailSoap> soapModels = new ArrayList<StockTransferNoteDetailSoap>(models.size());
        for (StockTransferNoteDetail model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new StockTransferNoteDetailSoap[soapModels.size()]);
    }


    public StockTransferNoteDetailSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _stockTransferNoteDetailIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setStockTransferNoteDetailIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getStockTransferNoteDetailIndex()
    {
        return _stockTransferNoteDetailIndex;
    }


    public void setStockTransferNoteDetailIndex(long stockTransferNoteDetailIndex)
    {
        _stockTransferNoteDetailIndex = stockTransferNoteDetailIndex;
    }


    public long getNoteIndex()
    {
        return _noteIndex;
    }


    public void setNoteIndex(long noteIndex)
    {
        _noteIndex = noteIndex;
    }


    public long getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public long getQuantity()
    {
        return _quantity;
    }


    public void setQuantity(long quantity)
    {
        _quantity = quantity;
    }


    public double getCost()
    {
        return _cost;
    }


    public void setCost(double cost)
    {
        _cost = cost;
    }


    public double getTax()
    {
        return _tax;
    }


    public void setTax(double tax)
    {
        _tax = tax;
    }


    public double getCalculatedTax()
    {
        return _calculatedTax;
    }


    public void setCalculatedTax(double calculatedTax)
    {
        _calculatedTax = calculatedTax;
    }


    public double getDiscount()
    {
        return _discount;
    }


    public void setDiscount(double discount)
    {
        _discount = discount;
    }


    public double getCalculatedDiscount()
    {
        return _calculatedDiscount;
    }


    public void setCalculatedDiscount(double calculatedDiscount)
    {
        _calculatedDiscount = calculatedDiscount;
    }


    public double getTaxExclusiveAmount()
    {
        return _taxExclusiveAmount;
    }


    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        _taxExclusiveAmount = taxExclusiveAmount;
    }


    public int getDiscountType()
    {
        return _discountType;
    }


    public void setDiscountType(int discountType)
    {
        _discountType = discountType;
    }


    public double getTotal()
    {
        return _total;
    }


    public void setTotal(double total)
    {
        _total = total;
    }


    public double getTotalWaiverAmount()
    {
        return _totalWaiverAmount;
    }


    public void setTotalWaiverAmount(double totalWaiverAmount)
    {
        _totalWaiverAmount = totalWaiverAmount;
    }


    public long getTaxTypeIndex()
    {
        return _taxTypeIndex;
    }


    public void setTaxTypeIndex(long taxTypeIndex)
    {
        _taxTypeIndex = taxTypeIndex;
    }

    private long _companyId;
    private long _stockTransferNoteDetailIndex;
    private long _noteIndex;
    private long _inventoryTypeIndex;
    private long _quantity;
    private double _cost;
    private double _tax;
    private double _calculatedTax;
    private double _discount;
    private double _calculatedDiscount;
    private double _taxExclusiveAmount;
    private int _discountType;
    private double _total;
    private double _totalWaiverAmount;
    private long _taxTypeIndex;
}