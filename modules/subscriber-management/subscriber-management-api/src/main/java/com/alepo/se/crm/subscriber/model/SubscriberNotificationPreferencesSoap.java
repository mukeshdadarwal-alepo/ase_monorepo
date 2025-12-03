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

import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriberNotificationPreferencesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberNotificationPreferencesSoap implements Serializable
{

    public static SubscriberNotificationPreferencesSoap toSoapModel(SubscriberNotificationPreferences model)
    {
        SubscriberNotificationPreferencesSoap soapModel = new SubscriberNotificationPreferencesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEventName(model.getEventName());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        return soapModel;
    }


    public static SubscriberNotificationPreferencesSoap[] toSoapModels(SubscriberNotificationPreferences[] models)
    {
        SubscriberNotificationPreferencesSoap[] soapModels = new SubscriberNotificationPreferencesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberNotificationPreferencesSoap[][] toSoapModels(SubscriberNotificationPreferences[][] models)
    {
        SubscriberNotificationPreferencesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberNotificationPreferencesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberNotificationPreferencesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberNotificationPreferencesSoap[] toSoapModels(List<SubscriberNotificationPreferences> models)
    {
        List<SubscriberNotificationPreferencesSoap> soapModels = new ArrayList<SubscriberNotificationPreferencesSoap>(models.size());
        for (SubscriberNotificationPreferences model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberNotificationPreferencesSoap[soapModels.size()]);
    }


    public SubscriberNotificationPreferencesSoap()
    {
    }


    public SubscriberNotificationPreferencesPK getPrimaryKey()
    {
        return new SubscriberNotificationPreferencesPK(_eventName, _subscriberIndex);
    }


    public void setPrimaryKey(SubscriberNotificationPreferencesPK pk)
    {
        setEventName(pk.eventName);
        setSubscriberIndex(pk.subscriberIndex);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getEventName()
    {
        return _eventName;
    }


    public void setEventName(String eventName)
    {
        _eventName = eventName;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }

    private long _companyId;
    private String _eventName;
    private long _subscriberIndex;
}