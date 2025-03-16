package com.alepo.se.automation.api;

import com.liferay.configuration.admin.web.internal.display.context.ConfigurationScopeDisplayContext;
import com.liferay.configuration.admin.web.internal.model.ConfigurationModel;
import com.liferay.configuration.admin.web.internal.util.ConfigurationModelRetriever;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.util.GetterUtil;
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


@Component(immediate = true, service = OpenIdConfigHelper.class)
public class OpenIdConfigHelper
{

    public static Log _logger = LogFactoryUtil.getLog(OpenIdConfigHelper.class);
    //
    @Reference(target = "(!(filter.visibility=*))")
    private ConfigurationModelRetriever _configurationModelRetriever;
    //
    @Reference
    private ConfigurationAdmin _configurationAdmin;


    public void createOpenIDConnectConfiguration(Company company, String secret)
    {
        try
        {
            String languageId = LanguageUtil.getLanguage().getLanguageId(company.getLocale());
            String factoryPid = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
            ExtendedObjectClassDefinition.Scope scope = ExtendedObjectClassDefinition.Scope.COMPANY;
            String scopePK = String.valueOf(company.getCompanyId());
            ConfigurationScopeDisplayContext configurationScopeDisplayContext = new ConfigurationScopeDisplayContext(scope, scopePK);
            Map<String, ConfigurationModel> configurationModels = _configurationModelRetriever.getConfigurationModels(languageId,
                    configurationScopeDisplayContext.getScope(), configurationScopeDisplayContext.getScopePK());
            //
            ConfigurationModel configurationModel = configurationModels.get(factoryPid);
            Configuration configuration = createOrReturnFactoryConfiguration(factoryPid, company.getCompanyId());
            if (configurationModel != null)
            {
                configurationModel = new ConfigurationModel(configurationModel.getBundleLocation(), configurationModel.getBundleSymbolicName(),
                        configurationModel.getClassLoader(), configuration, configurationModel.getExtendedObjectClassDefinition(),
                        configurationModel.isFactory());
            }
            else
            {
                _logger.error("Configuration model not found for factoryPid: " + factoryPid);
                return;
            }
            _logger.info(" Configuration PID :" + configuration.getPid() + " FactoryPID:" + configuration.getFactoryPid());
            Dictionary<String, Object> configuredProperties = getConfigurationDictionary(company, secret);
            configuredProperties.put(ConfigurationAdmin.SERVICE_FACTORYPID, factoryPid);
            configuredProperties.put(Constants.SERVICE_PID, configuration.getPid());
            configuredProperties.put("companyId", company.getCompanyId());
            if (configurationModel.isFactory())
            {
                configuredProperties.put("configuration.cleaner.ignore", "true");
            }
            configuration.update(configuredProperties);
            _logger.info(" OpenID connect configuration updated successfully for company ID: " + company.getCompanyId());
        }
        catch (PortalException | IOException e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
    }


    public void deleteOpenIDConnectConfiguration(Company company)
    {
        try
        {
            String factoryPid = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
            Configuration configuration = returnFactoryConfiguration(factoryPid, company.getCompanyId());
            if (configuration != null)
            {
                configuration.delete();
                _logger.info("OpenID connect Configuration Deleted successfully for company ID: " + company.getCompanyId());
            }
        }
        catch (Exception e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
    }


    private Configuration returnFactoryConfiguration(String factoryPid, long companyId)
    {
        Configuration configuration = null;
        try
        {
            Configuration[] listConfigurations = _configurationAdmin
                    .listConfigurations("(&(service.factoryPid=" + factoryPid + ")(companyId=" + companyId + "))");
            if (listConfigurations != null && listConfigurations.length > 0)
            {
                configuration = listConfigurations[0];
                _logger.info(" Checking existing configuration for company ID " + companyId + ": " + configuration);
            }
        }
        catch (Exception e)
        {
            _logger.error(" Exception : " + e.getMessage());
        }
        return configuration;
    }


    private Configuration createOrReturnFactoryConfiguration(String factoryPid, long companyId)
    {
        Configuration configuration = null;
        try
        {
            Configuration[] listConfigurations = _configurationAdmin
                    .listConfigurations("(&(service.factoryPid=" + factoryPid + ")(companyId=" + companyId + "))");
            if (listConfigurations != null && listConfigurations.length > 0)
            {
                configuration = listConfigurations[0];
                _logger.info(" Updating existing configuration for company ID " + companyId + ": " + configuration);
            }
            else
            {
                configuration = _configurationAdmin.createFactoryConfiguration(factoryPid, StringPool.QUESTION);
                _logger.trace("Created new configuration for company ID " + companyId + ": " + configuration);
            }
        }
        catch (IOException | InvalidSyntaxException e)
        {
            _logger.error(" Exception : " + e.getMessage());
        }
        return configuration;
    }


    public Dictionary<String, Object> getConfigurationDictionary(Company company, String secret)
    {
        Dictionary<String, Object> dictionary = new Hashtable<String, Object>();
        try
        {
            String realm = company.getVirtualHostname().split("\\.")[0];
            _logger.info("-------> Extracted Realm :  " + realm);
            String issuerURL = (realm.equalsIgnoreCase("localhost"))
                    ? (GetterUtil.getString(PropsUtil.get("alepo.keycloak.issuerURL"), StringPool.BLANK))
                    : GetterUtil.getString(PropsUtil.get("alepo.keycloak.issuerURL"), StringPool.BLANK).replace("alepo", realm);
            _logger.info("-------> Extracted issuerURL :  " + issuerURL);
            String openIdConnectClientId = GetterUtil.getString(PropsUtil.get("alepo.keycloak.openIdConnectClientId"), StringPool.BLANK);
            String openIdConnectClientSecret = secret;
            String providerName = GetterUtil.getString(PropsUtil.get("alepo.keycloak.providerName"), StringPool.BLANK);
            if (issuerURL.isBlank() || openIdConnectClientId.isBlank() || openIdConnectClientSecret.isBlank() || providerName.isBlank())
            {
                _logger.error("Please check the following configuration properties in portal-ext.properties");
                _logger.error(" alepo.keycloak.issuerURL                 = " + issuerURL);
                _logger.error(" alepo.keycloak.openIdConnectClientId     = " + openIdConnectClientId);
                _logger.error(" alepo.keycloak.openIdConnectClientSecret = " + openIdConnectClientSecret);
                _logger.error(" alepo.keycloak.providerName              = " + providerName);
                throw new ProviderException("OpenId Connect provider information is not properly configured ! ");
            }
            //
            dictionary.put("openIdConnectClientId", openIdConnectClientId);
            dictionary.put("openIdConnectClientSecret", openIdConnectClientSecret);
            dictionary.put("providerName", providerName);
            dictionary.put("issuerURL", issuerURL);
            dictionary.put("authorizationEndPoint", issuerURL + "/protocol/openid-connect/auth");
            dictionary.put("jwksURI", issuerURL + "/protocol/openid-connect/certs");
            dictionary.put("tokenEndPoint", issuerURL + "/protocol/openid-connect/token");
            dictionary.put("userInfoEndPoint", issuerURL + "/protocol/openid-connect/userinfo");
            dictionary.put("scopes", "openid email profile");
            dictionary.put("subjectTypes", new String[]{"public"});
            dictionary.put("tokenConnectionTimeout", 1000);
            dictionary.put("idTokenSigningAlgValues", new String[]{"RS256"});
            dictionary.put("discoveryEndPoint", "");
            dictionary.put("discoveryEndPointCacheInMillis", 360000);
        }
        catch (Exception e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
        return dictionary;
    }
}