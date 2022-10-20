package com.alepo.se.extension.filters;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.PrefsProps;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProvider;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.configuration.OpenIdConnectConfiguration;

import java.util.Collection;
import java.util.Map;

import javax.portlet.PortletPreferences;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * @author Vitaliy Koshelenko
 */
@Component(immediate = true, property = "key=logout.events.post", service = LifecycleAction.class)
public class KeycloakLogoutAction implements LifecycleAction
{

    boolean isKeycloakSSOEnabled = false;


    @Activate
    public void activate(Map<String, Object> properties)
    {
        _log.info("activate");
        openIdConnectConfiguration = ConfigurableUtil.createConfigurable(OpenIdConnectConfiguration.class, properties);
        isKeycloakSSOEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.keycloak.sso.enabled"), false);
    }


    @SuppressWarnings("unchecked")
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        try
        {
            HttpServletRequest request = lifecycleEvent.getRequest();
            HttpServletResponse response = lifecycleEvent.getResponse();
            _log.trace("KeycloakLoginFilter: " + request.getRequestURI());
            Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry
                    .getOpenIdConnectProviderNames(CompanyThreadLocal.getCompanyId());
            if (isKeycloakSSOEnabled && openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
            {
                String openIdConnectProviderName = openIdConnectProviderNames.iterator().next();
                OpenIdConnectProvider openIdConnectProvider = openIdConnectProviderRegistry
                        .getOpenIdConnectProvider(CompanyThreadLocal.getCompanyId(), openIdConnectProviderName);
                Object oidcProviderMetadata = openIdConnectProvider.getOIDCProviderMetadata();
                String oidcJson = oidcProviderMetadata.toString();
                JSONObject oidcJsonObject = JSONFactoryUtil.createJSONObject(oidcJson);
                Object authEndpoint = oidcJsonObject.get("authorization_endpoint");
                String authEndpointUrl = authEndpoint.toString();
                String logoutEndpoint = StringUtil.replaceLast(authEndpointUrl, "/auth", "/logout");
                String redirectUri = getRedirectUrl(request);
                String logoutUrl = logoutEndpoint + "?redirect_uri=" + redirectUri;
                response.sendRedirect(logoutUrl);
            }
            else
            {
                _log.warn("No OpenID Connect Providers found.");
                return;
            }
        }
        catch (Exception e)
        {
            _log.error("Error in KeycloakLogoutAction: " + e.getMessage(), e);
        }
    }


    private String getRedirectUrl(HttpServletRequest request)
    {
        String portalURL = portal.getPortalURL(request);
        long companyId = portal.getCompanyId(request);
        PortletPreferences preferences = prefsProps.getPreferences(companyId);
        String logoutPath = prefsProps.getString(preferences, PropsKeys.DEFAULT_LOGOUT_PAGE_PATH);
        return portalURL + logoutPath;
    }

    @Reference
    private Portal portal;
    @Reference
    private PrefsProps prefsProps;
    @Reference
    private OpenIdConnectProviderRegistry openIdConnectProviderRegistry;
    private volatile OpenIdConnectConfiguration openIdConnectConfiguration;
    private static final Log _log = LogFactoryUtil.getLog(KeycloakLogoutAction.class);
}