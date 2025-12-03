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
package com.alepo.se.notification.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link NotificationService}.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationService
 * @generated
 */
public class NotificationServiceWrapper implements NotificationService, ServiceWrapper<NotificationService>
{

    public NotificationServiceWrapper(NotificationService notificationService)
    {
        _notificationService = notificationService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _notificationService.getOSGiServiceIdentifier();
    }


    /**
     * Processes an array of TriggerRequest events and returns an array of TriggerResponse
     * objects. This method serves as the entry point for triggering and processing a
     * batch of events, each of which will receive an individual response indicating the
     * result of the processing.
     *
     * @param events An array of TriggerRequest objects representing the events to be
     *            processed.
     * @return An array of TriggerResponse objects corresponding to the input events, each
     *         containing the result of processing. @AIGeneratedComment.
     */
    @Override
    public com.alepo.notification.processors.vo.TriggerResponse[] trigger(com.alepo.notification.processors.vo.TriggerRequest[] events)
    {
        return _notificationService.trigger(events);
    }


    @Override
    public NotificationService getWrappedService()
    {
        return _notificationService;
    }


    @Override
    public void setWrappedService(NotificationService notificationService)
    {
        _notificationService = notificationService;
    }

    private NotificationService _notificationService;
}