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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException;
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;
import com.alepo.se.crm.subscriber.service.base.SubscriberNotificationPreferencesLocalServiceBaseImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscriber notification preferences local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberNotificationPreferencesLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberNotificationPreferencesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences", service = AopService.class)
public class SubscriberNotificationPreferencesLocalServiceImpl extends SubscriberNotificationPreferencesLocalServiceBaseImpl
{

    /**
     * @param eventName
     * @param subscriberIndex
     * @return
     */
    public SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex)
    {
        try
        {
            return this.subscriberNotificationPreferencesPersistence.findByEventNameAndSubscriberIndex(eventName, subscriberIndex);
        }
        catch (NoSuchSubscriberNotificationPreferencesException | SystemException e)
        {
            return null;
        }
    }


    /**
     * @param eventName
     * @return
     */
    public List<SubscriberNotificationPreferences> findByEventName(String eventName)
    {
        try
        {
            return this.subscriberNotificationPreferencesPersistence.findByEventName(eventName);
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * @param SubscriberIndex
     * @return
     */
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long SubscriberIndex)
    {
        try
        {
            return this.subscriberNotificationPreferencesPersistence.findBySubscriberIndex(SubscriberIndex);
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * @param eventName
     * @param subscriberIndex
     * @throws SystemException
     * @throws PortalException
     */
    public SubscriberNotificationPreferences deleteSubNotificationPreferences(String eventName, long subscriberIndex)
            throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesPK primaryKey = new SubscriberNotificationPreferencesPK(eventName, subscriberIndex);
        return this.subscriberNotificationPreferencesLocalService.deleteSubscriberNotificationPreferences(primaryKey);
    }


    /**
     * @param eventName
     * @param subscriberIndex
     * @throws SystemException
     * @throws PortalException
     */
    public void addSubNotificationPreferences(String eventName, long subscriberIndex) throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesPK primaryKey = new SubscriberNotificationPreferencesPK(eventName, subscriberIndex);
        SubscriberNotificationPreferences subPrefes = subscriberNotificationPreferencesLocalService
                .createSubscriberNotificationPreferences(primaryKey);
        subPrefes.setSubscriberIndex(subscriberIndex);
        subPrefes.setEventName(eventName);
        this.subscriberNotificationPreferencesLocalService.addSubscriberNotificationPreferences(subPrefes);
    }
}