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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link OperationsHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistory
 * @generated
 */
public class OperationsHistoryWrapper extends BaseModelWrapper<OperationsHistory> implements ModelWrapper<OperationsHistory>, OperationsHistory
{

    public OperationsHistoryWrapper(OperationsHistory operationsHistory)
    {
        super(operationsHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("eventLogIndex", getEventLogIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("operationsEventIndex", getOperationsEventIndex());
        attributes.put("sourceIp", getSourceIp());
        attributes.put("eventDate", getEventDate());
        attributes.put("updateSummary", getUpdateSummary());
        attributes.put("operationComment", getOperationComment());
        attributes.put("source", getSource());
        attributes.put("operatorID", getOperatorID());
        attributes.put("transactionID", getTransactionID());
        attributes.put("channelId", getChannelId());
        attributes.put("instanceId", getInstanceId());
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
        Long eventLogIndex = (Long) attributes.get("eventLogIndex");
        if (eventLogIndex != null)
        {
            setEventLogIndex(eventLogIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Long operationsEventIndex = (Long) attributes.get("operationsEventIndex");
        if (operationsEventIndex != null)
        {
            setOperationsEventIndex(operationsEventIndex);
        }
        Long sourceIp = (Long) attributes.get("sourceIp");
        if (sourceIp != null)
        {
            setSourceIp(sourceIp);
        }
        Date eventDate = (Date) attributes.get("eventDate");
        if (eventDate != null)
        {
            setEventDate(eventDate);
        }
        String updateSummary = (String) attributes.get("updateSummary");
        if (updateSummary != null)
        {
            setUpdateSummary(updateSummary);
        }
        String operationComment = (String) attributes.get("operationComment");
        if (operationComment != null)
        {
            setOperationComment(operationComment);
        }
        String source = (String) attributes.get("source");
        if (source != null)
        {
            setSource(source);
        }
        String operatorID = (String) attributes.get("operatorID");
        if (operatorID != null)
        {
            setOperatorID(operatorID);
        }
        String transactionID = (String) attributes.get("transactionID");
        if (transactionID != null)
        {
            setTransactionID(transactionID);
        }
        String channelId = (String) attributes.get("channelId");
        if (channelId != null)
        {
            setChannelId(channelId);
        }
        String instanceId = (String) attributes.get("instanceId");
        if (instanceId != null)
        {
            setInstanceId(instanceId);
        }
    }


    /**
     * Returns the channel ID of this operations history.
     *
     * @return the channel ID of this operations history
     */
    @Override
    public String getChannelId()
    {
        return model.getChannelId();
    }


    /**
     * Returns the company ID of this operations history.
     *
     * @return the company ID of this operations history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the event date of this operations history.
     *
     * @return the event date of this operations history
     */
    @Override
    public Date getEventDate()
    {
        return model.getEventDate();
    }


    /**
     * Returns the event log index of this operations history.
     *
     * @return the event log index of this operations history
     */
    @Override
    public long getEventLogIndex()
    {
        return model.getEventLogIndex();
    }


    /**
     * Returns the instance ID of this operations history.
     *
     * @return the instance ID of this operations history
     */
    @Override
    public String getInstanceId()
    {
        return model.getInstanceId();
    }


    /**
     * Returns the operation comment of this operations history.
     *
     * @return the operation comment of this operations history
     */
    @Override
    public String getOperationComment()
    {
        return model.getOperationComment();
    }


    /**
     * Returns the operations event index of this operations history.
     *
     * @return the operations event index of this operations history
     */
    @Override
    public long getOperationsEventIndex()
    {
        return model.getOperationsEventIndex();
    }


    /**
     * Returns the operator ID of this operations history.
     *
     * @return the operator ID of this operations history
     */
    @Override
    public String getOperatorID()
    {
        return model.getOperatorID();
    }


    /**
     * Returns the primary key of this operations history.
     *
     * @return the primary key of this operations history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the source of this operations history.
     *
     * @return the source of this operations history
     */
    @Override
    public String getSource()
    {
        return model.getSource();
    }


    /**
     * Returns the source ip of this operations history.
     *
     * @return the source ip of this operations history
     */
    @Override
    public long getSourceIp()
    {
        return model.getSourceIp();
    }


    /**
     * Returns the transaction ID of this operations history.
     *
     * @return the transaction ID of this operations history
     */
    @Override
    public String getTransactionID()
    {
        return model.getTransactionID();
    }


    /**
     * Returns the update summary of this operations history.
     *
     * @return the update summary of this operations history
     */
    @Override
    public String getUpdateSummary()
    {
        return model.getUpdateSummary();
    }


    /**
     * Returns the user index of this operations history.
     *
     * @return the user index of this operations history
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the channel ID of this operations history.
     *
     * @param channelId the channel ID of this operations history
     */
    @Override
    public void setChannelId(String channelId)
    {
        model.setChannelId(channelId);
    }


    /**
     * Sets the company ID of this operations history.
     *
     * @param companyId the company ID of this operations history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the event date of this operations history.
     *
     * @param eventDate the event date of this operations history
     */
    @Override
    public void setEventDate(Date eventDate)
    {
        model.setEventDate(eventDate);
    }


    /**
     * Sets the event log index of this operations history.
     *
     * @param eventLogIndex the event log index of this operations history
     */
    @Override
    public void setEventLogIndex(long eventLogIndex)
    {
        model.setEventLogIndex(eventLogIndex);
    }


    /**
     * Sets the instance ID of this operations history.
     *
     * @param instanceId the instance ID of this operations history
     */
    @Override
    public void setInstanceId(String instanceId)
    {
        model.setInstanceId(instanceId);
    }


    /**
     * Sets the operation comment of this operations history.
     *
     * @param operationComment the operation comment of this operations history
     */
    @Override
    public void setOperationComment(String operationComment)
    {
        model.setOperationComment(operationComment);
    }


    /**
     * Sets the operations event index of this operations history.
     *
     * @param operationsEventIndex the operations event index of this operations history
     */
    @Override
    public void setOperationsEventIndex(long operationsEventIndex)
    {
        model.setOperationsEventIndex(operationsEventIndex);
    }


    /**
     * Sets the operator ID of this operations history.
     *
     * @param operatorID the operator ID of this operations history
     */
    @Override
    public void setOperatorID(String operatorID)
    {
        model.setOperatorID(operatorID);
    }


    /**
     * Sets the primary key of this operations history.
     *
     * @param primaryKey the primary key of this operations history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the source of this operations history.
     *
     * @param source the source of this operations history
     */
    @Override
    public void setSource(String source)
    {
        model.setSource(source);
    }


    /**
     * Sets the source ip of this operations history.
     *
     * @param sourceIp the source ip of this operations history
     */
    @Override
    public void setSourceIp(long sourceIp)
    {
        model.setSourceIp(sourceIp);
    }


    /**
     * Sets the transaction ID of this operations history.
     *
     * @param transactionID the transaction ID of this operations history
     */
    @Override
    public void setTransactionID(String transactionID)
    {
        model.setTransactionID(transactionID);
    }


    /**
     * Sets the update summary of this operations history.
     *
     * @param updateSummary the update summary of this operations history
     */
    @Override
    public void setUpdateSummary(String updateSummary)
    {
        model.setUpdateSummary(updateSummary);
    }


    /**
     * Sets the user index of this operations history.
     *
     * @param userIndex the user index of this operations history
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected OperationsHistoryWrapper wrap(OperationsHistory operationsHistory)
    {
        return new OperationsHistoryWrapper(operationsHistory);
    }
}