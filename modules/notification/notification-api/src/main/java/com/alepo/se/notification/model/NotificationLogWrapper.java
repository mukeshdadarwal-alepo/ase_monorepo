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
package com.alepo.se.notification.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link NotificationLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationLog
 * @generated
 */
public class NotificationLogWrapper extends BaseModelWrapper<NotificationLog> implements ModelWrapper<NotificationLog>, NotificationLog
{

    public NotificationLogWrapper(NotificationLog notificationLog)
    {
        super(notificationLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("notificationLogId", getNotificationLogId());
        attributes.put("notificationId", getNotificationId());
        attributes.put("createdDate", getCreatedDate());
        attributes.put("processDate", getProcessDate());
        attributes.put("responseCode", getResponseCode());
        attributes.put("responseString", getResponseString());
        attributes.put("currentRetryCount", getCurrentRetryCount());
        attributes.put("contents", getContents());
        attributes.put("eventName", getEventName());
        attributes.put("eventTypeIndex", getEventTypeIndex());
        attributes.put("timeToLive", getTimeToLive());
        attributes.put("sync", isSync());
        attributes.put("serializedObj", getSerializedObj());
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
        Long notificationLogId = (Long) attributes.get("notificationLogId");
        if (notificationLogId != null)
        {
            setNotificationLogId(notificationLogId);
        }
        Long notificationId = (Long) attributes.get("notificationId");
        if (notificationId != null)
        {
            setNotificationId(notificationId);
        }
        Date createdDate = (Date) attributes.get("createdDate");
        if (createdDate != null)
        {
            setCreatedDate(createdDate);
        }
        Date processDate = (Date) attributes.get("processDate");
        if (processDate != null)
        {
            setProcessDate(processDate);
        }
        Integer responseCode = (Integer) attributes.get("responseCode");
        if (responseCode != null)
        {
            setResponseCode(responseCode);
        }
        String responseString = (String) attributes.get("responseString");
        if (responseString != null)
        {
            setResponseString(responseString);
        }
        Integer currentRetryCount = (Integer) attributes.get("currentRetryCount");
        if (currentRetryCount != null)
        {
            setCurrentRetryCount(currentRetryCount);
        }
        String contents = (String) attributes.get("contents");
        if (contents != null)
        {
            setContents(contents);
        }
        String eventName = (String) attributes.get("eventName");
        if (eventName != null)
        {
            setEventName(eventName);
        }
        Long eventTypeIndex = (Long) attributes.get("eventTypeIndex");
        if (eventTypeIndex != null)
        {
            setEventTypeIndex(eventTypeIndex);
        }
        Long timeToLive = (Long) attributes.get("timeToLive");
        if (timeToLive != null)
        {
            setTimeToLive(timeToLive);
        }
        Boolean sync = (Boolean) attributes.get("sync");
        if (sync != null)
        {
            setSync(sync);
        }
        String serializedObj = (String) attributes.get("serializedObj");
        if (serializedObj != null)
        {
            setSerializedObj(serializedObj);
        }
    }


    /**
     * Returns the company ID of this notification log.
     *
     * @return the company ID of this notification log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contents of this notification log.
     *
     * @return the contents of this notification log
     */
    @Override
    public String getContents()
    {
        return model.getContents();
    }


    /**
     * Returns the created date of this notification log.
     *
     * @return the created date of this notification log
     */
    @Override
    public Date getCreatedDate()
    {
        return model.getCreatedDate();
    }


    /**
     * Returns the current retry count of this notification log.
     *
     * @return the current retry count of this notification log
     */
    @Override
    public int getCurrentRetryCount()
    {
        return model.getCurrentRetryCount();
    }


    /**
     * Returns the event name of this notification log.
     *
     * @return the event name of this notification log
     */
    @Override
    public String getEventName()
    {
        return model.getEventName();
    }


    /**
     * Returns the event type index of this notification log.
     *
     * @return the event type index of this notification log
     */
    @Override
    public long getEventTypeIndex()
    {
        return model.getEventTypeIndex();
    }


    /**
     * Returns the notification ID of this notification log.
     *
     * @return the notification ID of this notification log
     */
    @Override
    public long getNotificationId()
    {
        return model.getNotificationId();
    }


    /**
     * Returns the notification log ID of this notification log.
     *
     * @return the notification log ID of this notification log
     */
    @Override
    public long getNotificationLogId()
    {
        return model.getNotificationLogId();
    }


    /**
     * Returns the primary key of this notification log.
     *
     * @return the primary key of this notification log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the process date of this notification log.
     *
     * @return the process date of this notification log
     */
    @Override
    public Date getProcessDate()
    {
        return model.getProcessDate();
    }


    /**
     * Returns the response code of this notification log.
     *
     * @return the response code of this notification log
     */
    @Override
    public int getResponseCode()
    {
        return model.getResponseCode();
    }


    /**
     * Returns the response string of this notification log.
     *
     * @return the response string of this notification log
     */
    @Override
    public String getResponseString()
    {
        return model.getResponseString();
    }


    /**
     * Returns the serialized obj of this notification log.
     *
     * @return the serialized obj of this notification log
     */
    @Override
    public String getSerializedObj()
    {
        return model.getSerializedObj();
    }


    /**
     * Returns the sync of this notification log.
     *
     * @return the sync of this notification log
     */
    @Override
    public boolean getSync()
    {
        return model.getSync();
    }


    /**
     * Returns the time to live of this notification log.
     *
     * @return the time to live of this notification log
     */
    @Override
    public long getTimeToLive()
    {
        return model.getTimeToLive();
    }


    /**
     * Returns <code>true</code> if this notification log is sync.
     *
     * @return <code>true</code> if this notification log is sync; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isSync()
    {
        return model.isSync();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this notification log.
     *
     * @param companyId the company ID of this notification log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contents of this notification log.
     *
     * @param contents the contents of this notification log
     */
    @Override
    public void setContents(String contents)
    {
        model.setContents(contents);
    }


    /**
     * Sets the created date of this notification log.
     *
     * @param createdDate the created date of this notification log
     */
    @Override
    public void setCreatedDate(Date createdDate)
    {
        model.setCreatedDate(createdDate);
    }


    /**
     * Sets the current retry count of this notification log.
     *
     * @param currentRetryCount the current retry count of this notification log
     */
    @Override
    public void setCurrentRetryCount(int currentRetryCount)
    {
        model.setCurrentRetryCount(currentRetryCount);
    }


    /**
     * Sets the event name of this notification log.
     *
     * @param eventName the event name of this notification log
     */
    @Override
    public void setEventName(String eventName)
    {
        model.setEventName(eventName);
    }


    /**
     * Sets the event type index of this notification log.
     *
     * @param eventTypeIndex the event type index of this notification log
     */
    @Override
    public void setEventTypeIndex(long eventTypeIndex)
    {
        model.setEventTypeIndex(eventTypeIndex);
    }


    /**
     * Sets the notification ID of this notification log.
     *
     * @param notificationId the notification ID of this notification log
     */
    @Override
    public void setNotificationId(long notificationId)
    {
        model.setNotificationId(notificationId);
    }


    /**
     * Sets the notification log ID of this notification log.
     *
     * @param notificationLogId the notification log ID of this notification log
     */
    @Override
    public void setNotificationLogId(long notificationLogId)
    {
        model.setNotificationLogId(notificationLogId);
    }


    /**
     * Sets the primary key of this notification log.
     *
     * @param primaryKey the primary key of this notification log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the process date of this notification log.
     *
     * @param processDate the process date of this notification log
     */
    @Override
    public void setProcessDate(Date processDate)
    {
        model.setProcessDate(processDate);
    }


    /**
     * Sets the response code of this notification log.
     *
     * @param responseCode the response code of this notification log
     */
    @Override
    public void setResponseCode(int responseCode)
    {
        model.setResponseCode(responseCode);
    }


    /**
     * Sets the response string of this notification log.
     *
     * @param responseString the response string of this notification log
     */
    @Override
    public void setResponseString(String responseString)
    {
        model.setResponseString(responseString);
    }


    /**
     * Sets the serialized obj of this notification log.
     *
     * @param serializedObj the serialized obj of this notification log
     */
    @Override
    public void setSerializedObj(String serializedObj)
    {
        model.setSerializedObj(serializedObj);
    }


    /**
     * Sets whether this notification log is sync.
     *
     * @param sync the sync of this notification log
     */
    @Override
    public void setSync(boolean sync)
    {
        model.setSync(sync);
    }


    /**
     * Sets the time to live of this notification log.
     *
     * @param timeToLive the time to live of this notification log
     */
    @Override
    public void setTimeToLive(long timeToLive)
    {
        model.setTimeToLive(timeToLive);
    }


    @Override
    protected NotificationLogWrapper wrap(NotificationLog notificationLog)
    {
        return new NotificationLogWrapper(notificationLog);
    }
}