package com.alepo.se.automation.api;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.internal.OpenIdConnectProviderRegistryImpl;
import com.nimbusds.openid.connect.sdk.op.OIDCProviderMetadata;
import com.nimbusds.openid.connect.sdk.rp.OIDCClientMetadata;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


public class KeycloakAutomationUtil
{

    public static Log _logger = LogFactoryUtil.getLog(KeycloakAutomationUtil.class);
    //
    public static KeycloakAutomationService keycloakAutomationService;

    OpenIdConnectProviderRegistry<OIDCClientMetadata, OIDCProviderMetadata> obj;
    

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static KeycloakAutomationService initializeService()
    {
        try
        {
            Bundle bundle = FrameworkUtil.getBundle(KeycloakAutomationUtil.class);
            BundleContext bundleContext = bundle.getBundleContext();
            ServiceTracker<KeycloakAutomationService, KeycloakAutomationService> serviceTracker = new ServiceTracker(bundleContext,
                    KeycloakAutomationService.class, null);
            serviceTracker.open();
            keycloakAutomationService = serviceTracker.waitForService(500);
            _logger.info("KeycloakService initialized successfully!" + keycloakAutomationService);
        }
        catch (InterruptedException e)
        {
            _logger.error("Failed to instantiate the KeycloakService!");
        }
        return keycloakAutomationService;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public static OpenIdConnectProviderRegistry initializeOpenIdConnectProviderRegistry()
    {
        OpenIdConnectProviderRegistry<?, ?> openIdConnectProviderRegistry = null;
        try
        {
            Bundle bundle = FrameworkUtil.getBundle(KeycloakAutomationUtil.class);
            BundleContext bundleContext = bundle.getBundleContext();
            ServiceTracker<OpenIdConnectProviderRegistry<?, ?>, OpenIdConnectProviderRegistry<?, ?>> serviceTracker = new ServiceTracker(
                    bundleContext, OpenIdConnectProviderRegistry.class, null);
            serviceTracker.open();
            openIdConnectProviderRegistry = serviceTracker.waitForService(500);
            _logger.info("openIdConnectProviderRegistry initialized successfully!" + openIdConnectProviderRegistry);
        }
        catch (InterruptedException e)
        {
            _logger.error("Failed to instantiate the KeycloakService!");
        }
        return openIdConnectProviderRegistry;
    }


    public static void importConfiguration()
    {
        try
        {
            OpenIdConnectProviderRegistryImpl openIdConnectProviderRegistryImpl = (OpenIdConnectProviderRegistryImpl) initializeOpenIdConnectProviderRegistry();
            //
            Map<String, Dictionary<String, ?>> _configurationPidsProperties = new ConcurrentHashMap<>();
            Hashtable<String, Object> my_dict = new Hashtable<String, Object>();
            my_dict.put("authorizationEndPoint", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/auth");
            my_dict.put("discoveryEndPoint", "");
            my_dict.put("discoveryEndPointCacheInMillis", 360000);
            my_dict.put("idTokenSigningAlgValues", new String[]{"RS256"});
            my_dict.put("issuerURL", "http://localhost:9080/auth/realms/alepo");
            my_dict.put("jwksURI", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/certs");
            my_dict.put("openIdConnectClientId", "crm-client");
            my_dict.put("openIdConnectClientSecret", "563b9b73-994b-438b-864e-9e1a3bdd7de1");
            my_dict.put("providerName", "crm-keycloak-oidc");
            my_dict.put("scopes", "openid\\ email\\ profile");
            my_dict.put("subjectTypes", new String[]{"public"});
            my_dict.put("tokenConnectionTimeout", "1000");
            my_dict.put("tokenEndPoint", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/token");
            my_dict.put("userInfoEndPoint", "http://localhost:9080/auth/realms/alepo/protocol/openid-connect/userinfo");
            _configurationPidsProperties
                    .put("com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration.config", my_dict);
            Dictionary<String, ?> properties = _configurationPidsProperties.values().stream().findFirst().get();
            openIdConnectProviderRegistryImpl
                    .updated("com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration", properties);
        }
        catch (Exception e)
        {
            _logger.error(" ProviderException : " + e.getMessage());
        }
    }
}
