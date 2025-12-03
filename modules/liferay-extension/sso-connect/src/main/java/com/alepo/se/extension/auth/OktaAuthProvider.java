package com.alepo.se.extension.auth;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.okta.OktaUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.StringUtil;

import javax.servlet.http.HttpSession;

import org.json.JSONObject;
import org.keycloak.representations.AccessToken;
import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * OktaAuthProvider - Okta implementation of AuthProvider
 * 
 * This class handles authentication using Okta's token introspection API and converts the
 * results to the Keycloak AccessToken format for compatibility.
 */
public class OktaAuthProvider implements AuthProvider
{

    private static final Log _log = LogFactoryUtil.getLog(OktaAuthProvider.class);
    private static final String PROP_SSO_ENABLED = "alepo.sso.enabled";
    private static final String PROP_SSO_PROVIDER = "alepo.sso.provider";
    private static final String PROP_SSO_PROVIDER_NAME = "alepo.sso.providerName";
    private static final String PROP_SSO_CLIENT_ID = "alepo.sso.openIdConnectClientId";


    @Override
    public String getProviderName()
    {
        return GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER_NAME), StringPool.BLANK);
    }


    @Override
    public AccessToken verifyToken(String token) throws AlepoCustomException
    {
        try
        {
            _log.debug("Verifying token using Okta provider");
            // Validate token with Okta
            JSONObject tokenInfo = OktaUtil.getInstance().verifyToken(token);
            if (!tokenInfo.optBoolean("active", false))
            {
                _log.warn("Okta token is inactive or invalid");
                throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            }
            // Create a Keycloak AccessToken object to maintain compatibility
            AccessToken accessToken = new AccessToken();
            // Map Okta token fields to Keycloak AccessToken fields
            if (tokenInfo.has("sub") && !tokenInfo.getString("sub").isEmpty())
            {
                accessToken.setSubject(tokenInfo.getString("sub"));
            }
            if (tokenInfo.has("username") && !tokenInfo.getString("username").isEmpty())
            {
                accessToken.setPreferredUsername(tokenInfo.getString("username"));
            }
            else if (tokenInfo.has("sub") && !tokenInfo.getString("sub").isEmpty())
            {
                // If no username is available, use the subject as fallback
                accessToken.setPreferredUsername(tokenInfo.getString("sub"));
            }
            if (tokenInfo.has("client_id") && !tokenInfo.getString("client_id").isEmpty())
            {
                // Set issued for (client_id)
                accessToken.issuedFor = tokenInfo.getString("client_id");
            }
            else
            {
                // If client_id is not available, use the configured client ID
                accessToken.issuedFor = GetterUtil.getString(PropsUtil.get(PROP_SSO_CLIENT_ID), StringPool.BLANK);
            }
            if (tokenInfo.has("exp") && !tokenInfo.isNull("exp"))
            {
                accessToken.expiration(tokenInfo.getInt("exp"));
            }
            if (tokenInfo.has("iat") && !tokenInfo.isNull("iat"))
            {
                accessToken.issuedAt(tokenInfo.getInt("iat"));
            }
            return accessToken;
        }
        catch (Exception e)
        {
            _log.error("Error validating Okta token", e);
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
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
        return StringUtil.equals(providerType, AuthProviderFactory.PROVIDER_OKTA);
    }


    @Override
    public String getLogoutEndpoint(String authEndpointUrl, HttpSession httpSession)
    {
        try
        {
            // Generate the base logout endpoint
            String logoutEndpoint = StringUtil.replaceLast(authEndpointUrl, "/authorize", "/logout");
            // We'll return just the endpoint if no session is available
            if (httpSession == null)
            {
                return logoutEndpoint;
            }
            // Try to get refresh token from session
            Object objRefreshToken = httpSession.getAttribute("refreshToken");
            if (objRefreshToken != null && !objRefreshToken.toString().isEmpty())
            {
                String refreshToken = objRefreshToken.toString();
                _log.debug("Found refresh token in session, attempting to get ID token");
                try
                {
                    // Call OktaUtil to exchange refresh token for ID token
                    String idToken = OktaUtil.getInstance().getIdTokenFromRefreshToken(refreshToken);
                    if (idToken != null && !idToken.isEmpty())
                    {
                        _log.debug("Successfully retrieved ID token from refresh token");
                        // We'll just return the endpoint with the ID token as a parameter
                        // The actual URL with redirect URI will be built in
                        // SSOLogoutAction
                        return logoutEndpoint + "?id_token_hint=" + idToken;
                    }
                }
                catch (Exception e)
                {
                    _log.warn("Error retrieving ID token from refresh token: " + e.getMessage());
                    // Continue and return just the endpoint
                }
            }
            else
            {
                _log.debug("No refresh token found in session");
            }
            // Return just the endpoint if we couldn't get an ID token
            return logoutEndpoint;
        }
        catch (Exception e)
        {
            _log.error("Error in getLogoutEndpoint: " + e.getMessage(), e);
            // Fallback to basic endpoint construction
            return StringUtil.replaceLast(authEndpointUrl, "/authorize", "/logout");
        }
    }
}