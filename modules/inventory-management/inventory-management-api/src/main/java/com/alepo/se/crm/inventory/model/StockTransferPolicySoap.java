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
 * {@link com.alepo.se.crm.inventory.service.http.StockTransferPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StockTransferPolicySoap implements Serializable
{

    public static StockTransferPolicySoap toSoapModel(StockTransferPolicy model)
    {
        StockTransferPolicySoap soapModel = new StockTransferPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPolicyIndex(model.getPolicyIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setDescription(model.getDescription());
        soapModel.setTags(model.getTags());
        soapModel.setStockTransferPolicyName(model.getStockTransferPolicyName());
        soapModel.setAllowOutsideHierarchy(model.isAllowOutsideHierarchy());
        soapModel.setAllowExternalToInternalTransfers(model.isAllowExternalToInternalTransfers());
        soapModel.setAllowTransfersUpwardsInHierarchy(model.isAllowTransfersUpwardsInHierarchy());
        return soapModel;
    }


    public static StockTransferPolicySoap[] toSoapModels(StockTransferPolicy[] models)
    {
        StockTransferPolicySoap[] soapModels = new StockTransferPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static StockTransferPolicySoap[][] toSoapModels(StockTransferPolicy[][] models)
    {
        StockTransferPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new StockTransferPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new StockTransferPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static StockTransferPolicySoap[] toSoapModels(List<StockTransferPolicy> models)
    {
        List<StockTransferPolicySoap> soapModels = new ArrayList<StockTransferPolicySoap>(models.size());
        for (StockTransferPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new StockTransferPolicySoap[soapModels.size()]);
    }


    public StockTransferPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _policyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPolicyIndex()
    {
        return _policyIndex;
    }


    public void setPolicyIndex(long policyIndex)
    {
        _policyIndex = policyIndex;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public String getTags()
    {
        return _tags;
    }


    public void setTags(String tags)
    {
        _tags = tags;
    }


    public String getStockTransferPolicyName()
    {
        return _stockTransferPolicyName;
    }


    public void setStockTransferPolicyName(String stockTransferPolicyName)
    {
        _stockTransferPolicyName = stockTransferPolicyName;
    }


    public boolean getAllowOutsideHierarchy()
    {
        return _allowOutsideHierarchy;
    }


    public boolean isAllowOutsideHierarchy()
    {
        return _allowOutsideHierarchy;
    }


    public void setAllowOutsideHierarchy(boolean allowOutsideHierarchy)
    {
        _allowOutsideHierarchy = allowOutsideHierarchy;
    }


    public boolean getAllowExternalToInternalTransfers()
    {
        return _allowExternalToInternalTransfers;
    }


    public boolean isAllowExternalToInternalTransfers()
    {
        return _allowExternalToInternalTransfers;
    }


    public void setAllowExternalToInternalTransfers(boolean allowExternalToInternalTransfers)
    {
        _allowExternalToInternalTransfers = allowExternalToInternalTransfers;
    }


    public boolean getAllowTransfersUpwardsInHierarchy()
    {
        return _allowTransfersUpwardsInHierarchy;
    }


    public boolean isAllowTransfersUpwardsInHierarchy()
    {
        return _allowTransfersUpwardsInHierarchy;
    }


    public void setAllowTransfersUpwardsInHierarchy(boolean allowTransfersUpwardsInHierarchy)
    {
        _allowTransfersUpwardsInHierarchy = allowTransfersUpwardsInHierarchy;
    }

    private long _companyId;
    private long _policyIndex;
    private long _affiliateIndex;
    private String _description;
    private String _tags;
    private String _stockTransferPolicyName;
    private boolean _allowOutsideHierarchy;
    private boolean _allowExternalToInternalTransfers;
    private boolean _allowTransfersUpwardsInHierarchy;
}