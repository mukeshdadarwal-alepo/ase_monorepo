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
public class WebhookConfigSoap implements Serializable
{

    public static WebhookConfigSoap toSoapModel(WebhookConfig model)
    {
        WebhookConfigSoap soapModel = new WebhookConfigSoap();
        soapModel.setWebhookConfigId(model.getWebhookConfigId());
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setModifiedDate(model.getModifiedDate());
        soapModel.setName(model.getName());
        soapModel.setDescription(model.getDescription());
        soapModel.setEventType(model.getEventType());
        soapModel.setUrl(model.getUrl());
        soapModel.setHttpMethod(model.getHttpMethod());
        soapModel.setActive(model.isActive());
        soapModel.setSecret(model.getSecret());
        soapModel.setHttpBody(model.getHttpBody());
        soapModel.setServiceTags(model.getServiceTags());
        return soapModel;
    }


    public static WebhookConfigSoap[] toSoapModels(WebhookConfig[] models)
    {
        WebhookConfigSoap[] soapModels = new WebhookConfigSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static WebhookConfigSoap[][] toSoapModels(WebhookConfig[][] models)
    {
        WebhookConfigSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new WebhookConfigSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new WebhookConfigSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static WebhookConfigSoap[] toSoapModels(List<WebhookConfig> models)
    {
        List<WebhookConfigSoap> soapModels = new ArrayList<WebhookConfigSoap>(models.size());
        for (WebhookConfig model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new WebhookConfigSoap[soapModels.size()]);
    }


    public WebhookConfigSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _webhookConfigId;
    }


    public void setPrimaryKey(long pk)
    {
        setWebhookConfigId(pk);
    }


    public long getWebhookConfigId()
    {
        return _webhookConfigId;
    }


    public void setWebhookConfigId(long webhookConfigId)
    {
        _webhookConfigId = webhookConfigId;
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


    public Date getModifiedDate()
    {
        return _modifiedDate;
    }


    public void setModifiedDate(Date modifiedDate)
    {
        _modifiedDate = modifiedDate;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public String getEventType()
    {
        return _eventType;
    }


    public void setEventType(String eventType)
    {
        _eventType = eventType;
    }


    public String getUrl()
    {
        return _url;
    }


    public void setUrl(String url)
    {
        _url = url;
    }


    public String getHttpMethod()
    {
        return _httpMethod;
    }


    public void setHttpMethod(String httpMethod)
    {
        _httpMethod = httpMethod;
    }


    public boolean getActive()
    {
        return _active;
    }


    public boolean isActive()
    {
        return _active;
    }


    public void setActive(boolean active)
    {
        _active = active;
    }


    public String getSecret()
    {
        return _secret;
    }


    public void setSecret(String secret)
    {
        _secret = secret;
    }


    public String getHttpBody()
    {
        return _httpBody;
    }


    public void setHttpBody(String httpBody)
    {
        _httpBody = httpBody;
    }


    public String getServiceTags()
    {
        return _serviceTags;
    }


    public void setServiceTags(String serviceTags)
    {
        _serviceTags = serviceTags;
    }

    private long _webhookConfigId;
    private long _companyId;
    private Date _createDate;
    private Date _modifiedDate;
    private String _name;
    private String _description;
    private String _eventType;
    private String _url;
    private String _httpMethod;
    private boolean _active;
    private String _secret;
    private String _httpBody;
    private String _serviceTags;
}