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
 * {@link com.alepo.se.crm.pc.service.http.ServiceOptionsFeesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceOptionsFeesSoap implements Serializable
{

    public static ServiceOptionsFeesSoap toSoapModel(ServiceOptionsFees model)
    {
        ServiceOptionsFeesSoap soapModel = new ServiceOptionsFeesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceOptionFeeIndex(model.getServiceOptionFeeIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setFeeTypeIndex(model.getFeeTypeIndex());
        soapModel.setFeeType(model.isFeeType());
        soapModel.setFeeAmount(model.getFeeAmount());
        soapModel.setReferenceColumn(model.getReferenceColumn());
        soapModel.setFeeMultiplier(model.getFeeMultiplier());
        soapModel.setFeeCategory(model.getFeeCategory());
        return soapModel;
    }


    public static ServiceOptionsFeesSoap[] toSoapModels(ServiceOptionsFees[] models)
    {
        ServiceOptionsFeesSoap[] soapModels = new ServiceOptionsFeesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceOptionsFeesSoap[][] toSoapModels(ServiceOptionsFees[][] models)
    {
        ServiceOptionsFeesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceOptionsFeesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceOptionsFeesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceOptionsFeesSoap[] toSoapModels(List<ServiceOptionsFees> models)
    {
        List<ServiceOptionsFeesSoap> soapModels = new ArrayList<ServiceOptionsFeesSoap>(models.size());
        for (ServiceOptionsFees model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceOptionsFeesSoap[soapModels.size()]);
    }


    public ServiceOptionsFeesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceOptionFeeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceOptionFeeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceOptionFeeIndex()
    {
        return _serviceOptionFeeIndex;
    }


    public void setServiceOptionFeeIndex(long serviceOptionFeeIndex)
    {
        _serviceOptionFeeIndex = serviceOptionFeeIndex;
    }


    public Long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(Long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public long getFeeTypeIndex()
    {
        return _feeTypeIndex;
    }


    public void setFeeTypeIndex(long feeTypeIndex)
    {
        _feeTypeIndex = feeTypeIndex;
    }


    public boolean getFeeType()
    {
        return _feeType;
    }


    public boolean isFeeType()
    {
        return _feeType;
    }


    public void setFeeType(boolean feeType)
    {
        _feeType = feeType;
    }


    public double getFeeAmount()
    {
        return _feeAmount;
    }


    public void setFeeAmount(double feeAmount)
    {
        _feeAmount = feeAmount;
    }


    public String getReferenceColumn()
    {
        return _referenceColumn;
    }


    public void setReferenceColumn(String referenceColumn)
    {
        _referenceColumn = referenceColumn;
    }


    public double getFeeMultiplier()
    {
        return _feeMultiplier;
    }


    public void setFeeMultiplier(double feeMultiplier)
    {
        _feeMultiplier = feeMultiplier;
    }


    public int getFeeCategory()
    {
        return _feeCategory;
    }


    public void setFeeCategory(int feeCategory)
    {
        _feeCategory = feeCategory;
    }

    private long _companyId;
    private long _serviceOptionFeeIndex;
    private Long _serviceOptionIndex;
    private long _feeTypeIndex;
    private boolean _feeType;
    private double _feeAmount;
    private String _referenceColumn;
    private double _feeMultiplier;
    private int _feeCategory;
}