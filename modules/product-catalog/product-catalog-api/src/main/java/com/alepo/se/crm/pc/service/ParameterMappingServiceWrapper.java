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
 * Provides a wrapper for {@link ParameterMappingService}.
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMappingService
 * @generated
 */
public class ParameterMappingServiceWrapper implements ParameterMappingService, ServiceWrapper<ParameterMappingService>
{

    public ParameterMappingServiceWrapper(ParameterMappingService parameterMappingService)
    {
        _parameterMappingService = parameterMappingService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _parameterMappingService.getOSGiServiceIdentifier();
    }


    @Override
    public ParameterMappingService getWrappedService()
    {
        return _parameterMappingService;
    }


    @Override
    public void setWrappedService(ParameterMappingService parameterMappingService)
    {
        _parameterMappingService = parameterMappingService;
    }

    private ParameterMappingService _parameterMappingService;
}