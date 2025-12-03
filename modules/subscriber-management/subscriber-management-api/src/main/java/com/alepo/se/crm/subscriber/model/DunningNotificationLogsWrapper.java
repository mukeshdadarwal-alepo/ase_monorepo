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
 * This class is a wrapper for {@link DunningNotificationLogs}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DunningNotificationLogs
 * @generated
 */
public class DunningNotificationLogsWrapper extends BaseModelWrapper<DunningNotificationLogs>
        implements
            DunningNotificationLogs,
            ModelWrapper<DunningNotificationLogs>
{

    public DunningNotificationLogsWrapper(DunningNotificationLogs dunningNotificationLogs)
    {
        super(dunningNotificationLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("notificationLogIndex", getNotificationLogIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("hotLineStatus", getHotLineStatus());
        attributes.put("timeStamp", getTimeStamp());
        attributes.put("isAcknowledged", getIsAcknowledged());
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
        Long notificationLogIndex = (Long) attributes.get("notificationLogIndex");
        if (notificationLogIndex != null)
        {
            setNotificationLogIndex(notificationLogIndex);
        }
        Integer userIndex = (Integer) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Integer hotLineStatus = (Integer) attributes.get("hotLineStatus");
        if (hotLineStatus != null)
        {
            setHotLineStatus(hotLineStatus);
        }
        Date timeStamp = (Date) attributes.get("timeStamp");
        if (timeStamp != null)
        {
            setTimeStamp(timeStamp);
        }
        Integer isAcknowledged = (Integer) attributes.get("isAcknowledged");
        if (isAcknowledged != null)
        {
            setIsAcknowledged(isAcknowledged);
        }
    }


    /**
     * Returns the company ID of this dunning notification logs.
     *
     * @return the company ID of this dunning notification logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the hot line status of this dunning notification logs.
     *
     * @return the hot line status of this dunning notification logs
     */
    @Override
    public int getHotLineStatus()
    {
        return model.getHotLineStatus();
    }


    /**
     * Returns the is acknowledged of this dunning notification logs.
     *
     * @return the is acknowledged of this dunning notification logs
     */
    @Override
    public int getIsAcknowledged()
    {
        return model.getIsAcknowledged();
    }


    /**
     * Returns the notification log index of this dunning notification logs.
     *
     * @return the notification log index of this dunning notification logs
     */
    @Override
    public long getNotificationLogIndex()
    {
        return model.getNotificationLogIndex();
    }


    /**
     * Returns the primary key of this dunning notification logs.
     *
     * @return the primary key of this dunning notification logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the time stamp of this dunning notification logs.
     *
     * @return the time stamp of this dunning notification logs
     */
    @Override
    public Date getTimeStamp()
    {
        return model.getTimeStamp();
    }


    /**
     * Returns the user index of this dunning notification logs.
     *
     * @return the user index of this dunning notification logs
     */
    @Override
    public int getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this dunning notification logs.
     *
     * @param companyId the company ID of this dunning notification logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the hot line status of this dunning notification logs.
     *
     * @param hotLineStatus the hot line status of this dunning notification logs
     */
    @Override
    public void setHotLineStatus(int hotLineStatus)
    {
        model.setHotLineStatus(hotLineStatus);
    }


    /**
     * Sets the is acknowledged of this dunning notification logs.
     *
     * @param isAcknowledged the is acknowledged of this dunning notification logs
     */
    @Override
    public void setIsAcknowledged(int isAcknowledged)
    {
        model.setIsAcknowledged(isAcknowledged);
    }


    /**
     * Sets the notification log index of this dunning notification logs.
     *
     * @param notificationLogIndex the notification log index of this dunning notification
     *            logs
     */
    @Override
    public void setNotificationLogIndex(long notificationLogIndex)
    {
        model.setNotificationLogIndex(notificationLogIndex);
    }


    /**
     * Sets the primary key of this dunning notification logs.
     *
     * @param primaryKey the primary key of this dunning notification logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the time stamp of this dunning notification logs.
     *
     * @param timeStamp the time stamp of this dunning notification logs
     */
    @Override
    public void setTimeStamp(Date timeStamp)
    {
        model.setTimeStamp(timeStamp);
    }


    /**
     * Sets the user index of this dunning notification logs.
     *
     * @param userIndex the user index of this dunning notification logs
     */
    @Override
    public void setUserIndex(int userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected DunningNotificationLogsWrapper wrap(DunningNotificationLogs dunningNotificationLogs)
    {
        return new DunningNotificationLogsWrapper(dunningNotificationLogs);
    }
}