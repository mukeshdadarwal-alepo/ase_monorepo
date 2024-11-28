package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedHashMap;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;


@Path("/affiliate")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class ResellerResource extends RestResource
{

    public ResellerResource(RestService restLocalService)
    {
        super(restLocalService);
    }


    @POST
    @Path("/authenticate")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes({"application/xml", "application/json", "application/x-www-form-urlencoded"})
    public Response authenticate(@FormParam("username") String username, @FormParam("password") String password)
    {
        try
        {
            MultivaluedMap<String, String> formParams = new MultivaluedHashMap<>();
            formParams.add("username", username);
            formParams.add("password", password);
            RestResponse restResponse = this.getRestLocalService().get("authenticateReseller", formParams);
            return restResponse.createResponse(true);
        }
        catch (Exception e)
        {
            JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
            jsonResponse.put("errorCode", "401");
            jsonResponse.put("errorMessage", "Authentication Failed");
            return Response.status(401).entity(jsonResponse.toString()).build();
        }
    }
}
