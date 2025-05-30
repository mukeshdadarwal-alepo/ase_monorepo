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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.SMDPRequestLogsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SMDPRequestLogsSoap implements Serializable
{

    public static SMDPRequestLogsSoap toSoapModel(SMDPRequestLogs model)
    {
        SMDPRequestLogsSoap soapModel = new SMDPRequestLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSmdpRequestLogIndex(model.getSmdpRequestLogIndex());
        soapModel.setSubscriberId(model.getSubscriberId());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setOperationName(model.getOperationName());
        soapModel.setApiName(model.getApiName());
        soapModel.setTimestamp(model.getTimestamp());
        soapModel.setTransactionId(model.getTransactionId());
        soapModel.setStatus(model.getStatus());
        soapModel.setRequest(model.getRequest());
        soapModel.setResponse(model.getResponse());
        soapModel.setRetryCount(model.getRetryCount());
        return soapModel;
    }


    public static SMDPRequestLogsSoap[] toSoapModels(SMDPRequestLogs[] models)
    {
        SMDPRequestLogsSoap[] soapModels = new SMDPRequestLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SMDPRequestLogsSoap[][] toSoapModels(SMDPRequestLogs[][] models)
    {
        SMDPRequestLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SMDPRequestLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SMDPRequestLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SMDPRequestLogsSoap[] toSoapModels(List<SMDPRequestLogs> models)
    {
        List<SMDPRequestLogsSoap> soapModels = new ArrayList<SMDPRequestLogsSoap>(models.size());
        for (SMDPRequestLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SMDPRequestLogsSoap[soapModels.size()]);
    }


    public SMDPRequestLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _smdpRequestLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSmdpRequestLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSmdpRequestLogIndex()
    {
        return _smdpRequestLogIndex;
    }


    public void setSmdpRequestLogIndex(long smdpRequestLogIndex)
    {
        _smdpRequestLogIndex = smdpRequestLogIndex;
    }


    public String getSubscriberId()
    {
        return _subscriberId;
    }


    public void setSubscriberId(String subscriberId)
    {
        _subscriberId = subscriberId;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getOperationName()
    {
        return _operationName;
    }


    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }


    public String getApiName()
    {
        return _apiName;
    }


    public void setApiName(String apiName)
    {
        _apiName = apiName;
    }


    public Date getTimestamp()
    {
        return _timestamp;
    }


    public void setTimestamp(Date timestamp)
    {
        _timestamp = timestamp;
    }


    public String getTransactionId()
    {
        return _transactionId;
    }


    public void setTransactionId(String transactionId)
    {
        _transactionId = transactionId;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public String getRequest()
    {
        return _request;
    }


    public void setRequest(String request)
    {
        _request = request;
    }


    public String getResponse()
    {
        return _response;
    }


    public void setResponse(String response)
    {
        _response = response;
    }


    public int getRetryCount()
    {
        return _retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        _retryCount = retryCount;
    }

    private long _companyId;
    private long _smdpRequestLogIndex;
    private String _subscriberId;
    private long _subscriberIndex;
    private String _operationName;
    private String _apiName;
    private Date _timestamp;
    private String _transactionId;
    private int _status;
    private String _request;
    private String _response;
    private int _retryCount;
}