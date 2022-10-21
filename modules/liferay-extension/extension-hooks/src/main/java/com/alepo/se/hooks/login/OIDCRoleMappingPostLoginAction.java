/*
 * Alepo Copyright
 */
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
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectSession;
import com.liferay.portal.security.sso.openid.connect.provider.OpenIdConnectSessionProvider;
import com.nimbusds.openid.connect.sdk.op.OIDCProviderMetadata;
import com.nimbusds.openid.connect.sdk.rp.OIDCClientMetadata;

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
 * This class is not required, as the feature of landing.page is provided by liferay. But
 * the old code also enabled the community log and role based timout extenstion so it is
 * changed to accomodate only those changes and without re-naming
 *
 */
@Component(immediate = true, enabled = true, property = "key=login.events.post", service = LifecycleAction.class)
public class OIDCRoleMappingPostLoginAction implements LifecycleAction
{

    private final static Logger LOG = LoggerFactory.getLogger(OIDCRoleMappingPostLoginAction.class);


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
        LOG.debug("OIDC Access token: {}", accessToken);
        try
        {
            User user = PortalUtil.getUser(lifecycleEvent.getRequest());
            List<Role> roles = getNewRolesFromAccessToken(user, accessToken);
            if (roles.size() > 0)
            {
                RoleLocalServiceUtil.addUserRoles(user.getUserId(), roles);
            }
        }
        catch (PortalException e)
        {
            e.printStackTrace();
        }
    }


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
     * This method removes removes role , which are already associated with the user, so
     * as to avoid un-required update
     * 
     * @param user
     * @return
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
    private OpenIdConnectProviderRegistry<OIDCClientMetadata, OIDCProviderMetadata> _openIdConnectProviderRegistry;
    @Reference
    private Portal _portal;
    @Reference
    private OpenIdConnectSessionProvider _openIdConnectSessionProvider;
}