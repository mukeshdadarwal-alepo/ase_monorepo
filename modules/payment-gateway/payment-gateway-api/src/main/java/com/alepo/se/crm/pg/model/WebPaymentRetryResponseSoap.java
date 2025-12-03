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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class WebPaymentRetryResponseSoap implements Serializable
{

    public static WebPaymentRetryResponseSoap toSoapModel(WebPaymentRetryResponse model)
    {
        WebPaymentRetryResponseSoap soapModel = new WebPaymentRetryResponseSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setResponseLogIndex(model.getResponseLogIndex());
        soapModel.setPaymentLogIndex(model.getPaymentLogIndex());
        soapModel.setResponseString(model.getResponseString());
        soapModel.setProcessingDate(model.getProcessingDate());
        return soapModel;
    }


    public static WebPaymentRetryResponseSoap[] toSoapModels(WebPaymentRetryResponse[] models)
    {
        WebPaymentRetryResponseSoap[] soapModels = new WebPaymentRetryResponseSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static WebPaymentRetryResponseSoap[][] toSoapModels(WebPaymentRetryResponse[][] models)
    {
        WebPaymentRetryResponseSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new WebPaymentRetryResponseSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new WebPaymentRetryResponseSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static WebPaymentRetryResponseSoap[] toSoapModels(List<WebPaymentRetryResponse> models)
    {
        List<WebPaymentRetryResponseSoap> soapModels = new ArrayList<WebPaymentRetryResponseSoap>(models.size());
        for (WebPaymentRetryResponse model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new WebPaymentRetryResponseSoap[soapModels.size()]);
    }


    public WebPaymentRetryResponseSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _responseLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setResponseLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getResponseLogIndex()
    {
        return _responseLogIndex;
    }


    public void setResponseLogIndex(long responseLogIndex)
    {
        _responseLogIndex = responseLogIndex;
    }


    public long getPaymentLogIndex()
    {
        return _paymentLogIndex;
    }


    public void setPaymentLogIndex(long paymentLogIndex)
    {
        _paymentLogIndex = paymentLogIndex;
    }


    public String getResponseString()
    {
        return _responseString;
    }


    public void setResponseString(String responseString)
    {
        _responseString = responseString;
    }


    public Date getProcessingDate()
    {
        return _processingDate;
    }


    public void setProcessingDate(Date processingDate)
    {
        _processingDate = processingDate;
    }

    private long _companyId;
    private long _responseLogIndex;
    private long _paymentLogIndex;
    private String _responseString;
    private Date _processingDate;
}