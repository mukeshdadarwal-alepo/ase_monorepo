package com.alepo.se.automation.api.util;

import com.alepo.se.automation.api.constants.SSOConstants;
import com.liferay.configuration.admin.web.internal.model.ConfigurationModel;
import com.liferay.configuration.admin.web.internal.model.ConfigurationModelRetriever;
import com.liferay.portal.configuration.metatype.definitions.ExtendedObjectClassDefinition;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;

import java.io.IOException;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Utility class for common configuration operations.
 * Eliminates code duplication between OpenIDConfigAction and OpenIdConfigHelper.
 */
public class ConfigurationUtil {
    
    private static final Log _log = LogFactoryUtil.getLog(ConfigurationUtil.class);
    
    // Cache for configuration lookups to improve performance
    private static final Map<String, Configuration> configurationCache = new ConcurrentHashMap<>();
    private static final long CACHE_TTL = 60000; // 1 minute cache TTL
    private static final Map<String, Long> cacheTimestamps = new ConcurrentHashMap<>();
    
    private ConfigurationUtil() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Returns or creates a factory configuration for the given PID and factory instance ID.
     * This method includes caching to improve performance.
     */
    public static Configuration returnFactoryConfiguration(
            ConfigurationAdmin configurationAdmin, String pid, String factoryInstanceId) {
        
        if (configurationAdmin == null || pid == null || factoryInstanceId == null) {
            _log.error("Invalid parameters: configurationAdmin=" + configurationAdmin + 
                      ", pid=" + pid + ", factoryInstanceId=" + factoryInstanceId);
            return null;
        }
        
        String cacheKey = pid + ":" + factoryInstanceId;
        
        // Check cache first
        Configuration cachedConfig = getCachedConfiguration(cacheKey);
        if (cachedConfig != null) {
            return cachedConfig;
        }
        
        try {
            Configuration[] configurations = configurationAdmin.listConfigurations(
                "(&(service.pid=" + pid + "-" + factoryInstanceId + ")" +
                "(service.factoryPid=" + pid + "))"
            );
            
            if (configurations != null && configurations.length > 0) {
                Configuration config = configurations[0];
                cacheConfiguration(cacheKey, config);
                return config;
            }
            
            if (_log.isDebugEnabled()) {
                _log.debug("No existing configuration found for PID: " + pid + 
                          ", factoryInstanceId: " + factoryInstanceId);
            }
            
        } catch (IOException | org.osgi.framework.InvalidSyntaxException e) {
            _log.error(SSOConstants.ERROR_CONFIGURATION_LOOKUP_FAILED + e.getMessage(), e);
        }
        
        return null;
    }
    
