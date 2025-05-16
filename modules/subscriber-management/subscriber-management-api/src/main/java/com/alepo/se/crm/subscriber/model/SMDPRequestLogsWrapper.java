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
 * This class is a wrapper for {@link SMDPRequestLogs}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMDPRequestLogs
 * @generated
 */
public class SMDPRequestLogsWrapper extends BaseModelWrapper<SMDPRequestLogs> implements ModelWrapper<SMDPRequestLogs>, SMDPRequestLogs
{

    public SMDPRequestLogsWrapper(SMDPRequestLogs smdpRequestLogs)
    {
        super(smdpRequestLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("smdpRequestLogIndex", getSmdpRequestLogIndex());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("operationName", getOperationName());
        attributes.put("apiName", getApiName());
        attributes.put("timestamp", getTimestamp());
        attributes.put("transactionId", getTransactionId());
        attributes.put("status", getStatus());
        attributes.put("request", getRequest());
        attributes.put("response", getResponse());
        attributes.put("retryCount", getRetryCount());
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
        Long smdpRequestLogIndex = (Long) attributes.get("smdpRequestLogIndex");
        if (smdpRequestLogIndex != null)
        {
            setSmdpRequestLogIndex(smdpRequestLogIndex);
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
        String apiName = (String) attributes.get("apiName");
        if (apiName != null)
        {
            setApiName(apiName);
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
        String request = (String) attributes.get("request");
        if (request != null)
        {
            setRequest(request);
        }
        String response = (String) attributes.get("response");
        if (response != null)
        {
            setResponse(response);
        }
        Integer retryCount = (Integer) attributes.get("retryCount");
        if (retryCount != null)
        {
            setRetryCount(retryCount);
        }
    }


    /**
     * Returns the api name of this smdp request logs.
     *
     * @return the api name of this smdp request logs
     */
    @Override
    public String getApiName()
    {
        return model.getApiName();
    }


    /**
     * Returns the company ID of this smdp request logs.
     *
     * @return the company ID of this smdp request logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the operation name of this smdp request logs.
     *
     * @return the operation name of this smdp request logs
     */
    @Override
    public String getOperationName()
    {
        return model.getOperationName();
    }


    /**
     * Returns the primary key of this smdp request logs.
     *
     * @return the primary key of this smdp request logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the request of this smdp request logs.
     *
     * @return the request of this smdp request logs
     */
    @Override
    public String getRequest()
    {
        return model.getRequest();
    }


    /**
     * Returns the response of this smdp request logs.
     *
     * @return the response of this smdp request logs
     */
    @Override
    public String getResponse()
    {
        return model.getResponse();
    }


    /**
     * Returns the retry count of this smdp request logs.
     *
     * @return the retry count of this smdp request logs
     */
    @Override
    public int getRetryCount()
    {
        return model.getRetryCount();
    }


    /**
     * Returns the smdp request log index of this smdp request logs.
     *
     * @return the smdp request log index of this smdp request logs
     */
    @Override
    public long getSmdpRequestLogIndex()
    {
        return model.getSmdpRequestLogIndex();
    }


    /**
     * Returns the status of this smdp request logs.
     *
     * @return the status of this smdp request logs
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the subscriber ID of this smdp request logs.
     *
     * @return the subscriber ID of this smdp request logs
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the subscriber index of this smdp request logs.
     *
     * @return the subscriber index of this smdp request logs
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the timestamp of this smdp request logs.
     *
     * @return the timestamp of this smdp request logs
     */
    @Override
    public Date getTimestamp()
    {
        return model.getTimestamp();
    }


    /**
     * Returns the transaction ID of this smdp request logs.
     *
     * @return the transaction ID of this smdp request logs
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
     * Sets the api name of this smdp request logs.
     *
     * @param apiName the api name of this smdp request logs
     */
    @Override
    public void setApiName(String apiName)
    {
        model.setApiName(apiName);
    }


    /**
     * Sets the company ID of this smdp request logs.
     *
     * @param companyId the company ID of this smdp request logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the operation name of this smdp request logs.
     *
     * @param operationName the operation name of this smdp request logs
     */
    @Override
    public void setOperationName(String operationName)
    {
        model.setOperationName(operationName);
    }


    /**
     * Sets the primary key of this smdp request logs.
     *
     * @param primaryKey the primary key of this smdp request logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the request of this smdp request logs.
     *
     * @param request the request of this smdp request logs
     */
    @Override
    public void setRequest(String request)
    {
        model.setRequest(request);
    }


    /**
     * Sets the response of this smdp request logs.
     *
     * @param response the response of this smdp request logs
     */
    @Override
    public void setResponse(String response)
    {
        model.setResponse(response);
    }


    /**
     * Sets the retry count of this smdp request logs.
     *
     * @param retryCount the retry count of this smdp request logs
     */
    @Override
    public void setRetryCount(int retryCount)
    {
        model.setRetryCount(retryCount);
    }


    /**
     * Sets the smdp request log index of this smdp request logs.
     *
     * @param smdpRequestLogIndex the smdp request log index of this smdp request logs
     */
    @Override
    public void setSmdpRequestLogIndex(long smdpRequestLogIndex)
    {
        model.setSmdpRequestLogIndex(smdpRequestLogIndex);
    }


    /**
     * Sets the status of this smdp request logs.
     *
     * @param status the status of this smdp request logs
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber ID of this smdp request logs.
     *
     * @param subscriberId the subscriber ID of this smdp request logs
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the subscriber index of this smdp request logs.
     *
     * @param subscriberIndex the subscriber index of this smdp request logs
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the timestamp of this smdp request logs.
     *
     * @param timestamp the timestamp of this smdp request logs
     */
    @Override
    public void setTimestamp(Date timestamp)
    {
        model.setTimestamp(timestamp);
    }


    /**
     * Sets the transaction ID of this smdp request logs.
     *
     * @param transactionId the transaction ID of this smdp request logs
     */
    @Override
    public void setTransactionId(String transactionId)
    {
        model.setTransactionId(transactionId);
    }


    @Override
    protected SMDPRequestLogsWrapper wrap(SMDPRequestLogs smdpRequestLogs)
    {
        return new SMDPRequestLogsWrapper(smdpRequestLogs);
    }
}