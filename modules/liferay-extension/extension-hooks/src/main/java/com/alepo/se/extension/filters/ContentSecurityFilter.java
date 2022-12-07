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


/**
 *
 * @author Jitendra Jaware
 */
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
public class ContentSecurityFilter implements Filter
{

    private volatile FilterConfiguration filterConfiguration;
    private static Log _logger = LogFactoryUtil.getLog(ContentSecurityFilter.class);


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
        _logger.trace("In doFilter method of ContentSecurityFilter");
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        if (StringUtils.isNotBlank(filterConfiguration.contentSecurityPolicy()))
        {
            httpServletResponse.addHeader("Content-Security-Policy", filterConfiguration.contentSecurityPolicy());
        }
        filterChain.doFilter(servletRequest, servletResponse);
    }


    @Override
    public void destroy()
    {
    }
}