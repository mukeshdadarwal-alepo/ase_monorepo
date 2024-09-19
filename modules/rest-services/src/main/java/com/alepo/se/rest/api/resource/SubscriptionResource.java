package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;


@Path("/subscription")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SubscriptionResource extends RestResource
{

    public SubscriptionResource(RestService restLocalService)
    {
        super(restLocalService);
    }


    @POST
    @Path("topupBalance")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response topupBalance(@HeaderParam("Authorization") String authHeader, @Context HttpServletRequest httpServletRequest,
            Map<String, Object> payload)
    {
        _log.debug("Received topupBalance request with payload: " + payload);
        // Prepare the request parameters
        payload.put("operation", "topupBalance");
        // Call the REST service
        RestResponse restResponse = this.getRestLocalService().post(payload, httpServletRequest);
        // Return the response
        return restResponse.createResponse(true);
    }


    @GET
    @Path("topupBalance")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getTopupBalance(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        _log.debug("Received topupBalance get request ");
        // Prepare the request parameters
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "listTopupBalanceHistory");
        RestResponse restResponse = this.getRestLocalService().post(queryParams, httpServletRequest);
        // Return the response
        return restResponse.createResponse(true);
    }


    @GET
    @Path("topupBalance/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getTopupBalanceById(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest, @PathParam("id") String id) throws JSONException
    {
        _log.debug("Received topupBalance request with payload: " + id);
        // Prepare the request parameters
        Map<String, Object> requestParams = new HashMap<>();
        requestParams.put("operation", "getTopupBalanceHistory");
        requestParams.put("refillHistoryIndex", id);
        // Call the REST service
        RestResponse restResponse = this.getRestLocalService().post(requestParams, httpServletRequest);
        return restResponse.createResponse(false);
    }

    private static final Log _log = LogFactoryUtil.getLog(SubscriptionResource.class);
}
