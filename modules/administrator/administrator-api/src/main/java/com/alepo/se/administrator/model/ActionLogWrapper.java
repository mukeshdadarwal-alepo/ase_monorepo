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
 * This class is a wrapper for {@link ActionLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ActionLog
 * @generated
 */
public class ActionLogWrapper extends BaseModelWrapper<ActionLog> implements ActionLog, ModelWrapper<ActionLog>
{

    public ActionLogWrapper(ActionLog actionLog)
    {
        super(actionLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("actionLogIndex", getActionLogIndex());
        attributes.put("actionTime", getActionTime());
        attributes.put("userId", getUserId());
        attributes.put("operation", getOperation());
        attributes.put("tableName", getTableName());
        attributes.put("recordId", getRecordId());
        attributes.put("IPAddress", getIPAddress());
        attributes.put("comments", getComments());
        attributes.put("actionLogData", getActionLogData());
        attributes.put("reason", getReason());
        attributes.put("sourceIp", getSourceIp());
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
        Long actionLogIndex = (Long) attributes.get("actionLogIndex");
        if (actionLogIndex != null)
        {
            setActionLogIndex(actionLogIndex);
        }
        Date actionTime = (Date) attributes.get("actionTime");
        if (actionTime != null)
        {
            setActionTime(actionTime);
        }
        String userId = (String) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        Integer operation = (Integer) attributes.get("operation");
        if (operation != null)
        {
            setOperation(operation);
        }
        String tableName = (String) attributes.get("tableName");
        if (tableName != null)
        {
            setTableName(tableName);
        }
        String recordId = (String) attributes.get("recordId");
        if (recordId != null)
        {
            setRecordId(recordId);
        }
        Long IPAddress = (Long) attributes.get("IPAddress");
        if (IPAddress != null)
        {
            setIPAddress(IPAddress);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
        String actionLogData = (String) attributes.get("actionLogData");
        if (actionLogData != null)
        {
            setActionLogData(actionLogData);
        }
        String reason = (String) attributes.get("reason");
        if (reason != null)
        {
            setReason(reason);
        }
        String sourceIp = (String) attributes.get("sourceIp");
        if (sourceIp != null)
        {
            setSourceIp(sourceIp);
        }
    }


    /**
     * Returns the action log data of this action log.
     *
     * @return the action log data of this action log
     */
    @Override
    public String getActionLogData()
    {
        return model.getActionLogData();
    }


    /**
     * Returns the action log index of this action log.
     *
     * @return the action log index of this action log
     */
    @Override
    public long getActionLogIndex()
    {
        return model.getActionLogIndex();
    }


    /**
     * Returns the action time of this action log.
     *
     * @return the action time of this action log
     */
    @Override
    public Date getActionTime()
    {
        return model.getActionTime();
    }


    /**
     * Returns the comments of this action log.
     *
     * @return the comments of this action log
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this action log.
     *
     * @return the company ID of this action log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the ip address of this action log.
     *
     * @return the ip address of this action log
     */
    @Override
    public long getIPAddress()
    {
        return model.getIPAddress();
    }


    /**
     * Returns the operation of this action log.
     *
     * @return the operation of this action log
     */
    @Override
    public int getOperation()
    {
        return model.getOperation();
    }


    /**
     * Returns the primary key of this action log.
     *
     * @return the primary key of this action log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reason of this action log.
     *
     * @return the reason of this action log
     */
    @Override
    public String getReason()
    {
        return model.getReason();
    }


    /**
     * Returns the record ID of this action log.
     *
     * @return the record ID of this action log
     */
    @Override
    public String getRecordId()
    {
        return model.getRecordId();
    }


    /**
     * Returns the source ip of this action log.
     *
     * @return the source ip of this action log
     */
    @Override
    public String getSourceIp()
    {
        return model.getSourceIp();
    }


    /**
     * Returns the table name of this action log.
     *
     * @return the table name of this action log
     */
    @Override
    public String getTableName()
    {
        return model.getTableName();
    }


    /**
     * Returns the user ID of this action log.
     *
     * @return the user ID of this action log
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
     * Sets the action log data of this action log.
     *
     * @param actionLogData the action log data of this action log
     */
    @Override
    public void setActionLogData(String actionLogData)
    {
        model.setActionLogData(actionLogData);
    }


    /**
     * Sets the action log index of this action log.
     *
     * @param actionLogIndex the action log index of this action log
     */
    @Override
    public void setActionLogIndex(long actionLogIndex)
    {
        model.setActionLogIndex(actionLogIndex);
    }


    /**
     * Sets the action time of this action log.
     *
     * @param actionTime the action time of this action log
     */
    @Override
    public void setActionTime(Date actionTime)
    {
        model.setActionTime(actionTime);
    }


    /**
     * Sets the comments of this action log.
     *
     * @param comments the comments of this action log
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this action log.
     *
     * @param companyId the company ID of this action log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the ip address of this action log.
     *
     * @param IPAddress the ip address of this action log
     */
    @Override
    public void setIPAddress(long IPAddress)
    {
        model.setIPAddress(IPAddress);
    }


    /**
     * Sets the operation of this action log.
     *
     * @param operation the operation of this action log
     */
    @Override
    public void setOperation(int operation)
    {
        model.setOperation(operation);
    }


    /**
     * Sets the primary key of this action log.
     *
     * @param primaryKey the primary key of this action log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reason of this action log.
     *
     * @param reason the reason of this action log
     */
    @Override
    public void setReason(String reason)
    {
        model.setReason(reason);
    }


    /**
     * Sets the record ID of this action log.
     *
     * @param recordId the record ID of this action log
     */
    @Override
    public void setRecordId(String recordId)
    {
        model.setRecordId(recordId);
    }


    /**
     * Sets the source ip of this action log.
     *
     * @param sourceIp the source ip of this action log
     */
    @Override
    public void setSourceIp(String sourceIp)
    {
        model.setSourceIp(sourceIp);
    }


    /**
     * Sets the table name of this action log.
     *
     * @param tableName the table name of this action log
     */
    @Override
    public void setTableName(String tableName)
    {
        model.setTableName(tableName);
    }


    /**
     * Sets the user ID of this action log.
     *
     * @param userId the user ID of this action log
     */
    @Override
    public void setUserId(String userId)
    {
        model.setUserId(userId);
    }


    @Override
    protected ActionLogWrapper wrap(ActionLog actionLog)
    {
        return new ActionLogWrapper(actionLog);
    }
}