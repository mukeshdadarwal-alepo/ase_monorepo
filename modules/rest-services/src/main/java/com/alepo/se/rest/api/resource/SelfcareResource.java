package com.alepo.se.rest.api.resource;

import com.alepo.se.rest.api.service.RestResource;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.rest.api.util.JWTTokenUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/selfcare")
@Produces({MediaType.APPLICATION_JSON})
@Consumes({MediaType.APPLICATION_FORM_URLENCODED, MediaType.APPLICATION_JSON})
public class SelfcareResource extends RestResource {
    
    private static final Log _log = LogFactoryUtil.getLog(SelfcareResource.class);
    
    // Dummy credentials for testing
    private static final String DUMMY_EMAIL = "jitendra.jaware@alepo.com";
    private static final String DUMMY_PASSWORD = "password";
    private static final String DUMMY_SUBSCRIBER_ID = "vaibhav";
    private static final String DUMMY_COMPANY_ID = "teleconnect";
    
    public SelfcareResource(RestService restLocalService) {
        super(restLocalService);
    }
    
    @POST
    @Path("/login")
    public Response login(
            @FormParam("email") String email,
            @FormParam("password") String password,
            @HeaderParam("channel") String channel) {
        
        try {
            _log.info("Selfcare login attempt for email: " + email + ", channel: " + channel);
            
            // Validate input
            if (email == null || password == null) {
                return createErrorResponse(401, "MISSING_CREDENTIALS", "Email and password are required");
            }
            
            // Dummy authentication check
            if (!DUMMY_EMAIL.equals(email) || !DUMMY_PASSWORD.equals(password)) {
                return createErrorResponse(401, "INVALID_CREDENTIALS", "Invalid email or password");
            }
            
            // Generate tokens
            String accessToken = JWTTokenUtil.generateAccessToken(DUMMY_SUBSCRIBER_ID, DUMMY_COMPANY_ID, email);
            String refreshToken = JWTTokenUtil.generateRefreshToken(DUMMY_SUBSCRIBER_ID, DUMMY_COMPANY_ID, email);
            
            // Create response
            JSONObject responseObject = JSONFactoryUtil.createJSONObject();
            responseObject.put("accessToken", accessToken);
            responseObject.put("refreshToken", refreshToken);
            responseObject.put("expiresIn", 3600); // 1 hour in seconds
            responseObject.put("tokenType", "Bearer");
            responseObject.put("subscriberId", DUMMY_SUBSCRIBER_ID);
            responseObject.put("email", email);
            responseObject.put("companyId", DUMMY_COMPANY_ID);
            
            _log.info("Selfcare login successful for email: " + email);
            
            return Response.ok(responseObject.toString()).build();
            
        } catch (Exception e) {
            _log.error("Error in selfcare login", e);
            return createErrorResponse(500, "INTERNAL_ERROR", "An error occurred during login");
        }
    }
    
    @POST
    @Path("/logout")
    public Response logout(
            @HeaderParam("Authorization") String authorization,
            @HeaderParam("channel") String channel) {
        
        try {
            _log.info("Selfcare logout request, channel: " + channel);
            
            // Validate authorization header
            if (authorization == null || !authorization.startsWith("Bearer ")) {
                return createErrorResponse(401, "MISSING_TOKEN", "Authorization token is required");
            }
            
            String token = authorization.substring(7); // Remove "Bearer " prefix
            
            // Validate token and extract user info
            try {
                String subscriberId = JWTTokenUtil.getSubscriberIdFromToken(token);
                String email = JWTTokenUtil.getEmailFromToken(token);
                
                // Log the logout action
                _log.info("Selfcare logout successful for subscriberId: " + subscriberId + ", email: " + email);
                
                // Create response
                JSONObject responseObject = JSONFactoryUtil.createJSONObject();
                responseObject.put("message", "Logout successful");
                responseObject.put("success", true);
                
                return Response.ok(responseObject.toString()).build();
                
            } catch (Exception e) {
                return createErrorResponse(401, "INVALID_TOKEN", "Invalid or expired token");
            }
            
        } catch (Exception e) {
            _log.error("Error in selfcare logout", e);
            return createErrorResponse(500, "INTERNAL_ERROR", "An error occurred during logout");
        }
    }
    
    private Response createErrorResponse(int status, String errorCode, String errorMessage) {
        JSONObject responseObject = JSONFactoryUtil.createJSONObject();
        responseObject.put("errorCode", errorCode);
        responseObject.put("errorMessage", errorMessage);
        responseObject.put("success", false);
        
        return Response.status(status).entity(responseObject.toString()).build();
    }
}