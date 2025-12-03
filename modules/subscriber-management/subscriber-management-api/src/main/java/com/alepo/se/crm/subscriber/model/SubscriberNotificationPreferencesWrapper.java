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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriberNotificationPreferences}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferences
 * @generated
 */
public class SubscriberNotificationPreferencesWrapper extends BaseModelWrapper<SubscriberNotificationPreferences>
        implements
            ModelWrapper<SubscriberNotificationPreferences>,
            SubscriberNotificationPreferences
{

    public SubscriberNotificationPreferencesWrapper(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        super(subscriberNotificationPreferences);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("eventName", getEventName());
        attributes.put("subscriberIndex", getSubscriberIndex());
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
        String eventName = (String) attributes.get("eventName");
        if (eventName != null)
        {
            setEventName(eventName);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
    }


    /**
     * Returns the company ID of this subscriber notification preferences.
     *
     * @return the company ID of this subscriber notification preferences
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the event name of this subscriber notification preferences.
     *
     * @return the event name of this subscriber notification preferences
     */
    @Override
    public String getEventName()
    {
        return model.getEventName();
    }


    /**
     * Returns the primary key of this subscriber notification preferences.
     *
     * @return the primary key of this subscriber notification preferences
     */
    @Override
    public com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the subscriber index of this subscriber notification preferences.
     *
     * @return the subscriber index of this subscriber notification preferences
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this subscriber notification preferences.
     *
     * @param companyId the company ID of this subscriber notification preferences
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the event name of this subscriber notification preferences.
     *
     * @param eventName the event name of this subscriber notification preferences
     */
    @Override
    public void setEventName(String eventName)
    {
        model.setEventName(eventName);
    }


    /**
     * Sets the primary key of this subscriber notification preferences.
     *
     * @param primaryKey the primary key of this subscriber notification preferences
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the subscriber index of this subscriber notification preferences.
     *
     * @param subscriberIndex the subscriber index of this subscriber notification
     *            preferences
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected SubscriberNotificationPreferencesWrapper wrap(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        return new SubscriberNotificationPreferencesWrapper(subscriberNotificationPreferences);
    }
}