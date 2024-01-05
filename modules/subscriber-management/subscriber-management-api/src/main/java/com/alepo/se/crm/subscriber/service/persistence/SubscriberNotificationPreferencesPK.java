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
package com.alepo.se.crm.subscriber.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberNotificationPreferencesPK implements Comparable<SubscriberNotificationPreferencesPK>, Serializable
{

    public String eventName;
    public long subscriberIndex;


    public SubscriberNotificationPreferencesPK()
    {
    }


    public SubscriberNotificationPreferencesPK(String eventName, long subscriberIndex)
    {
        this.eventName = eventName;
        this.subscriberIndex = subscriberIndex;
    }


    public String getEventName()
    {
        return eventName;
    }


    public void setEventName(String eventName)
    {
        this.eventName = eventName;
    }


    public long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }


    @Override
    public int compareTo(SubscriberNotificationPreferencesPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        value = eventName.compareTo(pk.eventName);
        if (value != 0)
        {
            return value;
        }
        if (subscriberIndex < pk.subscriberIndex)
        {
            value = -1;
        }
        else if (subscriberIndex > pk.subscriberIndex)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        return 0;
    }


    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberNotificationPreferencesPK))
        {
            return false;
        }
        SubscriberNotificationPreferencesPK pk = (SubscriberNotificationPreferencesPK) object;
        if (eventName.equals(pk.eventName) && (subscriberIndex == pk.subscriberIndex))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    @Override
    public int hashCode()
    {
        int hashCode = 0;
        hashCode = HashUtil.hash(hashCode, eventName);
        hashCode = HashUtil.hash(hashCode, subscriberIndex);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("eventName=");
        sb.append(eventName);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append("}");
        return sb.toString();
    }
}