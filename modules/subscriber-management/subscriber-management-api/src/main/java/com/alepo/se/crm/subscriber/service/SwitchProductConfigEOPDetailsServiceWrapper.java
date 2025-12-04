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
 * Provides a wrapper for {@link SwitchProductConfigEOPDetailsService}.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsService
 * @generated
 */
public class SwitchProductConfigEOPDetailsServiceWrapper
        implements
            ServiceWrapper<SwitchProductConfigEOPDetailsService>,
            SwitchProductConfigEOPDetailsService
{

    public SwitchProductConfigEOPDetailsServiceWrapper(SwitchProductConfigEOPDetailsService switchProductConfigEOPDetailsService)
    {
        _switchProductConfigEOPDetailsService = switchProductConfigEOPDetailsService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _switchProductConfigEOPDetailsService.getOSGiServiceIdentifier();
    }


    @Override
    public SwitchProductConfigEOPDetailsService getWrappedService()
    {
        return _switchProductConfigEOPDetailsService;
    }


    @Override
    public void setWrappedService(SwitchProductConfigEOPDetailsService switchProductConfigEOPDetailsService)
    {
        _switchProductConfigEOPDetailsService = switchProductConfigEOPDetailsService;
    }

    private SwitchProductConfigEOPDetailsService _switchProductConfigEOPDetailsService;
}