package com.alepo.se.rest.api.filter;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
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
import javax.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Component;

@Component(
        immediate = true,
        property = {
                "servlet-context-name=",
                "servlet-filter-name=XSS Security Filter",
                "url-pattern=/o/rest-services/*",
                "before-filter=Security Filter"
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

    private static final Pattern XSS_PATTERN = Pattern.compile(".*[<>\"'%;()&+].*");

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
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Check parameters for XSS attempts
        Map<String, String[]> parameterMap = httpRequest.getParameterMap();
        String suspiciousParam = findSuspiciousParameter(parameterMap);

        if (suspiciousParam != null) {
            _log.warn("XSS attempt detected in parameter: " + suspiciousParam);
            sendStandardErrorResponse(httpResponse, suspiciousParam);
            return;
        }

        chain.doFilter(request, response);
    }

    private String findSuspiciousParameter(Map<String, String[]> parameterMap) {
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
            String[] values = entry.getValue();
            if (values != null) {
                for (String value : values) {
                    if (value != null && containsSuspiciousPattern(value)) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    private static boolean containsSuspiciousPattern(String input) {
        if (Validator.isNull(input)) {
            return false;
        }

        final String normalizedInput = input.toLowerCase();

        // Check for known suspicious patterns
        for (String pattern : SUSPICIOUS_PATTERNS) {
            if (normalizedInput.contains(pattern)) {
                return true;
            }
        }

        // Check for potentially malicious characters
        return XSS_PATTERN.matcher(normalizedInput).matches();
    }

    private void sendStandardErrorResponse(HttpServletResponse response, String paramName) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        // Create standard DelegateResponse with error status
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, BasicErrorCodes.KEY_XSS_ATTEMPT_DETECTED);

        // Convert to RestResponse for consistent error handling
        RestResponse restResponse = new RestResponse();
        restResponse.setErrorCode(String.valueOf(delegateResponse.getStatusCode()));
        restResponse.setErrorMessage(delegateResponse.getStatusMessage());

        response.getWriter().write(restResponse.createResponse(true).getEntity().toString());
        response.getWriter().flush();
    }
}