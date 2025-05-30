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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ChatbotLogs}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatbotLogs
 * @generated
 */
public class ChatbotLogsWrapper extends BaseModelWrapper<ChatbotLogs> implements ChatbotLogs, ModelWrapper<ChatbotLogs>
{

    public ChatbotLogsWrapper(ChatbotLogs chatbotLogs)
    {
        super(chatbotLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("chatbotLogIndex", getChatbotLogIndex());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("operationName", getOperationName());
        attributes.put("timestamp", getTimestamp());
        attributes.put("transactionId", getTransactionId());
        attributes.put("status", getStatus());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long chatbotLogIndex = (Long) attributes.get("chatbotLogIndex");
        if (chatbotLogIndex != null)
        {
            setChatbotLogIndex(chatbotLogIndex);
        }
        String subscriberId = (String) attributes.get("subscriberId");
        if (subscriberId != null)
        {
            setSubscriberId(subscriberId);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String operationName = (String) attributes.get("operationName");
        if (operationName != null)
        {
            setOperationName(operationName);
        }
        Date timestamp = (Date) attributes.get("timestamp");
        if (timestamp != null)
        {
            setTimestamp(timestamp);
        }
        String transactionId = (String) attributes.get("transactionId");
        if (transactionId != null)
        {
            setTransactionId(transactionId);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
    }


    /**
     * Returns the chatbot log index of this chatbot logs.
     *
     * @return the chatbot log index of this chatbot logs
     */
    @Override
    public long getChatbotLogIndex()
    {
        return model.getChatbotLogIndex();
    }


    /**
     * Returns the company ID of this chatbot logs.
     *
     * @return the company ID of this chatbot logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the operation name of this chatbot logs.
     *
     * @return the operation name of this chatbot logs
     */
    @Override
    public String getOperationName()
    {
        return model.getOperationName();
    }


    /**
     * Returns the primary key of this chatbot logs.
     *
     * @return the primary key of this chatbot logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the status of this chatbot logs.
     *
     * @return the status of this chatbot logs
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the subscriber ID of this chatbot logs.
     *
     * @return the subscriber ID of this chatbot logs
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the subscriber index of this chatbot logs.
     *
     * @return the subscriber index of this chatbot logs
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the timestamp of this chatbot logs.
     *
     * @return the timestamp of this chatbot logs
     */
    @Override
    public Date getTimestamp()
    {
        return model.getTimestamp();
    }


    /**
     * Returns the transaction ID of this chatbot logs.
     *
     * @return the transaction ID of this chatbot logs
     */
    @Override
    public String getTransactionId()
    {
        return model.getTransactionId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the chatbot log index of this chatbot logs.
     *
     * @param chatbotLogIndex the chatbot log index of this chatbot logs
     */
    @Override
    public void setChatbotLogIndex(long chatbotLogIndex)
    {
        model.setChatbotLogIndex(chatbotLogIndex);
    }


    /**
     * Sets the company ID of this chatbot logs.
     *
     * @param companyId the company ID of this chatbot logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the operation name of this chatbot logs.
     *
     * @param operationName the operation name of this chatbot logs
     */
    @Override
    public void setOperationName(String operationName)
    {
        model.setOperationName(operationName);
    }


    /**
     * Sets the primary key of this chatbot logs.
     *
     * @param primaryKey the primary key of this chatbot logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the status of this chatbot logs.
     *
     * @param status the status of this chatbot logs
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber ID of this chatbot logs.
     *
     * @param subscriberId the subscriber ID of this chatbot logs
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the subscriber index of this chatbot logs.
     *
     * @param subscriberIndex the subscriber index of this chatbot logs
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the timestamp of this chatbot logs.
     *
     * @param timestamp the timestamp of this chatbot logs
     */
    @Override
    public void setTimestamp(Date timestamp)
    {
        model.setTimestamp(timestamp);
    }


    /**
     * Sets the transaction ID of this chatbot logs.
     *
     * @param transactionId the transaction ID of this chatbot logs
     */
    @Override
    public void setTransactionId(String transactionId)
    {
        model.setTransactionId(transactionId);
    }


    @Override
    protected ChatbotLogsWrapper wrap(ChatbotLogs chatbotLogs)
    {
        return new ChatbotLogsWrapper(chatbotLogs);
    }
}