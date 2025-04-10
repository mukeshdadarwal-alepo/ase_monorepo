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
 * This class is a wrapper for {@link WebhookParameter}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameter
 * @generated
 */
public class WebhookParameterWrapper extends BaseModelWrapper<WebhookParameter> implements ModelWrapper<WebhookParameter>, WebhookParameter
{

    public WebhookParameterWrapper(WebhookParameter webhookParameter)
    {
        super(webhookParameter);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("webhookParameterId", getWebhookParameterId());
        attributes.put("companyId", getCompanyId());
        attributes.put("createDate", getCreateDate());
        attributes.put("modifiedDate", getModifiedDate());
        attributes.put("webhookConfigId", getWebhookConfigId());
        attributes.put("name", getName());
        attributes.put("value", getValue());
        attributes.put("type", getType());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long webhookParameterId = (Long) attributes.get("webhookParameterId");
        if (webhookParameterId != null)
        {
            setWebhookParameterId(webhookParameterId);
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
        Long webhookConfigId = (Long) attributes.get("webhookConfigId");
        if (webhookConfigId != null)
        {
            setWebhookConfigId(webhookConfigId);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String value = (String) attributes.get("value");
        if (value != null)
        {
            setValue(value);
        }
        String type = (String) attributes.get("type");
        if (type != null)
        {
            setType(type);
        }
    }


    /**
     * Returns the company ID of this webhook parameter.
     *
     * @return the company ID of this webhook parameter
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this webhook parameter.
     *
     * @return the create date of this webhook parameter
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the modified date of this webhook parameter.
     *
     * @return the modified date of this webhook parameter
     */
    @Override
    public Date getModifiedDate()
    {
        return model.getModifiedDate();
    }


    /**
     * Returns the name of this webhook parameter.
     *
     * @return the name of this webhook parameter
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this webhook parameter.
     *
     * @return the primary key of this webhook parameter
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the type of this webhook parameter.
     *
     * @return the type of this webhook parameter
     */
    @Override
    public String getType()
    {
        return model.getType();
    }


    /**
     * Returns the value of this webhook parameter.
     *
     * @return the value of this webhook parameter
     */
    @Override
    public String getValue()
    {
        return model.getValue();
    }


    /**
     * Returns the webhook config ID of this webhook parameter.
     *
     * @return the webhook config ID of this webhook parameter
     */
    @Override
    public long getWebhookConfigId()
    {
        return model.getWebhookConfigId();
    }


    /**
     * Returns the webhook parameter ID of this webhook parameter.
     *
     * @return the webhook parameter ID of this webhook parameter
     */
    @Override
    public long getWebhookParameterId()
    {
        return model.getWebhookParameterId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this webhook parameter.
     *
     * @param companyId the company ID of this webhook parameter
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this webhook parameter.
     *
     * @param createDate the create date of this webhook parameter
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the modified date of this webhook parameter.
     *
     * @param modifiedDate the modified date of this webhook parameter
     */
    @Override
    public void setModifiedDate(Date modifiedDate)
    {
        model.setModifiedDate(modifiedDate);
    }


    /**
     * Sets the name of this webhook parameter.
     *
     * @param name the name of this webhook parameter
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this webhook parameter.
     *
     * @param primaryKey the primary key of this webhook parameter
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the type of this webhook parameter.
     *
     * @param type the type of this webhook parameter
     */
    @Override
    public void setType(String type)
    {
        model.setType(type);
    }


    /**
     * Sets the value of this webhook parameter.
     *
     * @param value the value of this webhook parameter
     */
    @Override
    public void setValue(String value)
    {
        model.setValue(value);
    }


    /**
     * Sets the webhook config ID of this webhook parameter.
     *
     * @param webhookConfigId the webhook config ID of this webhook parameter
     */
    @Override
    public void setWebhookConfigId(long webhookConfigId)
    {
        model.setWebhookConfigId(webhookConfigId);
    }


    /**
     * Sets the webhook parameter ID of this webhook parameter.
     *
     * @param webhookParameterId the webhook parameter ID of this webhook parameter
     */
    @Override
    public void setWebhookParameterId(long webhookParameterId)
    {
        model.setWebhookParameterId(webhookParameterId);
    }


    @Override
    protected WebhookParameterWrapper wrap(WebhookParameter webhookParameter)
    {
        return new WebhookParameterWrapper(webhookParameter);
    }
}