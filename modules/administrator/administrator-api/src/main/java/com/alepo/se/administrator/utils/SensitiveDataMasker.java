package com.alepo.se.administrator.utils;

import com.alepo.se.workflow.utils.AjaxHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Utility class for masking sensitive information in objects and strings.
 * This class provides functionality to mask sensitive data like passwords,
 * secrets, and PINs before logging or display.
 * 
 * @AIGeneratedComment.
 */
public class SensitiveDataMasker {
    
    private static final Logger logger = LoggerFactory.getLogger(SensitiveDataMasker.class);
    private static final String MASK_VALUE = "*****";
    
    // List of field names that should be masked
    private static final Set<String> SENSITIVE_FIELDS = new HashSet<>(Arrays.asList(
        "password", "secret", "pin", "encryptedpassword", "confirmpassword", 
        "nassecret", "encryptedsecret"
    ));

    /**
     * Masks sensitive information in the given object's string representation.
     * Uses reflection to find and mask sensitive field values.
     *
     * @param obj The object containing potentially sensitive data
     * @return A string representation of the object with sensitive data masked
     * 
     * @AIGeneratedComment.
     */
    public static String maskSensitiveData(Object obj) {
        if (obj == null) {
            return "null";
        }

        try {
            String stringValue = obj.toString();
            Map<String, Method> methods = AjaxHelper.getGetterMethods(obj.getClass());
            
            for (Map.Entry<String, Method> entry : methods.entrySet()) {
                String fieldName = entry.getKey().toLowerCase();
                if (SENSITIVE_FIELDS.contains(fieldName)) {
                    Method getter = entry.getValue();
                    Object value = getter.invoke(obj);
                    if (value != null) {
                        stringValue = stringValue.replace(value.toString(), MASK_VALUE);
                    }
                }
            }
            return stringValue;
        } catch (Exception e) {
            logger.warn("Error masking sensitive data", e.getMessage());
            return obj.toString();
        }
    }
}