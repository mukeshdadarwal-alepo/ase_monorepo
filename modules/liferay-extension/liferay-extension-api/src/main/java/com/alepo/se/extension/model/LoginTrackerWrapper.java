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
package com.alepo.se.extension.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link LoginTracker}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LoginTracker
 * @generated
 */
public class LoginTrackerWrapper extends BaseModelWrapper<LoginTracker> implements LoginTracker, ModelWrapper<LoginTracker>
{

    public LoginTrackerWrapper(LoginTracker loginTracker)
    {
        super(loginTracker);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("loginTrackerIndex", getLoginTrackerIndex());
        attributes.put("eventDate", getEventDate());
        attributes.put("userId", getUserId());
        attributes.put("host", getHost());
        attributes.put("status", getStatus());
        attributes.put("comments", getComments());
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
        Long loginTrackerIndex = (Long) attributes.get("loginTrackerIndex");
        if (loginTrackerIndex != null)
        {
            setLoginTrackerIndex(loginTrackerIndex);
        }
        Date eventDate = (Date) attributes.get("eventDate");
        if (eventDate != null)
        {
            setEventDate(eventDate);
        }
        String userId = (String) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        String host = (String) attributes.get("host");
        if (host != null)
        {
            setHost(host);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
    }


    /**
     * Returns the comments of this login tracker.
     *
     * @return the comments of this login tracker
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this login tracker.
     *
     * @return the company ID of this login tracker
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the event date of this login tracker.
     *
     * @return the event date of this login tracker
     */
    @Override
    public Date getEventDate()
    {
        return model.getEventDate();
    }


    /**
     * Returns the host of this login tracker.
     *
     * @return the host of this login tracker
     */
    @Override
    public String getHost()
    {
        return model.getHost();
    }


    /**
     * Returns the login tracker index of this login tracker.
     *
     * @return the login tracker index of this login tracker
     */
    @Override
    public long getLoginTrackerIndex()
    {
        return model.getLoginTrackerIndex();
    }


    /**
     * Returns the primary key of this login tracker.
     *
     * @return the primary key of this login tracker
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the status of this login tracker.
     *
     * @return the status of this login tracker
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the user ID of this login tracker.
     *
     * @return the user ID of this login tracker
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
     * Sets the comments of this login tracker.
     *
     * @param comments the comments of this login tracker
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this login tracker.
     *
     * @param companyId the company ID of this login tracker
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the event date of this login tracker.
     *
     * @param eventDate the event date of this login tracker
     */
    @Override
    public void setEventDate(Date eventDate)
    {
        model.setEventDate(eventDate);
    }


    /**
     * Sets the host of this login tracker.
     *
     * @param host the host of this login tracker
     */
    @Override
    public void setHost(String host)
    {
        model.setHost(host);
    }


    /**
     * Sets the login tracker index of this login tracker.
     *
     * @param loginTrackerIndex the login tracker index of this login tracker
     */
    @Override
    public void setLoginTrackerIndex(long loginTrackerIndex)
    {
        model.setLoginTrackerIndex(loginTrackerIndex);
    }


    /**
     * Sets the primary key of this login tracker.
     *
     * @param primaryKey the primary key of this login tracker
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the status of this login tracker.
     *
     * @param status the status of this login tracker
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the user ID of this login tracker.
     *
     * @param userId the user ID of this login tracker
     */
    @Override
    public void setUserId(String userId)
    {
        model.setUserId(userId);
    }


    @Override
    protected LoginTrackerWrapper wrap(LoginTracker loginTracker)
    {
        return new LoginTrackerWrapper(loginTracker);
    }
}