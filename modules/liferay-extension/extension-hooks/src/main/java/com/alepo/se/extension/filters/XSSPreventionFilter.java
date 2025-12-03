package com.alepo.se.extension.filters;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.text.Normalizer;
import java.util.regex.Pattern;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 *
 * @author Jitendra Jaware
 */
@Component(
        immediate = true, property = {//
                "before-filter=Host Header Filter", //
                "dispatcher=REQUEST",//
                "dispatcher=FORWARD", //
                "servlet-context-name=",//
                "servlet-filter-name=XSS Prevention Filter",//
                "url-pattern=/*", //
        }, service = Filter.class)
public class XSSPreventionFilter implements Filter
{

    private static Log _logger = LogFactoryUtil.getLog(XSSPreventionFilter.class);


    @Override
    public void init(FilterConfig filterConfig)
    {
    }


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
    {
        _logger.trace("In filter method of content security filter");
        XSSRequestWrapper wrapper = new XSSRequestWrapper((HttpServletRequest) servletRequest);
        filterChain.doFilter(wrapper, servletResponse);
    }


    @Override
    public void destroy()
    {
    }
}


final class XSSRequestWrapper extends HttpServletRequestWrapper
{

    private static Log _logger = LogFactoryUtil.getLog(XSSRequestWrapper.class);
    private Pattern[] patterns = new Pattern[]{
            // Avoid anything between script tags
            Pattern.compile("<script>(.*?)</script>", Pattern.CASE_INSENSITIVE),
            // Avoid anything in a src='...' type of expression
            Pattern.compile("src[\r\n]*=[\r\n]*\\\'(.*?)\\\'", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL),
            // Avoid anything in a src="..." type of expression
            Pattern.compile("src[\r\n]*=[\r\n]*\\\"(.*?)\\\"", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL),
            // Remove any lonesome </script> tag
            Pattern.compile("</script>", Pattern.CASE_INSENSITIVE),
            // Remove any lonesome <script ...> tag
            Pattern.compile("<script(.*?)>", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL),
            // Avoid eval(...) expressions
            Pattern.compile("eval\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL),
            // Avoid expression(...) expressions
            Pattern.compile("expression\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL),
            // Avoid javascript:... expressions
            Pattern.compile("javascript:", Pattern.CASE_INSENSITIVE),
            // Avoid vbscript:... expressions
            Pattern.compile("vbscript:", Pattern.CASE_INSENSITIVE),
            // Avoid onload= expressions
            Pattern.compile(
                    "onblur|onfocus|onselect|onsubmit|onreset|onkeydown|onkeypress|onkeyup|onmouseover|onmouseout|onmousedown|onmouseup|onmousemove|onclick|ondblclick|onload|onunload|onresize(.*?)=\"",
                    Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL),
            Pattern.compile("<a>", Pattern.CASE_INSENSITIVE), Pattern.compile("<a href=(\"[^\"]*\")[^<]*", Pattern.CASE_INSENSITIVE),
            Pattern.compile("</a>", Pattern.CASE_INSENSITIVE)};


    public XSSRequestWrapper(HttpServletRequest request)
    {
        super(request);
    }


    @Override
    public String getParameter(String parameter)
    {
        String value = super.getParameter(parameter);
        return value == null ? null : cleanXSS(value);
    }


    @Override
    public String[] getParameterValues(String parameter)
    {
        _logger.trace("Parameter : " + parameter);
        String[] values = super.getParameterValues(parameter);
        if (values == null)
        {
            return null;
        }
        int count = values.length;
        String[] cleanString = new String[count];
        for (int i = 0; i < count; i++)
        {
            cleanString[i] = cleanXSS(values[i]);
        }
        return cleanString;
    }


    @Override
    public String getHeader(String name)
    {
        String value = super.getHeader(name);
        return value == null ? null : cleanXSS(value);
    }


    /**
     * Removes all the potentially malicious characters from a string
     * 
     * @param value the raw string
     * @return the sanitized/clean/purify string
     */
    private String cleanXSS(String value)
    {
        String cleanValue = null;
        _logger.trace("Parameter value Before change : " + value);
        if (value != null)
        {
            cleanValue = Normalizer.normalize(value, Normalizer.Form.NFD);
            // Avoid null characters
            cleanValue = cleanValue.replaceAll("\0", "");
            // Remove all sections that match a pattern
            for (Pattern scriptPattern : patterns)
            {
                cleanValue = scriptPattern.matcher(cleanValue).replaceAll(StringUtils.EMPTY);
            }
        }
        _logger.trace("Parameter value After change  : " + cleanValue);
        return cleanValue;
    }
}
