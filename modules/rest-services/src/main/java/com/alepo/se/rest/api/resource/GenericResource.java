package com.alepo.se.rest.api.resource;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.rest.api.helper.Base64FileHandler;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.rest.api.util.RestConverter;
import com.alepo.se.rest.api.util.RestUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.upload.UploadServletRequest;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import org.apache.commons.lang.StringUtils;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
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


@Path("/generic")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class GenericResource extends RestResource
{

    private static final Log _log = LogFactoryUtil.getLog(GenericResource.class);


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
        RestResponse restResponse = this.getRestLocalService().get(operationName, queryParams);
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
        queryParams.add("MSISDN", param);
        RestResponse restResponse = this.getRestLocalService().get(operationName, queryParams);
        return restResponse.createResponse(false);
    }


    @POST
    @Path("addTroubleTicket")
    @Produces({"application/json"})
    @Consumes({"application/json"})
    public Response addTroubleTicket(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            String jsonPayload, @Context HttpServletRequest httpServletRequest)
    {
        RestResponse restResponse = getRestLocalService().post("addTroubleTicket", jsonPayload);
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
    @Path("{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response performOperation(@HeaderParam("Authorization") String authHeader, @PathParam("operationName") String operationName,
            MultivaluedMap<String, String> formParams, @Context HttpServletRequest httpServletRequest)
    {
        RestResponse restResponse = this.getRestLocalService().post(operationName, formParams);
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
        RestResponse restResponse = this.getRestLocalService().delete(operationName, formParams);
        return restResponse.createResponse(true);
    }


    @POST
    @Path("{troubleTicketIndex}/troubleTicketAttachment")
    @Consumes({MediaType.MULTIPART_FORM_DATA})
    @Produces(MediaType.APPLICATION_JSON)
    public Response uploadFile(@PathParam("troubleTicketIndex") String troubleTicketIndex, @Context HttpServletRequest httpServletRequest)
    {
        try
        {
            UploadServletRequest uploadServletRequest = PortalUtil.getUploadServletRequest(httpServletRequest);
            String fileName = uploadServletRequest.getFileName("file");
            InputStream inputStream = uploadServletRequest.getFileAsStream("file");
            //
            String attachmentDescription = GetterUtil.getString(uploadServletRequest.getParameter("attachmentDescription"));
            //
            _log.info("filename:" + fileName + " description:" + attachmentDescription);
            Map<String, String> userDocumentsConfig = ConfUtil.getConfiguration("admin", "", "TroubleTickets");
            List<String> allowedFileExtensions = new ArrayList<String>();
            if (userDocumentsConfig.containsKey("allowedFileExtensions"))
            {
                allowedFileExtensions = Arrays.asList(GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions")).split(","));
            }
            long allowedFileContentLength = 0;
            if (userDocumentsConfig.containsKey("allowedFileContentLength"))
            {
                allowedFileContentLength = GetterUtil.getLong(userDocumentsConfig.get("allowedFileContentLength"));
            }
            //
            String extension = fileName.substring(fileName.lastIndexOf('.') + 1);
            String outputfilePath = AdminConstants.getTemplatesFolderPath();
            outputfilePath += "/Ticket_Attachments/" + troubleTicketIndex + File.separator;
            //
            File uploadDir = new File(outputfilePath);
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
            long actualFileContentLength = Long.parseLong(String.valueOf(targetFile.length()));
            final String allowedLengthString = getByteCountToDisplaySize(allowedFileContentLength);
            final String currentLengthString = getByteCountToDisplaySize(actualFileContentLength);
            DelegateResponse delegateResponse = DelegateResponse.createResponse();
            RestResponse restResponse = RestConverter.createRestResponse(delegateResponse);
            if (actualFileContentLength > allowedFileContentLength)
            {
                _log.info("Allowed file size is more than expected::: Allowed " + allowedLengthString + " And current file size is "
                        + currentLengthString);
                delegateResponse.setStatusKey("troubleTicketAttachMent", "FILE_SIZE_BIGGER_THAN_ALLOWED", allowedLengthString, currentLengthString);
                restResponse.setErrorMessage(delegateResponse.getStatusMessage());
                if ("FILE_SIZE_BIGGER_THAN_ALLOWED".equals(delegateResponse.getStatusMessage()))
                {
                    final StringBuilder responseStringBuilder = new StringBuilder();
                    responseStringBuilder.append("File size is bigger than allowed limit [Allowed = ");
                    responseStringBuilder.append(allowedLengthString);
                    responseStringBuilder.append(", Actual= ");
                    responseStringBuilder.append(currentLengthString);
                    responseStringBuilder.append("]");
                    restResponse.setErrorMessage(responseStringBuilder.toString());
                }
                restResponse.setErrorCode(delegateResponse.getStatusCode().toString());
                targetFile.delete();
                RestUtil.clearAndInvalidateSession(httpServletRequest);
                return restResponse.createResponse(true);
            }
            if (allowedFileExtensions.size() > 0 && !allowedFileExtensions.contains(extension))
            {
                delegateResponse.setStatusKey("troubleTicketAttachMent", "INVALID_FILE_TYPE", extension);
                restResponse.setErrorCode(delegateResponse.getStatusCode().toString());
                restResponse.setErrorMessage(delegateResponse.getStatusMessage());
                targetFile.delete();
                RestUtil.clearAndInvalidateSession(httpServletRequest);
                return restResponse.createResponse(true);
            }
            User user = UserObjectThreadLocal.getObject().getUser();
            // Creating parameter key/value map for pipeline operation
            MultivaluedMap<String, String> formParams = new MultivaluedHashMap<>();
            formParams.add("performBy", user.getScreenName());
            formParams.add("troubleTicketIndex", troubleTicketIndex);
            formParams.add("contentType", "application/octet-stream");
            formParams.add("command", "add");
            formParams.add("attachmentDescription", attachmentDescription);
            formParams.add("tempUploadPath", targetFile.getAbsolutePath());
            restResponse = this.getRestLocalService().post("troubleTicketAttachment", formParams);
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


    /**
     * Method to get readable file size in KB from bytes.
     *
     * @param number the input number.
     */
    private String getByteCountToDisplaySize(final long bytes)
    {
        final double division = (double) bytes / 1024L;
        final double roundedNumber = Math.round(division * 100) / 100.0;
        final String formattedSize = String.valueOf(roundedNumber);
        return formattedSize + " KB";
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
        RestResponse restResponse = this.getRestLocalService().get("getItemsfromPackage", formParams);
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
        RestResponse restResponse = this.getRestLocalService().get("GetInvoiceDetails", formParams);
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
     * Perform operation where JSON Response is required.
     *
     * @param authHeader the auth header
     * @param ui the ui context
     * @param httpServletRequest the servlet request
     * @return the response
     */
    @GET
    @Path("getJSON/GetSubscriberEOPRequestDetails")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response getResponsesInJSON(@HeaderParam("Authorization") String authHeader, @Context UriInfo ui,
            @Context HttpServletRequest httpServletRequest)
    {
        MultivaluedMap<String, String> formParams = ui.getQueryParameters();
        formParams.add("operation", PipelineOperationsConstants.GETSUBSCRIBEREOPREQUESTDETAILS);
        RestResponse response = this.getRestLocalService().get(PipelineOperationsConstants.GETSUBSCRIBEREOPREQUESTDETAILS, formParams);
        JSONArray jsonArrayResponse = JSONFactoryUtil.createJSONArray();
        try
        {
            if (!Objects.isNull(response.getKeyParam()))
            {
                jsonArrayResponse = JSONFactoryUtil.createJSONArray(response.getKeyParam().getString("eopRequestDetails"));
            }
            if (Integer.parseInt(response.getErrorCode()) == 0)
            {
                return javax.ws.rs.core.Response.status(200).entity(jsonArrayResponse.toString()).build();
            }
            else
            {
                jsonArrayResponse.put(
                        JSONFactoryUtil.createJSONObject().put("errorCode", response.getErrorCode()).put("errorMessage", response.getErrorMessage()));
                return javax.ws.rs.core.Response.status(400).entity(jsonArrayResponse.toString()).build();
            }
        }
        catch (Exception e)
        {
            jsonArrayResponse.put(JSONFactoryUtil.createJSONObject().put("errorCode", 400).put("errorMessage", e.getMessage()));
            return javax.ws.rs.core.Response.status(400).entity(jsonArrayResponse.toString()).build();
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
        JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
        try
        {
            if (StringUtils.isNotEmpty(subscriberId))
            {
                formParams.add("subscriberId", subscriberId);
            }
            if ("cancelInvoice".equals(operationName))
            {
                if (StringUtils.isNotEmpty(billIndex))
                {
                    formParams.add("billIndex", billIndex);
                }
            }
            else if ("generateInvoice".equals(operationName) || "regenerateInvoice".equals(operationName))
            {
                formParams.add("invoiceData", invoiceData);
            }
            RestResponse restResponse = this.getRestLocalService().get(operationName, formParams);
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
}