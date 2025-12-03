package com.alepo.se.extension.auth;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.StringUtil;

import javax.servlet.http.HttpSession;

import org.keycloak.representations.AccessToken;


/**
 * KeycloakAuthProvider - Keycloak implementation of AuthProvider
 * 
 * This class handles authentication using Keycloak's token verification mechanisms.
 * 
 * @AIGeneratedComment.
 * 
 * @author aditi.sardeshpande
 */
public class KeycloakAuthProvider implements AuthProvider
{

    private static final Log _log = LogFactoryUtil.getLog(KeycloakAuthProvider.class);
    private static final String PROP_SSO_ENABLED = "alepo.sso.enabled";
    private static final String PROP_SSO_PROVIDER = "alepo.sso.provider";
    private static final String PROP_SSO_PROVIDER_NAME = "alepo.sso.providerName";


    @Override
    public String getProviderName()
    {
        return GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER_NAME), StringPool.BLANK);
    }


    @Override
    public AccessToken verifyToken(String token) throws AlepoCustomException
    {
        _log.debug("Verifying token using Keycloak provider");
        return KeycloakUtil.getInstance().verifyToken(token);
    }


    @Override
    public boolean isEnabled()
    {
        boolean ssoEnabled = GetterUtil.getBoolean(PropsUtil.get(PROP_SSO_ENABLED), false);
        if (!ssoEnabled)
        {
            return false;
        }
        String providerType = GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER), StringPool.BLANK).toLowerCase();
        return StringUtil.equals(providerType, AuthProviderFactory.PROVIDER_KEYCLOAK);
    }


    @Override
    public String getLogoutEndpoint(String authEndpointUrl, HttpSession httpSession)
    {
        // Keycloak logout endpoint is created by replacing "/auth" with "/logout"
        String logoutEndpoint = StringUtil.replaceLast(authEndpointUrl, "/auth", "/logout");
        _log.debug("Generated Keycloak logout endpoint: " + logoutEndpoint);
        return logoutEndpoint;
    }
}
