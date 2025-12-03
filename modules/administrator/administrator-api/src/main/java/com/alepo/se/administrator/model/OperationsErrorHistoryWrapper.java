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
 * This class is a wrapper for {@link OperationsErrorHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsErrorHistory
 * @generated
 */
public class OperationsErrorHistoryWrapper extends BaseModelWrapper<OperationsErrorHistory>
        implements
            ModelWrapper<OperationsErrorHistory>,
            OperationsErrorHistory
{

    public OperationsErrorHistoryWrapper(OperationsErrorHistory operationsErrorHistory)
    {
        super(operationsErrorHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("eventLogIndex", getEventLogIndex());
        attributes.put("userId", getUserId());
        attributes.put("operationsEventIndex", getOperationsEventIndex());
        attributes.put("eventDate", getEventDate());
        attributes.put("operationErrorMessage", getOperationErrorMessage());
        attributes.put("operationErrorCode", getOperationErrorCode());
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
        String userId = (String) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        Long operationsEventIndex = (Long) attributes.get("operationsEventIndex");
        if (operationsEventIndex != null)
        {
            setOperationsEventIndex(operationsEventIndex);
        }
        Date eventDate = (Date) attributes.get("eventDate");
        if (eventDate != null)
        {
            setEventDate(eventDate);
        }
        String operationErrorMessage = (String) attributes.get("operationErrorMessage");
        if (operationErrorMessage != null)
        {
            setOperationErrorMessage(operationErrorMessage);
        }
        String operationErrorCode = (String) attributes.get("operationErrorCode");
        if (operationErrorCode != null)
        {
            setOperationErrorCode(operationErrorCode);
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
     * Returns the channel ID of this operations error history.
     *
     * @return the channel ID of this operations error history
     */
    @Override
    public String getChannelId()
    {
        return model.getChannelId();
    }


    /**
     * Returns the company ID of this operations error history.
     *
     * @return the company ID of this operations error history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the event date of this operations error history.
     *
     * @return the event date of this operations error history
     */
    @Override
    public Date getEventDate()
    {
        return model.getEventDate();
    }


    /**
     * Returns the event log index of this operations error history.
     *
     * @return the event log index of this operations error history
     */
    @Override
    public long getEventLogIndex()
    {
        return model.getEventLogIndex();
    }


    /**
     * Returns the instance ID of this operations error history.
     *
     * @return the instance ID of this operations error history
     */
    @Override
    public String getInstanceId()
    {
        return model.getInstanceId();
    }


    /**
     * Returns the operation comment of this operations error history.
     *
     * @return the operation comment of this operations error history
     */
    @Override
    public String getOperationComment()
    {
        return model.getOperationComment();
    }


    /**
     * Returns the operation error code of this operations error history.
     *
     * @return the operation error code of this operations error history
     */
    @Override
    public String getOperationErrorCode()
    {
        return model.getOperationErrorCode();
    }


    /**
     * Returns the operation error message of this operations error history.
     *
     * @return the operation error message of this operations error history
     */
    @Override
    public String getOperationErrorMessage()
    {
        return model.getOperationErrorMessage();
    }


    /**
     * Returns the operations event index of this operations error history.
     *
     * @return the operations event index of this operations error history
     */
    @Override
    public long getOperationsEventIndex()
    {
        return model.getOperationsEventIndex();
    }


    /**
     * Returns the operator ID of this operations error history.
     *
     * @return the operator ID of this operations error history
     */
    @Override
    public String getOperatorID()
    {
        return model.getOperatorID();
    }


    /**
     * Returns the primary key of this operations error history.
     *
     * @return the primary key of this operations error history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the source of this operations error history.
     *
     * @return the source of this operations error history
     */
    @Override
    public String getSource()
    {
        return model.getSource();
    }


    /**
     * Returns the transaction ID of this operations error history.
     *
     * @return the transaction ID of this operations error history
     */
    @Override
    public String getTransactionID()
    {
        return model.getTransactionID();
    }


    /**
     * Returns the user ID of this operations error history.
     *
     * @return the user ID of this operations error history
     */
    @Override
    public String getUserId()
    {
        return model.getUserId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the channel ID of this operations error history.
     *
     * @param channelId the channel ID of this operations error history
     */
    @Override
    public void setChannelId(String channelId)
    {
        model.setChannelId(channelId);
    }


    /**
     * Sets the company ID of this operations error history.
     *
     * @param companyId the company ID of this operations error history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the event date of this operations error history.
     *
     * @param eventDate the event date of this operations error history
     */
    @Override
    public void setEventDate(Date eventDate)
    {
        model.setEventDate(eventDate);
    }


    /**
     * Sets the event log index of this operations error history.
     *
     * @param eventLogIndex the event log index of this operations error history
     */
    @Override
    public void setEventLogIndex(long eventLogIndex)
    {
        model.setEventLogIndex(eventLogIndex);
    }


    /**
     * Sets the instance ID of this operations error history.
     *
     * @param instanceId the instance ID of this operations error history
     */
    @Override
    public void setInstanceId(String instanceId)
    {
        model.setInstanceId(instanceId);
    }


    /**
     * Sets the operation comment of this operations error history.
     *
     * @param operationComment the operation comment of this operations error history
     */
    @Override
    public void setOperationComment(String operationComment)
    {
        model.setOperationComment(operationComment);
    }


    /**
     * Sets the operation error code of this operations error history.
     *
     * @param operationErrorCode the operation error code of this operations error history
     */
    @Override
    public void setOperationErrorCode(String operationErrorCode)
    {
        model.setOperationErrorCode(operationErrorCode);
    }


    /**
     * Sets the operation error message of this operations error history.
     *
     * @param operationErrorMessage the operation error message of this operations error
     *            history
     */
    @Override
    public void setOperationErrorMessage(String operationErrorMessage)
    {
        model.setOperationErrorMessage(operationErrorMessage);
    }


    /**
     * Sets the operations event index of this operations error history.
     *
     * @param operationsEventIndex the operations event index of this operations error
     *            history
     */
    @Override
    public void setOperationsEventIndex(long operationsEventIndex)
    {
        model.setOperationsEventIndex(operationsEventIndex);
    }


    /**
     * Sets the operator ID of this operations error history.
     *
     * @param operatorID the operator ID of this operations error history
     */
    @Override
    public void setOperatorID(String operatorID)
    {
        model.setOperatorID(operatorID);
    }


    /**
     * Sets the primary key of this operations error history.
     *
     * @param primaryKey the primary key of this operations error history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the source of this operations error history.
     *
     * @param source the source of this operations error history
     */
    @Override
    public void setSource(String source)
    {
        model.setSource(source);
    }


    /**
     * Sets the transaction ID of this operations error history.
     *
     * @param transactionID the transaction ID of this operations error history
     */
    @Override
    public void setTransactionID(String transactionID)
    {
        model.setTransactionID(transactionID);
    }


    /**
     * Sets the user ID of this operations error history.
     *
     * @param userId the user ID of this operations error history
     */
    @Override
    public void setUserId(String userId)
    {
        model.setUserId(userId);
    }


    @Override
    protected OperationsErrorHistoryWrapper wrap(OperationsErrorHistory operationsErrorHistory)
    {
        return new OperationsErrorHistoryWrapper(operationsErrorHistory);
    }
}