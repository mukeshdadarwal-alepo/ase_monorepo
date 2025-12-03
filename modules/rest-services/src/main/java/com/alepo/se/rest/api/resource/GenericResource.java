package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.Objects;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedHashMap;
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


    public GenericResource(RestService restLocalService)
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
     * @param httpServletRequest the servlet request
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
        return restResponse.createResponse(false);
    }


    /**
     * Perform operation on subscriber.
     *
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationName the operation name
     * @param ui the ui
     * @param httpServletRequest the servlet request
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
     * @param httpServletRequest the servlet request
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


    /**
     * Perform delete operation on subscriber.
     *
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationName the operation name
     * @param formParams the form params
     * @param httpServletRequest the servlet request
     * @return the response
     */
    @DELETE
    @Path("{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performDeleteOperation(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("operation", operationName);
        RestResponse restResponse = this.getRestLocalService().delete(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    @POST
    @Path("{troubleTicketIndex}/troubleTicketAttachment")
    @Produces({MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_JSON, MediaType.MULTIPART_FORM_DATA})
    public Response uploadFile(@PathParam("troubleTicketIndex") String troubleTicketIndex, @FormDataParam(FILE_FIELD) final byte[] bytes,
            @FormDataParam(FILE_FIELD) final FormDataContentDisposition disposition, @Context HttpServletRequest httpServletRequest)
    {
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
     * @param httpServletRequest the servlet request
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


    /**
     * Perform operation where JSON Response is required.
     *
     * @param authHeader the auth header
     * @param ui the ui context
     * @param httpServletRequest the servlet request
     * @return the response
     */
    @GET
    @Path("getJSON/getItemsfromPackage")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getResponseAsJSON(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "getItemsfromPackage");
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
        try
        {
            if (!Objects.isNull(restResponse.getKeyParam()))
            {
                JSONObject json = JSONFactoryUtil.createJSONObject(restResponse.getKeyParam().getString("items"));
                jsonResponse.put("items", json);
            }
            jsonResponse.put("errorCode", restResponse.getErrorCode());
            jsonResponse.put("errorMessage", restResponse.getErrorMessage());
            if (Integer.parseInt(restResponse.getErrorCode()) == 0)
            {
                return javax.ws.rs.core.Response.status(200).entity(jsonResponse.toString()).build();
            }
            else
            {
                return javax.ws.rs.core.Response.status(400).entity(jsonResponse.toString()).build();
            }
        }
        catch (Exception e)
        {
            jsonResponse.put("errorCode", 400);
            jsonResponse.put("errorMessage", e.getMessage());
            return javax.ws.rs.core.Response.status(400).entity(jsonResponse.toString()).build();
        }
    }


    /**
     * Perform operation where JSON Response is required.
     *
     * @param authHeader the auth header
     * @param ui the ui context
     * @param httpServletRequest the servlet request
     * @return the response
     */
    @GET
    @Path("getJSON/GetInvoiceDetails")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getResponseInJSON(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "GetInvoiceDetails");
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
        try
        {
            if (!Objects.isNull(restResponse.getKeyParam()))
            {
                jsonResponse = JSONFactoryUtil.createJSONObject(restResponse.getKeyParam().getString("combinedData"));
            }
            if (Integer.parseInt(restResponse.getErrorCode()) == 0)
            {
                return javax.ws.rs.core.Response.status(200).entity(jsonResponse.toString()).build();
            }
            else
            {
                jsonResponse.put("errorCode", restResponse.getErrorCode());
                jsonResponse.put("errorMessage", restResponse.getErrorMessage());
                return javax.ws.rs.core.Response.status(400).entity(jsonResponse.toString()).build();
            }
        }
        catch (Exception e)
        {
            jsonResponse.put("errorCode", 400);
            jsonResponse.put("errorMessage", e.getMessage());
            return javax.ws.rs.core.Response.status(400).entity(jsonResponse.toString()).build();
        }
    }


    /**
     * Perform operation where JSON Response is required in case of cancel, generate and
     * regenerate invoice.
     *
     * @param authHeader the auth header
     * @param ui the ui context
     * @param httpServletRequest the servlet request
     * @return the response
     */
    @POST
    @Path("getJSON/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getJSONResponse(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            @FormParam("subscriberId") String subscriberId, @FormParam("invoiceData") String invoiceData, @FormParam("billIndex") String billIndex,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = new MultivaluedHashMap<>();
        formParams.add("operation", operationName);
        formParams.add("subscriberId", subscriberId);
        if ("cancelInvoice".equals(operationName))
        {
            formParams.add("billIndex", billIndex);
        }
        else if ("generateInvoice".equals(operationName) || "regenerateInvoice".equals(operationName))
        {
            formParams.add("invoiceData", invoiceData);
        }
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
        try
        {
            if (!Objects.isNull(restResponse.getKeyParam()))
            {
                String operationname = operationName.toLowerCase();
                JSONObject json = JSONFactoryUtil.createJSONObject(restResponse.getKeyParam().getString(operationname));
                jsonResponse.put("response", JSONFactoryUtil.createJSONObject().put(operationname, json));
            }
            if (Integer.parseInt(restResponse.getErrorCode()) == 0)
            {
                jsonResponse.put("errorCode", restResponse.getErrorCode());
                jsonResponse.put("errorMessage", restResponse.getErrorMessage());
                return javax.ws.rs.core.Response.status(200).entity(jsonResponse.toString()).build();
            }
            else
            {
                jsonResponse.put("errorCode", restResponse.getErrorCode());
                jsonResponse.put("errorMessage", JSONFactoryUtil.createJSONObject(restResponse.getErrorMessage()));
                return javax.ws.rs.core.Response.status(400).entity(jsonResponse.toString()).build();
            }
        }
        catch (Exception e)
        {
            jsonResponse.put("errorCode", 400);
            jsonResponse.put("errorMessage", e.getMessage());
            return javax.ws.rs.core.Response.status(400).entity(jsonResponse.toString()).build();
        }
    }
}