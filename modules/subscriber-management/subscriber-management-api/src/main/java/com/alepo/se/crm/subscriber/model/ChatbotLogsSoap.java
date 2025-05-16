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
 * {@link com.alepo.se.crm.subscriber.service.http.ChatbotLogsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ChatbotLogsSoap implements Serializable
{

    public static ChatbotLogsSoap toSoapModel(ChatbotLogs model)
    {
        ChatbotLogsSoap soapModel = new ChatbotLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setChatbotLogIndex(model.getChatbotLogIndex());
        soapModel.setSubscriberId(model.getSubscriberId());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setOperationName(model.getOperationName());
        soapModel.setTimestamp(model.getTimestamp());
        soapModel.setTransactionId(model.getTransactionId());
        soapModel.setStatus(model.getStatus());
        return soapModel;
    }


    public static ChatbotLogsSoap[] toSoapModels(ChatbotLogs[] models)
    {
        ChatbotLogsSoap[] soapModels = new ChatbotLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ChatbotLogsSoap[][] toSoapModels(ChatbotLogs[][] models)
    {
        ChatbotLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ChatbotLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ChatbotLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ChatbotLogsSoap[] toSoapModels(List<ChatbotLogs> models)
    {
        List<ChatbotLogsSoap> soapModels = new ArrayList<ChatbotLogsSoap>(models.size());
        for (ChatbotLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ChatbotLogsSoap[soapModels.size()]);
    }


    public ChatbotLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _chatbotLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setChatbotLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getChatbotLogIndex()
    {
        return _chatbotLogIndex;
    }


    public void setChatbotLogIndex(long chatbotLogIndex)
    {
        _chatbotLogIndex = chatbotLogIndex;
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

    private long _companyId;
    private long _chatbotLogIndex;
    private String _subscriberId;
    private long _subscriberIndex;
    private String _operationName;
    private Date _timestamp;
    private String _transactionId;
    private int _status;
}