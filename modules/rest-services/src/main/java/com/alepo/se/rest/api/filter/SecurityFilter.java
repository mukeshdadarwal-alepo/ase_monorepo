package com.alepo.se.rest.api.filter;

import com.alepo.se.utils.constants.BasicErrorCodes;

import java.io.IOException;
import java.util.List;
import java.util.StringTokenizer;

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
        final StringTokenizer authHeaderToken = new StringTokenizer(authorization.get(0), " ");
        String authScheme = authHeaderToken.nextToken();
        AuthFilter authFilter = AuthFilterFactory.getInstance().getAuthFilter(authScheme);
        authFilter.authenticate(requestContext, authorization, authScheme);
    }
}
