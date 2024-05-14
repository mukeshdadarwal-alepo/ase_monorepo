package com.alepo.se.extension.filters;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectServiceHandler;
import com.liferay.portal.security.sso.openid.connect.configuration.OpenIdConnectConfiguration;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * @author Vitaliy Koshelenko
 */
@Component(
        immediate = true, property = {"servlet-context-name=", "servlet-filter-name=Keycloak Login Filter", "url-pattern=/c/portal/login",
                "url-pattern=/web/guest/home"},
        service = Filter.class)
public class KeycloakLoginFilter implements Filter
{

    boolean isKeycloakSSOEnabled = false;


    @Activate
    public void activate(Map<String, Object> properties)
    {
        _log.info("activate");
        openIdConnectConfiguration = ConfigurableUtil.createConfigurable(OpenIdConnectConfiguration.class, properties);
        isKeycloakSSOEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.keycloak.sso.enabled"), false);
    }


    @Override
    public void init(FilterConfig filterConfig)
    {
    }


    @SuppressWarnings("unchecked")
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
    {
        try
        {
            Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry
                    .getOpenIdConnectProviderNames(CompanyThreadLocal.getCompanyId());
            // Get OpenId Providers
            if (isKeycloakSSOEnabled && openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
            {
                _log.trace("KeycloakLoginFilter: " + ((HttpServletRequest) servletRequest).getRequestURI());
                HttpServletRequest request = (HttpServletRequest) servletRequest;
                HttpServletResponse response = (HttpServletResponse) servletResponse;
                Set<Entry<String, String[]>> entrySet = servletRequest.getParameterMap().entrySet();
                for (Entry<String, String[]> entry : entrySet)
                {
                    _log.trace("Key: " + entry.getKey() + " Value:" + Arrays.asList(entry.getValue()));
                    request.setAttribute("redirect1", entry.getValue().length > 0 ? entry.getValue()[0] : "xyz");
                }
                // Get first OpenID Provider
                String openIdConnectProviderName = openIdConnectProviderNames.iterator().next();
                HttpSession session = request.getSession(false);
                session.setAttribute("redirect_uri", "redirect_urixyz");
                // Request Provider's authentication
                openIdConnectServiceHandler.requestAuthentication(openIdConnectProviderName, request, response);
            }
            else
            {
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
        }
        catch (Exception e)
        {
            _log.error("Error in KeycloakLoginFilter: " + e.getMessage(), e);
        }
        finally
        {
            filterChain.doFilter(servletRequest, servletResponse);
        }
    }


    @Override
    public void destroy()
    {
    }

    @Reference
    private OpenIdConnectProviderRegistry openIdConnectProviderRegistry;
    @Reference
    private OpenIdConnectServiceHandler openIdConnectServiceHandler;
    private volatile OpenIdConnectConfiguration openIdConnectConfiguration;
    //
    private static final Log _log = LogFactoryUtil.getLog(KeycloakLoginFilter.class);
}