    /**
     * Creates or returns an existing factory configuration.
     */
    public static Configuration createOrReturnFactoryConfiguration(
            ConfigurationAdmin configurationAdmin, String pid, String factoryInstanceId) {
        
        Configuration configuration = returnFactoryConfiguration(
            configurationAdmin, pid, factoryInstanceId);
        
        if (configuration != null) {
            return configuration;
        }
        
        try {
            configuration = configurationAdmin.createFactoryConfiguration(
                pid, factoryInstanceId);
            
            String cacheKey = pid + ":" + factoryInstanceId;
            cacheConfiguration(cacheKey, configuration);
            
            if (_log.isDebugEnabled()) {
                _log.debug("Created new factory configuration for PID: " + pid);
            }
            
            return configuration;
            
        } catch (IOException e) {
            _log.error("Failed to create factory configuration: " + e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Updates a configuration with the provided dictionary.
     */
    public static boolean updateConfiguration(Configuration configuration, Dictionary<String, Object> dictionary) {
        if (configuration == null || dictionary == null) {
            _log.error("Cannot update configuration: null configuration or dictionary");
            return false;
        }
        
        try {
            configuration.update(dictionary);
            
            if (_log.isDebugEnabled()) {
                _log.debug("Configuration updated successfully");
            }
            
            return true;
            
        } catch (IOException e) {
            _log.error(SSOConstants.ERROR_CONFIGURATION_UPDATE_FAILED + e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Deletes a configuration and removes it from cache.
     */
    public static boolean deleteConfiguration(Configuration configuration) {
        if (configuration == null) {
            return false;
        }
        
        try {
            String pid = configuration.getPid();
            configuration.delete();
            
            // Remove from cache
            configurationCache.entrySet().removeIf(entry -> {
                Configuration cached = entry.getValue();
                return cached.getPid().equals(pid);
            });
            
            if (_log.isDebugEnabled()) {
                _log.debug("Configuration deleted successfully: " + pid);
            }
            
            return true;
            
        } catch (IOException e) {
            _log.error("Failed to delete configuration: " + e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Creates a configuration model for company-scoped configurations.
     */
    public static ConfigurationModel createConfigurationModel(
            ConfigurationModelRetriever configurationModelRetriever,
            long companyId, String pid, String factoryInstanceId) {
        
        if (configurationModelRetriever == null) {
            _log.error("ConfigurationModelRetriever is null");
            return null;
        }
        
        try {
            ExtendedObjectClassDefinition.Scope scope = 
                ExtendedObjectClassDefinition.Scope.COMPANY;
            
            ConfigurationModel configurationModel = 
                configurationModelRetriever.getConfigurationModel(
                    pid, scope, String.valueOf(companyId));
            
            if (configurationModel == null) {
                configurationModel = new ConfigurationModel(
                    null, pid, factoryInstanceId, null, null, false);
            }
            
            return configurationModel;
            
        } catch (Exception e) {
            _log.error("Failed to create configuration model: " + e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Validates that all required SSO configuration properties are present and non-blank.
     */
    public static boolean validateSSOConfiguration(
            String provider, String providerName, String issuerURL, 
            String clientId, String clientSecret) {
        
        if (isBlank(provider)) {
            _log.error(SSOConstants.ERROR_MISSING_CONFIGURATION + "provider");
            return false;
        }
        
        if (isBlank(providerName)) {
            _log.error(SSOConstants.ERROR_MISSING_CONFIGURATION + "providerName");
            return false;
        }
        
        if (isBlank(issuerURL)) {
            _log.error(SSOConstants.ERROR_MISSING_CONFIGURATION + "issuerURL");
            return false;
        }
        
        if (isBlank(clientId)) {
            _log.error(SSOConstants.ERROR_MISSING_CONFIGURATION + "clientId");
            return false;
        }
        
        if (isBlank(clientSecret)) {
            _log.error(SSOConstants.ERROR_MISSING_CONFIGURATION + "clientSecret");
            return false;
        }
        
        if (!SSOConstants.PROVIDER_KEYCLOAK.equalsIgnoreCase(provider) && 
            !SSOConstants.PROVIDER_OKTA.equalsIgnoreCase(provider)) {
            _log.error(SSOConstants.ERROR_INVALID_PROVIDER + provider);
            return false;
        }
        
        return true;
    }
    
    /**
     * Creates a configuration dictionary with common SSO properties.
     */
    public static Dictionary<String, Object> createBaseConfigurationDictionary(
            String providerName, String issuerURL, String clientId, String clientSecret) {
        
        Dictionary<String, Object> dictionary = new Hashtable<>();
        
        dictionary.put(SSOConstants.CONFIG_KEY_PROVIDER_NAME, providerName);
        dictionary.put(SSOConstants.CONFIG_KEY_ISSUER_URL, issuerURL);
        dictionary.put(SSOConstants.CONFIG_KEY_CLIENT_ID, clientId);
        dictionary.put(SSOConstants.CONFIG_KEY_SECRET, clientSecret);
        dictionary.put(SSOConstants.CONFIG_KEY_TOKEN_CONNECTION_TIMEOUT, 
                      String.valueOf(SSOConstants.TOKEN_CONNECTION_TIMEOUT));
        
        return dictionary;
    }
    
    // Helper methods for caching
    
    private static Configuration getCachedConfiguration(String cacheKey) {
        Long timestamp = cacheTimestamps.get(cacheKey);
        if (timestamp == null || System.currentTimeMillis() - timestamp > CACHE_TTL) {
            configurationCache.remove(cacheKey);
            cacheTimestamps.remove(cacheKey);
            return null;
        }
        return configurationCache.get(cacheKey);
    }
    
    private static void cacheConfiguration(String cacheKey, Configuration configuration) {
        configurationCache.put(cacheKey, configuration);
        cacheTimestamps.put(cacheKey, System.currentTimeMillis());
    }
    
    private static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
}