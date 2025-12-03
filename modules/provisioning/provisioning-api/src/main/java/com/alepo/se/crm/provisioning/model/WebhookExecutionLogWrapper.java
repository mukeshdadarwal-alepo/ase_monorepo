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
 * This class is a wrapper for {@link WebhookExecutionLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLog
 * @generated
 */
public class WebhookExecutionLogWrapper extends BaseModelWrapper<WebhookExecutionLog>
        implements
            ModelWrapper<WebhookExecutionLog>,
            WebhookExecutionLog
{

    public WebhookExecutionLogWrapper(WebhookExecutionLog webhookExecutionLog)
    {
        super(webhookExecutionLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("executionLogId", getExecutionLogId());
        attributes.put("companyId", getCompanyId());
        attributes.put("createDate", getCreateDate());
        attributes.put("webhookConfigId", getWebhookConfigId());
        attributes.put("eventType", getEventType());
        attributes.put("modelName", getModelName());
        attributes.put("modelId", getModelId());
        attributes.put("requestUrl", getRequestUrl());
        attributes.put("requestMethod", getRequestMethod());
        attributes.put("requestBody", getRequestBody());
        attributes.put("responseCode", getResponseCode());
        attributes.put("responseBody", getResponseBody());
        attributes.put("status", isStatus());
        attributes.put("errorMessage", getErrorMessage());
        attributes.put("userIndex", getUserIndex());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long executionLogId = (Long) attributes.get("executionLogId");
        if (executionLogId != null)
        {
            setExecutionLogId(executionLogId);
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
        Long webhookConfigId = (Long) attributes.get("webhookConfigId");
        if (webhookConfigId != null)
        {
            setWebhookConfigId(webhookConfigId);
        }
        String eventType = (String) attributes.get("eventType");
        if (eventType != null)
        {
            setEventType(eventType);
        }
        String modelName = (String) attributes.get("modelName");
        if (modelName != null)
        {
            setModelName(modelName);
        }
        String modelId = (String) attributes.get("modelId");
        if (modelId != null)
        {
            setModelId(modelId);
        }
        String requestUrl = (String) attributes.get("requestUrl");
        if (requestUrl != null)
        {
            setRequestUrl(requestUrl);
        }
        String requestMethod = (String) attributes.get("requestMethod");
        if (requestMethod != null)
        {
            setRequestMethod(requestMethod);
        }
        String requestBody = (String) attributes.get("requestBody");
        if (requestBody != null)
        {
            setRequestBody(requestBody);
        }
        Integer responseCode = (Integer) attributes.get("responseCode");
        if (responseCode != null)
        {
            setResponseCode(responseCode);
        }
        String responseBody = (String) attributes.get("responseBody");
        if (responseBody != null)
        {
            setResponseBody(responseBody);
        }
        Boolean status = (Boolean) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        String errorMessage = (String) attributes.get("errorMessage");
        if (errorMessage != null)
        {
            setErrorMessage(errorMessage);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
    }


    /**
     * Returns the company ID of this webhook execution log.
     *
     * @return the company ID of this webhook execution log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this webhook execution log.
     *
     * @return the create date of this webhook execution log
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the error message of this webhook execution log.
     *
     * @return the error message of this webhook execution log
     */
    @Override
    public String getErrorMessage()
    {
        return model.getErrorMessage();
    }


    /**
     * Returns the event type of this webhook execution log.
     *
     * @return the event type of this webhook execution log
     */
    @Override
    public String getEventType()
    {
        return model.getEventType();
    }


    /**
     * Returns the execution log ID of this webhook execution log.
     *
     * @return the execution log ID of this webhook execution log
     */
    @Override
    public long getExecutionLogId()
    {
        return model.getExecutionLogId();
    }


    /**
     * Returns the model ID of this webhook execution log.
     *
     * @return the model ID of this webhook execution log
     */
    @Override
    public String getModelId()
    {
        return model.getModelId();
    }


    /**
     * Returns the model name of this webhook execution log.
     *
     * @return the model name of this webhook execution log
     */
    @Override
    public String getModelName()
    {
        return model.getModelName();
    }


    /**
     * Returns the primary key of this webhook execution log.
     *
     * @return the primary key of this webhook execution log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the request body of this webhook execution log.
     *
     * @return the request body of this webhook execution log
     */
    @Override
    public String getRequestBody()
    {
        return model.getRequestBody();
    }


    /**
     * Returns the request method of this webhook execution log.
     *
     * @return the request method of this webhook execution log
     */
    @Override
    public String getRequestMethod()
    {
        return model.getRequestMethod();
    }


    /**
     * Returns the request url of this webhook execution log.
     *
     * @return the request url of this webhook execution log
     */
    @Override
    public String getRequestUrl()
    {
        return model.getRequestUrl();
    }


    /**
     * Returns the response body of this webhook execution log.
     *
     * @return the response body of this webhook execution log
     */
    @Override
    public String getResponseBody()
    {
        return model.getResponseBody();
    }


    /**
     * Returns the response code of this webhook execution log.
     *
     * @return the response code of this webhook execution log
     */
    @Override
    public int getResponseCode()
    {
        return model.getResponseCode();
    }


    /**
     * Returns the status of this webhook execution log.
     *
     * @return the status of this webhook execution log
     */
    @Override
    public boolean getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the user index of this webhook execution log.
     *
     * @return the user index of this webhook execution log
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns the webhook config ID of this webhook execution log.
     *
     * @return the webhook config ID of this webhook execution log
     */
    @Override
    public long getWebhookConfigId()
    {
        return model.getWebhookConfigId();
    }


    /**
     * Returns <code>true</code> if this webhook execution log is status.
     *
     * @return <code>true</code> if this webhook execution log is status;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isStatus()
    {
        return model.isStatus();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this webhook execution log.
     *
     * @param companyId the company ID of this webhook execution log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this webhook execution log.
     *
     * @param createDate the create date of this webhook execution log
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the error message of this webhook execution log.
     *
     * @param errorMessage the error message of this webhook execution log
     */
    @Override
    public void setErrorMessage(String errorMessage)
    {
        model.setErrorMessage(errorMessage);
    }


    /**
     * Sets the event type of this webhook execution log.
     *
     * @param eventType the event type of this webhook execution log
     */
    @Override
    public void setEventType(String eventType)
    {
        model.setEventType(eventType);
    }


    /**
     * Sets the execution log ID of this webhook execution log.
     *
     * @param executionLogId the execution log ID of this webhook execution log
     */
    @Override
    public void setExecutionLogId(long executionLogId)
    {
        model.setExecutionLogId(executionLogId);
    }


    /**
     * Sets the model ID of this webhook execution log.
     *
     * @param modelId the model ID of this webhook execution log
     */
    @Override
    public void setModelId(String modelId)
    {
        model.setModelId(modelId);
    }


    /**
     * Sets the model name of this webhook execution log.
     *
     * @param modelName the model name of this webhook execution log
     */
    @Override
    public void setModelName(String modelName)
    {
        model.setModelName(modelName);
    }


    /**
     * Sets the primary key of this webhook execution log.
     *
     * @param primaryKey the primary key of this webhook execution log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the request body of this webhook execution log.
     *
     * @param requestBody the request body of this webhook execution log
     */
    @Override
    public void setRequestBody(String requestBody)
    {
        model.setRequestBody(requestBody);
    }


    /**
     * Sets the request method of this webhook execution log.
     *
     * @param requestMethod the request method of this webhook execution log
     */
    @Override
    public void setRequestMethod(String requestMethod)
    {
        model.setRequestMethod(requestMethod);
    }


    /**
     * Sets the request url of this webhook execution log.
     *
     * @param requestUrl the request url of this webhook execution log
     */
    @Override
    public void setRequestUrl(String requestUrl)
    {
        model.setRequestUrl(requestUrl);
    }


    /**
     * Sets the response body of this webhook execution log.
     *
     * @param responseBody the response body of this webhook execution log
     */
    @Override
    public void setResponseBody(String responseBody)
    {
        model.setResponseBody(responseBody);
    }


    /**
     * Sets the response code of this webhook execution log.
     *
     * @param responseCode the response code of this webhook execution log
     */
    @Override
    public void setResponseCode(int responseCode)
    {
        model.setResponseCode(responseCode);
    }


    /**
     * Sets whether this webhook execution log is status.
     *
     * @param status the status of this webhook execution log
     */
    @Override
    public void setStatus(boolean status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the user index of this webhook execution log.
     *
     * @param userIndex the user index of this webhook execution log
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    /**
     * Sets the webhook config ID of this webhook execution log.
     *
     * @param webhookConfigId the webhook config ID of this webhook execution log
     */
    @Override
    public void setWebhookConfigId(long webhookConfigId)
    {
        model.setWebhookConfigId(webhookConfigId);
    }


    @Override
    protected WebhookExecutionLogWrapper wrap(WebhookExecutionLog webhookExecutionLog)
    {
        return new WebhookExecutionLogWrapper(webhookExecutionLog);
    }
}