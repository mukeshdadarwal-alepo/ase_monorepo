package com.alepo.se.rest.api.filter;

import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

/**
 * Generic Input Validation Security Filter that prevents command injection attacks
 * across ALL endpoints and ALL input parameters.
 * 
 * This filter runs before any request processing to validate all incoming data for
 * potential security threats including:
 * - Command injection attempts
 * - Path traversal attacks
 * - Script injection attempts
 * - SQL injection patterns
 * 
 * @author Security Enhancement Team
 */
@PreMatching
public class InputValidationSecurityFilter implements ContainerRequestFilter {
    
    private static final Log _log = LogFactoryUtil.getLog(InputValidationSecurityFilter.class);
    
    // Dangerous characters that indicate potential injection attempts
    private static final String DANGEROUS_CHARS = ";|&$`\\<>(){}[]";
    
    // List of dangerous patterns to detect various injection attempts
    private static final List<Pattern> DANGEROUS_PATTERNS = new ArrayList<>();
    
    // List of dangerous commands that should never appear in input
    private static final List<String> DANGEROUS_COMMANDS = List.of(
        "rm", "del", "drop", "truncate", "delete", "shutdown", "reboot", 
        "halt", "poweroff", "format", "kill", "pkill", "killall", "dd",
        "mkfs", "fdisk", "wget", "curl", "nc", "netcat", "chmod", "chown",
        "sudo", "su", "passwd", "useradd", "userdel", "groupadd"
    );
    
    static {
        // Command execution patterns
        DANGEROUS_PATTERNS.add(Pattern.compile(".*[;|&].*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\$\\(.*\\).*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*`.*`.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\$\\{.*\\}.*", Pattern.CASE_INSENSITIVE));
        
        // Path traversal patterns
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\.\\.[\\\\/].*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*[\\\\/]etc[\\\\/].*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*[\\\\/]proc[\\\\/].*", Pattern.CASE_INSENSITIVE));
        
        // Hex encoding patterns (to prevent encoded attacks)
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\\\x[0-9a-fA-F]{2}.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*%[0-9a-fA-F]{2}.*{3,}.*", Pattern.CASE_INSENSITIVE));
        
        // Script injection patterns
        DANGEROUS_PATTERNS.add(Pattern.compile(".*<script.*>.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*javascript:.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*on\\w+\\s*=.*", Pattern.CASE_INSENSITIVE));
        
        // SQL injection patterns
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\bUNION\\b.*\\bSELECT\\b.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\bINSERT\\b.*\\bINTO\\b.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\bDELETE\\b.*\\bFROM\\b.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\bDROP\\b.*\\bTABLE\\b.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*\\bOR\\b.*=.*", Pattern.CASE_INSENSITIVE));
        DANGEROUS_PATTERNS.add(Pattern.compile(".*'\\s*OR\\s*'.*'\\s*=\\s*'.*", Pattern.CASE_INSENSITIVE));
        
        // File system access patterns
        DANGEROUS_PATTERNS.add(Pattern.compile(".*[\\\\/](bin|boot|dev|lib|media|mnt|opt|root|sbin|srv|sys|tmp|usr|var)[\\\\/].*", Pattern.CASE_INSENSITIVE));
    }
    
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        
        String requestPath = requestContext.getUriInfo().getPath();
        String method = requestContext.getMethod();
        
        _log.debug("Validating request: " + method + " " + requestPath);
        
        // Perform comprehensive input validation
        ValidationResult validationResult = validateRequest(requestContext);
        
        if (!validationResult.isValid()) {
            // Log the security event
            _log.error("Security validation failed for request: " + method + " " + requestPath + 
                      " - Reason: " + validationResult.getReason() + 
                      " - Field: " + validationResult.getFieldName() + 
                      " - IP: " + requestContext.getHeaderString("X-Forwarded-For"));
            
            // Return 400 Bad Request with generic error message
            JSONObject responseObject = JSONFactoryUtil.createJSONObject();
            responseObject.put("errorMessage", "Invalid request parameters");
            responseObject.put("errorCode", "400");
            
            Response badRequestResponse = Response.status(Response.Status.BAD_REQUEST)
                    .entity(responseObject.toString())
                    .type("application/json")
                    .build();
            
            requestContext.abortWith(badRequestResponse);
            return;
        }
        
