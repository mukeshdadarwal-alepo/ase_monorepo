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
package com.alepo.se.administrator.model;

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
public class OperationsErrorHistorySoap implements Serializable
{

    public static OperationsErrorHistorySoap toSoapModel(OperationsErrorHistory model)
    {
        OperationsErrorHistorySoap soapModel = new OperationsErrorHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEventLogIndex(model.getEventLogIndex());
        soapModel.setUserId(model.getUserId());
        soapModel.setOperationsEventIndex(model.getOperationsEventIndex());
        soapModel.setEventDate(model.getEventDate());
        soapModel.setOperationErrorMessage(model.getOperationErrorMessage());
        soapModel.setOperationErrorCode(model.getOperationErrorCode());
        soapModel.setOperationComment(model.getOperationComment());
        soapModel.setSource(model.getSource());
        soapModel.setOperatorID(model.getOperatorID());
        soapModel.setTransactionID(model.getTransactionID());
        soapModel.setChannelId(model.getChannelId());
        soapModel.setInstanceId(model.getInstanceId());
        return soapModel;
    }


    public static OperationsErrorHistorySoap[] toSoapModels(OperationsErrorHistory[] models)
    {
        OperationsErrorHistorySoap[] soapModels = new OperationsErrorHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static OperationsErrorHistorySoap[][] toSoapModels(OperationsErrorHistory[][] models)
    {
        OperationsErrorHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new OperationsErrorHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new OperationsErrorHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static OperationsErrorHistorySoap[] toSoapModels(List<OperationsErrorHistory> models)
    {
        List<OperationsErrorHistorySoap> soapModels = new ArrayList<OperationsErrorHistorySoap>(models.size());
        for (OperationsErrorHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new OperationsErrorHistorySoap[soapModels.size()]);
    }


    public OperationsErrorHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _eventLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setEventLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getEventLogIndex()
    {
        return _eventLogIndex;
    }


    public void setEventLogIndex(long eventLogIndex)
    {
        _eventLogIndex = eventLogIndex;
    }


    public String getUserId()
    {
        return _userId;
    }


    public void setUserId(String userId)
    {
        _userId = userId;
    }


    public long getOperationsEventIndex()
    {
        return _operationsEventIndex;
    }


    public void setOperationsEventIndex(long operationsEventIndex)
    {
        _operationsEventIndex = operationsEventIndex;
    }


    public Date getEventDate()
    {
        return _eventDate;
    }


    public void setEventDate(Date eventDate)
    {
        _eventDate = eventDate;
    }


    public String getOperationErrorMessage()
    {
        return _operationErrorMessage;
    }


    public void setOperationErrorMessage(String operationErrorMessage)
    {
        _operationErrorMessage = operationErrorMessage;
    }


    public String getOperationErrorCode()
    {
        return _operationErrorCode;
    }


    public void setOperationErrorCode(String operationErrorCode)
    {
        _operationErrorCode = operationErrorCode;
    }


    public String getOperationComment()
    {
        return _operationComment;
    }


    public void setOperationComment(String operationComment)
    {
        _operationComment = operationComment;
    }


    public String getSource()
    {
        return _source;
    }


    public void setSource(String source)
    {
        _source = source;
    }


    public String getOperatorID()
    {
        return _operatorID;
    }


    public void setOperatorID(String operatorID)
    {
        _operatorID = operatorID;
    }


    public String getTransactionID()
    {
        return _transactionID;
    }


    public void setTransactionID(String transactionID)
    {
        _transactionID = transactionID;
    }


    public String getChannelId()
    {
        return _channelId;
    }


    public void setChannelId(String channelId)
    {
        _channelId = channelId;
    }


    public String getInstanceId()
    {
        return _instanceId;
    }


    public void setInstanceId(String instanceId)
    {
        _instanceId = instanceId;
    }

    private long _companyId;
    private long _eventLogIndex;
    private String _userId;
    private long _operationsEventIndex;
    private Date _eventDate;
    private String _operationErrorMessage;
    private String _operationErrorCode;
    private String _operationComment;
    private String _source;
    private String _operatorID;
    private String _transactionID;
    private String _channelId;
    private String _instanceId;
}