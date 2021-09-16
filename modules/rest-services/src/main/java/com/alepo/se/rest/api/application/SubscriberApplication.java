package com.alepo.se.rest.api.application;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Collections;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.jaxrs.whiteboard.JaxrsWhiteboardConstants;

/**
 * @author jitendra.jaware
 */
@Component(property = { JaxrsWhiteboardConstants.JAX_RS_APPLICATION_BASE + "=/subscriber",
		JaxrsWhiteboardConstants.JAX_RS_NAME + "=Subscriber.Rest",
		JaxrsWhiteboardConstants.JAX_RS_MEDIA_TYPE + "=application/xml," + "application/json, "
				+ "application/x-www-form-urlencoded" }, service = Application.class)
public class SubscriberApplication extends Application {

	@Activate
	public void activate() {
		if (_log.isInfoEnabled()) {
			_log.info("SubscriberApplication Rest service activated");
		}
	}

	public Set<Object> getSingletons() {
		return Collections.<Object>singleton(this);
	}

	@GET
	@Produces("text/plain")
	public String working() {
		return "It works!";
	}

	@GET
	@Path("/morning")
	@Produces("text/plain")
	public String hello() {
		return "Good morning!";
	}

	@GET
	@Path("/morning/{name}")
	@Produces("text/plain")
	public String morning(@PathParam("name") String name, @QueryParam("drink") String drink) {

		String greeting = "Good Morning " + name;

		if (drink != null) {
			greeting += ". Would you like some " + drink + "?";
		}

		return greeting;
	}

	@POST
	@Path("/morning")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response morning1(@PathParam("name") String name) {

		String greeting = "Good Morning " + name;

		return Response.ok("{'test':'test'}").build();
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
	@Path("{subscriberId}/{operationName}")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes({ "application/xml", "application/json", "application/x-www-form-urlencoded" })
	public Response querySubscriberInfo(@HeaderParam("Authorization") String authHeader,
			@PathParam("subscriberId") String subscriberId, @PathParam("operationName") String operationName,
			@Context UriInfo ui, @Context HttpServletRequest httpServletRequest) {

		MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
		queryParams.add("operation", operationName);
		queryParams.add("subscriberId", subscriberId);
		RestResponse restResponse = this._restLocalService.get(operationName, queryParams, httpServletRequest);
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
	@Consumes({ "application/xml", "application/json", "application/x-www-form-urlencoded" })
	public String addSubscriber(@HeaderParam("Authorization") String authHeader,
			MultivaluedMap<String, String> formParams) {
		formParams.add("operation", "addSubscriber");
		// Response response = RequestProcessor.getInstance().processRequest(authHeader,
		// formParams);
		return "";// response.createResponse(true);
	}

	@Reference
	public void setRestLocalService(RestService restService) {
		this._restLocalService = restService;
	}

	private RestService _restLocalService;

	private static final Log _log = LogFactoryUtil.getLog(SubscriberApplication.class);
}