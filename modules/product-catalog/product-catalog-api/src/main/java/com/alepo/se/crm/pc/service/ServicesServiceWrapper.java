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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ServicesService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesService
 * @generated
 */
public class ServicesServiceWrapper implements ServicesService, ServiceWrapper<ServicesService>
{

    public ServicesServiceWrapper(ServicesService servicesService)
    {
        _servicesService = servicesService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _servicesService.getOSGiServiceIdentifier();
    }


    @Override
    public ServicesService getWrappedService()
    {
        return _servicesService;
    }


    @Override
    public void setWrappedService(ServicesService servicesService)
    {
        _servicesService = servicesService;
    }

    private ServicesService _servicesService;
}