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
 * This class is a wrapper for {@link NotificationObj}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationObj
 * @generated
 */
public class NotificationObjWrapper extends BaseModelWrapper<NotificationObj> implements ModelWrapper<NotificationObj>, NotificationObj
{

    public NotificationObjWrapper(NotificationObj notificationObj)
    {
        super(notificationObj);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("notificationId", getNotificationId());
        attributes.put("contents", getContents());
        attributes.put("createdDate", getCreatedDate());
        attributes.put("lastProcessDate", getLastProcessDate());
        attributes.put("responseCode", getResponseCode());
        attributes.put("responseString", getResponseString());
        attributes.put("retryCount", getRetryCount());
        attributes.put("timetolive", getTimetolive());
        attributes.put("sync", isSync());
        attributes.put("eventName", getEventName());
        attributes.put("eventTypeIndex", getEventTypeIndex());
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
        Long notificationId = (Long) attributes.get("notificationId");
        if (notificationId != null)
        {
            setNotificationId(notificationId);
        }
        String contents = (String) attributes.get("contents");
        if (contents != null)
        {
            setContents(contents);
        }
        Date createdDate = (Date) attributes.get("createdDate");
        if (createdDate != null)
        {
            setCreatedDate(createdDate);
        }
        Date lastProcessDate = (Date) attributes.get("lastProcessDate");
        if (lastProcessDate != null)
        {
            setLastProcessDate(lastProcessDate);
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
        Integer retryCount = (Integer) attributes.get("retryCount");
        if (retryCount != null)
        {
            setRetryCount(retryCount);
        }
        Long timetolive = (Long) attributes.get("timetolive");
        if (timetolive != null)
        {
            setTimetolive(timetolive);
        }
        Boolean sync = (Boolean) attributes.get("sync");
        if (sync != null)
        {
            setSync(sync);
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
        String serializedObj = (String) attributes.get("serializedObj");
        if (serializedObj != null)
        {
            setSerializedObj(serializedObj);
        }
    }


    /**
     * Returns the company ID of this notification obj.
     *
     * @return the company ID of this notification obj
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contents of this notification obj.
     *
     * @return the contents of this notification obj
     */
    @Override
    public String getContents()
    {
        return model.getContents();
    }


    /**
     * Returns the created date of this notification obj.
     *
     * @return the created date of this notification obj
     */
    @Override
    public Date getCreatedDate()
    {
        return model.getCreatedDate();
    }


    /**
     * Returns the event name of this notification obj.
     *
     * @return the event name of this notification obj
     */
    @Override
    public String getEventName()
    {
        return model.getEventName();
    }


    /**
     * Returns the event type index of this notification obj.
     *
     * @return the event type index of this notification obj
     */
    @Override
    public long getEventTypeIndex()
    {
        return model.getEventTypeIndex();
    }


    /**
     * Returns the last process date of this notification obj.
     *
     * @return the last process date of this notification obj
     */
    @Override
    public Date getLastProcessDate()
    {
        return model.getLastProcessDate();
    }


    /**
     * Returns the notification ID of this notification obj.
     *
     * @return the notification ID of this notification obj
     */
    @Override
    public long getNotificationId()
    {
        return model.getNotificationId();
    }


    /**
     * Returns the primary key of this notification obj.
     *
     * @return the primary key of this notification obj
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the response code of this notification obj.
     *
     * @return the response code of this notification obj
     */
    @Override
    public int getResponseCode()
    {
        return model.getResponseCode();
    }


    /**
     * Returns the response string of this notification obj.
     *
     * @return the response string of this notification obj
     */
    @Override
    public String getResponseString()
    {
        return model.getResponseString();
    }


    /**
     * Returns the retry count of this notification obj.
     *
     * @return the retry count of this notification obj
     */
    @Override
    public int getRetryCount()
    {
        return model.getRetryCount();
    }


    /**
     * Returns the serialized obj of this notification obj.
     *
     * @return the serialized obj of this notification obj
     */
    @Override
    public String getSerializedObj()
    {
        return model.getSerializedObj();
    }


    /**
     * Returns the sync of this notification obj.
     *
     * @return the sync of this notification obj
     */
    @Override
    public boolean getSync()
    {
        return model.getSync();
    }


    /**
     * Returns the timetolive of this notification obj.
     *
     * @return the timetolive of this notification obj
     */
    @Override
    public long getTimetolive()
    {
        return model.getTimetolive();
    }


    /**
     * Returns <code>true</code> if this notification obj is sync.
     *
     * @return <code>true</code> if this notification obj is sync; <code>false</code>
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
     * Sets the company ID of this notification obj.
     *
     * @param companyId the company ID of this notification obj
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contents of this notification obj.
     *
     * @param contents the contents of this notification obj
     */
    @Override
    public void setContents(String contents)
    {
        model.setContents(contents);
    }


    /**
     * Sets the created date of this notification obj.
     *
     * @param createdDate the created date of this notification obj
     */
    @Override
    public void setCreatedDate(Date createdDate)
    {
        model.setCreatedDate(createdDate);
    }


    /**
     * Sets the event name of this notification obj.
     *
     * @param eventName the event name of this notification obj
     */
    @Override
    public void setEventName(String eventName)
    {
        model.setEventName(eventName);
    }


    /**
     * Sets the event type index of this notification obj.
     *
     * @param eventTypeIndex the event type index of this notification obj
     */
    @Override
    public void setEventTypeIndex(long eventTypeIndex)
    {
        model.setEventTypeIndex(eventTypeIndex);
    }


    /**
     * Sets the last process date of this notification obj.
     *
     * @param lastProcessDate the last process date of this notification obj
     */
    @Override
    public void setLastProcessDate(Date lastProcessDate)
    {
        model.setLastProcessDate(lastProcessDate);
    }


    /**
     * Sets the notification ID of this notification obj.
     *
     * @param notificationId the notification ID of this notification obj
     */
    @Override
    public void setNotificationId(long notificationId)
    {
        model.setNotificationId(notificationId);
    }


    /**
     * Sets the primary key of this notification obj.
     *
     * @param primaryKey the primary key of this notification obj
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the response code of this notification obj.
     *
     * @param responseCode the response code of this notification obj
     */
    @Override
    public void setResponseCode(int responseCode)
    {
        model.setResponseCode(responseCode);
    }


    /**
     * Sets the response string of this notification obj.
     *
     * @param responseString the response string of this notification obj
     */
    @Override
    public void setResponseString(String responseString)
    {
        model.setResponseString(responseString);
    }


    /**
     * Sets the retry count of this notification obj.
     *
     * @param retryCount the retry count of this notification obj
     */
    @Override
    public void setRetryCount(int retryCount)
    {
        model.setRetryCount(retryCount);
    }


    /**
     * Sets the serialized obj of this notification obj.
     *
     * @param serializedObj the serialized obj of this notification obj
     */
    @Override
    public void setSerializedObj(String serializedObj)
    {
        model.setSerializedObj(serializedObj);
    }


    /**
     * Sets whether this notification obj is sync.
     *
     * @param sync the sync of this notification obj
     */
    @Override
    public void setSync(boolean sync)
    {
        model.setSync(sync);
    }


    /**
     * Sets the timetolive of this notification obj.
     *
     * @param timetolive the timetolive of this notification obj
     */
    @Override
    public void setTimetolive(long timetolive)
    {
        model.setTimetolive(timetolive);
    }


    @Override
    protected NotificationObjWrapper wrap(NotificationObj notificationObj)
    {
        return new NotificationObjWrapper(notificationObj);
    }
}