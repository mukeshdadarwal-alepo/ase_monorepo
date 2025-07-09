package com.alepo.se.automation.api.provider;

import java.util.Dictionary;

/**
 * Strategy interface for SSO providers.
 */
public interface SSOProvider {
    
    /**
     * Configures provider-specific endpoints in the configuration dictionary.
     *
     * @param dictionary The configuration dictionary to populate
     * @param issuerURL The base issuer URL for the provider
     */
    void configureEndpoints(Dictionary<String, Object> dictionary, String issuerURL);
    
    /**
     * Gets the provider type identifier.
     *
     * @return The provider type (e.g., "keycloak", "okta")
     */
    String getProviderType();
    
    /**
     * Validates provider-specific configuration.
     *
     * @param issuerURL The issuer URL to validate
     * @return true if valid, false otherwise
     */
    boolean validateConfiguration(String issuerURL);
}