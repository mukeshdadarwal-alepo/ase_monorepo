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


@Path("/subscriber")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class SubscriberResource extends RestResource
{

    public SubscriberResource(RestService restLocalService)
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
    @GET
    @Path("{subscriberId}/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response querySubscriberInfo(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("operationName") String operationName, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("operation", operationName);
        queryParams.add("subscriberId", subscriberId);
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
     * @return the response
     */
    @POST
    @Path("{subscriberId}/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("operationName") String operationName, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest,
            MultivaluedMap<String, String> formParams)
    {
        formParams.add("operation", operationName);
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * add new Subscriber
     * 
     * @param authHeader
     * @param formParams
     * @return the response
     */
    @POST
    @Path("/addSubscriber")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public String addSubscriber(@HeaderParam("Authorization") String authHeader, MultivaluedMap<String, String> formParams)
    {
        formParams.add("operation", "addSubscriber");
        // Response response = RequestProcessor.getInstance().processRequest(authHeader,
        // formParams);
        return "";// response.createResponse(true);
    }


    /**
     * Get service parameter value from service transactions.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param formParams the form params
     * @return the response
     */
    @GET
    @Path("serviceinfo/{param}/{paramvalue}/{responseParam}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getServiceParamterInfo(@HeaderParam("Authorization") String authHeader, @PathParam("param") String param,
            @PathParam("paramvalue") String paramvalue, @PathParam("responseParam") String responseParam, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "getServiceParamterInfo");
        formParams.add(param, paramvalue);
        formParams.add("serviceParameter", responseParam);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * Get service parameter value from service transactions.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param formParams the form params
     * @return the response
     */
    @GET
    @Path("serviceinfo/{subscriberId}/{responseParam}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getServiceParamterUsingSubscriberIdInfo(@HeaderParam("Authorization") String authHeader,
            @PathParam("subscriberId") String subscriberId, @PathParam("responseParam") String responseParam, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "getServiceParamterInfo");
        formParams.add("subscriberId", subscriberId);
        formParams.add("serviceParameter", responseParam);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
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
    @Path("{subscriberId}/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("operationName") String operationName, MultivaluedMap<String, String> formParams,
            @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("operation", operationName);
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Update Peferred Language.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("{subscriberId}/language")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response updatePreferredLanguage(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("operation", "updatePreferredLanguage");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Log History
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param operationId the operation id
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("{subscriberId}/history/{operationId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response logHistory(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("operationId") String operationId, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("operation", "log" + operationId + "history");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Get Preferred Language.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param formParams the form params
     * @return the response
     */
    @GET
    @Path("{subscriberId}/info/{fieldName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getPreferredLanguage(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("fieldName") String fieldName, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("subscriberId", subscriberId);
        queryParams.add("operation", "subscriberInfo");
        queryParams.add("fieldName", fieldName);
        RestResponse restResponse = this.getRestLocalService().get(queryParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * Extend validity.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("{subscriberId}/extendvalidity")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response extendValidity(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("operation", "adjustValidity");
        formParams.add("transactionType", "Credit");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Credit bank.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param bankName the bank name
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("{subscriberId}/creditBank/{bankName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response creditBank(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("bankName") String bankName, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("BankName", bankName);
        formParams.add("operation", "adjustBank");
        formParams.add("transactionType", "Credit");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * refill subscriber bank through service identifier
     * 
     * @param authHeader
     * @param subscriberId
     * @param bankName
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @param formParams
     * @return the response
     */
    @POST
    @Path("{subscriberId}/refillBank/{bankName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response refillBank(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("bankName") String bankName, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("BankName", bankName);
        formParams.add("operation", "refillBank");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * refill subscriber bonus point
     * 
     * @param authHeader
     * @param subscriberId
     * @param bankName
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @param formParams
     * @return the response
     */
    @POST
    @Path("{subscriberId}/refillBonusPoint/{bonusPoint}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response refillBonusPoint(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("bonusPoint") String bonusPoint, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("bonusPoint", bonusPoint);
        formParams.add("operation", "refillBonusPoint");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Credit subscriber reward points
     * 
     * @param authHeader
     * @param subscriberId
     * @param rewardPoints
     * @param formParams
     * @return
     */
    @POST
    @Path("{subscriberId}/creditRewardPoints/{rewardPoints}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response creditRewardPoints(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("rewardPoints") String rewardPoints, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("bonusPoint", rewardPoints);
        formParams.add("operation", "refillBonusPoint");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Debite subscriber reward points
     * 
     * @param authHeader
     * @param subscriberId
     * @param rewardPoints
     * @param formParams
     * @return
     */
    @POST
    @Path("{subscriberId}/debitRewardPoints/{rewardPoints}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response debitRewardPoints(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("rewardPoints") String rewardPoints, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("pointCost", rewardPoints);
        formParams.add("operation", "debitRewardPoints");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * returns subscriber active reward point list.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param ui the ui
     * @return the response
     */
    @GET
    @Path("{subscriberId}/getRewardPoints")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getRewardPoints(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "getRewardPoints");
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * returns subscriber active reward point list.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param ui the ui
     * @return the response
     */
    @GET
    @Path("{subscriberId}/getServiceBanks")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getServiceBanks(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "FetchSubscriberServiceBanks");
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * returns subscriber allowances.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param ui the ui
     * @return the response
     */
    @GET
    @Path("{subscriberId}/allowances")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getAllowances(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "bankInstanceList");
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * returns subscriber allowances.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param ui the ui
     * @return the response
     */
    @GET
    @Path("{subscriberId}/allowances/byname/{allowanceId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getAllowancesByName(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("allowanceId") String allowanceId, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "bankInstanceList");
        formParams.add("subscriberId", subscriberId);
        formParams.add("allowanceId", allowanceId);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    @GET
    @Path("{subscriberId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response fetchSubscriberInfo(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "fetchSubscriber");
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * returns subscriber allowances.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param ui the ui
     * @return the response
     */
    @GET
    @Path("{subscriberId}/allowances/bycategory/{category}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getyAllowancesByCategor(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("category") String category, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "bankInstanceList");
        formParams.add("subscriberId", subscriberId);
        formParams.add("categoryName", category);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * returns subscriber active credit line.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param ui the ui
     * @return the response
     */
    @GET
    @Path("{param}/{paramvalue}/getPLPmembers")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getPLPMembers(@HeaderParam("Authorization") String authHeader, @PathParam("param") String param,
            @PathParam("paramvalue") String paramvalue, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", "getPLPMembers");
        formParams.add("serviceIdentifierName", param);
        formParams.add("serviceIdentifierValue", paramvalue);
        RestResponse restResponse = this.getRestLocalService().get(formParams, httpServletRequest);
        return restResponse.createResponse(false);
    }


    /**
     * add new Subscriber
     * 
     * @param authHeader
     * @param formParams
     * @return the response
     */
    @POST
    @Path("/addSubscriber")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response addSubscriber(@HeaderParam("Authorization") String authHeader, MultivaluedMap<String, String> formParams,
            @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("operation", "addSubscriber");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }


    /**
     * Update customfield of Subscriber.
     * 
     * @param authHeader the auth header
     * @param subscriberId the subscriber id
     * @param formParams the form params
     * @return the response
     */
    @POST
    @Path("{subscriberId}/additionalDetails")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response updateSubscriberAdditionalInformation(@HeaderParam("Authorization") String authHeader,
            @PathParam("subscriberId") String subscriberId, MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        formParams.add("subscriberId", subscriberId);
        formParams.add("operation", "updateSubscriberAdditionalInformation");
        RestResponse restResponse = this.getRestLocalService().post(formParams, httpServletRequest);
        return restResponse.createResponse(true);
    }
}
