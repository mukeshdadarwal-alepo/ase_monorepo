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
 * Provides a wrapper for {@link AffiliatePlanService}.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatePlanService
 * @generated
 */
public class AffiliatePlanServiceWrapper implements AffiliatePlanService, ServiceWrapper<AffiliatePlanService>
{

    public AffiliatePlanServiceWrapper(AffiliatePlanService affiliatePlanService)
    {
        _affiliatePlanService = affiliatePlanService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _affiliatePlanService.getOSGiServiceIdentifier();
    }


    @Override
    public AffiliatePlanService getWrappedService()
    {
        return _affiliatePlanService;
    }


    @Override
    public void setWrappedService(AffiliatePlanService affiliatePlanService)
    {
        _affiliatePlanService = affiliatePlanService;
    }

    private AffiliatePlanService _affiliatePlanService;
}