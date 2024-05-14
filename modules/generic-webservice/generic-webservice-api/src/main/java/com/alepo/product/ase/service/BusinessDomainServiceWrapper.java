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
package com.alepo.product.ase.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BusinessDomainService}.
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainService
 * @generated
 */
public class BusinessDomainServiceWrapper implements BusinessDomainService, ServiceWrapper<BusinessDomainService>
{

    public BusinessDomainServiceWrapper(BusinessDomainService businessDomainService)
    {
        _businessDomainService = businessDomainService;
    }


    @Override
    public com.alepo.product.ase.generic.Response ASE_BusinessService(com.alepo.product.ase.generic.Request request, String operation)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _businessDomainService.ASE_BusinessService(request, operation);
    }


    @Override
    public java.util.Map<String, String> getConfigByGroup(String groupName)
    {
        return _businessDomainService.getConfigByGroup(groupName);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _businessDomainService.getOSGiServiceIdentifier();
    }


    @Override
    public BusinessDomainService getWrappedService()
    {
        return _businessDomainService;
    }


    @Override
    public void setWrappedService(BusinessDomainService businessDomainService)
    {
        _businessDomainService = businessDomainService;
    }

    private BusinessDomainService _businessDomainService;
}