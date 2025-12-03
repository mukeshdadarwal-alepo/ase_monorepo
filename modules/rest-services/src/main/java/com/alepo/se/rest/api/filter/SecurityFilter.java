package com.alepo.se.rest.api.filter;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.IOException;
import java.util.List;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.MultivaluedMap;


public class SecurityFilter implements ContainerRequestFilter
{

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException
    {
        // Get request headers
        final MultivaluedMap<String, String> headers = requestContext.getHeaders();
        // Fetch authorization header
        final List<String> authorization = headers.get(AuthConstants.AUTHORIZATION_PROPERTY);
        // If no authorization information present; block access
        if (authorization == null || authorization.isEmpty())
        {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        serviceContext.setUserId(GetterUtil.getLong(PrincipalThreadLocal.getName()));
    }
}
