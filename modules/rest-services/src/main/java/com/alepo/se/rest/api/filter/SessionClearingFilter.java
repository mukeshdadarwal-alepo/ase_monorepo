package com.alepo.se.rest.api.filter;

import com.alepo.se.rest.api.util.RestUtil;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.Context;


/**
 * A JAX-RS response filter that clears and invalidates the session after each request.
 * This filter ensures that the session is properly cleaned up and prevents
 * session-related issues.
 */
public final class SessionClearingFilter implements ContainerResponseFilter
{

    @Context
    private HttpServletRequest httpServletRequest;


    /**
     * Filters the response after each request, clearing and invalidating the session.
     *
     * @param requestContext the request context
     * @param responseContext the response context
     * @throws IOException if an I/O error occurs during the filtering process
     */
    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException
    {
        RestUtil.clearAndInvalidateSession(httpServletRequest);
    }
}