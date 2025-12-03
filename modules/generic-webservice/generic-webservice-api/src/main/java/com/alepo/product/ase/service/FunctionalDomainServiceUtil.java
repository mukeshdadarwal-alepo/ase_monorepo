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

/**
 * Provides the remote service utility for FunctionalDomain. This utility wraps
 * <code>com.alepo.product.ase.service.impl.FunctionalDomainServiceImpl</code> and is an
 * access point for service operations in application layer code running on a remote
 * server. Methods of this service are expected to have security checks based on the
 * propagated JAAS credentials because this service can be accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomainService
 * @generated
 */
public class FunctionalDomainServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.product.ase.service.impl.FunctionalDomainServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    public static com.alepo.product.ase.generic.Response addUserExt(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().addUserExt(argVO);
    }


    public static com.alepo.product.ase.generic.Response deleteUser(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, java.lang.Exception
    {
        return getService().deleteUser(argVO);
    }


    public static com.alepo.product.ase.generic.Response getEnum(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getEnum(argVO);
    }


    public static com.alepo.product.ase.generic.Response getFailedLogins(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getFailedLogins(argVO);
    }


    public static com.alepo.product.ase.generic.Response getOnlineSessions(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getOnlineSessions(argVO);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static java.lang.String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    public static com.alepo.product.ase.generic.Response listAccountLog(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().listAccountLog(argVO);
    }


    public static com.alepo.product.ase.generic.Response process(com.alepo.product.ase.generic.Request request, java.lang.String operation)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().process(request, operation);
    }


    public static com.alepo.product.ase.generic.Response readUserDetailsExt(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().readUserDetailsExt(argVO);
    }


    public static com.alepo.product.ase.generic.Response terminateSession(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().terminateSession(argVO);
    }


    public static com.alepo.product.ase.generic.Response updateUserDetailsExt(com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().updateUserDetailsExt(argVO);
    }


    public static FunctionalDomainService getService()
    {
        return _service;
    }

    private static volatile FunctionalDomainService _service;
}