package com.alepo.se.rest.api.filter;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.Base64;

import java.util.List;
import java.util.StringTokenizer;

import javax.ws.rs.container.ContainerRequestContext;


public class KeycloakAuthFilter implements AuthFilter
{

    private Log _log = LogFactoryUtil.getLog(KeycloakAuthFilter.class.getName());


    @Override
    public void bearerAuthentication(ContainerRequestContext requestContext, List<String> authorization)
    {
        try
        {
            _log.error(" Initiate bearerAuthentication : ");
            final String accessToken = authorization.get(0).replaceFirst(AuthConstants.BEARER_AUTHENTICATION_SCHEME + " ", "");
            String screenName = KeycloakUtil.getInstance().authenticateBearerToken(accessToken);
            _log.error(" Received accessToken for user  : " + screenName);
            //
            User user = UserLocalServiceUtil.fetchUserByScreenName(CompanyThreadLocal.getCompanyId(), screenName);
            if (!user.isActive())
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INACTIVE_USER));
                return;
            }
            boolean isUserHasAllowedApiRoles = RoleBasedAccessUtility.hasAllowedApiRole(user.getCompanyId(), user.getUserId());
            if (!isUserHasAllowedApiRoles)
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INSUFFICIENT_ROLE));
            }
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setAttribute("accessToken", accessToken);
            serviceContext.setUserId(user.getUserId());
            return;
        }
        catch (Exception e)
        {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
    }


    @Override
    public void basicAuthentication(ContainerRequestContext requestContext, List<String> authorization)
    {
        try
        {
            _log.error(" Initiate basicAuthentication : ");
            // Get encoded username and password
            final String encodedUserPassword = authorization.get(0).replaceFirst(AuthConstants.BASIC_AUTHENTICATION_SCHEME + " ", "");
            // Decode username and password
            String usernameAndPassword = new String(Base64.decode(encodedUserPassword));
            // Split username and password tokens
            final StringTokenizer tokenizer = new StringTokenizer(usernameAndPassword, ":");
            final String username = tokenizer.nextToken();
            final String password = tokenizer.nextToken();
            String accessToken = KeycloakUtil.getInstance().directGrantAuth(username, password);
            //
            User user = UserLocalServiceUtil.fetchUserByScreenName(CompanyThreadLocal.getCompanyId(), username);
            if (!user.isActive())
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INACTIVE_USER));
                return;
            }
            boolean isUserHasAllowedApiRoles = RoleBasedAccessUtility.hasAllowedApiRole(user.getCompanyId(), user.getUserId());
            if (!isUserHasAllowedApiRoles)
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INSUFFICIENT_ROLE));
            }
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setAttribute("accessToken", accessToken);
            serviceContext.setUserId(user.getUserId());
            return;
        }
        catch (AlepoCustomException e)
        {
            requestContext.abortWith(AuthFilter.getAuthError(e.getErrorKey()));
            return;
        }
        catch (RuntimeException e)
        {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
        catch (Exception e)
        {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
    }
}
