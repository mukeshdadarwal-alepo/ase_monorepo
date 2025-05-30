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
package com.alepo.se.crm.pg.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PaymentGatewayParametersSoap implements Serializable
{

    public static PaymentGatewayParametersSoap toSoapModel(PaymentGatewayParameters model)
    {
        PaymentGatewayParametersSoap soapModel = new PaymentGatewayParametersSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setParameterIndex(model.getParameterIndex());
        soapModel.setGatewayIndex(model.getGatewayIndex());
        soapModel.setParameterName(model.getParameterName());
        soapModel.setParameterValue(model.getParameterValue());
        soapModel.setRequestParam(model.isRequestParam());
        return soapModel;
    }


    public static PaymentGatewayParametersSoap[] toSoapModels(PaymentGatewayParameters[] models)
    {
        PaymentGatewayParametersSoap[] soapModels = new PaymentGatewayParametersSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PaymentGatewayParametersSoap[][] toSoapModels(PaymentGatewayParameters[][] models)
    {
        PaymentGatewayParametersSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PaymentGatewayParametersSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PaymentGatewayParametersSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PaymentGatewayParametersSoap[] toSoapModels(List<PaymentGatewayParameters> models)
    {
        List<PaymentGatewayParametersSoap> soapModels = new ArrayList<PaymentGatewayParametersSoap>(models.size());
        for (PaymentGatewayParameters model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PaymentGatewayParametersSoap[soapModels.size()]);
    }


    public PaymentGatewayParametersSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _parameterIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setParameterIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getParameterIndex()
    {
        return _parameterIndex;
    }


    public void setParameterIndex(long parameterIndex)
    {
        _parameterIndex = parameterIndex;
    }


    public long getGatewayIndex()
    {
        return _gatewayIndex;
    }


    public void setGatewayIndex(long gatewayIndex)
    {
        _gatewayIndex = gatewayIndex;
    }


    public String getParameterName()
    {
        return _parameterName;
    }


    public void setParameterName(String parameterName)
    {
        _parameterName = parameterName;
    }


    public String getParameterValue()
    {
        return _parameterValue;
    }


    public void setParameterValue(String parameterValue)
    {
        _parameterValue = parameterValue;
    }


    public boolean getRequestParam()
    {
        return _requestParam;
    }


    public boolean isRequestParam()
    {
        return _requestParam;
    }


    public void setRequestParam(boolean requestParam)
    {
        _requestParam = requestParam;
    }

    private long _companyId;
    private long _parameterIndex;
    private long _gatewayIndex;
    private String _parameterName;
    private String _parameterValue;
    private boolean _requestParam;
}