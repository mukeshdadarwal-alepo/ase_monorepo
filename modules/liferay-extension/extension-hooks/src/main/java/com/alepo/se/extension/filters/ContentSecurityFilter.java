package com.alepo.se.extension.filters;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.servlet.BaseFilter;

import java.util.Map;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
public class ContentSecurityFilter extends BaseFilter
{

    private volatile FilterConfiguration filterConfiguration;


    @Activate
    public void activate(Map<String, Object> properties)
    {
        filterConfiguration = ConfigurableUtil.createConfigurable(FilterConfiguration.class, properties);
    }


    @Override
    protected Log getLog()
    {
        return _log;
    }


    @Override
    protected void processFilter(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain)
            throws Exception
    {
        httpServletResponse.addHeader("Content-Security-Policy", filterConfiguration.getContentSecurityPolicy());
        processFilter(ContentSecurityFilter.class.getName(), httpServletRequest, httpServletResponse, filterChain);
    }

    private static final Log _log = LogFactoryUtil.getLog(ContentSecurityFilter.class);
}