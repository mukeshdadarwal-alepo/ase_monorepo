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

import com.alepo.product.ase.service.FunctionalDomainServiceUtil;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.HttpPrincipal;
import com.liferay.portal.kernel.service.http.TunnelUtil;
import com.liferay.portal.kernel.util.MethodHandler;
import com.liferay.portal.kernel.util.MethodKey;


/**
 * Provides the HTTP utility for the <code>FunctionalDomainServiceUtil</code> service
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
 * @see FunctionalDomainServiceSoap
 * @generated
 */
public class FunctionalDomainServiceHttp
{

    public static com.alepo.product.ase.generic.Response process(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request request,
            String operation) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "process", _processParameterTypes0);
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


    public static com.alepo.product.ase.generic.Response getEnum(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "getEnum", _getEnumParameterTypes1);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response terminateSession(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "terminateSession", _terminateSessionParameterTypes2);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response getFailedLogins(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "getFailedLogins", _getFailedLoginsParameterTypes3);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response listAccountLog(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "listAccountLog", _listAccountLogParameterTypes4);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response getOnlineSessions(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "getOnlineSessions", _getOnlineSessionsParameterTypes5);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response addUserExt(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "addUserExt", _addUserExtParameterTypes6);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response readUserDetailsExt(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "readUserDetailsExt", _readUserDetailsExtParameterTypes7);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response updateUserDetailsExt(HttpPrincipal httpPrincipal,
            com.alepo.product.ase.generic.Request argVO) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "updateUserDetailsExt", _updateUserDetailsExtParameterTypes8);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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


    public static com.alepo.product.ase.generic.Response deleteUser(HttpPrincipal httpPrincipal, com.alepo.product.ase.generic.Request argVO)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, Exception
    {
        try
        {
            MethodKey methodKey = new MethodKey(FunctionalDomainServiceUtil.class, "deleteUser", _deleteUserParameterTypes9);
            MethodHandler methodHandler = new MethodHandler(methodKey, argVO);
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
                if (exception instanceof Exception)
                {
                    throw (Exception) exception;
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

    private static Log _log = LogFactoryUtil.getLog(FunctionalDomainServiceHttp.class);
    private static final Class<?>[] _processParameterTypes0 = new Class[]{com.alepo.product.ase.generic.Request.class, String.class};
    private static final Class<?>[] _getEnumParameterTypes1 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _terminateSessionParameterTypes2 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _getFailedLoginsParameterTypes3 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _listAccountLogParameterTypes4 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _getOnlineSessionsParameterTypes5 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _addUserExtParameterTypes6 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _readUserDetailsExtParameterTypes7 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _updateUserDetailsExtParameterTypes8 = new Class[]{com.alepo.product.ase.generic.Request.class};
    private static final Class<?>[] _deleteUserParameterTypes9 = new Class[]{com.alepo.product.ase.generic.Request.class};
}