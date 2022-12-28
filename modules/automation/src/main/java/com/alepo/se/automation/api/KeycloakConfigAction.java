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
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;

import org.osgi.framework.Constants;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=10"}, service = LifecycleAction.class)
public class KeycloakConfigAction implements LifecycleAction
{

    public static Log _logger = LogFactoryUtil.getLog(KeycloakConfigAction.class);
    //
    @Reference(target = "(!(filter.visibility=*))")
    private ConfigurationModelRetriever _configurationModelRetriever;
    //
    @Reference
    private ConfigurationAdmin _configurationAdmin;


    @Activate
    public void activate()
    {
        _logger.info("KeycloakAutomationImplTest initialized !");
        if (GetterUtil.getBoolean(PropsUtil.get("alepo.keycloak.sso.enabled"), false))
        {
            createOpenIDConnectConfiguration();
        }
        _logger.info("createOpenIDConnectConfiguration called successfully !");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
    }


    public void createOpenIDConnectConfiguration()
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            String languageId = LanguageUtil.getLanguage().getLanguageId(company.getLocale());
            String factoryPid = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
            //
            filterDeleteConfiguration(factoryPid);
            //
            ExtendedObjectClassDefinition.Scope scope = ExtendedObjectClassDefinition.Scope.SYSTEM;
            ConfigurationScopeDisplayContext configurationScopeDisplayContext = new ConfigurationScopeDisplayContext(scope, null);
            Map<String, ConfigurationModel> configurationModels = _configurationModelRetriever.getConfigurationModels(languageId,
                    configurationScopeDisplayContext.getScope(), configurationScopeDisplayContext.getScopePK());
            //
            ConfigurationModel configurationModel = configurationModels.get(factoryPid);
            //
            Configuration configuration = _configurationModelRetriever.getConfiguration(factoryPid, configurationScopeDisplayContext.getScope(),
                    configurationScopeDisplayContext.getScopePK());
            //
            configuration = _configurationAdmin.createFactoryConfiguration(factoryPid, StringPool.QUESTION);
            _logger.info(" _configurationAdmin : " + _configurationAdmin.getConfiguration(configurationModel.getID(), StringPool.QUESTION));
            //
            configurationModel = new ConfigurationModel(configurationModel.getBundleLocation(), configurationModel.getBundleSymbolicName(),
                    configurationModel.getClassLoader(), configuration, configurationModel.getExtendedObjectClassDefinition(),
                    configurationModel.isFactory());
            _logger.info(" Configuration object !" + configuration);
            _logger.info(" Configuration PID :" + configuration.getPid() + " FactoryPID:" + configuration.getFactoryPid());
            //
            Dictionary<String, Object> configuredProperties = getConfigurationDictionary();
            configuredProperties.put(ConfigurationAdmin.SERVICE_FACTORYPID, factoryPid);
            configuredProperties.put(Constants.SERVICE_PID, configuration.getPid());
            if (configurationModel.isFactory())
            {
                configuredProperties.put("configuration.cleaner.ignore", "true");
            }
            //
            configuration.update(configuredProperties);
            _logger.info(" Configuration updated successfully!");
        }
        catch (PortalException | IOException e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
    }


    private void filterDeleteConfiguration(String factoryPid)
    {
        try
        {
            Configuration[] listConfigurations = _configurationAdmin.listConfigurations("(service.factoryPid=" + factoryPid + ")");
            for (Configuration configuration : listConfigurations)
            {
                _logger.info("Deleting configuration " + configuration + " ProviderName: " + configuration.getProperties().get("providerName")
                        + " factoryPid" + configuration.getFactoryPid());
                configuration.delete();
            }
        }
        catch (IOException | InvalidSyntaxException e)
        {
            _logger.warn(" Error occurred deleting configuration :" + e.getMessage());
        }
    }


    public Dictionary<String, Object> getConfigurationDictionary()
    {
        Dictionary<String, Object> dictionary = new Hashtable<String, Object>();
        try
        {
            //
            String issuerURL = PropsUtil.get("alepo.keycloak.issuerURL");
            String openIdConnectClientId = PropsUtil.get("alepo.keycloak.openIdConnectClientId");
            String openIdConnectClientSecret = PropsUtil.get("alepo.keycloak.openIdConnectClientSecret");
            String providerName = PropsUtil.get("alepo.keycloak.providerName");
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
