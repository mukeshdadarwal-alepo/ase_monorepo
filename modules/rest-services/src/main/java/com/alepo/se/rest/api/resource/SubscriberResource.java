package com.alepo.se.rest.api.resource;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.rest.api.helper.Base64FileHandler;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.upload.UploadServletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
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
import javax.ws.rs.core.MultivaluedHashMap;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.ResponseBuilder;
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
        queryParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get(operationName, queryParams);
        return restResponse.createResponse(false);
    }


    @POST
    @Path("{subscriberId}/getTroubleTicketList")
    @Produces({"application/json"})
    @Consumes({"application/json"})
    public Response getTroubleTicketList(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            String jsonPayload, @Context HttpServletRequest httpServletRequest)
    {
        RestResponse restResponse = getRestLocalService().post("getTroubleTicketList", jsonPayload);
        return restResponse.createResponse(true);
    }


    @POST
    @Path("{subscriberId}/getTroubleTicketDetails")
    @Produces({"application/json"})
    @Consumes({"application/json"})
    public Response getTroubleTicketDetails(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            String jsonPayload, @Context HttpServletRequest httpServletRequest)
    {
        RestResponse restResponse = getRestLocalService().post("getTroubleTicketDetails", jsonPayload);
        return restResponse.createResponse(true);
    }


    @POST
    @Path("{subscriberId}/updateTroubleTicket")
    @Produces({"application/json"})
    @Consumes({"application/json"})
    public Response updateTroubleTicket(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            String jsonPayload, @Context HttpServletRequest httpServletRequest)
    {
        RestResponse restResponse = getRestLocalService().post("updateTroubleTicket", jsonPayload);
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
    @POST
    @Path("{subscriberId}/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("operationName") String operationName, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest,
            MultivaluedMap<String, String> formParams)
    {
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().post(operationName, formParams);
        return restResponse.createResponse(true);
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
        formParams.add(param, paramvalue);
        formParams.add("serviceParameter", responseParam);
        RestResponse restResponse = this.getRestLocalService().get("getServiceParamterInfo", formParams);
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
        formParams.add("subscriberId", subscriberId);
        formParams.add("serviceParameter", responseParam);
        RestResponse restResponse = this.getRestLocalService().get("getServiceParamterInfo", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post(operationName, formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("updatePreferredLanguage", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("log" + operationId + "history", formParams);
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
        queryParams.add("fieldName", fieldName);
        RestResponse restResponse = this.getRestLocalService().get("subscriberInfo", queryParams);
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
        formParams.add("transactionType", "Credit");
        RestResponse restResponse = this.getRestLocalService().post("adjustValidity", formParams);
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
        formParams.add("transactionType", "Credit");
        RestResponse restResponse = this.getRestLocalService().post("adjustBank", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("refillBank", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("refillBonusPoint", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("refillBonusPoint", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("debitRewardPoints", formParams);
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
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get("getRewardPoints", formParams);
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
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get("FetchSubscriberServiceBanks", formParams);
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
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get("bankInstanceList", formParams);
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
        formParams.add("subscriberId", subscriberId);
        formParams.add("allowanceId", allowanceId);
        RestResponse restResponse = this.getRestLocalService().get("bankInstanceList", formParams);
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
        formParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get("fetchSubscriber", formParams);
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
        formParams.add("subscriberId", subscriberId);
        formParams.add("categoryName", category);
        RestResponse restResponse = this.getRestLocalService().get("bankInstanceList", formParams);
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
        formParams.add("serviceIdentifierName", param);
        formParams.add("serviceIdentifierValue", paramvalue);
        RestResponse restResponse = this.getRestLocalService().get("getPLPMembers", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("addSubscriber", formParams);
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
        RestResponse restResponse = this.getRestLocalService().post("updateSubscriberAdditionalInformation", formParams);
        return restResponse.createResponse(true);
    }


    @POST
    @Path("{subscriberId}/uploadDocument")
    @Consumes({MediaType.MULTIPART_FORM_DATA})
    @Produces("application/pdf")
    public Response uploadFile(@PathParam("subscriberId") String subscriberId, @Context HttpServletRequest httpServletRequest)
    {
        try
        {
            UploadServletRequest uploadServletRequest = PortalUtil.getUploadServletRequest(httpServletRequest);
            String fileName = uploadServletRequest.getFileName("file");
            InputStream inputStream = uploadServletRequest.getFileAsStream("file");
            //
            String documentType = uploadServletRequest.getParameter("documentType");
            String document = uploadServletRequest.getParameter("document");
            String description = uploadServletRequest.getParameter("description");
            //
            _log.info("filename:" + fileName + " documentType:" + documentType + " document:" + document + " description:" + description);
            Map<String, String> userDocumentsConfig = ConfUtil.getConfiguration("admin", "", "UserDocuments");
            Map<String, String> verificationStatus = ConfUtil.getConfiguration("admin", "", "UserDocuments_VerificationStatus");
            String uploadPath = userDocumentsConfig.get("fileUploadPath").toString() + File.separator + subscriberId;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists())
            {
                uploadDir.mkdirs();
            }
            //
            File targetFile = new File(uploadDir + File.separator + fileName);
            Files.copy(inputStream, Paths.get(targetFile.getAbsolutePath()), StandardCopyOption.REPLACE_EXISTING);
            if (Base64FileHandler.isBase64Encoded(targetFile))
            {
                File decodedFile = new File(uploadDir + File.separator + "test-" + fileName);
                Base64FileHandler.decodeAndWriteFile(targetFile, decodedFile);
                FileUtil.move(decodedFile, targetFile);
            }
            //
            MultivaluedMap<String, String> formParams = new MultivaluedHashMap<>();
            formParams.add("subscriberId", subscriberId);
            formParams.add("filePath", targetFile.getAbsolutePath());
            formParams.add("Filename", fileName);
            formParams.add("verificationStatus", verificationStatus.get("Pending"));
            formParams.add("document", GetterUtil.getString(document, ""));
            formParams.add("documentType", GetterUtil.getString(documentType, ""));
            formParams.add("description", GetterUtil.getString(description, ""));
            formParams.add("ContentLength", String.valueOf(targetFile.length()));
            RestResponse restResponse = this.getRestLocalService().post("documentUpload", formParams);
            return restResponse.createResponse(true);
        }
        catch (NullPointerException e)
        {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"errorCode\": \"Invalid parameters passed\", errorMessage\":\" The input file is missing \"}").build();
        }
        catch (Exception e)
        {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"errorCode\": \"Invalid parameters passed\", errorMessage\":\" " + e.getMessage() + "\"}").build();
        }
    }


    @GET
    @Path("{subscriberId}/downloadInvoice/{invoiceNumber}")
    @Produces("application/pdf")
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response downloadFileWithGet(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("invoiceNumber") String invoiceNumber, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("subscriberId", subscriberId);
        formParams.add("billIndex", invoiceNumber);
        RestResponse restResponse = this.getRestLocalService().post("downloadInvoice", formParams);
        if ("0".equalsIgnoreCase(restResponse.getErrorCode()))
        {
            _log.debug("getKeyParam : " + restResponse.getKeyParam());
            String pdfFiles = restResponse.getKeyParam().getString("pdfFile");
            String invoiceName = "invoice-" + invoiceNumber + ".pdf";
            java.nio.file.Path path = Paths.get(pdfFiles);
            byte[] fileBytes;
            try
            {
                fileBytes = Files.readAllBytes(path);
                ResponseBuilder responseObj = Response.ok(Base64.getEncoder().encodeToString(fileBytes));
                responseObj.header("Content-Type", "application/pdf");
                responseObj.header("Content-Disposition", "attachment; filename=\"" + invoiceName + "\"");
                return responseObj.build();
            }
            catch (IOException e)
            {
                _log.error("unable to parse pdf in base64" + e.getMessage());
            }
        }
        return restResponse.createResponse(false);
    }


    @GET
    @Path("{subscriberId}/downloadPayment/{paymentnumber}")
    @Produces("application/pdf")
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response downloadPaymentFileWithGet(@HeaderParam("Authorization") String authHeader, @PathParam("subscriberId") String subscriberId,
            @PathParam("paymentnumber") String paymentnumber, @Context UriInfo ui, @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("subscriberId", subscriberId);
        formParams.add("paymentnumber", paymentnumber);
        RestResponse restResponse = this.getRestLocalService().post("downloadPayment", formParams);
        // com.alepo.product.api.pojo.Response response =
        // RequestProcessor.getInstance().processRequest(authHeader, formParams);
        if ("0".equals(restResponse.getErrorCode()))
        {
            _log.debug("getKeyParam : " + restResponse.getKeyParam());
            String pdfFiles = restResponse.getKeyParam().getString("pdfFile");
            String paymentReciept = "paymentReceipt" + paymentnumber + ".pdf";
            java.nio.file.Path path = Paths.get(pdfFiles);
            byte[] fileBytes;
            try
            {
                fileBytes = Files.readAllBytes(path);
                ResponseBuilder responseObj = Response.ok(Base64.getEncoder().encodeToString(fileBytes));
                responseObj.header("Content-Type", "application/pdf");
                responseObj.header("Content-Disposition", "attachment; filename=\"" + paymentReciept + "\"");
                return responseObj.build();
            }
            catch (IOException e)
            {
                _log.error("unable to parse pdf in base64" + e.getMessage());
            }
        }
        return restResponse.createResponse(false);
    }

    private static final Log _log = LogFactoryUtil.getLog(SubscriberResource.class);
}
