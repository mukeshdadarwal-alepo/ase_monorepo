package com.alepo.se.rest.api.filter;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.List;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Response;


public interface AuthFilter
{

    default public void authenticate(ContainerRequestContext requestContext, List<String> authorization, String authScheme)
    {
        if (AuthConstants.BASIC_AUTHENTICATION_SCHEME.equalsIgnoreCase(authScheme))
        {
            basicAuthentication(requestContext, authorization);
        }
        else if (AuthConstants.BEARER_AUTHENTICATION_SCHEME.equalsIgnoreCase(authScheme))
        {
            bearerAuthentication(requestContext, authorization);
        }
        else
        {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
    }


    void bearerAuthentication(ContainerRequestContext requestContext, List<String> authorization);


    void basicAuthentication(ContainerRequestContext requestContext, final List<String> authorization);


    static Response getAuthError(String errorKey)
    {
        JSONObject responeObject = JSONFactoryUtil.createJSONObject();
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, errorKey);
        responeObject.put("errorMessage", delegateResponse.getStatusMessage());
        return Response.status(401).entity(responeObject.toString()).build();
    }
}
