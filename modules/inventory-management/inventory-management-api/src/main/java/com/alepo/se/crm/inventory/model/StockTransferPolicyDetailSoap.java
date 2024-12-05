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

import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.StockTransferPolicyDetailServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StockTransferPolicyDetailSoap implements Serializable
{

    public static StockTransferPolicyDetailSoap toSoapModel(StockTransferPolicyDetail model)
    {
        StockTransferPolicyDetailSoap soapModel = new StockTransferPolicyDetailSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPolicyDetailIndex(model.getPolicyDetailIndex());
        soapModel.setPolicyIndex(model.getPolicyIndex());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        soapModel.setDiscountType(model.getDiscountType());
        soapModel.setDiscount(model.getDiscount());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setCost(model.getCost());
        return soapModel;
    }


    public static StockTransferPolicyDetailSoap[] toSoapModels(StockTransferPolicyDetail[] models)
    {
        StockTransferPolicyDetailSoap[] soapModels = new StockTransferPolicyDetailSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static StockTransferPolicyDetailSoap[][] toSoapModels(StockTransferPolicyDetail[][] models)
    {
        StockTransferPolicyDetailSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new StockTransferPolicyDetailSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new StockTransferPolicyDetailSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static StockTransferPolicyDetailSoap[] toSoapModels(List<StockTransferPolicyDetail> models)
    {
        List<StockTransferPolicyDetailSoap> soapModels = new ArrayList<StockTransferPolicyDetailSoap>(models.size());
        for (StockTransferPolicyDetail model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new StockTransferPolicyDetailSoap[soapModels.size()]);
    }


    public StockTransferPolicyDetailSoap()
    {
    }


    public StockTransferPolicyDetailPK getPrimaryKey()
    {
        return new StockTransferPolicyDetailPK(_policyDetailIndex, _inventoryTypeIndex);
    }


    public void setPrimaryKey(StockTransferPolicyDetailPK pk)
    {
        setPolicyDetailIndex(pk.policyDetailIndex);
        setInventoryTypeIndex(pk.inventoryTypeIndex);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPolicyDetailIndex()
    {
        return _policyDetailIndex;
    }


    public void setPolicyDetailIndex(long policyDetailIndex)
    {
        _policyDetailIndex = policyDetailIndex;
    }


    public long getPolicyIndex()
    {
        return _policyIndex;
    }


    public void setPolicyIndex(long policyIndex)
    {
        _policyIndex = policyIndex;
    }


    public long getTaxTypeIndex()
    {
        return _taxTypeIndex;
    }


    public void setTaxTypeIndex(long taxTypeIndex)
    {
        _taxTypeIndex = taxTypeIndex;
    }


    public int getDiscountType()
    {
        return _discountType;
    }


    public void setDiscountType(int discountType)
    {
        _discountType = discountType;
    }


    public double getDiscount()
    {
        return _discount;
    }


    public void setDiscount(double discount)
    {
        _discount = discount;
    }


    public long getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public double getCost()
    {
        return _cost;
    }


    public void setCost(double cost)
    {
        _cost = cost;
    }

    private long _companyId;
    private long _policyDetailIndex;
    private long _policyIndex;
    private long _taxTypeIndex;
    private int _discountType;
    private double _discount;
    private long _inventoryTypeIndex;
    private double _cost;
}