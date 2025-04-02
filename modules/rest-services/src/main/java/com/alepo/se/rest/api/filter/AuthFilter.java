package com.alepo.se.rest.api.filter;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.List;
import java.util.Optional;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Response;


public interface AuthFilter
{

    String API_HEADER_VERSION = "version";
    String DEFAULT_VERSION = "12.x";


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
        // Process version header if authentication successful
        processVersionHeader(requestContext);
    }


    private void processVersionHeader(ContainerRequestContext requestContext)
    {
        String version = Optional.ofNullable(requestContext.getHeaders().get(API_HEADER_VERSION)).filter(header -> !header.isEmpty())
                .map(header -> header.get(0)).orElse(DEFAULT_VERSION);
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        String instance = GetterUtil.get(PortalUtil.getPortalProperties().getProperty("alepo.application.name"), "CRM");
        serviceContext.setAttribute(API_HEADER_VERSION, instance + StringPool.DASH + version);
    }


    void bearerAuthentication(ContainerRequestContext requestContext, List<String> authorization);


    void basicAuthentication(ContainerRequestContext requestContext, final List<String> authorization);


    static Response getAuthError(String errorKey)
    {
        JSONObject responseObject = JSONFactoryUtil.createJSONObject();
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, errorKey);
        responseObject.put("errorMessage", delegateResponse.getStatusMessage());
        responseObject.put("errorCode", delegateResponse.getStatusCode().toString());
        return Response.status(401).entity(responseObject.toString()).build();
    }
}
