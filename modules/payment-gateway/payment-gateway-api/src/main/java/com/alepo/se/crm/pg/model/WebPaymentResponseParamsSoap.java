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
public class WebPaymentResponseParamsSoap implements Serializable
{

    public static WebPaymentResponseParamsSoap toSoapModel(WebPaymentResponseParams model)
    {
        WebPaymentResponseParamsSoap soapModel = new WebPaymentResponseParamsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPaymentLogIndex(model.getPaymentLogIndex());
        soapModel.setParameterIndex(model.getParameterIndex());
        soapModel.setParameterName(model.getParameterName());
        soapModel.setParameterValue(model.getParameterValue());
        return soapModel;
    }


    public static WebPaymentResponseParamsSoap[] toSoapModels(WebPaymentResponseParams[] models)
    {
        WebPaymentResponseParamsSoap[] soapModels = new WebPaymentResponseParamsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static WebPaymentResponseParamsSoap[][] toSoapModels(WebPaymentResponseParams[][] models)
    {
        WebPaymentResponseParamsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new WebPaymentResponseParamsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new WebPaymentResponseParamsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static WebPaymentResponseParamsSoap[] toSoapModels(List<WebPaymentResponseParams> models)
    {
        List<WebPaymentResponseParamsSoap> soapModels = new ArrayList<WebPaymentResponseParamsSoap>(models.size());
        for (WebPaymentResponseParams model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new WebPaymentResponseParamsSoap[soapModels.size()]);
    }


    public WebPaymentResponseParamsSoap()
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


    public long getPaymentLogIndex()
    {
        return _paymentLogIndex;
    }


    public void setPaymentLogIndex(long paymentLogIndex)
    {
        _paymentLogIndex = paymentLogIndex;
    }


    public long getParameterIndex()
    {
        return _parameterIndex;
    }


    public void setParameterIndex(long parameterIndex)
    {
        _parameterIndex = parameterIndex;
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

    private long _companyId;
    private long _paymentLogIndex;
    private long _parameterIndex;
    private String _parameterName;
    private String _parameterValue;
}