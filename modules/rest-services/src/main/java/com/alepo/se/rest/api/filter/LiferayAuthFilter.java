package com.alepo.se.rest.api.filter;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.pwd.PasswordEncryptorUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.Base64;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.List;
import java.util.StringTokenizer;

import javax.ws.rs.container.ContainerRequestContext;


public class LiferayAuthFilter implements AuthFilter
{

    private Log _log = LogFactoryUtil.getLog(LiferayAuthFilter.class.getName());
    private String ALLOWED_API_ROLES_FOR_API = GetterUtil.get(PortalUtil.getPortalProperties().getProperty("allowedRolesForApi"), "API");


    @Override
    public void bearerAuthentication(ContainerRequestContext requestContext, List<String> authorization)
    {
        requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
        return;
    }


    @Override
    public void basicAuthentication(ContainerRequestContext requestContext, final List<String> authorization)
    {
        try
        {
            _log.error(" Initiate authenticateForBasic - authenticateForBasic : ");
            // Get encoded username and password
            final String encodedUserPassword = authorization.get(0).replaceFirst(AuthConstants.BASIC_AUTHENTICATION_SCHEME + " ", "");
            // Decode username and password
            String usernameAndPassword = new String(Base64.decode(encodedUserPassword));
            // Split username and password tokens
            final StringTokenizer tokenizer = new StringTokenizer(usernameAndPassword, ":");
            final String username = tokenizer.nextToken();
            final String password = tokenizer.nextToken();
            User user = UserLocalServiceUtil.fetchUserByScreenName(CompanyThreadLocal.getCompanyId(), username);
            if (!user.isActive())
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INACTIVE_USER));
                return;
            }
            String userPassword = user.getPassword();
            if (!user.isPasswordEncrypted())
            {
                userPassword = PasswordEncryptorUtil.encrypt(userPassword);
            }
            String encPassword = PasswordEncryptorUtil.encrypt(password, userPassword);
            if (!(userPassword.equals(password) || userPassword.equals(encPassword)))
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
                return;
            }
            String[] allowedRoles = ALLOWED_API_ROLES_FOR_API.split(",");
            boolean isUserHasAllowedApiRoles = false;
            for (String allowedRole : allowedRoles)
            {
                if (UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), allowedRole, user.getUserId(), true))
                {
                    isUserHasAllowedApiRoles = true;
                    break;
                }
            }
            if (!isUserHasAllowedApiRoles)
            {
                requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INSUFFICIENT_ROLE));
            }
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            return;
        }
        catch (RuntimeException | PortalException e)
        {
            _log.error(e.getMessage());
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
    }
}
