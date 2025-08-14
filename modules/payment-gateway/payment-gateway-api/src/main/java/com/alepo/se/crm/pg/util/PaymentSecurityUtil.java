/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.util;

import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.Validator;
import org.apache.commons.lang.StringUtils;
import java.util.regex.Pattern;

/**
 * Security utility class for payment gateway operations
 * Provides input validation, sanitization, and security checks
 * 
 * @author Alepo
 */
public class PaymentSecurityUtil {
    
    // Regex patterns for validation
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^\\+?[1-9]\\d{6,14}$");
    private static final Pattern AMOUNT_PATTERN = Pattern.compile("^\\d+(\\.\\d{1,2})?$");
    private static final Pattern ALPHANUMERIC_PATTERN = Pattern.compile("^[a-zA-Z0-9_-]+$");
    
    // Maximum lengths for fields
    private static final int MAX_SUBSCRIBER_ID_LENGTH = 50;
    private static final int MAX_MOBILE_LENGTH = 20;
    private static final int MAX_TRANSACTION_ID_LENGTH = 100;
    private static final int MAX_MESSAGE_LENGTH = 500;
    
    // Amount limits
    private static final double MIN_AMOUNT = 0.01;
    private static final double MAX_AMOUNT = 1000000.00;
    
    /**
     * Validates subscriber ID
     * @param subscriberId The subscriber ID to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidSubscriberId(String subscriberId) {
        if (StringUtils.isEmpty(subscriberId)) {
            return false;
        }
        
        if (subscriberId.length() > MAX_SUBSCRIBER_ID_LENGTH) {
            return false;
        }
        
        // Check for potential injection attacks
        if (containsSQLInjectionPattern(subscriberId)) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Validates mobile number
     * @param mobileNumber The mobile number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidMobileNumber(String mobileNumber) {
        if (StringUtils.isEmpty(mobileNumber)) {
            return false;
        }
        
        if (mobileNumber.length() > MAX_MOBILE_LENGTH) {
            return false;
        }
        
        // Remove spaces and dashes for validation
        String cleanedNumber = mobileNumber.replaceAll("[\\s-]", "");
        
        return MOBILE_PATTERN.matcher(cleanedNumber).matches();
    }
    
    /**
     * Validates payment amount
     * @param amount The amount as string
     * @return true if valid, false otherwise
     */
    public static boolean isValidAmount(String amount) {
        if (StringUtils.isEmpty(amount)) {
            return false;
        }
        
        if (!AMOUNT_PATTERN.matcher(amount).matches()) {
            return false;
        }
        
        try {
            double amountValue = Double.parseDouble(amount);
            return amountValue >= MIN_AMOUNT && amountValue <= MAX_AMOUNT;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Validates transaction ID
     * @param transactionId The transaction ID to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidTransactionId(String transactionId) {
        if (StringUtils.isEmpty(transactionId)) {
            return false;
        }
        
        if (transactionId.length() > MAX_TRANSACTION_ID_LENGTH) {
            return false;
        }
        
        // Check for potential injection attacks
        if (containsSQLInjectionPattern(transactionId)) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Sanitizes HTML content to prevent XSS attacks
     * @param input The input string to sanitize
     * @return Sanitized string
     */
    public static String sanitizeHtml(String input) {
        if (StringUtils.isEmpty(input)) {
            return input;
        }
        
        // Use Liferay's HtmlUtil for proper HTML escaping
        return HtmlUtil.escape(input);
    }
    
    /**
     * Sanitizes JSON value to prevent injection
     * @param input The input string to sanitize for JSON
     * @return Sanitized string safe for JSON
     */
    public static String sanitizeForJson(String input) {
        if (StringUtils.isEmpty(input)) {
            return input;
        }
        
        // Escape special JSON characters
        return input.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\b", "\\b")
                   .replace("\f", "\\f")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
    
    /**
     * Checks for common SQL injection patterns
     * @param input The input to check
     * @return true if potential SQL injection detected
     */
    private static boolean containsSQLInjectionPattern(String input) {
        if (StringUtils.isEmpty(input)) {
            return false;
        }
        
        String lowercaseInput = input.toLowerCase();
        
        // Common SQL injection patterns
        String[] sqlPatterns = {
            "select ", "insert ", "update ", "delete ", "drop ",
            "union ", "where ", "from ", "--", "/*", "*/",
            "xp_", "sp_", "exec ", "execute ", "script",
            "javascript:", "vbscript:", "onload=", "onclick=",
            "<script", "</script", "<iframe", "onerror="
        };
        
        for (String pattern : sqlPatterns) {
            if (lowercaseInput.contains(pattern)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Truncates a string to maximum length
     * @param input The input string
     * @param maxLength Maximum allowed length
     * @return Truncated string
     */
    public static String truncate(String input, int maxLength) {
        if (StringUtils.isEmpty(input)) {
            return input;
        }
        
        if (input.length() <= maxLength) {
            return input;
        }
        
        return input.substring(0, maxLength);
    }
    
    /**
     * Masks sensitive data for logging
     * @param input The sensitive data
     * @return Masked string
     */
    public static String maskSensitiveData(String input) {
        if (StringUtils.isEmpty(input)) {
            return input;
        }
        
        if (input.length() <= 4) {
            return "****";
        }
        
        // Show first and last 2 characters only
        return input.substring(0, 2) + "****" + input.substring(input.length() - 2);
    }
    
    /**
     * Validates token format
     * @param token The token to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidToken(String token) {
        if (StringUtils.isEmpty(token)) {
            return false;
        }
        
        // Token should not contain spaces or special characters
        if (token.contains(" ") || token.contains("\n") || token.contains("\r") || token.contains("\t")) {
            return false;
        }
        
        // Check for injection patterns
        if (containsSQLInjectionPattern(token)) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Validates gateway identifier
     * @param identifier The gateway identifier
     * @return true if valid, false otherwise
     */
    public static boolean isValidGatewayIdentifier(String identifier) {
        if (StringUtils.isEmpty(identifier)) {
            return false;
        }
        
        // Should be alphanumeric with underscores
        return ALPHANUMERIC_PATTERN.matcher(identifier).matches();
    }
}