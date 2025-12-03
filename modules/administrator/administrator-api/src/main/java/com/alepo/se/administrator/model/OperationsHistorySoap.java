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
public class OperationsHistorySoap implements Serializable
{

    public static OperationsHistorySoap toSoapModel(OperationsHistory model)
    {
        OperationsHistorySoap soapModel = new OperationsHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEventLogIndex(model.getEventLogIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setOperationsEventIndex(model.getOperationsEventIndex());
        soapModel.setSourceIp(model.getSourceIp());
        soapModel.setEventDate(model.getEventDate());
        soapModel.setUpdateSummary(model.getUpdateSummary());
        soapModel.setOperationComment(model.getOperationComment());
        soapModel.setSource(model.getSource());
        soapModel.setOperatorID(model.getOperatorID());
        soapModel.setTransactionID(model.getTransactionID());
        soapModel.setChannelId(model.getChannelId());
        soapModel.setInstanceId(model.getInstanceId());
        return soapModel;
    }


    public static OperationsHistorySoap[] toSoapModels(OperationsHistory[] models)
    {
        OperationsHistorySoap[] soapModels = new OperationsHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static OperationsHistorySoap[][] toSoapModels(OperationsHistory[][] models)
    {
        OperationsHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new OperationsHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new OperationsHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static OperationsHistorySoap[] toSoapModels(List<OperationsHistory> models)
    {
        List<OperationsHistorySoap> soapModels = new ArrayList<OperationsHistorySoap>(models.size());
        for (OperationsHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new OperationsHistorySoap[soapModels.size()]);
    }


    public OperationsHistorySoap()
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


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public long getOperationsEventIndex()
    {
        return _operationsEventIndex;
    }


    public void setOperationsEventIndex(long operationsEventIndex)
    {
        _operationsEventIndex = operationsEventIndex;
    }


    public long getSourceIp()
    {
        return _sourceIp;
    }


    public void setSourceIp(long sourceIp)
    {
        _sourceIp = sourceIp;
    }


    public Date getEventDate()
    {
        return _eventDate;
    }


    public void setEventDate(Date eventDate)
    {
        _eventDate = eventDate;
    }


    public String getUpdateSummary()
    {
        return _updateSummary;
    }


    public void setUpdateSummary(String updateSummary)
    {
        _updateSummary = updateSummary;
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
    private long _userIndex;
    private long _operationsEventIndex;
    private long _sourceIp;
    private Date _eventDate;
    private String _updateSummary;
    private String _operationComment;
    private String _source;
    private String _operatorID;
    private String _transactionID;
    private String _channelId;
    private String _instanceId;
}