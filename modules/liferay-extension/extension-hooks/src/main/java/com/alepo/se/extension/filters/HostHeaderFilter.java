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
 * @author Jitendra Jaware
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


    @Activate
    public void activate(Map<String, Object> properties)
    {
        filterConfiguration = ConfigurableUtil.createConfigurable(FilterConfiguration.class, properties);
    }


    @Override
    public void init(FilterConfig filterConfig)
    {
    }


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
            /*
             * if (StringUtils.isNotEmpty(ipAddress)) {
             * UserThreadUtil.getInstance().setRemoteIp(ipAddress); }
             */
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


    @Override
    public void destroy()
    {
    }
}


final class HostHeaderRequestWrapper extends HttpServletRequestWrapper
{

    public HostHeaderRequestWrapper(HttpServletRequest request)
    {
        super(request);
    }
}
