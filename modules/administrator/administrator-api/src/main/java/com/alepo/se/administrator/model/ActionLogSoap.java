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
public class ActionLogSoap implements Serializable
{

    public static ActionLogSoap toSoapModel(ActionLog model)
    {
        ActionLogSoap soapModel = new ActionLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setActionLogIndex(model.getActionLogIndex());
        soapModel.setActionTime(model.getActionTime());
        soapModel.setUserId(model.getUserId());
        soapModel.setOperation(model.getOperation());
        soapModel.setTableName(model.getTableName());
        soapModel.setRecordId(model.getRecordId());
        soapModel.setIPAddress(model.getIPAddress());
        soapModel.setComments(model.getComments());
        soapModel.setActionLogData(model.getActionLogData());
        soapModel.setReason(model.getReason());
        soapModel.setSourceIp(model.getSourceIp());
        return soapModel;
    }


    public static ActionLogSoap[] toSoapModels(ActionLog[] models)
    {
        ActionLogSoap[] soapModels = new ActionLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ActionLogSoap[][] toSoapModels(ActionLog[][] models)
    {
        ActionLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ActionLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ActionLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ActionLogSoap[] toSoapModels(List<ActionLog> models)
    {
        List<ActionLogSoap> soapModels = new ArrayList<ActionLogSoap>(models.size());
        for (ActionLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ActionLogSoap[soapModels.size()]);
    }


    public ActionLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _actionLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setActionLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getActionLogIndex()
    {
        return _actionLogIndex;
    }


    public void setActionLogIndex(long actionLogIndex)
    {
        _actionLogIndex = actionLogIndex;
    }


    public Date getActionTime()
    {
        return _actionTime;
    }


    public void setActionTime(Date actionTime)
    {
        _actionTime = actionTime;
    }


    public String getUserId()
    {
        return _userId;
    }


    public void setUserId(String userId)
    {
        _userId = userId;
    }


    public int getOperation()
    {
        return _operation;
    }


    public void setOperation(int operation)
    {
        _operation = operation;
    }


    public String getTableName()
    {
        return _tableName;
    }


    public void setTableName(String tableName)
    {
        _tableName = tableName;
    }


    public String getRecordId()
    {
        return _recordId;
    }


    public void setRecordId(String recordId)
    {
        _recordId = recordId;
    }


    public long getIPAddress()
    {
        return _IPAddress;
    }


    public void setIPAddress(long IPAddress)
    {
        _IPAddress = IPAddress;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public String getActionLogData()
    {
        return _actionLogData;
    }


    public void setActionLogData(String actionLogData)
    {
        _actionLogData = actionLogData;
    }


    public String getReason()
    {
        return _reason;
    }


    public void setReason(String reason)
    {
        _reason = reason;
    }


    public String getSourceIp()
    {
        return _sourceIp;
    }


    public void setSourceIp(String sourceIp)
    {
        _sourceIp = sourceIp;
    }

    private long _companyId;
    private long _actionLogIndex;
    private Date _actionTime;
    private String _userId;
    private int _operation;
    private String _tableName;
    private String _recordId;
    private long _IPAddress;
    private String _comments;
    private String _actionLogData;
    private String _reason;
    private String _sourceIp;
}