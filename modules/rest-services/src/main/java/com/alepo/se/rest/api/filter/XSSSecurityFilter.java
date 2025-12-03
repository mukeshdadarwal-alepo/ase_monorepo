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
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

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

    // Common XSS attack vectors
    private static final Set<String> SCRIPT_PATTERNS = new HashSet<>(Arrays.asList(
            "<script", "</script", "javascript:", "vbscript:", "livescript:",
            "\\u003Cscript", "\\x3Cscript", "\\74script"
    ));

    // Event handlers that could be used for XSS
    private static final Set<String> EVENT_HANDLERS = new HashSet<>(Arrays.asList(
            "onload=", "onerror=", "onmouseover=", "onclick=", "ondblclick=",
            "onmousedown=", "onmouseup=", "onmousemove=", "onmouseout=",
            "onkeypress=", "onkeydown=", "onkeyup=", "onsubmit=", "onreset=",
            "onselect=", "onchange=", "onfocus=", "onblur=", "onscroll=",
            "onunload=", "onbeforeunload=", "onhashchange=", "onresize=",
            "oncontextmenu="
    ));

    // HTML tags commonly used in XSS attacks
    private static final Set<String> DANGEROUS_TAGS = new HashSet<>(Arrays.asList(
            "<iframe", "<object", "<embed", "<frame", "<frameset", "<html",
            "<body", "<img", "<style", "<layer", "<link", "<ilayer", "<meta",
            "<bgsound", "<title", "<base", "<applet", "<xml", "<svg",
            "<form", "<isindex"
    ));

    // JavaScript functions commonly used in XSS attacks
    private static final Set<String> DANGEROUS_FUNCTIONS = new HashSet<>(Arrays.asList(
            "eval(", "setTimeout(", "setInterval(", "Function(", "alert(",
            "confirm(", "prompt(", "document.cookie", "document.write",
            "document.location", "document.referrer", "document.domain",
            "document.urlencoded", "document.baseURI", "document.documentURI",
            "window.location", "location.href", "location.search", "location.hash",
            "location.pathname"
    ));

    // Data URI schemes that could contain malicious content
    private static final Set<String> DANGEROUS_DATA_URIS = new HashSet<>(Arrays.asList(
            "data:text/html", "data:text/javascript", "data:application/javascript",
            "data:application/x-javascript", "data:image/svg+xml",
            "data:text/xml", "data:application/xhtml+xml"
    ));

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        _log.info("Initializing Enhanced XSS Security Filter");
    }

    @Override
    public void destroy() {
        _log.info("Destroying Enhanced XSS Security Filter");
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
                    if (value != null && containsSuspiciousContent(value.toLowerCase())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    private boolean containsSuspiciousContent(String input) {
        if (Validator.isNull(input)) {
            return false;
        }

        // Check for script patterns
        for (String pattern : SCRIPT_PATTERNS) {
            if (input.contains(pattern)) {
                _log.debug("Detected suspicious script pattern: " + pattern);
                return true;
            }
        }

        // Check for event handlers
        for (String handler : EVENT_HANDLERS) {
            if (input.contains(handler)) {
                _log.debug("Detected suspicious event handler: " + handler);
                return true;
            }
        }

        // Check for dangerous HTML tags
        for (String tag : DANGEROUS_TAGS) {
            if (input.contains(tag)) {
                _log.debug("Detected suspicious HTML tag: " + tag);
                return true;
            }
        }

        // Check for dangerous JavaScript functions
        for (String func : DANGEROUS_FUNCTIONS) {
            if (input.contains(func)) {
                _log.debug("Detected suspicious JavaScript function: " + func);
                return true;
            }
        }

        // Check for dangerous data URIs
        for (String uri : DANGEROUS_DATA_URIS) {
            if (input.contains(uri)) {
                _log.debug("Detected suspicious data URI: " + uri);
                return true;
            }
        }

        // Additional XSS detection logic
        if (containsEncodedXSS(input) || containsObfuscatedXSS(input)) {
            return true;
        }

        return false;
    }

    private boolean containsEncodedXSS(String input) {
        // Check for HTML entity encoded XSS attempts
        String[] encodedPatterns = {
                "&#x6A;&#x61;&#x76;&#x61;&#x73;&#x63;&#x72;&#x69;&#x70;&#x74;",
                "&#x3C;&#x73;&#x63;&#x72;&#x69;&#x70;&#x74;",
                "&lt;script", "&#60;script", "%3Cscript",
                "\\u003c", "\\u003e" // Unicode representations
        };

        for (String pattern : encodedPatterns) {
            if (input.contains(pattern)) {
                _log.debug("Detected encoded XSS pattern: " + pattern);
                return true;
            }
        }
        return false;
    }

    private boolean containsObfuscatedXSS(String input) {
        // Check for obfuscated XSS attempts
        String[] obfuscatedPatterns = {
                "expression(", "expression\\(", "url(", "url\\(",
                "\\x3c", "\\x3e", // Hex representations
                "\\u003c", "\\u003e", // Unicode representations
                "@import", "behaviour", "behavior",
                "-moz-binding", "<!entity", "<!DOCTYPE"
        };

        for (String pattern : obfuscatedPatterns) {
            if (input.contains(pattern)) {
                _log.debug("Detected obfuscated XSS pattern: " + pattern);
                return true;
            }
        }
        return false;
    }

    private void sendStandardErrorResponse(HttpServletResponse response, String paramName) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, BasicErrorCodes.KEY_XSS_ATTEMPT_DETECTED);

        RestResponse restResponse = new RestResponse();
        restResponse.setErrorCode(String.valueOf(delegateResponse.getStatusCode()));
        restResponse.setErrorMessage(delegateResponse.getStatusMessage());

        response.getWriter().write(restResponse.createResponse(true).getEntity().toString());
        response.getWriter().flush();
    }
}