package com.alepo.se.automation.api.provider;

import com.alepo.se.automation.api.constants.SSOConstants;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Dictionary;

/**
 * Okta-specific SSO provider implementation.
 */
public class OktaProvider implements SSOProvider {
    
    private static final Log _log = LogFactoryUtil.getLog(OktaProvider.class);
    
    @Override
    public void configureEndpoints(Dictionary<String, Object> dictionary, String issuerURL) {
        if (dictionary == null || issuerURL == null) {
            _log.error("Invalid parameters for Okta endpoint configuration");
            return;
        }
        
        // Ensure issuerURL doesn't have trailing slash
        String baseURL = issuerURL.endsWith("/") ? 
            issuerURL.substring(0, issuerURL.length() - 1) : issuerURL;
        
        dictionary.put(SSOConstants.CONFIG_KEY_AUTH_ENDPOINT, 
                      baseURL + SSOConstants.OKTA_AUTH_ENDPOINT_SUFFIX);
        dictionary.put(SSOConstants.CONFIG_KEY_TOKEN_ENDPOINT, 
                      baseURL + SSOConstants.OKTA_TOKEN_ENDPOINT_SUFFIX);
        dictionary.put(SSOConstants.CONFIG_KEY_USER_INFO_ENDPOINT, 
                      baseURL + SSOConstants.OKTA_USER_INFO_ENDPOINT_SUFFIX);
        dictionary.put(SSOConstants.CONFIG_KEY_JWKS_URI, 
                      baseURL + SSOConstants.OKTA_JWKS_URI_SUFFIX);
        
        // Okta-specific settings
        dictionary.put(SSOConstants.CONFIG_KEY_ID_TOKEN_SIGNING_ALGORITHMS, new String[]{"RS256"});
        dictionary.put(SSOConstants.CONFIG_KEY_SUBJECT_TYPES, new String[]{"public"});
        dictionary.put("discoveryEndPoint", issuerURL + "/.well-known/openid-configuration");
        
        if (_log.isDebugEnabled()) {
            _log.debug("Configured Okta endpoints for issuerURL: " + issuerURL);
        }
    }
    
    @Override
    public String getProviderType() {
        return SSOConstants.PROVIDER_OKTA;
    }
    
    @Override
    public boolean validateConfiguration(String issuerURL) {
        if (issuerURL == null || issuerURL.trim().isEmpty()) {
            _log.error("Okta issuer URL is null or empty");
            return false;
        }
        
        // Validate that it's a valid Okta domain
        if (!issuerURL.contains(".okta.com") && !issuerURL.contains(".oktapreview.com")) {
            _log.warn("Okta issuer URL should be an Okta domain: " + issuerURL);
        }
        
        return true;
    }
}