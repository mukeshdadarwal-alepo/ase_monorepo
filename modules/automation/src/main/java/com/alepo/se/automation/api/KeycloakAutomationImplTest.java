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
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.IOException;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;

import org.osgi.framework.Constants;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=10"}, service = LifecycleAction.class)
public class KeycloakAutomationImplTest implements LifecycleAction
{

    public static Log _logger = LogFactoryUtil.getLog(KeycloakAutomationImplTest.class);
    //
    @Reference(target = "(!(filter.visibility=*))")
    private ConfigurationModelRetriever _configurationModelRetriever;
    //
    @Reference
    private ConfigurationAdmin _configurationAdmin;


    @Activate
    public void activate()
    {
        _logger.info("KeycloakAutomationImplTest initialized!" + _configurationModelRetriever);
        createOpenIDConnectConfiguration();
        _logger.info("createOpenIDConnectConfiguration called successfully!");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _logger.info("KeycloakAutomationImplTest processLifecycleEvent!");
    }


    public void createOpenIDConnectConfiguration()
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
            String languageId = LanguageUtil.getLanguage().getLanguageId(company.getLocale());
            String pid = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";
            ExtendedObjectClassDefinition.Scope scope = ExtendedObjectClassDefinition.Scope.SYSTEM;
            ConfigurationScopeDisplayContext configurationScopeDisplayContext = new ConfigurationScopeDisplayContext(scope, null);
            Map<String, ConfigurationModel> configurationModels = _configurationModelRetriever.getConfigurationModels(languageId,
                    configurationScopeDisplayContext.getScope(), configurationScopeDisplayContext.getScopePK());
            //
            ConfigurationModel configurationModel = configurationModels.get(pid);
            //
            Configuration configuration = _configurationModelRetriever.getConfiguration(pid, configurationScopeDisplayContext.getScope(),
                    configurationScopeDisplayContext.getScopePK());
            //
            configuration = _configurationAdmin.createFactoryConfiguration(pid, StringPool.QUESTION);
            //
            configurationModel = new ConfigurationModel(configurationModel.getBundleLocation(), configurationModel.getBundleSymbolicName(),
                    configurationModel.getClassLoader(), configuration, configurationModel.getExtendedObjectClassDefinition(),
                    configurationModel.isFactory());
            //
            Dictionary<String, Object> configuredProperties = getConfigurationDictionary();
            configuredProperties.put(ConfigurationAdmin.SERVICE_FACTORYPID, pid);
            configuredProperties.put(Constants.SERVICE_PID, pid);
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


    public Dictionary<String, Object> getConfigurationDictionary()
    {
        Dictionary<String, Object> dictionary = new Hashtable<String, Object>();
        try
        {
            //
            dictionary.put("authorizationEndPoint", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/auth");
            dictionary.put("discoveryEndPoint", "");
            dictionary.put("discoveryEndPointCacheInMillis", 360000);
            dictionary.put("idTokenSigningAlgValues", new String[]{"RS256"});
            dictionary.put("issuerURL", "http://localhost:9080/auth/realms/alepo");
            dictionary.put("jwksURI", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/certs");
            dictionary.put("openIdConnectClientId", "crm-client");
            dictionary.put("openIdConnectClientSecret", "563b9b73-994b-438b-864e-9e1a3bdd7de1");
            dictionary.put("providerName", "crm-keycloak-oidc");
            dictionary.put("scopes", "openid\\ email\\ profile");
            dictionary.put("subjectTypes", new String[]{"public"});
            dictionary.put("tokenConnectionTimeout", "1000");
            dictionary.put("tokenEndPoint", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/token");
            dictionary.put("userInfoEndPoint", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/userinfo");
        }
        catch (Exception e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
        return dictionary;
    }
}
