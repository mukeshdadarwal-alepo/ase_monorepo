package com.alepo.se.extension.filters;

import com.liferay.petra.string.StringPool;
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

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;

import javax.portlet.PortletPreferences;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import com.alepo.se.extension.auth.AuthProvider;
import com.alepo.se.extension.auth.AuthProviderFactory;


/**
 * The SSOLogoutAction class, responsible for handling logout actions within an SSO
 * environment (Keycloak or Okta).
 *
 * This class implements the LifecycleAction interface to provide custom logout
 * functionality. It is designed to interact with the SSO authentication system to perform
 * tasks such as redirecting users after logout and cleaning up session data.
 *
 * This component is configured to trigger on 'logout.events.pre' rather than
 * 'logout.events.post' because we need access to the user's session data before Liferay
 * invalidates it during logout. The session object contains critical information (such as
 * ID tokens) needed to properly redirect users to the SSO provider's logout endpoint.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = "key=logout.events.pre", service = LifecycleAction.class)
public class SSOLogoutAction implements LifecycleAction
{

    // Configuration properties
    private static final String PROP_SSO_ENABLED = "alepo.sso.enabled";
    private static final String PROP_SSO_PROVIDER = "alepo.sso.provider";
    private static final String PROP_SSO_PROVIDER_NAME = "alepo.sso.providerName";
    private static final String PROVIDER_OKTA = "okta";
    private boolean isSSOEnabled = false;
    private String providerName = "";
    private String providerType = "";


    /**
     * Activates the SSO logout action with the given configuration properties. This
     * method initializes the action with a set of properties that can dictate behavior
     * such as redirect URLs or session handling strategies.
     *
     * @param properties A map of configuration properties to set up the logout action.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate(Map<String, Object> properties)
    {
        _log.info("SSOLogoutAction activated");
        openIdConnectConfiguration = ConfigurableUtil.createConfigurable(OpenIdConnectConfiguration.class, properties);
        // Read from unified SSO configuration
        isSSOEnabled = GetterUtil.getBoolean(PropsUtil.get(PROP_SSO_ENABLED), false);
        providerName = GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER_NAME), StringPool.BLANK);
        providerType = GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER), StringPool.BLANK).toLowerCase();
    }


    @SuppressWarnings("unchecked")
    /**
     * Processes lifecycle events triggered by the SSO server. This method is called when
     * certain events in the lifecycle of a user's session occur, such as login, logout,
     * or session expiration. It allows for custom actions to be executed in response to
     * these events.
     *
     * @param lifecycleEvent The LifecycleEvent object containing details about the event
     *            that occurred.
     * @throws ActionException if an error occurs while processing the event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        try
        {
            HttpServletRequest request = lifecycleEvent.getRequest();
            HttpServletResponse response = lifecycleEvent.getResponse();
            _log.trace("SSOLogoutAction: " + request.getRequestURI());
            // Get appropriate auth provider using factory
            AuthProvider authProvider = AuthProviderFactory.getInstance().getAuthProvider();
            Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry
                    .getOpenIdConnectProviderNames(CompanyThreadLocal.getCompanyId());
            if (isSSOEnabled && openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
            {
                String openIdConnectProviderName = openIdConnectProviderNames.iterator().next();
                OpenIdConnectProvider openIdConnectProvider = openIdConnectProviderRegistry
                        .getOpenIdConnectProvider(CompanyThreadLocal.getCompanyId(), openIdConnectProviderName);
                Object oidcProviderMetadata = openIdConnectProvider.getOIDCProviderMetadata();
                String oidcJson = oidcProviderMetadata.toString();
                JSONObject oidcJsonObject = JSONFactoryUtil.createJSONObject(oidcJson);
                Object authEndpoint = oidcJsonObject.get("authorization_endpoint");
                String authEndpointUrl = authEndpoint.toString();
                HttpSession httpSession = lifecycleEvent.getRequest().getSession(false);
                // Get logout endpoint from the auth provider
                String logoutEndpoint = authProvider.getLogoutEndpoint(authEndpointUrl, httpSession);
                String redirectUri = getRedirectUrl(request);
                String logoutUrl = "";
                if (PROVIDER_OKTA.equals(providerType.toLowerCase()))
                {
                    if (logoutEndpoint.contains("?id_token_hint=") && logoutEndpoint.indexOf("?id_token_hint=") + 14 < logoutEndpoint.length())
                    {
                        // Okta with valid ID token hint
                        logoutUrl = logoutEndpoint + "&post_logout_redirect_uri=" + URLEncoder.encode(redirectUri, StandardCharsets.UTF_8.toString());
                        _log.debug("Redirecting to Okta logout URL with ID token");
                    }
                    else
                    {
                        // For Okta without valid ID token, redirect to default page
                        _log.debug("No valid ID token available for Okta logout, redirecting to default page");
                        response.sendRedirect(redirectUri);
                        return;
                    }
                    response.sendRedirect(logoutUrl);
                }
                else
                {
                    // For non-Okta providers
                    logoutUrl = logoutEndpoint + "?redirect_uri=" + redirectUri;
                    response.sendRedirect(logoutUrl);
                }
            }
            else
            {
                _log.warn("No OpenID Connect Providers found.");
                return;
            }
        }
        catch (Exception e)
        {
            _log.error("Error in SSOLogoutAction: " + e.getMessage(), e);
        }
    }


    /**
     * Constructs the redirect URL after a user logs out from the SSO provider. This
     * method builds the URL based on the request parameters or attributes that may
     * specify a post-logout destination.
     *
     * @param request The incoming HttpServletRequest containing potential redirect
     *            parameters.
     * @return The URL to which the user should be redirected after logout.
     *
     * @AIGeneratedComment.
     */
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
    private static final Log _log = LogFactoryUtil.getLog(SSOLogoutAction.class);
}
