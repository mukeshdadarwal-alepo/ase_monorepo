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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PasswordHistoryService}.
 *
 * @author Brian Wing Shun Chan
 * @see PasswordHistoryService
 * @generated
 */
public class PasswordHistoryServiceWrapper implements PasswordHistoryService, ServiceWrapper<PasswordHistoryService>
{

    public PasswordHistoryServiceWrapper(PasswordHistoryService passwordHistoryService)
    {
        _passwordHistoryService = passwordHistoryService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _passwordHistoryService.getOSGiServiceIdentifier();
    }


    @Override
    public PasswordHistoryService getWrappedService()
    {
        return _passwordHistoryService;
    }


    @Override
    public void setWrappedService(PasswordHistoryService passwordHistoryService)
    {
        _passwordHistoryService = passwordHistoryService;
    }

    private PasswordHistoryService _passwordHistoryService;
}