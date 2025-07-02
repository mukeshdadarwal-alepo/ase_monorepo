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
package com.alepo.se.crm.provisioning.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.provisioning.service.http.ExternalTransactionLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ExternalTransactionLogSoap implements Serializable
{

    public static ExternalTransactionLogSoap toSoapModel(ExternalTransactionLog model)
    {
        ExternalTransactionLogSoap soapModel = new ExternalTransactionLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTransactionLogIndex(model.getTransactionLogIndex());
        soapModel.setTransactionTime(model.getTransactionTime());
        soapModel.setUserId(model.getUserId());
        soapModel.setTransactionType(model.getTransactionType());
        soapModel.setTransactionData(model.getTransactionData());
        soapModel.setExternalSystem(model.getExternalSystem());
        soapModel.setTransactionResult(model.getTransactionResult());
        soapModel.setResponseCode(model.getResponseCode());
        soapModel.setRequestType(model.getRequestType());
        return soapModel;
    }


    public static ExternalTransactionLogSoap[] toSoapModels(ExternalTransactionLog[] models)
    {
        ExternalTransactionLogSoap[] soapModels = new ExternalTransactionLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ExternalTransactionLogSoap[][] toSoapModels(ExternalTransactionLog[][] models)
    {
        ExternalTransactionLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ExternalTransactionLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ExternalTransactionLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ExternalTransactionLogSoap[] toSoapModels(List<ExternalTransactionLog> models)
    {
        List<ExternalTransactionLogSoap> soapModels = new ArrayList<ExternalTransactionLogSoap>(models.size());
        for (ExternalTransactionLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ExternalTransactionLogSoap[soapModels.size()]);
    }


    public ExternalTransactionLogSoap()
    {
    }


    public int getPrimaryKey()
    {
        return _transactionLogIndex;
    }


    public void setPrimaryKey(int pk)
    {
        setTransactionLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public int getTransactionLogIndex()
    {
        return _transactionLogIndex;
    }


    public void setTransactionLogIndex(int transactionLogIndex)
    {
        _transactionLogIndex = transactionLogIndex;
    }


    public Date getTransactionTime()
    {
        return _transactionTime;
    }


    public void setTransactionTime(Date transactionTime)
    {
        _transactionTime = transactionTime;
    }


    public String getUserId()
    {
        return _userId;
    }


    public void setUserId(String userId)
    {
        _userId = userId;
    }


    public int getTransactionType()
    {
        return _transactionType;
    }


    public void setTransactionType(int transactionType)
    {
        _transactionType = transactionType;
    }


    public String getTransactionData()
    {
        return _transactionData;
    }


    public void setTransactionData(String transactionData)
    {
        _transactionData = transactionData;
    }


    public int getExternalSystem()
    {
        return _externalSystem;
    }


    public void setExternalSystem(int externalSystem)
    {
        _externalSystem = externalSystem;
    }


    public int getTransactionResult()
    {
        return _transactionResult;
    }


    public void setTransactionResult(int transactionResult)
    {
        _transactionResult = transactionResult;
    }


    public int getResponseCode()
    {
        return _responseCode;
    }


    public void setResponseCode(int responseCode)
    {
        _responseCode = responseCode;
    }


    public int getRequestType()
    {
        return _requestType;
    }


    public void setRequestType(int requestType)
    {
        _requestType = requestType;
    }

    private long _companyId;
    private int _transactionLogIndex;
    private Date _transactionTime;
    private String _userId;
    private int _transactionType;
    private String _transactionData;
    private int _externalSystem;
    private int _transactionResult;
    private int _responseCode;
    private int _requestType;
}