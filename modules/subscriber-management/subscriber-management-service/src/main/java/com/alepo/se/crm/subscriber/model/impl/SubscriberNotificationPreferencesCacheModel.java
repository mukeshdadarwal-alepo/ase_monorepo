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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SubscriberNotificationPreferences in entity
 * cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberNotificationPreferencesCacheModel implements CacheModel<SubscriberNotificationPreferences>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberNotificationPreferencesCacheModel))
        {
            return false;
        }
        SubscriberNotificationPreferencesCacheModel subscriberNotificationPreferencesCacheModel = (SubscriberNotificationPreferencesCacheModel) object;
        if (subscriberNotificationPreferencesPK.equals(subscriberNotificationPreferencesCacheModel.subscriberNotificationPreferencesPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, subscriberNotificationPreferencesPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(7);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", eventName=");
        sb.append(eventName);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberNotificationPreferences toEntityModel()
    {
        SubscriberNotificationPreferencesImpl subscriberNotificationPreferencesImpl = new SubscriberNotificationPreferencesImpl();
        subscriberNotificationPreferencesImpl.setCompanyId(companyId);
        if (eventName == null)
        {
            subscriberNotificationPreferencesImpl.setEventName("");
        }
        else
        {
            subscriberNotificationPreferencesImpl.setEventName(eventName);
        }
        subscriberNotificationPreferencesImpl.setSubscriberIndex(subscriberIndex);
        subscriberNotificationPreferencesImpl.resetOriginalValues();
        return subscriberNotificationPreferencesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        eventName = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        subscriberNotificationPreferencesPK = new SubscriberNotificationPreferencesPK(eventName, subscriberIndex);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (eventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventName);
        }
        objectOutput.writeLong(subscriberIndex);
    }

    public long companyId;
    public String eventName;
    public long subscriberIndex;
    public transient SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK;
}