package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.application.RestApplication;
import com.alepo.se.rest.api.pojo.RestResponse;
/*
 * import com.alepo.se.config.management.model.ConfNodeType; import
 * com.alepo.se.config.management.service.ConfNodeTypeLocalServiceUtil;
 * 
 * import com.alepo.secondary.model.ConfNode; import
 * com.alepo.secondary.service.ConfNodeLocalServiceUtil; import
 * com.liferay.counter.kernel.service.CounterLocalServiceUtil;
 */
import com.alepo.se.rest.api.service.RestResource;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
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

import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;


@Path("/generic")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class GenericResource extends RestResource
{

    // TODO: Remove authHeader parameter and test
    private static final String FILE_FIELD = "file";


    public GenericResource(RestApplication restApplication)
    {
        super(restApplication);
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
    @GET
    @Path("{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response get(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", operationName);
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(true);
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
    @GET
    @Path("{operationName}/{param}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getInventoryDetails(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            @PathParam("param") String param, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", operationName);
        queryParams.add("MSISDN", param);
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * Perform operation on subscriber.
     *
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationName the operation name
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("operation", operationName);
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    @POST
    @Path("{troubleTicketIndex}/troubleTicketAttachment")
    @Produces({MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_JSON, MediaType.MULTIPART_FORM_DATA})
    public Response uploadFile(@PathParam("troubleTicketIndex") String troubleTicketIndex, @FormDataParam(FILE_FIELD) final byte[] bytes,
            @FormDataParam(FILE_FIELD) final FormDataContentDisposition disposition, @Context HttpServletRequest httpServletRequest)
    {
        //
        RestResponse restResponse = new RestResponse();
        return restResponse.createResponse(true);
    }


    /**
     * Perform operation on subscriber.
     *
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationName the operation name
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("initializepipeline")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response initializePipeline(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("operation", operationName);
        /*
         * ConfNodeType confNodeType =
         * ConfNodeTypeLocalServiceUtil.createConfNodeType(CounterLocalServiceUtil.
         * increment(ConfNodeType.class.getName())); confNodeType.setTypeName("typeName");
         * confNodeType.setDescription("description");
         * ConfNodeTypeLocalServiceUtil.addConfNodeType(confNodeType); // ConfNode
         * confNode =
         * ConfNodeLocalServiceUtil.createConfNode(CounterLocalServiceUtil.increment(
         * ConfNode.class.getName())); confNode.setPort(8888);
         * ConfNodeLocalServiceUtil.addConfNode(confNode);
         */
        //
        RestResponse restResponse = this.getRestLocalService().initializePipeline();
        return restResponse.createResponse(true);
    }


    /**
     * Perform operation on subscriber.
     *
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationName the operation name
     * @param formParams the form params
     * @return the response
     */
    @PUT
    @Path("clearQueries")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response sqlQueries(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName)
    {
        RestResponse restResponse = this.getRestLocalService().clearQueries();
        return restResponse.createResponse(true);
    }
}