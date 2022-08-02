package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;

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


/**
 * 
 * @author jitendra.jaware
 *
 */
@Path("/whatsapp")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class WhatsAppSubscriberResource extends RestResource
{

    public WhatsAppSubscriberResource(RestService restLocalService)
    {
        super(restLocalService);
    }


    @GET
    @Path("/subscriber/bymobile/{mobile}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getSubscriberInfo(@HeaderParam("Authorization") String authHeader, @PathParam("mobile") String mobile, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "fetchSubscriberByAttribute");
        queryParams.add("mobile", mobile.trim());
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @GET
    @Path("/ticket/latest/bymobile/{mobile}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getLastTicketStatus(@HeaderParam("Authorization") String authHeader, @PathParam("mobile") String mobile, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "fetchLastTicketStatus");
        queryParams.add("mobile", mobile.trim());
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @POST
    @Path("/ticket/bymobile/{mobile}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @PathParam("mobile") String mobile,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("operation", "createTroubleTicket");
        formParams.add("mobile", mobile.trim());
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    @GET
    @Path("/payment/latest/bymobile/{mobile}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getLastPayment(@HeaderParam("Authorization") String authHeader, @PathParam("mobile") String mobile, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "fetchLastPayment");
        queryParams.add("mobile", mobile.trim());
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @GET
    @Path("/bill/latest/bymobile/{mobile}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getLastBillinfo(@HeaderParam("Authorization") String authHeader, @PathParam("mobile") String mobile, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "fetchLastBill");
        queryParams.add("mobile", mobile.trim());
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @GET
    @Path("/subscriberlist/bymobile/{mobile}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getSubscriberlist(@HeaderParam("Authorization") String authHeader, @PathParam("mobile") String mobile, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", "getCustomerIdByMobile");
        queryParams.add("mobile", mobile.trim());
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @GET
    @Path("/subscriber/{operation}/{attributeKey}/{attributeValue}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getOperationByAttribute(@HeaderParam("Authorization") String authHeader, @PathParam("operation") String operation,
            @PathParam("attributeKey") String attributeKey, @PathParam("attributeValue") String attributeValue, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", operation.trim());
        queryParams.add(attributeKey.trim(), attributeValue.trim());
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @POST
    @Path("/ticket/{subscriberId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperationBySubscriberId(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("operation", "createTroubleTicket");
        formParams.add("subscriberId", subscriberId.trim());
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }
}
