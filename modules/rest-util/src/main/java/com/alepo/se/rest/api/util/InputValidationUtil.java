package com.alepo.se.rest.api.util;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Utility class for input validation to prevent command injection and other security threats.
 * This class provides reusable validation logic that can be used across different layers
 * of the application including filters, converters, and processors.
 * 
 * @author Security Enhancement Team
 */
public class InputValidationUtil {
    
    private static final Log _log = LogFactoryUtil.getLog(InputValidationUtil.class);
    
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
        
        // Hex encoding patterns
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
    
    /**
     * Validates a single input value for dangerous patterns
     * 
     * @param input The input value to validate
     * @param fieldName The name of the field (for logging)
     * @return ValidationResult containing validation status and details
     */
    public static ValidationResult validateInput(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            return ValidationResult.valid();
        }
        
        // Check for dangerous characters
        for (char c : DANGEROUS_CHARS.toCharArray()) {
            if (input.indexOf(c) != -1) {
                _log.warn("Dangerous character '" + c + "' detected in field: " + fieldName);
                return ValidationResult.invalid("Dangerous character detected: " + c, fieldName);
            }
        }
        
        // Check for dangerous patterns
        for (Pattern pattern : DANGEROUS_PATTERNS) {
            if (pattern.matcher(input).find()) {
                _log.warn("Dangerous pattern detected in field: " + fieldName);
                return ValidationResult.invalid("Dangerous pattern detected", fieldName);
            }
        }
        
        // Check for dangerous commands
        String inputLower = input.toLowerCase();
        for (String command : DANGEROUS_COMMANDS) {
            // Check if the dangerous command appears as a standalone word
            if (inputLower.matches(".*\\b" + command + "\\b.*")) {
                _log.warn("Dangerous command '" + command + "' detected in field: " + fieldName);
                return ValidationResult.invalid("Dangerous command detected: " + command, fieldName);
            }
        }
        
        // Check for null bytes
        if (input.contains("\0") || input.contains("%00")) {
            _log.warn("Null byte detected in field: " + fieldName);
            return ValidationResult.invalid("Null byte detected", fieldName);
        }
        
        // Length check to prevent buffer overflow attempts
        if (input.length() > 10000) {
            _log.warn("Input too long in field: " + fieldName + ", length: " + input.length());
            return ValidationResult.invalid("Input too long", fieldName);
        }
        
        return ValidationResult.valid();
    }
    
    /**
     * Validation result class
     */
    public static class ValidationResult {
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
        
        @Override
        public String toString() {
            if (valid) {
                return "ValidationResult[valid]";
            }
            return "ValidationResult[invalid: " + reason + " in field: " + fieldName + "]";
        }
    }
}