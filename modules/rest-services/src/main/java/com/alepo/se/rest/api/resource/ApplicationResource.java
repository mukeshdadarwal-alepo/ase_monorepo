package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;


/**
 * Previously known as CRMStatusCheck , is now renamed to ApplicationResource
 * 
 * @author jitendra.jaware
 *
 */
@Path("/crm")
@Produces({"application/xml", "application/json"})
@Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
public class ApplicationResource extends RestResource
{

    public ApplicationResource(RestService restLocalService)
    {
        super(restLocalService);
    }


    @GET
    @Path("/statuscheck")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getStatus(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "getConfiguration");
        queryParams.add("configGroup", "Direction");
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @GET
    @Path("/statuscheck/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getStatus(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", operationName);
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }
}