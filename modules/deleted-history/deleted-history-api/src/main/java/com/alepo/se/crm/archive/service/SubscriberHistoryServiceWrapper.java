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
package com.alepo.se.crm.archive.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriberHistoryService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHistoryService
 * @generated
 */
public class SubscriberHistoryServiceWrapper implements ServiceWrapper<SubscriberHistoryService>, SubscriberHistoryService
{

    public SubscriberHistoryServiceWrapper(SubscriberHistoryService subscriberHistoryService)
    {
        _subscriberHistoryService = subscriberHistoryService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberHistoryService.getOSGiServiceIdentifier();
    }


    @Override
    public SubscriberHistoryService getWrappedService()
    {
        return _subscriberHistoryService;
    }


    @Override
    public void setWrappedService(SubscriberHistoryService subscriberHistoryService)
    {
        _subscriberHistoryService = subscriberHistoryService;
    }

    private SubscriberHistoryService _subscriberHistoryService;
}