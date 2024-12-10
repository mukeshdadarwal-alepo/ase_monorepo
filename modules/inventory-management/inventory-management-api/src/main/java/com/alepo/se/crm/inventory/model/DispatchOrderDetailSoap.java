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
 * {@link com.alepo.se.crm.inventory.service.http.DispatchOrderDetailServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DispatchOrderDetailSoap implements Serializable
{

    public static DispatchOrderDetailSoap toSoapModel(DispatchOrderDetail model)
    {
        DispatchOrderDetailSoap soapModel = new DispatchOrderDetailSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setDispatchOrderDetailIndex(model.getDispatchOrderDetailIndex());
        soapModel.setDispatchOrderIndex(model.getDispatchOrderIndex());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setDeviceType(model.getDeviceType());
        soapModel.setQuantity(model.getQuantity());
        soapModel.setCost(model.getCost());
        soapModel.setSerialNumber(model.getSerialNumber());
        soapModel.setTaxPercent(model.getTaxPercent());
        soapModel.setTaxTotal(model.getTaxTotal());
        soapModel.setDiscountPercent(model.getDiscountPercent());
        soapModel.setDiscountTotal(model.getDiscountTotal());
        soapModel.setItemTotal(model.getItemTotal());
        soapModel.setIsReturned(model.isIsReturned());
        soapModel.setDiscountFlat(model.getDiscountFlat());
        soapModel.setTaxExclusiveAmount(model.getTaxExclusiveAmount());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        return soapModel;
    }


    public static DispatchOrderDetailSoap[] toSoapModels(DispatchOrderDetail[] models)
    {
        DispatchOrderDetailSoap[] soapModels = new DispatchOrderDetailSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static DispatchOrderDetailSoap[][] toSoapModels(DispatchOrderDetail[][] models)
    {
        DispatchOrderDetailSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new DispatchOrderDetailSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new DispatchOrderDetailSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static DispatchOrderDetailSoap[] toSoapModels(List<DispatchOrderDetail> models)
    {
        List<DispatchOrderDetailSoap> soapModels = new ArrayList<DispatchOrderDetailSoap>(models.size());
        for (DispatchOrderDetail model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new DispatchOrderDetailSoap[soapModels.size()]);
    }


    public DispatchOrderDetailSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _dispatchOrderDetailIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setDispatchOrderDetailIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getDispatchOrderDetailIndex()
    {
        return _dispatchOrderDetailIndex;
    }


    public void setDispatchOrderDetailIndex(long dispatchOrderDetailIndex)
    {
        _dispatchOrderDetailIndex = dispatchOrderDetailIndex;
    }


    public long getDispatchOrderIndex()
    {
        return _dispatchOrderIndex;
    }


    public void setDispatchOrderIndex(long dispatchOrderIndex)
    {
        _dispatchOrderIndex = dispatchOrderIndex;
    }


    public long getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public String getDeviceType()
    {
        return _deviceType;
    }


    public void setDeviceType(String deviceType)
    {
        _deviceType = deviceType;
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


    public String getSerialNumber()
    {
        return _serialNumber;
    }


    public void setSerialNumber(String serialNumber)
    {
        _serialNumber = serialNumber;
    }


    public double getTaxPercent()
    {
        return _taxPercent;
    }


    public void setTaxPercent(double taxPercent)
    {
        _taxPercent = taxPercent;
    }


    public double getTaxTotal()
    {
        return _taxTotal;
    }


    public void setTaxTotal(double taxTotal)
    {
        _taxTotal = taxTotal;
    }


    public double getDiscountPercent()
    {
        return _discountPercent;
    }


    public void setDiscountPercent(double discountPercent)
    {
        _discountPercent = discountPercent;
    }


    public double getDiscountTotal()
    {
        return _discountTotal;
    }


    public void setDiscountTotal(double discountTotal)
    {
        _discountTotal = discountTotal;
    }


    public double getItemTotal()
    {
        return _itemTotal;
    }


    public void setItemTotal(double itemTotal)
    {
        _itemTotal = itemTotal;
    }


    public boolean getIsReturned()
    {
        return _isReturned;
    }


    public boolean isIsReturned()
    {
        return _isReturned;
    }


    public void setIsReturned(boolean isReturned)
    {
        _isReturned = isReturned;
    }


    public double getDiscountFlat()
    {
        return _discountFlat;
    }


    public void setDiscountFlat(double discountFlat)
    {
        _discountFlat = discountFlat;
    }


    public double getTaxExclusiveAmount()
    {
        return _taxExclusiveAmount;
    }


    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        _taxExclusiveAmount = taxExclusiveAmount;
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
    private long _dispatchOrderDetailIndex;
    private long _dispatchOrderIndex;
    private long _inventoryTypeIndex;
    private String _deviceType;
    private long _quantity;
    private double _cost;
    private String _serialNumber;
    private double _taxPercent;
    private double _taxTotal;
    private double _discountPercent;
    private double _discountTotal;
    private double _itemTotal;
    private boolean _isReturned;
    private double _discountFlat;
    private double _taxExclusiveAmount;
    private long _taxTypeIndex;
}