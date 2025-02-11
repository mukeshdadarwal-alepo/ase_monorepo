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
package com.alepo.se.notification.service.impl;

import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.service.base.EventLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Optional;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the event local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.notification.service.EventLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.notification.model.Event", service = AopService.class)
public class EventLocalServiceImpl extends EventLocalServiceBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.notification.service.EventLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.notification.service.EventLocalServiceUtil</code>.
     */
    @Override
    public Event addEvent(Event event)
    {
        event.setDisplayName(Optional.ofNullable(event.getDisplayName()).filter(displayName -> !displayName.isBlank()).orElse(StringPool.SPACE));
        return super.addEvent(event);
    }


    @Override
    public Event updateEvent(Event event)
    {
        event.setDisplayName(Optional.ofNullable(event.getDisplayName()).filter(displayName -> !displayName.isBlank()).orElse(StringPool.SPACE));
        return super.updateEvent(event);
    }


    public Event getEvent(String eventName) throws PortalException
    {
        Event event = (Event) eventPersistence.findByEventNameAndCompanyId(eventName, CompanyThreadLocal.getCompanyId());
        if (event == null)
        {
            throw new PortalException("Event does not exist for current company");
        }
        return event;
    }
}