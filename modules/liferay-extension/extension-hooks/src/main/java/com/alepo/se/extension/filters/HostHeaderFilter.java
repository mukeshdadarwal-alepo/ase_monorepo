package com.alepo.se.extension.filters;

import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * The HostHeaderFilter class implements a servlet filter that checks the host header of
 * incoming requests against a list of allowed hosts. If the host header is not in the
 * allowed list, a ServletException is thrown.
 *
 * This filter is typically used as a security measure to prevent host header attacks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(
        immediate = true, property = {//
                "before-filter=Content Security Filter", //
                "dispatcher=REQUEST",//
                "dispatcher=FORWARD", //
                "servlet-context-name=",//
                "servlet-filter-name=Host Header Filter",//
                "url-pattern=/*", //
        }, service = Filter.class)
public class HostHeaderFilter implements Filter
{

    private static Log _logger = LogFactoryUtil.getLog(HostHeaderFilter.class);
    private volatile FilterConfiguration filterConfiguration;


    /**
     * Activates the filter with the provided configuration properties.
     *
     * @param properties The configuration properties for the filter.
     * 
     * @AIGeneratedComment.
     */
    @Activate
    public void activate(Map<String, Object> properties)
    {
        filterConfiguration = ConfigurableUtil.createConfigurable(FilterConfiguration.class, properties);
    }


    /**
     * Initializes the filter. This method is required by the Filter interface but does
     * not perform any specific initialization in this implementation.
     *
     * @param filterConfig The filter configuration object.
     * 
     * @AIGeneratedComment.
     */
    @Override
    public void init(FilterConfig filterConfig)
    {
    }


    /**
     * Performs the filtering operation on the request. It checks the host header of the
     * request against the list of allowed hosts. If the host header is not in the allowed
     * list, a ServletException is thrown.
     *
     * @param servletRequest The ServletRequest object.
     * @param servletResponse The ServletResponse object.
     * @param filterChain The FilterChain object.
     * @throws IOException If an I/O error occurs during the filtering process.
     * @throws ServletException If the host header is not in the allowed list.
     * 
     * @AIGeneratedComment.
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
    {
        String allowedHosts = filterConfiguration.allowedHosts();
        MDCHelper.putMDCValuesInContext(getRequestContextMap(servletRequest));
        if (StringUtils.isNotBlank(allowedHosts))
        {
            HostHeaderRequestWrapper requestWrapper = new HostHeaderRequestWrapper((HttpServletRequest) servletRequest);
            String hostHeader = requestWrapper.getHeader("Host");
            String xfHostHeader = requestWrapper.getHeader("X-Forwarded-Host");
            String ipAddress = requestWrapper.getRemoteAddr();
            _logger.info("Ip-Address of Client Machine : " + ipAddress);
            hostHeader = hostHeader.split(":")[0];
            List<String> allowedHostsList = Arrays.asList(allowedHosts.split(","));
            if (StringUtils.isNotBlank(hostHeader) && !allowedHostsList.contains(hostHeader))
            {
                throw new ServletException("Invalid host header found, possible header attack");
            }
            if (StringUtils.isNotBlank(xfHostHeader) && !allowedHostsList.contains(xfHostHeader))
            {
                throw new ServletException("Invalid host header found, Possible host header attack");
            }
            _logger.debug("HostHeaderFilter doFilter() - hostHeader:" + hostHeader + ", xfHostHeader:" + xfHostHeader);
            filterChain.doFilter(requestWrapper, servletResponse);
        }
        else
        {
            _logger.trace("Skip check Host Header Filter as allowedHosts value is blank ");
        }
        filterChain.doFilter(servletRequest, servletResponse);
    }


    /**
     * Returns a map of request parameters from the provided ServletRequest.
     *
     * @param servletRequest The ServletRequest object.
     * @return A map of request parameters, or an empty map if an exception occurs.
     * 
     * @AIGeneratedComment.
     */
    private Map<String, Object> getRequestContextMap(ServletRequest servletRequest)
    {
        try
        {
            return servletRequest.getParameterMap().entrySet().stream()
                    .collect(Collectors.toMap(Map.Entry::getKey, entry -> String.join(", ", entry.getValue())));
        }
        catch (RuntimeException e)
        {
            return new HashMap<String, Object>();
        }
    }


    /**
     * Destroys the filter. This method is required by the Filter interface but does not
     * perform any specific cleanup in this implementation.
     * 
     * @AIGeneratedComment.
     */
    @Override
    public void destroy()
    {
    }
}


/**
 * The HostHeaderRequestWrapper class extends the HttpServletRequestWrapper to provide a
 * way to manipulate HTTP header information.
 *
 * This class allows for the modification of the 'Host' header in HTTP requests for
 * purposes such as testing or when operating behind a proxy. It overrides methods such as
 * getRequestURL and getHeader to provide the modified host value.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
final class HostHeaderRequestWrapper extends HttpServletRequestWrapper
{

    /**
     * Constructor for HostHeaderRequestWrapper that wraps the provided HttpServletRequest
     * to allow manipulation of host header information. This wrapper is typically used to
     * override the behavior of the getRequestURL and getHeader methods of
     * HttpServletRequest.
     * 
     * @param request The original HttpServletRequest that will be wrapped.
     * 
     * @AIGeneratedComment.
     */
    public HostHeaderRequestWrapper(HttpServletRequest request)
    {
        super(request);
    }
}