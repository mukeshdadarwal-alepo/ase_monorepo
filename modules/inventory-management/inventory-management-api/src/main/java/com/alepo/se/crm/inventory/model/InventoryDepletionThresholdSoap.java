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
 * {@link com.alepo.se.crm.inventory.service.http.InventoryDepletionThresholdServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class InventoryDepletionThresholdSoap implements Serializable
{

    public static InventoryDepletionThresholdSoap toSoapModel(InventoryDepletionThreshold model)
    {
        InventoryDepletionThresholdSoap soapModel = new InventoryDepletionThresholdSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setThresholdIndex(model.getThresholdIndex());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setDepletionAlertThreshold(model.getDepletionAlertThreshold());
        return soapModel;
    }


    public static InventoryDepletionThresholdSoap[] toSoapModels(InventoryDepletionThreshold[] models)
    {
        InventoryDepletionThresholdSoap[] soapModels = new InventoryDepletionThresholdSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static InventoryDepletionThresholdSoap[][] toSoapModels(InventoryDepletionThreshold[][] models)
    {
        InventoryDepletionThresholdSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new InventoryDepletionThresholdSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new InventoryDepletionThresholdSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static InventoryDepletionThresholdSoap[] toSoapModels(List<InventoryDepletionThreshold> models)
    {
        List<InventoryDepletionThresholdSoap> soapModels = new ArrayList<InventoryDepletionThresholdSoap>(models.size());
        for (InventoryDepletionThreshold model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new InventoryDepletionThresholdSoap[soapModels.size()]);
    }


    public InventoryDepletionThresholdSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _thresholdIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setThresholdIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getThresholdIndex()
    {
        return _thresholdIndex;
    }


    public void setThresholdIndex(long thresholdIndex)
    {
        _thresholdIndex = thresholdIndex;
    }


    public long getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public long getDepletionAlertThreshold()
    {
        return _depletionAlertThreshold;
    }


    public void setDepletionAlertThreshold(long depletionAlertThreshold)
    {
        _depletionAlertThreshold = depletionAlertThreshold;
    }

    private long _companyId;
    private long _thresholdIndex;
    private long _inventoryTypeIndex;
    private long _affiliateIndex;
    private long _depletionAlertThreshold;
}