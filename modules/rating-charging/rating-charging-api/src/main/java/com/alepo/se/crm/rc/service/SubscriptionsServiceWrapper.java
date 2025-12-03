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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriptionsService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionsService
 * @generated
 */
public class SubscriptionsServiceWrapper implements ServiceWrapper<SubscriptionsService>, SubscriptionsService
{

    public SubscriptionsServiceWrapper(SubscriptionsService subscriptionsService)
    {
        _subscriptionsService = subscriptionsService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriptionsService.getOSGiServiceIdentifier();
    }


    @Override
    public SubscriptionsService getWrappedService()
    {
        return _subscriptionsService;
    }


    @Override
    public void setWrappedService(SubscriptionsService subscriptionsService)
    {
        _subscriptionsService = subscriptionsService;
    }

    private SubscriptionsService _subscriptionsService;
}