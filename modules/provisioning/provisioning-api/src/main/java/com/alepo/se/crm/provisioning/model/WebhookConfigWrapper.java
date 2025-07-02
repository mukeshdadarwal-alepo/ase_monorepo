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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link WebhookConfig}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfig
 * @generated
 */
public class WebhookConfigWrapper extends BaseModelWrapper<WebhookConfig> implements ModelWrapper<WebhookConfig>, WebhookConfig
{

    public WebhookConfigWrapper(WebhookConfig webhookConfig)
    {
        super(webhookConfig);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("webhookConfigId", getWebhookConfigId());
        attributes.put("companyId", getCompanyId());
        attributes.put("createDate", getCreateDate());
        attributes.put("modifiedDate", getModifiedDate());
        attributes.put("name", getName());
        attributes.put("description", getDescription());
        attributes.put("eventType", getEventType());
        attributes.put("url", getUrl());
        attributes.put("httpMethod", getHttpMethod());
        attributes.put("active", isActive());
        attributes.put("secret", getSecret());
        attributes.put("httpBody", getHttpBody());
        attributes.put("serviceTags", getServiceTags());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long webhookConfigId = (Long) attributes.get("webhookConfigId");
        if (webhookConfigId != null)
        {
            setWebhookConfigId(webhookConfigId);
        }
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date modifiedDate = (Date) attributes.get("modifiedDate");
        if (modifiedDate != null)
        {
            setModifiedDate(modifiedDate);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        String eventType = (String) attributes.get("eventType");
        if (eventType != null)
        {
            setEventType(eventType);
        }
        String url = (String) attributes.get("url");
        if (url != null)
        {
            setUrl(url);
        }
        String httpMethod = (String) attributes.get("httpMethod");
        if (httpMethod != null)
        {
            setHttpMethod(httpMethod);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        String secret = (String) attributes.get("secret");
        if (secret != null)
        {
            setSecret(secret);
        }
        String httpBody = (String) attributes.get("httpBody");
        if (httpBody != null)
        {
            setHttpBody(httpBody);
        }
        String serviceTags = (String) attributes.get("serviceTags");
        if (serviceTags != null)
        {
            setServiceTags(serviceTags);
        }
    }


    /**
     * Returns the active of this webhook config.
     *
     * @return the active of this webhook config
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the company ID of this webhook config.
     *
     * @return the company ID of this webhook config
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this webhook config.
     *
     * @return the create date of this webhook config
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the description of this webhook config.
     *
     * @return the description of this webhook config
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the event type of this webhook config.
     *
     * @return the event type of this webhook config
     */
    @Override
    public String getEventType()
    {
        return model.getEventType();
    }


    /**
     * Returns the http body of this webhook config.
     *
     * @return the http body of this webhook config
     */
    @Override
    public String getHttpBody()
    {
        return model.getHttpBody();
    }


    /**
     * Returns the http method of this webhook config.
     *
     * @return the http method of this webhook config
     */
    @Override
    public String getHttpMethod()
    {
        return model.getHttpMethod();
    }


    /**
     * Returns the modified date of this webhook config.
     *
     * @return the modified date of this webhook config
     */
    @Override
    public Date getModifiedDate()
    {
        return model.getModifiedDate();
    }


    /**
     * Returns the name of this webhook config.
     *
     * @return the name of this webhook config
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this webhook config.
     *
     * @return the primary key of this webhook config
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the secret of this webhook config.
     *
     * @return the secret of this webhook config
     */
    @Override
    public String getSecret()
    {
        return model.getSecret();
    }


    /**
     * Returns the service tags of this webhook config.
     *
     * @return the service tags of this webhook config
     */
    @Override
    public String getServiceTags()
    {
        return model.getServiceTags();
    }


    /**
     * Returns the url of this webhook config.
     *
     * @return the url of this webhook config
     */
    @Override
    public String getUrl()
    {
        return model.getUrl();
    }


    /**
     * Returns the webhook config ID of this webhook config.
     *
     * @return the webhook config ID of this webhook config
     */
    @Override
    public long getWebhookConfigId()
    {
        return model.getWebhookConfigId();
    }


    /**
     * Returns <code>true</code> if this webhook config is active.
     *
     * @return <code>true</code> if this webhook config is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this webhook config is active.
     *
     * @param active the active of this webhook config
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets the company ID of this webhook config.
     *
     * @param companyId the company ID of this webhook config
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this webhook config.
     *
     * @param createDate the create date of this webhook config
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the description of this webhook config.
     *
     * @param description the description of this webhook config
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the event type of this webhook config.
     *
     * @param eventType the event type of this webhook config
     */
    @Override
    public void setEventType(String eventType)
    {
        model.setEventType(eventType);
    }


    /**
     * Sets the http body of this webhook config.
     *
     * @param httpBody the http body of this webhook config
     */
    @Override
    public void setHttpBody(String httpBody)
    {
        model.setHttpBody(httpBody);
    }


    /**
     * Sets the http method of this webhook config.
     *
     * @param httpMethod the http method of this webhook config
     */
    @Override
    public void setHttpMethod(String httpMethod)
    {
        model.setHttpMethod(httpMethod);
    }


    /**
     * Sets the modified date of this webhook config.
     *
     * @param modifiedDate the modified date of this webhook config
     */
    @Override
    public void setModifiedDate(Date modifiedDate)
    {
        model.setModifiedDate(modifiedDate);
    }


    /**
     * Sets the name of this webhook config.
     *
     * @param name the name of this webhook config
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this webhook config.
     *
     * @param primaryKey the primary key of this webhook config
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the secret of this webhook config.
     *
     * @param secret the secret of this webhook config
     */
    @Override
    public void setSecret(String secret)
    {
        model.setSecret(secret);
    }


    /**
     * Sets the service tags of this webhook config.
     *
     * @param serviceTags the service tags of this webhook config
     */
    @Override
    public void setServiceTags(String serviceTags)
    {
        model.setServiceTags(serviceTags);
    }


    /**
     * Sets the url of this webhook config.
     *
     * @param url the url of this webhook config
     */
    @Override
    public void setUrl(String url)
    {
        model.setUrl(url);
    }


    /**
     * Sets the webhook config ID of this webhook config.
     *
     * @param webhookConfigId the webhook config ID of this webhook config
     */
    @Override
    public void setWebhookConfigId(long webhookConfigId)
    {
        model.setWebhookConfigId(webhookConfigId);
    }


    @Override
    protected WebhookConfigWrapper wrap(WebhookConfig webhookConfig)
    {
        return new WebhookConfigWrapper(webhookConfig);
    }
}