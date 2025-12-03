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
 * Provides a wrapper for {@link FunctionalDomainService}.
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomainService
 * @generated
 */
public class FunctionalDomainServiceWrapper implements FunctionalDomainService, ServiceWrapper<FunctionalDomainService>
{

    public FunctionalDomainServiceWrapper(FunctionalDomainService functionalDomainService)
    {
        _functionalDomainService = functionalDomainService;
    }


    @Override
    public com.alepo.product.ase.generic.Response addUserExt(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.addUserExt(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response deleteUser(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, Exception
    {
        return _functionalDomainService.deleteUser(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response getEnum(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.getEnum(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response getFailedLogins(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.getFailedLogins(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response getOnlineSessions(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.getOnlineSessions(argVO);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _functionalDomainService.getOSGiServiceIdentifier();
    }


    @Override
    public com.alepo.product.ase.generic.Response listAccountLog(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.listAccountLog(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response process(com.alepo.product.ase.generic.Request request, String operation)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.process(request, operation);
    }


    @Override
    public com.alepo.product.ase.generic.Response readUserDetailsExt(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.readUserDetailsExt(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response terminateSession(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.terminateSession(argVO);
    }


    @Override
    public com.alepo.product.ase.generic.Response updateUserDetailsExt(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _functionalDomainService.updateUserDetailsExt(argVO);
    }


    @Override
    public FunctionalDomainService getWrappedService()
    {
        return _functionalDomainService;
    }


    @Override
    public void setWrappedService(FunctionalDomainService functionalDomainService)
    {
        _functionalDomainService = functionalDomainService;
    }

    private FunctionalDomainService _functionalDomainService;
}