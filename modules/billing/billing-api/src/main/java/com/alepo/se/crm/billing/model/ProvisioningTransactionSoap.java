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
package com.alepo.se.crm.billing.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.billing.service.http.ProvisioningTransactionServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProvisioningTransactionSoap implements Serializable
{

    public static ProvisioningTransactionSoap toSoapModel(ProvisioningTransaction model)
    {
        ProvisioningTransactionSoap soapModel = new ProvisioningTransactionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProvisioningTransactionIndex(model.getProvisioningTransactionIndex());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setBillIndex(model.getBillIndex());
        soapModel.setOperationName(model.getOperationName());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setServiceOptionName(model.getServiceOptionName());
        soapModel.setServiceIndex(model.getServiceIndex());
        return soapModel;
    }


    public static ProvisioningTransactionSoap[] toSoapModels(ProvisioningTransaction[] models)
    {
        ProvisioningTransactionSoap[] soapModels = new ProvisioningTransactionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningTransactionSoap[][] toSoapModels(ProvisioningTransaction[][] models)
    {
        ProvisioningTransactionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProvisioningTransactionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProvisioningTransactionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningTransactionSoap[] toSoapModels(List<ProvisioningTransaction> models)
    {
        List<ProvisioningTransactionSoap> soapModels = new ArrayList<ProvisioningTransactionSoap>(models.size());
        for (ProvisioningTransaction model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProvisioningTransactionSoap[soapModels.size()]);
    }


    public ProvisioningTransactionSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _provisioningTransactionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setProvisioningTransactionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProvisioningTransactionIndex()
    {
        return _provisioningTransactionIndex;
    }


    public void setProvisioningTransactionIndex(long provisioningTransactionIndex)
    {
        _provisioningTransactionIndex = provisioningTransactionIndex;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public long getBillIndex()
    {
        return _billIndex;
    }


    public void setBillIndex(long billIndex)
    {
        _billIndex = billIndex;
    }


    public String getOperationName()
    {
        return _operationName;
    }


    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }


    public Long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public Long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public Long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(Long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public String getServiceOptionName()
    {
        return _serviceOptionName;
    }


    public void setServiceOptionName(String serviceOptionName)
    {
        _serviceOptionName = serviceOptionName;
    }


    public String getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(String serviceIndex)
    {
        _serviceIndex = serviceIndex;
    }

    private long _companyId;
    private long _provisioningTransactionIndex;
    private Date _createDate;
    private long _billIndex;
    private String _operationName;
    private Long _serviceTransactionIndex;
    private Long _subscriberIndex;
    private Long _serviceOptionIndex;
    private String _serviceOptionName;
    private String _serviceIndex;
}