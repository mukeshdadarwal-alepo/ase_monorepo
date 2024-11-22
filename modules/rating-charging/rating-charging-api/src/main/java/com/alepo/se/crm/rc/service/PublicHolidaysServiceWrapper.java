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
 * Provides a wrapper for {@link PublicHolidaysService}.
 *
 * @author Brian Wing Shun Chan
 * @see PublicHolidaysService
 * @generated
 */
public class PublicHolidaysServiceWrapper implements PublicHolidaysService, ServiceWrapper<PublicHolidaysService>
{

    public PublicHolidaysServiceWrapper(PublicHolidaysService publicHolidaysService)
    {
        _publicHolidaysService = publicHolidaysService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _publicHolidaysService.getOSGiServiceIdentifier();
    }


    @Override
    public PublicHolidaysService getWrappedService()
    {
        return _publicHolidaysService;
    }


    @Override
    public void setWrappedService(PublicHolidaysService publicHolidaysService)
    {
        _publicHolidaysService = publicHolidaysService;
    }

    private PublicHolidaysService _publicHolidaysService;
}