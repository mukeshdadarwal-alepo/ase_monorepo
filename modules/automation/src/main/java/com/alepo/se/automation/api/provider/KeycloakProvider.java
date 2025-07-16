package com.alepo.se.automation.api.provider;

import com.alepo.se.automation.api.constants.SSOConstants;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Dictionary;

/**
 * Keycloak-specific SSO provider implementation.
 */
public class KeycloakProvider implements SSOProvider {
    
    private static final Log _log = LogFactoryUtil.getLog(KeycloakProvider.class);
    
    @Override
    public void configureEndpoints(Dictionary<String, Object> dictionary, String issuerURL) {
        if (dictionary == null || issuerURL == null) {
            _log.error("Invalid parameters for Keycloak endpoint configuration");
            return;
        }
        
        // Ensure issuerURL doesn't have trailing slash
        String baseURL = issuerURL.endsWith("/") ? 
            issuerURL.substring(0, issuerURL.length() - 1) : issuerURL;
        
        dictionary.put(SSOConstants.CONFIG_KEY_AUTH_ENDPOINT, 
                      baseURL + SSOConstants.KEYCLOAK_AUTH_ENDPOINT_SUFFIX);
        dictionary.put(SSOConstants.CONFIG_KEY_TOKEN_ENDPOINT, 
                      baseURL + SSOConstants.KEYCLOAK_TOKEN_ENDPOINT_SUFFIX);
        dictionary.put(SSOConstants.CONFIG_KEY_USER_INFO_ENDPOINT, 
                      baseURL + SSOConstants.KEYCLOAK_USER_INFO_ENDPOINT_SUFFIX);
        dictionary.put(SSOConstants.CONFIG_KEY_JWKS_URI, 
                      baseURL + SSOConstants.KEYCLOAK_JWKS_URI_SUFFIX);
        
        // Keycloak-specific settings
        dictionary.put(SSOConstants.CONFIG_KEY_ID_TOKEN_SIGNING_ALGORITHMS, new String[]{"RS256"});
        dictionary.put(SSOConstants.CONFIG_KEY_SUBJECT_TYPES, new String[]{"public", "pairwise"});
        dictionary.put("discoveryEndPoint", "");
        
        if (_log.isDebugEnabled()) {
            _log.debug("Configured Keycloak endpoints for issuerURL: " + issuerURL);
        }
    }
    
    @Override
    public String getProviderType() {
        return SSOConstants.PROVIDER_KEYCLOAK;
    }
    
    @Override
    public boolean validateConfiguration(String issuerURL) {
        if (issuerURL == null || issuerURL.trim().isEmpty()) {
            _log.error("Keycloak issuer URL is null or empty");
            return false;
        }
        
        // Validate that it contains /realms/ path
        if (!issuerURL.contains("/realms/")) {
            _log.warn("Keycloak issuer URL should contain /realms/ path: " + issuerURL);
        }
        
        return true;
    }
    
    /**
     * Updates the realm in the issuer URL for company-specific configurations.
     *
     * @param issuerURL The original issuer URL
     * @param realm The realm to use
     * @return The updated issuer URL
     */
    public static String updateRealmInURL(String issuerURL, String realm) {
        if (issuerURL == null || realm == null) {
            return issuerURL;
        }
        
        // Use simple string replacement instead of regex for better performance
        return issuerURL.replace("/realms/" + SSOConstants.DEFAULT_REALM, "/realms/" + realm);
    }
}