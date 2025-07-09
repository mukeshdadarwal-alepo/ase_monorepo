package com.alepo.se.automation.api;

import com.alepo.se.automation.api.constants.SSOConstants;
import com.alepo.se.automation.api.provider.KeycloakProvider;
import com.alepo.se.automation.api.provider.SSOProvider;
import com.alepo.se.automation.api.provider.SSOProviderFactory;
import com.alepo.se.automation.api.util.ConfigurationUtil;
import com.liferay.configuration.admin.web.internal.model.ConfigurationModel;
import com.liferay.configuration.admin.web.internal.util.ConfigurationModelRetriever;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.IOException;
import java.util.Dictionary;

import org.osgi.framework.Constants;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * Service component that provides company-scoped OpenID Connect configuration management.
 * This allows multi-tenant deployments to have different SSO configurations per company.
 */
@Component(immediate = true, service = OpenIdConfigHelper.class)
public class OpenIdConfigHelper {
    
    private static final Log _log = LogFactoryUtil.getLog(OpenIdConfigHelper.class);
    
    private static final String FACTORY_PID = 
        "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
    
    @Reference(target = "(!(filter.visibility=*))")
    private ConfigurationModelRetriever _configurationModelRetriever;
    
    @Reference
    private ConfigurationAdmin _configurationAdmin;
    
