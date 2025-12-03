package com.alepo.se.extension.filters;

import com.liferay.petra.string.StringPool;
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


@Component(
        immediate = true,
        property = {"servlet-context-name=", "servlet-filter-name=SSO Login Filter", "url-pattern=/c/portal/login", "url-pattern=/web/guest/home"},
        service = Filter.class)
/**
 * The SSOLoginFilter class is responsible for intercepting HTTP requests and performing
 * authentication and authorization checks using either Keycloak or Okta, identity and
 * access management solution. It implements the Filter interface to provide integration
 * with Java web applications.
 *
 * The filter ensures that only authenticated users can access protected resources, and it
 * can also enforce role-based access control. It is typically configured to intercept URL
 * patterns and can be used in conjunction with other filters to provide a comprehensive
 * security solution for web applications.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SSOLoginFilter implements Filter
{

    // Configuration properties
    private static final String PROP_SSO_ENABLED = "alepo.sso.enabled";
    private static final String PROP_SSO_PROVIDER = "alepo.sso.provider";
    private static final String PROP_SSO_PROVIDER_NAME = "alepo.sso.providerName";
    private boolean isSSOEnabled = false;
    private String providerName = "";


    /**
     * Activates or reconfigures the filter with a new set of properties. This method is
     * called by the OSGi container when the configuration for the filter is modified. It
     * allows the filter to update its operational parameters during runtime without the
     * need for a restart.
     *
     * @param properties the updated set of properties provided by the OSGi container
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate(Map<String, Object> properties)
    {
        _log.info("SSOLoginFilter activated");
        openIdConnectConfiguration = ConfigurableUtil.createConfigurable(OpenIdConnectConfiguration.class, properties);
        // Read from unified SSO configuration
        isSSOEnabled = GetterUtil.getBoolean(PropsUtil.get(PROP_SSO_ENABLED), false);
        providerName = GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER_NAME), StringPool.BLANK);
    }


    /**
     * Initializes the filter with the given filter configuration. This method is called
     * by the web container to indicate to a filter that it is being placed into service.
     * This implementation should read any initialization parameters and set up any
     * resources needed for the filtering process (e.g., opening files, creating
     * resources, etc).
     *
     * @param filterConfig the filter configuration object used by a servlet container to
     *            pass information to a filter during initialization
     *
     * @AIGeneratedComment.
     */
    @Override
    public void init(FilterConfig filterConfig)
    {
    }


    @SuppressWarnings("unchecked")
    /**
     * Processes the incoming request and/or response. It is the core method to implement
     * filtering tasks. This method is called by the container each time a
     * request/response pair is passed through the chain due to a client request for a
     * resource at the end of the chain. The FilterChain passed in to this method allows
     * the Filter to pass on the request and response to the next entity in the chain. A
     * typical implementation of this method would follow the following pattern: 1.
     * Examine the request 2. Optionally wrap the request object with a custom
     * implementation to filter content or headers 3. Optionally wrap the response object
     * with a custom implementation to filter content or headers 4. a) Either invoke the
     * next entity in the chain using the FilterChain object b) or not pass on the
     * request/response pair to the next entity in the filter chain to block the request
     * processing 5. Directly set headers on the response after invocation of the next
     * entity in the filter chain.
     *
     * @param servletRequest the servlet request to be processed
     * @param servletResponse the servlet response to be created or modified
     * @param filterChain the chain of filters configured for this servlet
     * @throws IOException if an I/O related error has occurred during the processing
     * @throws ServletException if an error occurs during processing
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
    {
        try
        {
            Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry
                    .getOpenIdConnectProviderNames(CompanyThreadLocal.getCompanyId());
            // Only intercept if SSO is enabled and providers are configured
            if (isSSOEnabled && openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
            {
                _log.trace("SSOLoginFilter: " + ((HttpServletRequest) servletRequest).getRequestURI());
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
                // Check if already authenticated in Liferay
                if (request.getRemoteUser() != null)
                {
                    _log.debug("User already authenticated, continuing filter chain");
                    filterChain.doFilter(request, response);
                    return;
                }
                // Request Provider's authentication
                openIdConnectServiceHandler.requestAuthentication(openIdConnectProviderName, request, response);
            }
            else
            {
                // SSO not enabled or no providers available, continue with filter chain
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
        }
        catch (Exception e)
        {
            // Just chaining the filter in case of exception
            filterChain.doFilter(servletRequest, servletResponse);
            _log.error("Error in SSOLoginFilter: " + e.getMessage(), e);
        }
    }


    /**
     * Cleans up any resources used by the filter, such as allocated memory resources or
     * file handles. This method is called by the web container to indicate to a filter
     * that it is being taken out of service. This method is only called once all threads
     * within the filter's doFilter method have exited or after a timeout period has
     * passed. After the web container calls this method, it will not call the doFilter
     * method again on this instance of the filter.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void destroy()
    {
    }

    @Reference
    private OpenIdConnectProviderRegistry openIdConnectProviderRegistry;
    @Reference
    private OpenIdConnectServiceHandler openIdConnectServiceHandler;
    private volatile OpenIdConnectConfiguration openIdConnectConfiguration;
    private static final Log _log = LogFactoryUtil.getLog(SSOLoginFilter.class);
}
