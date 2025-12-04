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
 * {@link com.alepo.se.crm.inventory.service.http.SalesOrderDetailServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SalesOrderDetailSoap implements Serializable
{

    public static SalesOrderDetailSoap toSoapModel(SalesOrderDetail model)
    {
        SalesOrderDetailSoap soapModel = new SalesOrderDetailSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSalesOrderDetailIndex(model.getSalesOrderDetailIndex());
        soapModel.setSalesOrderIndex(model.getSalesOrderIndex());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setDeviceType(model.getDeviceType());
        soapModel.setQuantity(model.getQuantity());
        soapModel.setCost(model.getCost());
        soapModel.setTaxPercent(model.getTaxPercent());
        soapModel.setDiscountPercent(model.getDiscountPercent());
        soapModel.setSerialNumber(model.getSerialNumber());
        soapModel.setDiscountFlat(model.getDiscountFlat());
        soapModel.setTaxExclusiveAmount(model.getTaxExclusiveAmount());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        return soapModel;
    }


    public static SalesOrderDetailSoap[] toSoapModels(SalesOrderDetail[] models)
    {
        SalesOrderDetailSoap[] soapModels = new SalesOrderDetailSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SalesOrderDetailSoap[][] toSoapModels(SalesOrderDetail[][] models)
    {
        SalesOrderDetailSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SalesOrderDetailSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SalesOrderDetailSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SalesOrderDetailSoap[] toSoapModels(List<SalesOrderDetail> models)
    {
        List<SalesOrderDetailSoap> soapModels = new ArrayList<SalesOrderDetailSoap>(models.size());
        for (SalesOrderDetail model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SalesOrderDetailSoap[soapModels.size()]);
    }


    public SalesOrderDetailSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _salesOrderDetailIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSalesOrderDetailIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSalesOrderDetailIndex()
    {
        return _salesOrderDetailIndex;
    }


    public void setSalesOrderDetailIndex(long salesOrderDetailIndex)
    {
        _salesOrderDetailIndex = salesOrderDetailIndex;
    }


    public long getSalesOrderIndex()
    {
        return _salesOrderIndex;
    }


    public void setSalesOrderIndex(long salesOrderIndex)
    {
        _salesOrderIndex = salesOrderIndex;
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


    public double getTaxPercent()
    {
        return _taxPercent;
    }


    public void setTaxPercent(double taxPercent)
    {
        _taxPercent = taxPercent;
    }


    public double getDiscountPercent()
    {
        return _discountPercent;
    }


    public void setDiscountPercent(double discountPercent)
    {
        _discountPercent = discountPercent;
    }


    public String getSerialNumber()
    {
        return _serialNumber;
    }


    public void setSerialNumber(String serialNumber)
    {
        _serialNumber = serialNumber;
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
    private long _salesOrderDetailIndex;
    private long _salesOrderIndex;
    private long _inventoryTypeIndex;
    private String _deviceType;
    private long _quantity;
    private double _cost;
    private double _taxPercent;
    private double _discountPercent;
    private String _serialNumber;
    private double _discountFlat;
    private double _taxExclusiveAmount;
    private long _taxTypeIndex;
}