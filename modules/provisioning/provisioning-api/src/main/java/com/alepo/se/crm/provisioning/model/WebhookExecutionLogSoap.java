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
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class WebhookExecutionLogSoap implements Serializable
{

    public static WebhookExecutionLogSoap toSoapModel(WebhookExecutionLog model)
    {
        WebhookExecutionLogSoap soapModel = new WebhookExecutionLogSoap();
        soapModel.setExecutionLogId(model.getExecutionLogId());
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setWebhookConfigId(model.getWebhookConfigId());
        soapModel.setEventType(model.getEventType());
        soapModel.setModelName(model.getModelName());
        soapModel.setModelId(model.getModelId());
        soapModel.setRequestUrl(model.getRequestUrl());
        soapModel.setRequestMethod(model.getRequestMethod());
        soapModel.setRequestBody(model.getRequestBody());
        soapModel.setResponseCode(model.getResponseCode());
        soapModel.setResponseBody(model.getResponseBody());
        soapModel.setStatus(model.isStatus());
        soapModel.setErrorMessage(model.getErrorMessage());
        soapModel.setUserIndex(model.getUserIndex());
        return soapModel;
    }


    public static WebhookExecutionLogSoap[] toSoapModels(WebhookExecutionLog[] models)
    {
        WebhookExecutionLogSoap[] soapModels = new WebhookExecutionLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static WebhookExecutionLogSoap[][] toSoapModels(WebhookExecutionLog[][] models)
    {
        WebhookExecutionLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new WebhookExecutionLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new WebhookExecutionLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static WebhookExecutionLogSoap[] toSoapModels(List<WebhookExecutionLog> models)
    {
        List<WebhookExecutionLogSoap> soapModels = new ArrayList<WebhookExecutionLogSoap>(models.size());
        for (WebhookExecutionLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new WebhookExecutionLogSoap[soapModels.size()]);
    }


    public WebhookExecutionLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _executionLogId;
    }


    public void setPrimaryKey(long pk)
    {
        setExecutionLogId(pk);
    }


    public long getExecutionLogId()
    {
        return _executionLogId;
    }


    public void setExecutionLogId(long executionLogId)
    {
        _executionLogId = executionLogId;
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public long getWebhookConfigId()
    {
        return _webhookConfigId;
    }


    public void setWebhookConfigId(long webhookConfigId)
    {
        _webhookConfigId = webhookConfigId;
    }


    public String getEventType()
    {
        return _eventType;
    }


    public void setEventType(String eventType)
    {
        _eventType = eventType;
    }


    public String getModelName()
    {
        return _modelName;
    }


    public void setModelName(String modelName)
    {
        _modelName = modelName;
    }


    public String getModelId()
    {
        return _modelId;
    }


    public void setModelId(String modelId)
    {
        _modelId = modelId;
    }


    public String getRequestUrl()
    {
        return _requestUrl;
    }


    public void setRequestUrl(String requestUrl)
    {
        _requestUrl = requestUrl;
    }


    public String getRequestMethod()
    {
        return _requestMethod;
    }


    public void setRequestMethod(String requestMethod)
    {
        _requestMethod = requestMethod;
    }


    public String getRequestBody()
    {
        return _requestBody;
    }


    public void setRequestBody(String requestBody)
    {
        _requestBody = requestBody;
    }


    public int getResponseCode()
    {
        return _responseCode;
    }


    public void setResponseCode(int responseCode)
    {
        _responseCode = responseCode;
    }


    public String getResponseBody()
    {
        return _responseBody;
    }


    public void setResponseBody(String responseBody)
    {
        _responseBody = responseBody;
    }


    public boolean getStatus()
    {
        return _status;
    }


    public boolean isStatus()
    {
        return _status;
    }


    public void setStatus(boolean status)
    {
        _status = status;
    }


    public String getErrorMessage()
    {
        return _errorMessage;
    }


    public void setErrorMessage(String errorMessage)
    {
        _errorMessage = errorMessage;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }

    private long _executionLogId;
    private long _companyId;
    private Date _createDate;
    private long _webhookConfigId;
    private String _eventType;
    private String _modelName;
    private String _modelId;
    private String _requestUrl;
    private String _requestMethod;
    private String _requestBody;
    private int _responseCode;
    private String _responseBody;
    private boolean _status;
    private String _errorMessage;
    private long _userIndex;
}