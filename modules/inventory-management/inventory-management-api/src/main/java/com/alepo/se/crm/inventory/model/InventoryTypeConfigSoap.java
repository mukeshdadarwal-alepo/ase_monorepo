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
 * {@link com.alepo.se.crm.inventory.service.http.InventoryTypeConfigServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class InventoryTypeConfigSoap implements Serializable
{

    public static InventoryTypeConfigSoap toSoapModel(InventoryTypeConfig model)
    {
        InventoryTypeConfigSoap soapModel = new InventoryTypeConfigSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setConfigIndex(model.getConfigIndex());
        soapModel.setInventorySalesConfigName(model.getInventorySalesConfigName());
        soapModel.setDescription(model.getDescription());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setDiscountPolicyIndex(model.getDiscountPolicyIndex());
        soapModel.setGlobalTaxPolicyIndex(model.getGlobalTaxPolicyIndex());
        soapModel.setStateTaxPolicyIndex(model.getStateTaxPolicyIndex());
        return soapModel;
    }


    public static InventoryTypeConfigSoap[] toSoapModels(InventoryTypeConfig[] models)
    {
        InventoryTypeConfigSoap[] soapModels = new InventoryTypeConfigSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static InventoryTypeConfigSoap[][] toSoapModels(InventoryTypeConfig[][] models)
    {
        InventoryTypeConfigSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new InventoryTypeConfigSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new InventoryTypeConfigSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static InventoryTypeConfigSoap[] toSoapModels(List<InventoryTypeConfig> models)
    {
        List<InventoryTypeConfigSoap> soapModels = new ArrayList<InventoryTypeConfigSoap>(models.size());
        for (InventoryTypeConfig model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new InventoryTypeConfigSoap[soapModels.size()]);
    }


    public InventoryTypeConfigSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _configIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setConfigIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getConfigIndex()
    {
        return _configIndex;
    }


    public void setConfigIndex(long configIndex)
    {
        _configIndex = configIndex;
    }


    public String getInventorySalesConfigName()
    {
        return _inventorySalesConfigName;
    }


    public void setInventorySalesConfigName(String inventorySalesConfigName)
    {
        _inventorySalesConfigName = inventorySalesConfigName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public long getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public long getDiscountPolicyIndex()
    {
        return _discountPolicyIndex;
    }


    public void setDiscountPolicyIndex(long discountPolicyIndex)
    {
        _discountPolicyIndex = discountPolicyIndex;
    }


    public long getGlobalTaxPolicyIndex()
    {
        return _globalTaxPolicyIndex;
    }


    public void setGlobalTaxPolicyIndex(long globalTaxPolicyIndex)
    {
        _globalTaxPolicyIndex = globalTaxPolicyIndex;
    }


    public String getStateTaxPolicyIndex()
    {
        return _stateTaxPolicyIndex;
    }


    public void setStateTaxPolicyIndex(String stateTaxPolicyIndex)
    {
        _stateTaxPolicyIndex = stateTaxPolicyIndex;
    }

    private long _companyId;
    private long _configIndex;
    private String _inventorySalesConfigName;
    private String _description;
    private long _inventoryTypeIndex;
    private long _discountPolicyIndex;
    private long _globalTaxPolicyIndex;
    private String _stateTaxPolicyIndex;
}