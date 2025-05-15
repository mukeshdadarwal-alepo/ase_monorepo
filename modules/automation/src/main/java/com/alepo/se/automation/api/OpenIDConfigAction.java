package com.alepo.se.automation.api;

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
import java.security.ProviderException;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;

import org.osgi.framework.Constants;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=10"}, service = LifecycleAction.class)
public class OpenIDConfigAction implements LifecycleAction
{

    public static Log _logger = LogFactoryUtil.getLog(OpenIDConfigAction.class);
    private static final String PROVIDER_KEYCLOAK = "keycloak";
    private static final String PROVIDER_OKTA = "okta";
    //
    @Reference(target = "(!(filter.visibility=*))")
    private ConfigurationModelRetriever _configurationModelRetriever;
    //
    @Reference
    private ConfigurationAdmin _configurationAdmin;


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        if (GetterUtil.getBoolean(PropsUtil.get("alepo.sso.enabled"), false))
        {
            _logger.info("'alepo.sso.enabled' is set to be true, will configure openID connect configuration ! ");
            createOpenIDConnectConfiguration();
            _logger.info("createOpenIDConnectConfiguration called successfully !");
        }
        else
        {
            _logger.info("'alepo.sso.enabled' is set to be false, will delete existing openID connect configuration ! ");
            deleteOpenIDConnectConfiguration();
            _logger.info("deleteOpenIDConnectConfiguration called successfully !");
        }
    }


    public void createOpenIDConnectConfiguration()
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            String languageId = LanguageUtil.getLanguage().getLanguageId(company.getLocale());
            String factoryPid = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
            //
            ExtendedObjectClassDefinition.Scope scope = ExtendedObjectClassDefinition.Scope.SYSTEM;
            ConfigurationScopeDisplayContext configurationScopeDisplayContext = new ConfigurationScopeDisplayContext(scope, null);
            Map<String, ConfigurationModel> configurationModels = _configurationModelRetriever.getConfigurationModels(languageId,
                    configurationScopeDisplayContext.getScope(), configurationScopeDisplayContext.getScopePK());
            //
            ConfigurationModel configurationModel = configurationModels.get(factoryPid);
            Configuration configuration = createOrReturnFactoryConfiguration(factoryPid);
            configurationModel = new ConfigurationModel(configurationModel.getBundleLocation(), configurationModel.getBundleSymbolicName(),
                    configurationModel.getClassLoader(), configuration, configurationModel.getExtendedObjectClassDefinition(),
                    configurationModel.isFactory());
            _logger.info(" Configuration PID :" + configuration.getPid() + " FactoryPID:" + configuration.getFactoryPid());
            Dictionary<String, Object> configuredProperties = getConfigurationDictionary();
            configuredProperties.put(ConfigurationAdmin.SERVICE_FACTORYPID, factoryPid);
            configuredProperties.put(Constants.SERVICE_PID, configuration.getPid());
            if (configurationModel.isFactory())
            {
                configuredProperties.put("configuration.cleaner.ignore", "true");
            }
            configuration.update(configuredProperties);
            _logger.info(" OpenID connect configuration updated successfully !");
        }
        catch (PortalException | IOException e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
    }


    public void deleteOpenIDConnectConfiguration()
    {
        try
        {
            String factoryPid = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
            Configuration configuration = returnFactoryConfiguration(factoryPid);
            if (configuration != null)
            {
                configuration.delete();
                _logger.info("OpenID connect Configuration Deleted successfully !");
            }
        }
        catch (Exception e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
    }


    private Configuration returnFactoryConfiguration(String factoryPid)
    {
        Configuration configuration = null;
        try
        {
            Configuration[] listConfigurations = _configurationAdmin.listConfigurations("(service.factoryPid=" + factoryPid + ")");
            if (listConfigurations != null && listConfigurations.length > 0)
            {
                configuration = listConfigurations[0];
                _logger.info(" Checking existing configuration : " + configuration);
            }
        }
        catch (Exception e)
        {
            _logger.error(" Exception : " + e.getMessage());
        }
        return configuration;
    }


    private Configuration createOrReturnFactoryConfiguration(String factoryPid)
    {
        Configuration configuration = null;
        try
        {
            Configuration[] listConfigurations = _configurationAdmin.listConfigurations("(service.factoryPid=" + factoryPid + ")");
            if (listConfigurations != null && listConfigurations.length > 0)
            {
                configuration = listConfigurations[0];
                _logger.info(" Updating existing configuration : " + configuration);
            }
            else
            {
                configuration = _configurationAdmin.createFactoryConfiguration(factoryPid, StringPool.QUESTION);
                _logger.trace("Created new configuration : " + configuration);
            }
        }
        catch (IOException | InvalidSyntaxException e)
        {
            _logger.error(" Exception : " + e.getMessage());
        }
        return configuration;
    }


    public Dictionary<String, Object> getConfigurationDictionary()
    {
        Dictionary<String, Object> dictionary = new Hashtable<String, Object>();
        try
        {
            //
            String issuerURL = GetterUtil.getString(PropsUtil.get("alepo.sso.issuerURL"), StringPool.BLANK);
            String openIdConnectClientId = GetterUtil.getString(PropsUtil.get("alepo.sso.openIdConnectClientId"), StringPool.BLANK);
            String openIdConnectClientSecret = GetterUtil.getString(PropsUtil.get("alepo.sso.openIdConnectClientSecret"), StringPool.BLANK);
            String providerName = GetterUtil.getString(PropsUtil.get("alepo.sso.providerName"), StringPool.BLANK);
            String provider = GetterUtil.getString(PropsUtil.get("alepo.sso.provider"), StringPool.BLANK);
            if (issuerURL.isBlank() || openIdConnectClientId.isBlank() || openIdConnectClientId.isBlank() || providerName.isBlank()
                    || provider.isBlank())
            {
                _logger.error("Please check the following configuration properties in portal-ext.properties");
                _logger.error(" alepo.sso.issuerURL                 = " + issuerURL);
                _logger.error(" alepo.sso.openIdConnectClientId     = " + openIdConnectClientId);
                _logger.error(" alepo.sso.openIdConnectClientSecret = " + openIdConnectClientSecret);
                _logger.error(" alepo.sso.providerName              = " + providerName);
                _logger.error(" alepo.sso.provider              = " + provider);
                throw new ProviderException("OpenId Connect provider information is not properly configured ! ");
            }
            //
            dictionary.put("openIdConnectClientId", openIdConnectClientId);
            dictionary.put("openIdConnectClientSecret", openIdConnectClientSecret);
            dictionary.put("providerName", providerName);
            dictionary.put("issuerURL", issuerURL);
            /**
             * Added "offline_access" scope to request refresh tokens from the OpenID
             * provider. Without this scope, the authentication flow will not return
             * refresh tokens, which are necessary for maintaining user sessions without
             * requiring re-authentication when access tokens expire.
             */
            dictionary.put("scopes", "openid email profile");
            dictionary.put("subjectTypes", new String[]{"public"});
            dictionary.put("tokenConnectionTimeout", 1000);
            dictionary.put("idTokenSigningAlgValues", new String[]{"RS256"});
            dictionary.put("discoveryEndPointCacheInMillis", 360000);
            if (PROVIDER_KEYCLOAK.equals(provider.toLowerCase()))
            {
                dictionary.put("authorizationEndPoint", issuerURL + "/protocol/openid-connect/auth");
                dictionary.put("jwksURI", issuerURL + "/protocol/openid-connect/certs");
                dictionary.put("tokenEndPoint", issuerURL + "/protocol/openid-connect/token");
                dictionary.put("userInfoEndPoint", issuerURL + "/protocol/openid-connect/userinfo");
                dictionary.put("discoveryEndPoint", "");
            }
            else if (PROVIDER_OKTA.equals(provider.toLowerCase()))
            {
                dictionary.put("authorizationEndPoint", issuerURL + "/oauth2/v1/authorize");
                dictionary.put("jwksURI", issuerURL + "/oauth2/v1/keys");
                dictionary.put("tokenEndPoint", issuerURL + "/oauth2/v1/token");
                dictionary.put("userInfoEndPoint", issuerURL + "/oauth2/v1/userinfo");
                dictionary.put("discoveryEndPoint", issuerURL + "/.well-known/openid-configuration");
            }
        }
        catch (Exception e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
        return dictionary;
    }
}
