package com.alepo.se.rest.api.filter;

import com.alepo.se.rest.api.util.RestUtil;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.Context;


public final class SessionClearingFilter implements ContainerResponseFilter
{

    @Context
    private HttpServletRequest httpServletRequest;


    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException
    {
        RestUtil.clearAndInvalidateSession(httpServletRequest);
    }
}
