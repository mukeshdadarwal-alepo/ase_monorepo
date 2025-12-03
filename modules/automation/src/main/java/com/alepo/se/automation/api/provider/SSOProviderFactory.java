package com.alepo.se.automation.api.provider;

import com.alepo.se.automation.api.constants.SSOConstants;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Factory for creating SSO provider instances.
 */
public class SSOProviderFactory {
    
    private static final Log _log = LogFactoryUtil.getLog(SSOProviderFactory.class);
    
    // Cache provider instances for reuse
    private static final Map<String, SSOProvider> providerCache = new ConcurrentHashMap<>();
    
    static {
        // Pre-populate cache with known providers
        providerCache.put(SSOConstants.PROVIDER_KEYCLOAK, new KeycloakProvider());
        providerCache.put(SSOConstants.PROVIDER_OKTA, new OktaProvider());
    }
    
    private SSOProviderFactory() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Gets an SSO provider instance for the given provider type.
     *
     * @param providerType The provider type (e.g., "keycloak", "okta")
     * @return The SSO provider instance, or null if not supported
     */
    public static SSOProvider getProvider(String providerType) {
        if (providerType == null) {
            _log.error("Provider type is null");
            return null;
        }
        
        String normalizedType = providerType.toLowerCase();
        SSOProvider provider = providerCache.get(normalizedType);
        
        if (provider == null) {
            _log.error("Unsupported SSO provider type: " + providerType);
        }
        
        return provider;
    }
    
    /**
     * Checks if a provider type is supported.
     *
     * @param providerType The provider type to check
     * @return true if supported, false otherwise
     */
    public static boolean isProviderSupported(String providerType) {
        return providerType != null && providerCache.containsKey(providerType.toLowerCase());
    }
}