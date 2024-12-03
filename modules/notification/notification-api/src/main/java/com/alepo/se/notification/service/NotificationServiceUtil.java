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

/**
 * Provides the remote service utility for Notification. This utility wraps
 * <code>com.alepo.se.notification.service.impl.NotificationServiceImpl</code> and is an
 * access point for service operations in application layer code running on a remote
 * server. Methods of this service are expected to have security checks based on the
 * propagated JAAS credentials because this service can be accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationService
 * @generated
 */
public class NotificationServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.notification.service.impl.NotificationServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static java.lang.String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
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
    public static com.alepo.notification.processors.vo.TriggerResponse[] trigger(com.alepo.notification.processors.vo.TriggerRequest[] events)
    {
        return getService().trigger(events);
    }


    public static NotificationService getService()
    {
        return _service;
    }

    private static volatile NotificationService _service;
}