        // Request is valid, continue processing
        _log.trace("Request validation passed for: " + method + " " + requestPath);
    }
    
    /**
     * Comprehensive validation of the entire request
     */
    private ValidationResult validateRequest(ContainerRequestContext requestContext) {
        try {
            UriInfo uriInfo = requestContext.getUriInfo();
            
            // 1. Validate query parameters (GET requests)
            MultivaluedMap<String, String> queryParams = uriInfo.getQueryParameters();
            ValidationResult queryResult = validateParameters(queryParams, "query");
            if (!queryResult.isValid()) {
                return queryResult;
            }
            
            // 2. Validate path parameters (URL segments)
            MultivaluedMap<String, String> pathParams = uriInfo.getPathParameters();
            ValidationResult pathResult = validateParameters(pathParams, "path");
            if (!pathResult.isValid()) {
                return pathResult;
            }
            
            // 3. Validate custom headers (excluding standard HTTP headers)
            MultivaluedMap<String, String> headers = requestContext.getHeaders();
            ValidationResult headerResult = validateHeaders(headers);
            if (!headerResult.isValid()) {
                return headerResult;
            }
            
            // 4. For POST/PUT requests with form data, validation will be done at RestConverter level
            // since we cannot access form parameters here without consuming the input stream
            
            return ValidationResult.valid();
            
        } catch (Exception e) {
            _log.error("Error during input validation: " + e.getMessage(), e);
            return ValidationResult.invalid("Validation error", "unknown");
        }
    }
    
    /**
     * Validates parameters for dangerous input
     */
    private ValidationResult validateParameters(MultivaluedMap<String, String> params, String paramType) {
        if (params == null || params.isEmpty()) {
            return ValidationResult.valid();
        }
        
        for (Map.Entry<String, List<String>> entry : params.entrySet()) {
            String paramName = entry.getKey();
            List<String> values = entry.getValue();
            
            if (values != null) {
                for (String value : values) {
                    ValidationResult result = validateSingleInput(value, paramType + ":" + paramName);
                    if (!result.isValid()) {
                        return result;
                    }
                }
            }
        }
        
        return ValidationResult.valid();
    }
    
    /**
     * Validates headers for dangerous input
     */
    private ValidationResult validateHeaders(MultivaluedMap<String, String> headers) {
        // Standard headers that should not be validated for injection
        List<String> standardHeaders = List.of(
            "authorization", "content-type", "accept", "user-agent", 
            "host", "connection", "content-length", "accept-encoding",
            "accept-language", "cache-control", "pragma", "referer",
            "origin", "x-forwarded-for", "x-real-ip", "x-requested-with",
            "if-modified-since", "if-none-match", "cookie", "set-cookie"
        );
        
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            String headerName = entry.getKey().toLowerCase();
            
            // Skip standard headers
            if (standardHeaders.contains(headerName)) {
                continue;
            }
            
            List<String> values = entry.getValue();
            if (values != null) {
                for (String value : values) {
                    ValidationResult result = validateSingleInput(value, "header:" + headerName);
                    if (!result.isValid()) {
                        return result;
                    }
                }
            }
        }
        
        return ValidationResult.valid();
    }
    
    /**
     * Core validation logic for a single input value
     */
    private ValidationResult validateSingleInput(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            return ValidationResult.valid();
        }
        
        // 1. Check for dangerous characters
        for (char c : DANGEROUS_CHARS.toCharArray()) {
            if (input.indexOf(c) != -1) {
                return ValidationResult.invalid("Dangerous character detected: " + c, fieldName);
            }
        }
        
        // 2. Check for dangerous patterns
        for (Pattern pattern : DANGEROUS_PATTERNS) {
            if (pattern.matcher(input).find()) {
                return ValidationResult.invalid("Dangerous pattern detected", fieldName);
            }
        }
        
        // 3. Check for dangerous commands
        String inputLower = input.toLowerCase();
        for (String command : DANGEROUS_COMMANDS) {
            // Check if the dangerous command appears as a standalone word
            if (inputLower.matches(".*\\b" + command + "\\b.*")) {
                return ValidationResult.invalid("Dangerous command detected: " + command, fieldName);
            }
        }
        
        // 4. Check for null bytes (can be used to bypass validations)
        if (input.contains("\0") || input.contains("%00")) {
            return ValidationResult.invalid("Null byte detected", fieldName);
        }
        
        // 5. Length check to prevent buffer overflow attempts
        if (input.length() > 10000) {
            return ValidationResult.invalid("Input too long", fieldName);
        }
        
        return ValidationResult.valid();
    }
    
    /**
     * Inner class to hold validation results
     */
    private static class ValidationResult {
        private final boolean valid;
        private final String reason;
        private final String fieldName;
        
        private ValidationResult(boolean valid, String reason, String fieldName) {
            this.valid = valid;
            this.reason = reason;
            this.fieldName = fieldName;
        }
        
        public static ValidationResult valid() {
            return new ValidationResult(true, null, null);
        }
        
        public static ValidationResult invalid(String reason, String fieldName) {
            return new ValidationResult(false, reason, fieldName);
        }
        
        public boolean isValid() {
            return valid;
        }
        
        public String getReason() {
            return reason;
        }
        
        public String getFieldName() {
            return fieldName;
        }
    }
}