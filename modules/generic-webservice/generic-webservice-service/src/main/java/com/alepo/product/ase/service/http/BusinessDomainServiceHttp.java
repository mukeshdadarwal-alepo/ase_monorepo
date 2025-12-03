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
package com.alepo.product.ase.service.http;

import com.alepo.product.ase.service.BusinessDomainServiceUtil;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.HttpPrincipal;
import com.liferay.portal.kernel.service.http.TunnelUtil;
import com.liferay.portal.kernel.util.MethodHandler;
import com.liferay.portal.kernel.util.MethodKey;


/**
 * Provides the HTTP utility for the <code>BusinessDomainServiceUtil</code> service
 * utility. The static methods of this class calls the same methods of the service
 * utility. However, the signatures are different because it requires an additional
 * <code>HttpPrincipal</code> parameter.
 *
 * <p>
 * The benefits of using the HTTP utility is that it is fast and allows for tunneling
 * without the cost of serializing to text. The drawback is that it only works with Java.
 * </p>
 *
 * <p>
 * Set the property <b>tunnel.servlet.hosts.allowed</b> in portal.properties to configure
 * security.
 * </p>
 *
 * <p>
 * The HTTP utility is only generated for remote services.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainServiceSoap
 * @generated
 */
public class BusinessDomainServiceHttp
{

    public static com.alepo.product.ase.generic.Response ASE_BusinessService(HttpPrincipal httpPrincipal,
            com.alepo.product.ase.generic.Request request, String operation) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(BusinessDomainServiceUtil.class, "ASE_BusinessService", _ASE_BusinessServiceParameterTypes0);
            MethodHandler methodHandler = new MethodHandler(methodKey, request, operation);
            Object returnObj = null;
            try
            {
                returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
            }
            catch (Exception exception)
            {
                if (exception instanceof com.alepo.se.administrator.custom.exception.AlepoRollBackException)
                {
                    throw (com.alepo.se.administrator.custom.exception.AlepoRollBackException) exception;
                }
                throw new com.liferay.portal.kernel.exception.SystemException(exception);
            }
            return (com.alepo.product.ase.generic.Response) returnObj;
        }
        catch (com.liferay.portal.kernel.exception.SystemException systemException)
        {
            _log.error(systemException, systemException);
            throw systemException;
        }
    }


    public static java.util.Map<String, String> getConfigByGroup(HttpPrincipal httpPrincipal, String groupName)
    {
        try
        {
            MethodKey methodKey = new MethodKey(BusinessDomainServiceUtil.class, "getConfigByGroup", _getConfigByGroupParameterTypes1);
            MethodHandler methodHandler = new MethodHandler(methodKey, groupName);
            Object returnObj = null;
            try
            {
                returnObj = TunnelUtil.invoke(httpPrincipal, methodHandler);
            }
            catch (Exception exception)
            {
                throw new com.liferay.portal.kernel.exception.SystemException(exception);
            }
            return (java.util.Map<String, String>) returnObj;
        }
        catch (com.liferay.portal.kernel.exception.SystemException systemException)
        {
            _log.error(systemException, systemException);
            throw systemException;
        }
    }

    private static Log _log = LogFactoryUtil.getLog(BusinessDomainServiceHttp.class);
    private static final Class<?>[] _ASE_BusinessServiceParameterTypes0 = new Class[]{com.alepo.product.ase.generic.Request.class, String.class};
    private static final Class<?>[] _getConfigByGroupParameterTypes1 = new Class[]{String.class};
}