package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;


@Path("/subscription")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class SubscriptionResource extends RestResource
{

    public SubscriptionResource(RestService restLocalService)
    {
        super(restLocalService);
    }


    /**
     * Perform operation on subscriber.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationName the operation name
     * @param ui the ui
     * @return the response
     */
    @POST
    @Path("topupBalance")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest, MultivaluedMap<String, String> formParams)
    {
        formParams.add("operation", "topupBalance");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }

    private static final Log _log = LogFactoryUtil.getLog(SubscriptionResource.class);
}
