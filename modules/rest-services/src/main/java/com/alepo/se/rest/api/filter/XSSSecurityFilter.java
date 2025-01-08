package com.alepo.se.rest.api.filter;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.petra.string.StringPool;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.osgi.service.component.annotations.Component;

@Component(
        immediate = true,
        property = {
                "servlet-context-name=",
                "servlet-filter-name=XSS Security Filter",
                "url-pattern=/o/rest-services/*",
                "before-filter=Security Filter"  // This ensures it runs before the authentication filter
        },
        service = Filter.class
)
public class XSSSecurityFilter implements Filter {

    private static final Log _log = LogFactoryUtil.getLog(XSSSecurityFilter.class);

    private static final String[] SUSPICIOUS_PATTERNS = {
            "<script>", "</script>", "javascript:", "vbscript:",
            "onload=", "onerror=", "onmouseover=", "onclick=",
            "alert(", "eval(", "document.cookie", "document.write",
            "<iframe", "<object", "<embed", "<applet",
            "data:text/html", "data:text/javascript"
    };

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        _log.info("Initializing XSS Security Filter");
    }

    @Override
    public void destroy() {
        _log.info("Destroying XSS Security Filter");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        XSSRequestWrapper wrappedRequest = new XSSRequestWrapper(httpRequest);

        chain.doFilter(wrappedRequest, response);
    }

    private class XSSRequestWrapper extends HttpServletRequestWrapper {
        private Map<String, String[]> sanitizedParams;

        public XSSRequestWrapper(HttpServletRequest request) {
            super(request);
            this.sanitizedParams = sanitizeParameterMap(request.getParameterMap());
        }

        @Override
        public String getParameter(String name) {
            String[] values = getParameterValues(name);
            if (values != null && values.length > 0) {
                return values[0];
            }
            return null;
        }

        @Override
        public Map<String, String[]> getParameterMap() {
            return Collections.unmodifiableMap(sanitizedParams);
        }

        @Override
        public Enumeration<String> getParameterNames() {
            return new Vector<>(sanitizedParams.keySet()).elements();
        }

        @Override
        public String[] getParameterValues(String name) {
            return sanitizedParams.get(name);
        }

        private Map<String, String[]> sanitizeParameterMap(Map<String, String[]> parameterMap) {
            Map<String, String[]> result = new HashMap<>();

            for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
                String[] values = entry.getValue();
                if (values != null) {
                    String[] sanitizedValues = new String[values.length];
                    for (int i = 0; i < values.length; i++) {
                        sanitizedValues[i] = sanitizeContent(values[i]);
                    }
                    result.put(entry.getKey(), sanitizedValues);
                }
            }

            return result;
        }

        private String sanitizeContent(String content) {
            if (Validator.isNull(content)) {
                return StringPool.BLANK;
            }

            // Check for suspicious patterns
            if (containsSuspiciousPattern(content)) {
                _log.warn("Potentially malicious content detected: " + content);

                // Strip out all HTML tags
                String sanitized = content.replaceAll("<[^>]*>", StringPool.BLANK);

                // Remove any potentially dangerous patterns
                sanitized = sanitized.replaceAll("(?i)javascript:", StringPool.BLANK)
                        .replaceAll("(?i)vbscript:", StringPool.BLANK)
                        .replaceAll("(?i)data:", StringPool.BLANK)
                        .replaceAll("(?i)expression\\(", StringPool.BLANK)
                        .replaceAll("[<>]", StringPool.BLANK);  // Remove any remaining angle brackets

                return sanitized;
            }

            return content;
        }

        private boolean containsSuspiciousPattern(String input) {
            if (Validator.isNull(input)) {
                return false;
            }

            String normalizedInput = input.toLowerCase();

            for (String pattern : SUSPICIOUS_PATTERNS) {
                if (normalizedInput.contains(pattern)) {
                    return true;
                }
            }

            // Check for additional XSS patterns
            return normalizedInput.matches(".*[<>\"'%;()&+].*");
        }
    }
}