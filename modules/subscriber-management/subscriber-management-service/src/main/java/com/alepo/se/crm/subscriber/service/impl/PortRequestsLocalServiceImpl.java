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

import com.alepo.se.crm.subscriber.model.PortRequests;
import com.alepo.se.crm.subscriber.service.base.PortRequestsLocalServiceBaseImpl;

import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;

import java.util.Date;
import java.util.UUID;


/**
 * The implementation of the port requests local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.PortRequestsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortRequestsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.PortRequests", service = AopService.class)
public class PortRequestsLocalServiceImpl extends PortRequestsLocalServiceBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.PortRequestsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.PortRequestsLocalServiceUtil</code>.
     */
    @Override
    public PortRequests addPortRequests(PortRequests portRequests)
    {
        Date currentDate = new Date();
        portRequests.setRequestedPortDate(currentDate);
        portRequests.setLastModifiedDate(currentDate);
        portRequests.setTransactionId(UUID.randomUUID().toString());
        return super.addPortRequests(portRequests);
    }


    public PortRequests getPortRequestsByNumbertoPort(String NumberToPort)
    {
        return portRequestsPersistence.fetchByNumberToPort(NumberToPort);
    }


    /**
     * Retrieves port request details for a given subscriber ID.
     *
     * @param SubscriberId The unique identifier of the subscriber to fetch port request
     *            for
     * @return PortRequests object containing the port request details if found, null
     *         otherwise
     */
    public PortRequests getPortRequestsBySubscriberId(String SubscriberId)
    {
        return portRequestsPersistence.fetchBySubscriberId(SubscriberId);
    }
}