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
 * {@link com.alepo.se.crm.provisioning.service.http.WebhookParameterServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class WebhookParameterSoap implements Serializable
{

    public static WebhookParameterSoap toSoapModel(WebhookParameter model)
    {
        WebhookParameterSoap soapModel = new WebhookParameterSoap();
        soapModel.setWebhookParameterId(model.getWebhookParameterId());
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setModifiedDate(model.getModifiedDate());
        soapModel.setWebhookConfigId(model.getWebhookConfigId());
        soapModel.setName(model.getName());
        soapModel.setValue(model.getValue());
        soapModel.setType(model.getType());
        return soapModel;
    }


    public static WebhookParameterSoap[] toSoapModels(WebhookParameter[] models)
    {
        WebhookParameterSoap[] soapModels = new WebhookParameterSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static WebhookParameterSoap[][] toSoapModels(WebhookParameter[][] models)
    {
        WebhookParameterSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new WebhookParameterSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new WebhookParameterSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static WebhookParameterSoap[] toSoapModels(List<WebhookParameter> models)
    {
        List<WebhookParameterSoap> soapModels = new ArrayList<WebhookParameterSoap>(models.size());
        for (WebhookParameter model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new WebhookParameterSoap[soapModels.size()]);
    }


    public WebhookParameterSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _webhookParameterId;
    }


    public void setPrimaryKey(long pk)
    {
        setWebhookParameterId(pk);
    }


    public long getWebhookParameterId()
    {
        return _webhookParameterId;
    }


    public void setWebhookParameterId(long webhookParameterId)
    {
        _webhookParameterId = webhookParameterId;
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


    public long getWebhookConfigId()
    {
        return _webhookConfigId;
    }


    public void setWebhookConfigId(long webhookConfigId)
    {
        _webhookConfigId = webhookConfigId;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getValue()
    {
        return _value;
    }


    public void setValue(String value)
    {
        _value = value;
    }


    public String getType()
    {
        return _type;
    }


    public void setType(String type)
    {
        _type = type;
    }

    private long _webhookParameterId;
    private long _companyId;
    private Date _createDate;
    private Date _modifiedDate;
    private long _webhookConfigId;
    private String _name;
    private String _value;
    private String _type;
}