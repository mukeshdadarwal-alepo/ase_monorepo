package com.alepo.se.rest.api.filter;

import com.alepo.se.rest.api.util.JWTTokenUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;

import java.io.IOException;
import java.util.List;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.MultivaluedMap;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.model.User;

@PreMatching
public class SelfcareSecurityFilter implements ContainerRequestFilter {

    private static final Log _log = LogFactoryUtil.getLog(SelfcareSecurityFilter.class);

    private static final String CHANNEL_HEADER = "channel";
    private static final String CHANNEL_SELFCARE = "selfcare";
    private static final String LOGIN_PATH = "selfcare/login";

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {

        String path = requestContext.getUriInfo().getPath();
        MultivaluedMap<String, String> headers = requestContext.getHeaders();
        String channel = headers.getFirst(CHANNEL_HEADER);

        // Skip authentication for login endpoint
        if (path.endsWith(LOGIN_PATH)) {
            _log.debug("Skipping authentication for login endpoint");
            return;
        }

        // Check if this is a selfcare channel request or selfcare path
        boolean isSelfcareChannel = CHANNEL_SELFCARE.equalsIgnoreCase(channel);
        boolean isSelfcarePath = path.contains("selfcare");

        if (isSelfcareChannel || isSelfcarePath) {
            // Handle JWT authentication for selfcare
            handleJWTAuthentication(requestContext);
        } else {
            // For non-selfcare requests, proceed with existing authentication
            handleExistingAuthentication(requestContext);
        }
    }

    private void handleJWTAuthentication(ContainerRequestContext requestContext) {
        MultivaluedMap<String, String> headers = requestContext.getHeaders();
        List<String> authorization = headers.get(AuthConstants.AUTHORIZATION_PROPERTY);

        if (authorization == null || authorization.isEmpty()) {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }

        String authHeader = authorization.get(0);
        if (!authHeader.startsWith(AuthConstants.BEARER_AUTHENTICATION_SCHEME + " ")) {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }

        String token = authHeader.substring(7); // Remove "Bearer " prefix

        try {
            // Validate token
            Claims claims = JWTTokenUtil.validateToken(token);

            // Check if it's an access token
            if (!JWTTokenUtil.isAccessToken(token)) {
                _log.error("Token is not an access token");
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
                return;
            }

            // Extract subscriber information
            String subscriberId = claims.get("subscriberId", String.class);
            String companyId = claims.get("companyId", String.class);
            String email = claims.get("email", String.class);

            User user = UserLocalServiceUtil.getUserByScreenName(1001,"selfcare");
            // Set subscriber context
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            if (serviceContext != null) {
                serviceContext.setAttribute("subscriberId", subscriberId);
                serviceContext.setAttribute("companyId", companyId);
                serviceContext.setAttribute("subscriberEmail", email);
                serviceContext.setAttribute("authType", "jwt-selfcare");
            }

            PrincipalThreadLocal.setName(user.getUserId());
            if (serviceContext != null) {
                serviceContext.setUserId(GetterUtil.getLong(PrincipalThreadLocal.getName()));
            }

            _log.debug("JWT authentication successful for subscriber: " + subscriberId);

        } catch (ExpiredJwtException e) {
            _log.error("JWT token expired", e);
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
        } catch (Exception e) {
            _log.error("JWT validation failed", e);
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
        }
    }

    private void handleExistingAuthentication(ContainerRequestContext requestContext) {
        // Get request headers
        MultivaluedMap<String, String> headers = requestContext.getHeaders();
        // Fetch authorization header
        List<String> authorization = headers.get(AuthConstants.AUTHORIZATION_PROPERTY);

        // If no authorization information present; block access
        if (authorization == null || authorization.isEmpty()) {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }

        // Set user context for existing authentication
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        if (serviceContext != null) {
            serviceContext.setUserId(GetterUtil.getLong(PrincipalThreadLocal.getName()));
        }
    }
}