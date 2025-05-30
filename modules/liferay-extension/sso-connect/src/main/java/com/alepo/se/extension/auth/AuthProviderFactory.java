package com.alepo.se.extension.auth;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import org.keycloak.representations.AccessToken;


/**
 * AuthProviderFactory - Factory for creating auth providers based on configuration
 * 
 * This class provides a factory method to create the appropriate auth provider (Keycloak
 * or Okta) based on the portal configuration settings.
 * 
 * @AIGeneratedComment.
 * 
 * @author aditi.sardeshpande
 */
public final class AuthProviderFactory
{

    private static final Log _log = LogFactoryUtil.getLog(AuthProviderFactory.class);
    private static final String PROP_SSO_ENABLED = "alepo.sso.enabled";
    private static final String PROP_SSO_PROVIDER = "alepo.sso.provider";
    // Provider constants
    public static final String PROVIDER_OKTA = "okta";
    public static final String PROVIDER_KEYCLOAK = "keycloak";
    private static AuthProviderFactory instance;


    private AuthProviderFactory()
    {
        // Private constructor to enforce singleton pattern
    }


    /**
     * Gets the singleton instance of AuthProviderFactory
     * 
     * @return The AuthProviderFactory instance
     */
    public static synchronized AuthProviderFactory getInstance()
    {
        if (instance == null)
        {
            instance = new AuthProviderFactory();
        }
        return instance;
    }


    /**
     * Creates and returns the appropriate auth provider based on configuration
     * 
     * @return An implementation of AuthProvider interface, or null if SSO is disabled
     */
    public AuthProvider getAuthProvider()
    {
        boolean ssoEnabled = GetterUtil.getBoolean(PropsUtil.get(PROP_SSO_ENABLED), false);
        if (!ssoEnabled)
        {
            _log.debug("SSO is disabled. No auth provider will be used.");
            return null;
        }
        String providerType = GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER), StringPool.BLANK).toLowerCase();
        if (PROVIDER_OKTA.equals(providerType))
        {
            _log.debug("Using Okta authentication provider");
            return new OktaAuthProvider();
        }
        else
        {
            _log.debug("Using Keycloak authentication provider");
            return new KeycloakAuthProvider();
        }
    }
}
