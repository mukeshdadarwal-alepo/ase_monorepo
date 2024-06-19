package com.alepo.se.extension.filters;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.util.Map;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


@Component(
        immediate = true, property = {//
                "before-filter=Auto Login Filter", //
                "dispatcher=REQUEST",//
                "dispatcher=FORWARD", //
                "servlet-context-name=",//
                "servlet-filter-name=Content Security Filter",//
                "url-pattern=/group/*", //
                "url-pattern=/user/*", //
                "url-pattern=/web/*", //
                "url-pattern=*.jsp"//
        }, service = Filter.class)
/**
 * The ContentSecurityFilter class is a Java Servlet Filter that is used to apply content
 * security policies on the responses of a web application. It implements the Filter
 * interface, allowing it to intercept requests and modify responses before they are sent
 * back to the client. This filter can be used to add or modify HTTP headers related to
 * security, such as Content-Security-Policy (CSP), to help mitigate certain types of
 * attacks like Cross-Site Scripting (XSS) and data injection.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ContentSecurityFilter implements Filter
{

    private volatile FilterConfiguration filterConfiguration;
    private static Log _logger = LogFactoryUtil.getLog(ContentSecurityFilter.class);


    /**
     * The method activate is used in the context of OSGi services and is called when the
     * service is activated. This method can be used to read the configuration properties
     * or perform any setup required before the service is ready to operate. It's an
     * opportunity to prepare the service for operation, such as initializing resources,
     * validating mandatory configurations, or setting up internal data structures.
     *
     * @param properties The map of configuration properties for the service
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate(Map<String, Object> properties)
    {
        filterConfiguration = ConfigurableUtil.createConfigurable(FilterConfiguration.class, properties);
    }


    /**
     * The method init is called by the servlet container to indicate to a filter that it
     * is being placed into service. This method is called once all the filter's
     * configuration and initialization parameters have been set and before the filter is
     * asked to do any filtering work. The servlet container calls the init method exactly
     * once after instantiating the filter. The init method must complete successfully
     * before the filter is asked to do any filtering work.
     *
     * @param filterConfig The filter configuration object containing the filter's
     *            configuration and initialization parameters
     *
     * @AIGeneratedComment.
     */
    @Override
    public void init(FilterConfig filterConfig)
    {
    }


    /**
     * The method doFilter is the core method of the Filter interface. It performs the
     * actual filtering work. In this method, the filter may perform filtering tasks, such
     * as transforming the response from a resource (a servlet or static content), or
     * altering the request object. It can also invoke the next entity in the filter chain
     * using the FilterChain object (filterChain.doFilter()), passing it the request and
     * response to continue the web request-response cycle. If the current filter is the
     * last filter in the chain that ends with the target resource, the next entity is the
     * resource at the end of the chain.
     *
     * @param servletRequest The request to process
     * @param servletResponse The response associated with the request
     * @param filterChain The chain of filters that is being processed
     * @throws IOException if an I/O error occurs during this filter's processing of the
     *             request
     * @throws ServletException if the processing fails for any other reason
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
    {
        _logger.trace("In doFilter method of ContentSecurityFilter");
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        if (StringUtils.isNotBlank(filterConfiguration.contentSecurityPolicy()))
        {
            httpServletResponse.addHeader("Content-Security-Policy", filterConfiguration.contentSecurityPolicy());
        }
        filterChain.doFilter(servletRequest, servletResponse);
    }


    /**
     * The method destroy is called by the servlet container to indicate to a filter that
     * it is being taken out of service. This method is only called once all threads
     * within the filter's doFilter method have exited or after a timeout period has
     * passed. After the servlet container calls this method, it will not call the
     * doFilter method again on this instance of the filter. This method gives the filter
     * an opportunity to clean up any resources that are being held (for example, memory,
     * file handles, threads) and make sure that any persistent state is synchronized with
     * the filter's current state in memory.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void destroy()
    {
    }
}