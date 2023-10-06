package com.alepo.se.extension.filters;

import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.servlet.BaseFilter;
import com.liferay.portal.kernel.servlet.HttpMethods;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.osgi.service.component.annotations.Component;


@Component(
        immediate = true,
        property = {"service.ranking:Integer=1", "after-filter=Auto Login Filter", "servlet-context-name=", "servlet-filter-name=Custom REST Filter",
                "url-pattern=/o/rest-services/*", "url-pattern=/o/aaa-ems/*", "url-pattern=/admin/*",
                "url-pattern=/o/com.alepo.product.ase.service/api/"},
        service = Filter.class)
public class TransactionAuditMetaFilter extends BaseFilter
{

    private static final Log _logger = LogFactoryUtil.getLog(TransactionAuditMetaFilter.class);


    @Override
    public void init(FilterConfig filterConfig)
    {
        // ServletContext servletContext = filterConfig.getServletContext();
        // super.init(filterConfig);
    }


    @Override
    public boolean isFilterEnabled(HttpServletRequest request, HttpServletResponse response)
    {
        // Implement your filter conditions here
        // Return true if the request should be filtered, otherwise false
        return true;
    }


    @Override
    protected void processFilter(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws Exception
    {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        Map<String, String[]> requestParameterMap = httpServletRequest.getParameterMap();
        Map<String, Object> contextMap = new HashMap<String, Object>();
        requestParameterMap.entrySet().stream().forEach(entry -> contextMap.put(entry.getKey(), entry.getValue()[0]));
        MDCHelper.putMDCValuesInContext(contextMap);
        filterChain.doFilter(request, response);
    }


    @Override
    public void destroy()
    {
        super.destroy();
    }


    @Override
    protected Log getLog()
    {
        return _logger;
    }
}
