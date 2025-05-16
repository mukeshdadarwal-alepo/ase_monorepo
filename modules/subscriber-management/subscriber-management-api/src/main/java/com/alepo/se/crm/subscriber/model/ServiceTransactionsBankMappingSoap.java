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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.ServiceTransactionsBankMappingServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceTransactionsBankMappingSoap implements Serializable
{

    public static ServiceTransactionsBankMappingSoap toSoapModel(ServiceTransactionsBankMapping model)
    {
        ServiceTransactionsBankMappingSoap soapModel = new ServiceTransactionsBankMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceTransactionBankIndex(model.getServiceTransactionBankIndex());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setBankInstanceIndex(model.getBankInstanceIndex());
        return soapModel;
    }


    public static ServiceTransactionsBankMappingSoap[] toSoapModels(ServiceTransactionsBankMapping[] models)
    {
        ServiceTransactionsBankMappingSoap[] soapModels = new ServiceTransactionsBankMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceTransactionsBankMappingSoap[][] toSoapModels(ServiceTransactionsBankMapping[][] models)
    {
        ServiceTransactionsBankMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceTransactionsBankMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceTransactionsBankMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceTransactionsBankMappingSoap[] toSoapModels(List<ServiceTransactionsBankMapping> models)
    {
        List<ServiceTransactionsBankMappingSoap> soapModels = new ArrayList<ServiceTransactionsBankMappingSoap>(models.size());
        for (ServiceTransactionsBankMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceTransactionsBankMappingSoap[soapModels.size()]);
    }


    public ServiceTransactionsBankMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceTransactionBankIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceTransactionBankIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceTransactionBankIndex()
    {
        return _serviceTransactionBankIndex;
    }


    public void setServiceTransactionBankIndex(long serviceTransactionBankIndex)
    {
        _serviceTransactionBankIndex = serviceTransactionBankIndex;
    }


    public Long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public Long getBankInstanceIndex()
    {
        return _bankInstanceIndex;
    }


    public void setBankInstanceIndex(Long bankInstanceIndex)
    {
        _bankInstanceIndex = bankInstanceIndex;
    }

    private long _companyId;
    private long _serviceTransactionBankIndex;
    private Long _serviceTransactionIndex;
    private Long _bankInstanceIndex;
}