package com.alepo.se.hooks.login;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectSession;
import com.liferay.portal.security.sso.openid.connect.provider.OpenIdConnectSessionProvider;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * The OIDCRoleMappingPostLoginAction class, responsible for mapping roles of a user post
 * login via OIDC.
 *
 * This class implements the LifecycleAction interface and is invoked after a user logs in
 * using OpenID Connect. It manages the assignment of roles to the user based on the OIDC
 * claims and existing role mappings.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, enabled = true, property = "key=login.events.post", service = LifecycleAction.class)
public class OIDCRoleMappingPostLoginAction implements LifecycleAction
{

    private final static Logger LOG = LoggerFactory.getLogger(OIDCRoleMappingPostLoginAction.class);


    /**
     * Retrieves the OpenIdConnectSession associated with the current HttpSession. This
     * method is used to obtain the session information for the user authenticated via
     * OpenID Connect.
     *
     * @param httpSession The HttpSession from which to retrieve the OpenIdConnectSession.
     * @return The OpenIdConnectSession object corresponding to the current user session.
     *
     * @AIGeneratedComment.
     */
    protected OpenIdConnectSession getOpenIdConnectSession(HttpSession httpSession)
    {
        Object openIdConnectSessionObject = _openIdConnectSessionProvider.getOpenIdConnectSession(httpSession);
        if (openIdConnectSessionObject instanceof OpenIdConnectSession)
        {
            OpenIdConnectSession openIdConnectSession = (OpenIdConnectSession) openIdConnectSessionObject;
            return openIdConnectSession;
        }
        return null;
    }


    /**
     * Processes lifecycle events by executing the appropriate actions based on the event
     * type. This method serves as an event handler for various lifecycle events and may
     * trigger additional processes or workflows as a result of the event.
     *
     * @param lifecycleEvent The LifecycleEvent object containing information about the
     *            event to process.
     * @throws ActionException If an error occurs during the processing of the lifecycle
     *             event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        HttpSession httpSession = lifecycleEvent.getRequest().getSession(false);
        OpenIdConnectSession openIdConnectSession = getOpenIdConnectSession(httpSession);
        if (openIdConnectSession == null)
        {
            LOG.debug("Skipping action, the user did not sign in with OIDC");
            return;
        }
        String accessToken = openIdConnectSession.getAccessTokenValue();
        httpSession.setAttribute("accessToken", accessToken);
        LOG.debug("OIDC Access token: {}", accessToken);
        String refreshToken = null;
        try
        {
            refreshToken = openIdConnectSession.getRefreshTokenValue();
            if (refreshToken != null && !refreshToken.isEmpty())
            {
                httpSession.setAttribute("refreshToken", refreshToken);
                LOG.debug("OIDC Refresh token stored in session");
            }
            else
            {
                LOG.debug("OIDC Refresh token is null or empty");
            }
        }
        catch (Exception e)
        {
            LOG.warn("Error retrieving refresh token from OIDC session: {}", e.getMessage());
        }
        try
        {
            User user = _portal.getUser(lifecycleEvent.getRequest());
            List<Role> roles = getNewRolesFromAccessToken(user, accessToken);
            if (roles.size() > 0)
            {
                RoleLocalServiceUtil.addUserRoles(user.getUserId(), roles);
            }
        }
        catch (PortalException e)
        {
            LOG.error("Error in processing guest file: " + e.getMessage());
        }
    }


    /**
     * Extracts and returns new roles assigned to the user based on the provided access
     * token. This method decodes the access token to identify roles that are not already
     * associated with the user.
     *
     * @param user The user whose roles are to be updated.
     * @param accessToken The access token used to fetch additional roles.
     * @return A list of Role objects that are newly assigned to the user.
     *
     * @AIGeneratedComment.
     */
    private List<Role> getNewRolesFromAccessToken(User user, String accessToken)
    {
        List<Role> roles = new ArrayList<Role>();
        try
        {
            String[] chunks = accessToken.split("\\.");
            Base64.Decoder decoder = Base64.getUrlDecoder();
            // String header = new String(decoder.decode(chunks[0]));
            String payload = new String(decoder.decode(chunks[1]));
            JSONObject payloadObject = JSONFactoryUtil.createJSONObject(payload);
            JSONObject realmAccessObject = payloadObject.getJSONObject("realm_access");
            JSONArray rolesArray = realmAccessObject.getJSONArray("roles");
            List<String> systemRoles = getOnlyNewSystemRole(user);
            for (Object roleO : rolesArray)
            {
                String roleName = (String) roleO;
                if (systemRoles.contains(roleName))
                {
                    roles.add(RoleLocalServiceUtil.getRole(CompanyThreadLocal.getCompanyId(), roleName));
                }
            }
        }
        catch (Exception e)
        {
            return null;
        }
        return roles;
    }


    /**
     * Retrieves a list of new system roles for the given user. This method compares the
     * existing roles of the user with the system roles and returns only those that are
     * newly assigned.
     *
     * @param user The User object for which to retrieve new system roles.
     * @return A list of new system role names as strings.
     *
     * @AIGeneratedComment.
     */
    private List<String> getOnlyNewSystemRole(User user)
    {
        List<String> systemRoles = Arrays.asList(PropsUtil.getArray("system.roles"));
        List<String> userRoleNameList = user.getRoles().stream().map(role -> role.getName()).collect(Collectors.toList());
        List<String> newRoles = systemRoles.parallelStream().filter(roleName -> !userRoleNameList.contains(roleName)).collect(Collectors.toList());
        LOG.debug(" newRoles {}", newRoles);
        return newRoles;
    }

    @Reference
    private Portal _portal;
    @Reference
    private OpenIdConnectSessionProvider _openIdConnectSessionProvider;
}