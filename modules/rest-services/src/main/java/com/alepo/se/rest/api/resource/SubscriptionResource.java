package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;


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
        Map<String, Object> requestParams = new HashMap<>();
        requestParams.put("operation", "topupBalance");
        requestParams.put("subscriptionIdentiferIndex", payload.get("subscriptionIdentiferIndex"));
        requestParams.put("bankName", payload.get("BankName"));
        requestParams.put("balance", payload.get("Balance"));
        requestParams.put("metaData", payload.get("metaData"));
        // Call the REST service
        RestResponse restResponse = this.getRestLocalService().post(requestParams, httpServletRequest);
        // Return the response
        return restResponse.createResponse(true);
    }

    private static final Log _log = LogFactoryUtil.getLog(SubscriptionResource.class);
}
