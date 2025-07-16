package com.alepo.se.automation.api;

import com.alepo.se.automation.api.constants.SSOConstants;
import com.alepo.se.automation.api.provider.SSOProvider;
import com.alepo.se.automation.api.provider.SSOProviderFactory;
import com.alepo.se.automation.api.util.ConfigurationUtil;
import com.liferay.configuration.admin.web.internal.display.context.ConfigurationScopeDisplayContext;
import com.liferay.configuration.admin.web.internal.model.ConfigurationModel;
import com.liferay.configuration.admin.web.internal.util.ConfigurationModelRetriever;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.IOException;
import java.util.Dictionary;
import java.util.Map;

import org.osgi.framework.Constants;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Lifecycle action that automatically configures OpenID Connect SSO settings
 * based on portal properties during application startup.
 */
@Component(
    immediate = true, 
    property = {
        "key=portal.instance.lifecycle.events", 
        "service.ranking:Integer=-100"
    }, 
    service = LifecycleAction.class
)
public class OpenIDConfigAction implements LifecycleAction {
    
    private static final Log _log = LogFactoryUtil.getLog(OpenIDConfigAction.class);
    
    private static final String FACTORY_PID = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
    
    @Reference(target = "(!(filter.visibility=*))")
    private ConfigurationModelRetriever _configurationModelRetriever;
    
    @Reference
    private ConfigurationAdmin _configurationAdmin;


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException {
        boolean ssoEnabled = GetterUtil.getBoolean(
            PropsUtil.get(SSOConstants.SSO_ENABLED_KEY), false);
        
        if (ssoEnabled) {
            _log.info("SSO is enabled, configuring OpenID Connect...");
            if (createOpenIDConnectConfiguration()) {
                _log.info("OpenID Connect configuration created successfully");
            } else {
                _log.error("Failed to create OpenID Connect configuration");
                throw new ActionException("Failed to configure SSO");
            }
        } else {
            _log.info("SSO is disabled, removing OpenID Connect configuration...");
            if (deleteOpenIDConnectConfiguration()) {
                _log.info("OpenID Connect configuration removed successfully");
            }
        }
    }


    /**
     * Creates or updates the OpenID Connect configuration based on portal properties.
     *
     * @return true if successful, false otherwise
     */
    private boolean createOpenIDConnectConfiguration() {
        try {
            // Get default company for system-wide configuration
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(
                PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            String languageId = LanguageUtil.getLanguage().getLanguageId(company.getLocale());
            
            // Get configuration model
            ExtendedObjectClassDefinition.Scope scope = ExtendedObjectClassDefinition.Scope.SYSTEM;
            ConfigurationScopeDisplayContext context = new ConfigurationScopeDisplayContext(scope, null);
            
            Map<String, ConfigurationModel> configurationModels = 
                _configurationModelRetriever.getConfigurationModels(
                    languageId, context.getScope(), context.getScopePK());
            
            ConfigurationModel configModel = configurationModels.get(FACTORY_PID);
            if (configModel == null) {
                _log.warn("Configuration model not found for PID: " + FACTORY_PID);
            }
            
            // Create or get existing configuration
            Configuration configuration = ConfigurationUtil.createOrReturnFactoryConfiguration(
                _configurationAdmin, FACTORY_PID, StringPool.QUESTION);
            
            if (configuration == null) {
                _log.error("Failed to create configuration for PID: " + FACTORY_PID);
                return false;
            }
            
            if (_log.isDebugEnabled()) {
                _log.debug("Configuration PID: " + configuration.getPid() + 
                          ", FactoryPID: " + configuration.getFactoryPid());
            }
            
            // Build and validate configuration properties
            Dictionary<String, Object> properties = buildConfigurationDictionary();
            if (properties == null) {
                return false;
            }
            
            // Add OSGi-specific properties
            properties.put(ConfigurationAdmin.SERVICE_FACTORYPID, FACTORY_PID);
            properties.put(Constants.SERVICE_PID, configuration.getPid());
            
            if (configModel != null && configModel.isFactory()) {
                properties.put("configuration.cleaner.ignore", "true");
            }
            
            // Update configuration
            return ConfigurationUtil.updateConfiguration(configuration, properties);
            
        } catch (PortalException e) {
            _log.error("Portal exception during SSO configuration: " + e.getMessage(), e);
            return false;
        } catch (Exception e) {
            _log.error("Unexpected error during SSO configuration: " + e.getMessage(), e);
            return false;
        }
    }


    /**
     * Deletes the existing OpenID Connect configuration.
     *
     * @return true if successful or no configuration exists, false on error
     */
    private boolean deleteOpenIDConnectConfiguration() {
        try {
            Configuration configuration = ConfigurationUtil.returnFactoryConfiguration(
                _configurationAdmin, FACTORY_PID, StringPool.QUESTION);
            
            if (configuration == null) {
                if (_log.isDebugEnabled()) {
                    _log.debug("No OpenID Connect configuration to delete");
                }
                return true;
            }
            
            return ConfigurationUtil.deleteConfiguration(configuration);
            
        } catch (Exception e) {
            _log.error("Failed to delete OpenID Connect configuration: " + e.getMessage(), e);
            return false;
        }
    }


    // These methods have been moved to ConfigurationUtil to eliminate duplication


    /**
     * Builds the configuration dictionary from portal properties.
     *
     * @return Configuration dictionary or null if validation fails
     */
    private Dictionary<String, Object> buildConfigurationDictionary() {
        // Read configuration from portal properties
        String provider = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_PROVIDER_KEY), StringPool.BLANK);
        String providerName = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_PROVIDER_NAME_KEY), StringPool.BLANK);
        String issuerURL = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_ISSUER_URL_KEY), StringPool.BLANK);
        String clientId = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_CLIENT_ID_KEY), StringPool.BLANK);
        String clientSecret = GetterUtil.getString(
            PropsUtil.get(SSOConstants.SSO_CLIENT_SECRET_KEY), StringPool.BLANK);
        
        // Validate configuration
        if (!ConfigurationUtil.validateSSOConfiguration(
                provider, providerName, issuerURL, clientId, clientSecret)) {
            
            _log.error("Invalid SSO configuration in portal-ext.properties:");
            _log.error("  " + SSOConstants.SSO_PROVIDER_KEY + " = " + 
                      (provider.isEmpty() ? "[MISSING]" : provider));
            _log.error("  " + SSOConstants.SSO_PROVIDER_NAME_KEY + " = " + 
                      (providerName.isEmpty() ? "[MISSING]" : providerName));
            _log.error("  " + SSOConstants.SSO_ISSUER_URL_KEY + " = " + 
                      (issuerURL.isEmpty() ? "[MISSING]" : issuerURL));
            _log.error("  " + SSOConstants.SSO_CLIENT_ID_KEY + " = " + 
                      (clientId.isEmpty() ? "[MISSING]" : clientId));
            _log.error("  " + SSOConstants.SSO_CLIENT_SECRET_KEY + " = " + 
                      (clientSecret.isEmpty() ? "[MISSING]" : "[HIDDEN]"));
            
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
            _log.debug("Built configuration for provider: " + provider);
        }
        
        return dictionary;
    }
}