    /**
     * Creates or updates an OpenID Connect configuration for a specific company.
     *
     * @param company The company to configure SSO for
     * @param secret The client secret for this company's SSO configuration
     * @return true if successful, false otherwise
     */
    public boolean createOpenIDConnectConfiguration(Company company, String secret) {
        if (company == null || secret == null || secret.isBlank()) {
            _log.error("Invalid parameters: company or secret is null/blank");
            return false;
        }
        
        try {
            long companyId = company.getCompanyId();
            
            // Create configuration model
            ConfigurationModel configModel = ConfigurationUtil.createConfigurationModel(
                _configurationModelRetriever, companyId, FACTORY_PID, String.valueOf(companyId));
            
            if (configModel == null) {
                _log.error("Failed to create configuration model for company: " + companyId);
                return false;
            }
            
            // Get or create configuration
            Configuration configuration = createOrReturnCompanyConfiguration(companyId);
            if (configuration == null) {
                _log.error("Failed to create configuration for company: " + companyId);
                return false;
            }
            
            if (_log.isDebugEnabled()) {
                _log.debug("Configuration PID: " + configuration.getPid() + 
                          ", FactoryPID: " + configuration.getFactoryPid());
            }
            
            // Build configuration properties
            Dictionary<String, Object> properties = buildCompanyConfigurationDictionary(company, secret);
            if (properties == null) {
                return false;
            }
            
            // Add OSGi-specific properties
            properties.put(ConfigurationAdmin.SERVICE_FACTORYPID, FACTORY_PID);
            properties.put(Constants.SERVICE_PID, configuration.getPid());
            properties.put("companyId", companyId);
            
            if (configModel.isFactory()) {
                properties.put("configuration.cleaner.ignore", "true");
            }
            
            // Update configuration
            boolean success = ConfigurationUtil.updateConfiguration(configuration, properties);
            
            if (success) {
                _log.info("OpenID Connect configuration created/updated for company: " + 
                         company.getWebId() + " (ID: " + companyId + ")");
            }
            
            return success;
            
        } catch (PortalException e) {
            _log.error("Portal exception during SSO configuration for company " + 
                      company.getCompanyId() + ": " + e.getMessage(), e);
            return false;
        } catch (Exception e) {
            _log.error("Unexpected error during SSO configuration for company " + 
                      company.getCompanyId() + ": " + e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Deletes the OpenID Connect configuration for a specific company.
     *
     * @param company The company to remove SSO configuration for
     * @return true if successful or no configuration exists, false on error
     */
    public boolean deleteOpenIDConnectConfiguration(Company company) {
        if (company == null) {
            _log.error("Company is null");
            return false;
        }
        
        try {
            long companyId = company.getCompanyId();
            Configuration configuration = returnCompanyConfiguration(companyId);
            
            if (configuration == null) {
                if (_log.isDebugEnabled()) {
                    _log.debug("No OpenID Connect configuration to delete for company: " + companyId);
                }
                return true;
            }
            
            boolean success = ConfigurationUtil.deleteConfiguration(configuration);
            
            if (success) {
                _log.info("OpenID Connect configuration deleted for company: " + 
                         company.getWebId() + " (ID: " + companyId + ")");
            }
            
            return success;
            
        } catch (Exception e) {
            _log.error("Failed to delete OpenID Connect configuration for company " + 
                      company.getCompanyId() + ": " + e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Returns an existing configuration for a specific company.
     */
    private Configuration returnCompanyConfiguration(long companyId) {
        try {
            Configuration[] configurations = _configurationAdmin.listConfigurations(
                "(&(service.factoryPid=" + FACTORY_PID + ")" +
                "(companyId=" + companyId + "))"
            );
            
            if (configurations != null && configurations.length > 0) {
                if (_log.isDebugEnabled()) {
                    _log.debug("Found existing configuration for company: " + companyId);
                }
                return configurations[0];
            }
            
        } catch (IOException | org.osgi.framework.InvalidSyntaxException e) {
            _log.error("Error looking up configuration for company " + companyId + 
                      ": " + e.getMessage(), e);
        }
        
        return null;
    }
    
    /**
     * Creates or returns an existing configuration for a company.
     */
    private Configuration createOrReturnCompanyConfiguration(long companyId) {
        Configuration configuration = returnCompanyConfiguration(companyId);
        
        if (configuration != null) {
            return configuration;
        }
        
        try {
            configuration = _configurationAdmin.createFactoryConfiguration(
                FACTORY_PID, StringPool.QUESTION);
            
            if (_log.isDebugEnabled()) {
                _log.debug("Created new configuration for company: " + companyId);
            }
            
            return configuration;
            
        } catch (IOException e) {
            _log.error("Failed to create configuration for company " + companyId + 
                      ": " + e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Builds the configuration dictionary for a company-specific SSO configuration.
     */
    private Dictionary<String, Object> buildCompanyConfigurationDictionary(
            Company company, String clientSecret) {
        
        String realm = company.getWebId().toLowerCase();
        
        if (_log.isDebugEnabled()) {
            _log.debug("Building configuration for realm: " + realm);
        }
        
        // Read base configuration from portal properties
        String provider = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_PROVIDER_KEY), StringPool.BLANK);
        String providerName = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_PROVIDER_NAME_KEY), StringPool.BLANK);
        String rawIssuerURL = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_ISSUER_URL_KEY), StringPool.BLANK);
        String clientId = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_CLIENT_ID_KEY), StringPool.BLANK);
        
        // For Keycloak, update the realm in the issuer URL
        String issuerURL = rawIssuerURL;
        if (SSOConstants.PROVIDER_KEYCLOAK.equalsIgnoreCase(provider)) {
            issuerURL = KeycloakProvider.updateRealmInURL(rawIssuerURL, realm);
            _log.info("Keycloak issuer URL for realm '" + realm + "': " + issuerURL);
        }
        
        // Validate configuration
        if (!ConfigurationUtil.validateSSOConfiguration(
                provider, providerName, issuerURL, clientId, clientSecret)) {
            
            _log.error("Invalid SSO configuration for company " + company.getWebId() + ":");
            _log.error("  Provider: " + (provider.isEmpty() ? "[MISSING]" : provider));
            _log.error("  Provider Name: " + (providerName.isEmpty() ? "[MISSING]" : providerName));
            _log.error("  Issuer URL: " + (issuerURL.isEmpty() ? "[MISSING]" : issuerURL));
            _log.error("  Client ID: " + (clientId.isEmpty() ? "[MISSING]" : clientId));
            _log.error("  Client Secret: " + (clientSecret.isEmpty() ? "[MISSING]" : "[PROVIDED]"));
            
            return null;
        }
        
        // Get provider implementation
        SSOProvider ssoProvider = SSOProviderFactory.getProvider(provider);
        if (ssoProvider == null) {
            _log.error("Unsupported SSO provider: " + provider);
            return null;
        }
        
        // Create base configuration
        Dictionary<String, Object> dictionary = 
            ConfigurationUtil.createBaseConfigurationDictionary(
                providerName, issuerURL, clientId, clientSecret);
        
        // Add common OpenID Connect settings
        dictionary.put("scopes", "openid email profile");
        dictionary.put("discoveryEndPointCacheInMillis", "360000");
        
        // Configure provider-specific endpoints
        ssoProvider.configureEndpoints(dictionary, issuerURL);
        
        if (_log.isDebugEnabled()) {
            _log.debug("Built configuration for company " + company.getWebId() + 
                      " with provider: " + provider);
        }
        
        return dictionary;
    }
}