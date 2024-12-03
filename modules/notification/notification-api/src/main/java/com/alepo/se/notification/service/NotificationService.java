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

import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.jsonwebservice.JSONWebService;
import com.liferay.portal.kernel.security.access.control.AccessControlled;
import com.liferay.portal.kernel.service.BaseService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the remote service interface for Notification. Methods of this service are
 * expected to have security checks based on the propagated JAAS credentials because this
 * service can be accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationServiceUtil
 * @generated
 */
@AccessControlled
@JSONWebService
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface NotificationService extends BaseService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.notification.service.impl.NotificationServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the notification remote service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * NotificationServiceUtil} if injection and service tracking are not available.
     */
    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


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
    public TriggerResponse[] trigger(TriggerRequest[] events);
}