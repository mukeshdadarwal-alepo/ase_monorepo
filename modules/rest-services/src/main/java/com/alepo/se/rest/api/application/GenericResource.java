package com.alepo.se.rest.api.application;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.conf.ConfUtil;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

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
import javax.ws.rs.core.UriInfo;

import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;

@Path("/generic")
public class GenericResource {

	private static final Log _log = LogFactoryUtil.getLog(GenericResource.class);

	private RestApplication _restApplication = null;

	public GenericResource(RestApplication restApplication) {
		this._restApplication = restApplication;
	}

	/**
	 * Perform operation on subscriber.
	 *
	 * @param authHeader    the auth header
	 * @param subscriberId  the subscriber id
	 * @param operationName the operation name
	 * @param ui            the ui
	 * @return the response
	 */
	@GET
	@Path("{operationName}")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes({ "application/xml", "application/json", "application/x-www-form-urlencoded" })
	public Response querySubscriberInfo(@HeaderParam("Authorization") String authHeader,
			@PathParam("operationName") String operationName, @Context UriInfo ui,
			@Context HttpServletRequest httpServletRequest) {
		MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
		queryParams.add("operation", operationName);
		RestResponse restResponse = this.getRestApplication().getRestLocalService().get(queryParams,
				httpServletRequest);
		return restResponse.createResponse(false);
	}

	/**
	 * Perform operation on subscriber.
	 *
	 * @param authHeader    the auth header
	 * @param subscriberId  the subscriber id
	 * @param operationName the operation name
	 * @param ui            the ui
	 * @return the response
	 */
	@GET
	@Path("{operationName}/{param}")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes({ "application/xml", "application/json", "application/x-www-form-urlencoded" })
	public Response getInventoryDetails(@HeaderParam("Authorization") String authHeader,
			@PathParam("operationName") String operationName, @PathParam("param") String param, @Context UriInfo ui,
			@Context HttpServletRequest httpServletRequest) {
		MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
		queryParams.add("operation", operationName);
		queryParams.add("MSISDN", param);
		RestResponse restResponse = this.getRestApplication().getRestLocalService().get(queryParams,
				httpServletRequest);
		return restResponse.createResponse(false);
	}

	/**
	 * Perform operation on subscriber.
	 *
	 * @param authHeader    the auth header
	 * @param subscriberId  the subscriber id
	 * @param operationName the operation name
	 * @param formParams    the form params
	 * @return the response
	 */
	@POST
	@Path("{operationName}")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes({ "application/xml", "application/json", "application/x-www-form-urlencoded" })
	public Response performOperation(@HeaderParam("Authorization") String authHeader,
			@PathParam("operationName") String operationName, MultivaluedMap<String, String> formParams,
			@Context HttpServletRequest httpServletRequest) {
		formParams.add("operation", operationName);
		RestResponse restResponse = this.getRestApplication().getRestLocalService().post(formParams,
				httpServletRequest);
		return restResponse.createResponse(true);
	}

	@POST
	@Path("{troubleTicketIndex}/troubleTicketAttachment")
	@Produces({ "application/json" })
	@Consumes({ "multipart/form-data" })
	public Response uploadFile(@HeaderParam("Authorization") String authHeader,
			@PathParam("troubleTicketIndex") String troubleTicketIndex,
			@FormDataParam("file") InputStream uploadedInputStream,
			@FormDataParam("file") FormDataContentDisposition fileDetail,
			@FormDataParam("attachmentDescription") String attachmentDescription,
			@Context HttpServletRequest httpServletRequest) {
		//
		RestResponse restResponse = new RestResponse();
		Map<String, String> userDocumentsConfig = ConfUtil.getConfiguration("admin", "", "TroubleTickets");
		List<String> allowedFileExtensions = new ArrayList<String>();
		if (userDocumentsConfig.containsKey("allowedFileExtensions")) {
			allowedFileExtensions = Arrays
					.asList(GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions")).split(","));
		}
		long allowedFileContentLength = 0;
		if (userDocumentsConfig.containsKey("allowedFileContentLength")) {
			allowedFileContentLength = GetterUtil.getLong(userDocumentsConfig.get("allowedFileContentLength"));
		}
		String extension = fileDetail.getFileName().substring(fileDetail.getFileName().lastIndexOf('.') + 1);
		String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "");
		String tempUploadPath = File.separator + troubleTicketIndex + File.separator + new Random().longs(001, 9999999);
		outputfilePath += "/Ticket_Attachments/" + tempUploadPath + File.separator + fileDetail.getFileName();
		// Save file to location
		File file = FileUtils.writeToFile(uploadedInputStream, outputfilePath);
		long actualFileContentLength = Long.parseLong(String.valueOf(file.length()));
		if (actualFileContentLength > allowedFileContentLength) {
			DelegateResponse fileResponse = new DelegateResponse();
			fileResponse.setStatusKey("troubleTicketAttachMent", BasicErrorCodes.KEY_FILE_SIZE_BIGGER_THAN_ALLOWED,
					String.valueOf(allowedFileContentLength), String.valueOf(file.length()));
			restResponse.setErrorCode(fileResponse.getStatusCode().toString());
			restResponse.setErrorMessage(fileResponse.getStatusMessage());
			file.delete();
			return restResponse.createResponse(true);
		}
		if (allowedFileExtensions.size() > 0 && !allowedFileExtensions.contains(extension)) {
			DelegateResponse fileResponse = new DelegateResponse();
			fileResponse.setStatusKey("troubleTicketAttachMent", BasicErrorCodes.KEY_INVALID_FILE_TYPE, extension);
			restResponse.setErrorCode(fileResponse.getStatusCode().toString());
			restResponse.setErrorMessage(fileResponse.getStatusMessage());
			file.delete();
			return restResponse.createResponse(true);
		}
		// Creating parameter key/value map for pipeline operation
		MultivaluedMap<String, String> formParams = new MultivaluedHashMap<>();
		formParams.add("troubleTicketIndex", troubleTicketIndex);
		formParams.add("operation", "troubleTicketAttachment");
		formParams.add("contentType", "application/octet-stream");
		formParams.add("command", "add");
		formParams.add("attachmentDescription", attachmentDescription);
		formParams.add("tempUploadPath", tempUploadPath);
		//
		restResponse = this.getRestApplication().getRestLocalService().post(formParams, httpServletRequest);
		return restResponse.createResponse(true);
	}

	public RestApplication getRestApplication() {
		return _restApplication;
	}

}