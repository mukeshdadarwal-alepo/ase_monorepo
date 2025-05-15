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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ServiceOptionContractFeesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceOptionContractFeesSoap implements Serializable
{

    public static ServiceOptionContractFeesSoap toSoapModel(ServiceOptionContractFees model)
    {
        ServiceOptionContractFeesSoap soapModel = new ServiceOptionContractFeesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceOptionContractFeeIndex(model.getServiceOptionContractFeeIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setContractIndex(model.getContractIndex());
        soapModel.setFeeTypeIndex(model.getFeeTypeIndex());
        soapModel.setFeeAmount(model.getFeeAmount());
        return soapModel;
    }


    public static ServiceOptionContractFeesSoap[] toSoapModels(ServiceOptionContractFees[] models)
    {
        ServiceOptionContractFeesSoap[] soapModels = new ServiceOptionContractFeesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceOptionContractFeesSoap[][] toSoapModels(ServiceOptionContractFees[][] models)
    {
        ServiceOptionContractFeesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceOptionContractFeesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceOptionContractFeesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceOptionContractFeesSoap[] toSoapModels(List<ServiceOptionContractFees> models)
    {
        List<ServiceOptionContractFeesSoap> soapModels = new ArrayList<ServiceOptionContractFeesSoap>(models.size());
        for (ServiceOptionContractFees model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceOptionContractFeesSoap[soapModels.size()]);
    }


    public ServiceOptionContractFeesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceOptionContractFeeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceOptionContractFeeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceOptionContractFeeIndex()
    {
        return _serviceOptionContractFeeIndex;
    }


    public void setServiceOptionContractFeeIndex(long serviceOptionContractFeeIndex)
    {
        _serviceOptionContractFeeIndex = serviceOptionContractFeeIndex;
    }


    public long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public long getContractIndex()
    {
        return _contractIndex;
    }


    public void setContractIndex(long contractIndex)
    {
        _contractIndex = contractIndex;
    }


    public long getFeeTypeIndex()
    {
        return _feeTypeIndex;
    }


    public void setFeeTypeIndex(long feeTypeIndex)
    {
        _feeTypeIndex = feeTypeIndex;
    }


    public double getFeeAmount()
    {
        return _feeAmount;
    }


    public void setFeeAmount(double feeAmount)
    {
        _feeAmount = feeAmount;
    }

    private long _companyId;
    private long _serviceOptionContractFeeIndex;
    private long _serviceOptionIndex;
    private long _contractIndex;
    private long _feeTypeIndex;
    private double _feeAmount;
}