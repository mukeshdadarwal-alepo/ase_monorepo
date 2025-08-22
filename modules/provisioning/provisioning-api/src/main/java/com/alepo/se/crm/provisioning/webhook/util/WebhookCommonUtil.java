package com.alepo.se.crm.provisioning.webhook.util;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookResult;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Common utility methods shared between webhook components.
 */
public class WebhookCommonUtil
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookCommonUtil.class);

    /**
     * GLOBAL CONFIGURATION - Change these patterns as needed
     */
    public static class GlobalConfig
    {

        // Core patterns - configure these based on your needs
        public static final String TEMPLATE_PLACEHOLDER_PATTERN = "\\{\\{([^}]+)\\}\\}";
        // Change this for different subscription fields
        public static final String SUBSCRIPTION_FIELD_NAME = "subscriptionType";
        public static final String SUBSCRIBER_ID_FIELD_NAME = "subscriberId";
        public static final String SERVICE_TRANSACTION_FIELD_NAME = "serviceTransactionIndex";
        // Service detection pattern
        public static final String SERVICE_DETECTION_PATTERN = "service\\d+";
        // Inner content structure pattern - configure based on your template structure
        // OPTION 1: For templates like "{{service.field}}": {...} (nested structure)
        // OPTION 2: For templates with direct content like "field": "{{service.value}}"
        public static boolean USE_NESTED_STRUCTURE; // Set false for direct
                                                    // content structure
        // Force grouping all services together regardless of subscription type
        public static final boolean FORCE_SINGLE_SUBSCRIPTION_GROUP = false; // Set true
                                                                             // to group
                                                                             // all
                                                                             // services
                                                                             // together
        // NEW: Use array structure for multiple services instead of object keys
        public static boolean USE_ARRAY_STRUCTURE; // Set true for array
                                                   // structure [{}]
        // Field name variations (add more as needed)
        public static final String[] SUBSCRIPTION_FIELD_VARIATIONS = {"subscriptionType", "SubscriptionType", "subscription_type",
                "subscriptionIndex", "SubscriptionIndex"};
        public static final String[] SUBSCRIBER_ID_FIELD_VARIATIONS = {"subscriberId", "SubscriberId", "subscriber_id"};

        // Dynamic pattern builders
        public static String getSubscriptionBlockPattern()
        {
            if (USE_ARRAY_STRUCTURE)
            {
                return "\"\\{\\{service\\." + SUBSCRIPTION_FIELD_NAME + "\\}\\}\"\\s*:\\s*\\[";
            }
            else
            {
                return "\"\\{\\{service\\." + SUBSCRIPTION_FIELD_NAME + "\\}\\}\"\\s*:\\s*\\{";
            }
        }


        public static String getSubscriberIdPattern()
        {
            return "\"" + SUBSCRIBER_ID_FIELD_NAME + "\"\\s*:\\s*\"([^\"]*\\{\\{[^}]+\\}\\}[^\"]*(?:,\\{\\{[^}]+\\}\\}[^\"]*)*?)\"";
        }


        public static String getServiceReferencePattern(String fieldName)
        {
            return "\\{\\{(service\\d*)\\." + fieldName + "\\}\\}";
        }


        public static String getServicesBlockPattern()
        {
            if (USE_ARRAY_STRUCTURE)
            {
                return "\"services\"\\s*:\\s*\\[";
            }
            else
            {
                return "\"services\"\\s*:\\s*\\{";
            }
        }


        public static String getInnerServicePattern()
        {
            if (USE_NESTED_STRUCTURE)
            {
                return "\"\\{\\{service\\.[^}]+\\}\\}\"\\s*:\\s*\\{";
            }
            else
            {
                return "\\{\\{service\\.[^}]+\\}\\}";
            }
        }
    }

    private static final Pattern TEMPLATE_PATTERN = Pattern.compile(GlobalConfig.TEMPLATE_PLACEHOLDER_PATTERN);

    /**
     * Creates a context map for template processing from an event message
     */
    public static Map<String, Object> createTemplateContext(EventMessage eventMessage)
    {
        Map<String, Object> context = new HashMap<>();
        context.put("eventType", eventMessage.getEventType());
        context.put("eventTime", eventMessage.getEventTime());
        context.put("companyId", eventMessage.getCompanyId());
        // Add all modelData key-value mappings to context
        if (eventMessage.getModelData() != null)
        {
            context.putAll(eventMessage.getModelData());
        }
        return context;
    }


    /**
     * Main template processing method
     */
    public static String processTemplate(String template, Map<String, Object> context)
    {
        if (Validator.isNull(template))
        {
            return "";
        }
        GlobalConfig.USE_NESTED_STRUCTURE = GetterUtil.getBoolean(ConfUtil.get("UseNestedStructure"), true);
        GlobalConfig.USE_ARRAY_STRUCTURE = GetterUtil.getBoolean(ConfUtil.get("UseArrayStructure"), false);
        // Step 1: Detect service keys
        Map<String, Object> serviceMap = detectServices(context);
        // Step 2: Process subscriber ID field
        template = processSubscriberIdField(template, serviceMap, context);
        // Step 3: Process service blocks if any services found
        if (!serviceMap.isEmpty())
        {
            template = processServiceBlocks(template, serviceMap);
        }
        // Step 4: Replace all remaining placeholders
        return replacePlaceholders(template, context);
    }


    /**
     * Detect all service objects in context
     */
    private static Map<String, Object> detectServices(Map<String, Object> context)
    {
        Map<String, Object> serviceMap = new HashMap<>();
        Pattern servicePattern = Pattern.compile(GlobalConfig.SERVICE_DETECTION_PATTERN);
        for (String key : context.keySet())
        {
            if (servicePattern.matcher(key).matches())
            {
                serviceMap.put(key, context.get(key));
            }
        }
        _log.debug("Detected services: " + serviceMap.keySet());
        return serviceMap;
    }


    /**
     * Process subscriber ID field with comma-separated values
     */
    private static String processSubscriberIdField(String template, Map<String, Object> serviceMap, Map<String, Object> context)
    {
        try
        {
            Pattern subscriberIdPattern = Pattern.compile(GlobalConfig.getSubscriberIdPattern());
            Matcher matcher = subscriberIdPattern.matcher(template);
            if (matcher.find())
            {
                String subscriberIdValue = matcher.group(1);
                _log.debug("Processing subscriberId pattern: " + subscriberIdValue);
                Pattern serviceRefPattern = Pattern.compile(GlobalConfig.getServiceReferencePattern(GlobalConfig.SUBSCRIBER_ID_FIELD_NAME));
                Matcher serviceRefMatcher = serviceRefPattern.matcher(subscriberIdValue);
                List<String> subscriberIds = new ArrayList<>();
                Set<String> processedServices = new HashSet<>();
                while (serviceRefMatcher.find())
                {
                    String serviceRef = serviceRefMatcher.group(1);
                    if (!processedServices.contains(serviceRef))
                    {
                        processedServices.add(serviceRef);
                        String subscriberId = extractSubscriberIdFromService(serviceRef, serviceMap, context);
                        if (subscriberId != null && !subscriberId.equals("null"))
                        {
                            subscriberIds.add(subscriberId);
                        }
                    }
                }
                if (!subscriberIds.isEmpty())
                {
                    String replacement = String.join(",", subscriberIds);
                    String newSubscriberIdField = "\"" + GlobalConfig.SUBSCRIBER_ID_FIELD_NAME + "\": \"" + replacement + "\"";
                    template = matcher.replaceFirst(newSubscriberIdField);
                    _log.debug("Replaced subscriberId with: " + replacement);
                }
            }
            else
            {
                // Handle single {{service.subscriberId}} pattern
                Pattern singleSubscriberPattern = Pattern.compile("\"" + GlobalConfig.SUBSCRIBER_ID_FIELD_NAME + "\"\\s*:\\s*\"\\{\\{service\\."
                        + GlobalConfig.SUBSCRIBER_ID_FIELD_NAME + "\\}\\}\"");
                Matcher singleMatcher = singleSubscriberPattern.matcher(template);
                if (singleMatcher.find())
                {
                    _log.debug("Found single service.subscriberId pattern");
                    // Get subscriberId from main service object
                    Object serviceObj = context.get("service");
                    String subscriberId = extractFieldValue(serviceObj, GlobalConfig.SUBSCRIBER_ID_FIELD_VARIATIONS);
                    if (subscriberId != null && !subscriberId.equals("null"))
                    {
                        String newSubscriberIdField = "\"" + GlobalConfig.SUBSCRIBER_ID_FIELD_NAME + "\": \"" + subscriberId + "\"";
                        template = singleMatcher.replaceFirst(newSubscriberIdField);
                        _log.debug("Replaced single subscriberId with: " + subscriberId);
                    }
                }
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing subscriberId field: " + e.getMessage());
        }
        return template;
    }


    /**
     * Extract subscriber ID from service reference
     */
    private static String extractSubscriberIdFromService(String serviceRef, Map<String, Object> serviceMap, Map<String, Object> context)
    {
        if ("service".equals(serviceRef))
        {
            Object serviceObj = context.get("service");
            return extractFieldValue(serviceObj, GlobalConfig.SUBSCRIBER_ID_FIELD_VARIATIONS);
        }
        else
        {
            Object serviceObj = serviceMap.get(serviceRef);
            if (serviceObj != null)
            {
                String subscriberId = extractFieldValue(serviceObj, GlobalConfig.SUBSCRIBER_ID_FIELD_VARIATIONS);
                if (subscriberId == null)
                {
                    // Try to get from main service object
                    Object mainService = context.get("service");
                    if (mainService instanceof Map)
                    {
                        Map<?, ?> map = (Map<?, ?>) mainService;
                        Object value = map.get(serviceRef);
                        subscriberId = value != null ? String.valueOf(value) : null;
                    }
                }
                return subscriberId;
            }
        }
        return null;
    }


    /**
     * Process services fallback when no subscription grouping is needed
     */
    private static String processServicesFallback(String template, Map<String, Object> serviceMap)
    {
        _log.debug("Processing services fallback for services: " + serviceMap.keySet());
        try
        {
            if (serviceMap.isEmpty())
            {
                _log.debug("No services found for fallback processing");
                return template;
            }
            // Find the services block pattern (case-insensitive)
            Pattern servicesPattern = Pattern.compile(GlobalConfig.getServicesBlockPattern(), Pattern.CASE_INSENSITIVE);
            Matcher matcher = servicesPattern.matcher(template);
            if (!matcher.find())
            {
                _log.debug("No services block found in template, checking for single service pattern");
                // Third fallback: Check for "service." pattern for single service case
                return template;
            }
            // Extract the services block
            int blockStart = matcher.start();
            int blockEnd;
            if (GlobalConfig.USE_ARRAY_STRUCTURE)
            {
                blockEnd = findMatchingBracket(template, matcher.end() - 1);
            }
            else
            {
                blockEnd = findMatchingBrace(template, matcher.end() - 1);
            }
            if (blockEnd == -1)
            {
                _log.warn("Could not find matching bracket/brace for services block");
                return template;
            }
            String servicesBlock = template.substring(blockStart, blockEnd + 1);
            _log.debug("Found services block: " + servicesBlock.replaceAll("\\s+", " "));
            // Process services without grouping - treat all services as one group
            Set<String> allServices = new HashSet<>(serviceMap.keySet());
            String processedBlock = processSubscriptionGroup(servicesBlock, allServices);
            // Replace the original block
            String before = template.substring(0, blockStart);
            String after = template.substring(blockEnd + 1);
            String result = before + processedBlock + after;
            _log.debug("Final processed services template: " + result.replaceAll("\\s+", " "));
            return result;
        }
        catch (Exception e)
        {
            _log.error("Error processing services fallback: " + e.getMessage(), e);
            return template;
        }
    }


    /**
     * Main service block processing method
     */
    private static String processServiceBlocks(String template, Map<String, Object> serviceMap)
    {
        _log.debug("Processing service blocks for services: " + serviceMap.keySet());
        try
        {
            // Find the subscription block pattern
            Pattern subscriptionPattern = Pattern.compile(GlobalConfig.getSubscriptionBlockPattern());
            Matcher matcher = subscriptionPattern.matcher(template);
            if (!matcher.find())
            {
                _log.debug("No subscription block found in template, checking for services fallback");
                // Fallback: Check for "services" anchor pattern
                return processServicesFallback(template, serviceMap);
            }
            // Group services by subscription type
            Map<String, Set<String>> subscriptionGroups = groupServicesBySubscriptionType(serviceMap);
            _log.debug("Subscription groups: " + subscriptionGroups);
            if (subscriptionGroups.isEmpty())
            {
                _log.warn("No valid subscription groups found");
                return removeServiceBlocks(template);
            }
            // Extract the subscription block
            int blockStart = matcher.start();
            int blockEnd;
            if (GlobalConfig.USE_ARRAY_STRUCTURE)
            {
                blockEnd = findMatchingBracket(template, matcher.end() - 1);
            }
            else
            {
                blockEnd = findMatchingBrace(template, matcher.end() - 1);
            }
            if (blockEnd == -1)
            {
                _log.warn("Could not find matching bracket/brace for subscription block");
                return removeServiceBlocks(template);
            }
            String subscriptionBlock = template.substring(blockStart, blockEnd + 1);
            _log.debug("Found subscription block: " + subscriptionBlock.replaceAll("\\s+", " "));
            // Process each subscription group
            StringBuilder replacement = new StringBuilder();
            boolean firstGroup = true;
            for (Map.Entry<String, Set<String>> entry : subscriptionGroups.entrySet())
            {
                String subscriptionType = entry.getKey();
                Set<String> servicesInGroup = entry.getValue();
                _log.debug("Processing subscription type '" + subscriptionType + "' with services: " + servicesInGroup);
                if (!firstGroup)
                {
                    replacement.append(",\n");
                }
                // For nested structure: Always process as one group
                // For direct content: Only process as one group if services have same
                // subscription type
                if (GlobalConfig.USE_NESTED_STRUCTURE || servicesInGroup.size() > 1)
                {
                    // Process as a single subscription group
                    String processedBlock = processSubscriptionGroup(subscriptionBlock, servicesInGroup);
                    replacement.append(processedBlock);
                }
                else
                {
                    // Single service - process individually
                    String serviceKey = servicesInGroup.iterator().next();
                    String processedBlock = processSingleServiceBlock(subscriptionBlock, serviceKey);
                    replacement.append(processedBlock);
                }
                firstGroup = false;
            }
            // Replace the original block
            String before = template.substring(0, blockStart);
            String after = template.substring(blockEnd + 1);
            String result = before + replacement.toString() + after;
            _log.debug("Final processed template: " + result.replaceAll("\\s+", " "));
            return result;
        }
        catch (Exception e)
        {
            _log.error("Error processing service blocks: " + e.getMessage(), e);
            return removeServiceBlocks(template);
        }
    }


    /**
     * Process a single service block (when no grouping needed)
     */
    private static String processSingleServiceBlock(String subscriptionBlock, String serviceKey)
    {
        _log.debug("Processing single service block for: " + serviceKey);
        // Replace subscription type placeholder
        String result = subscriptionBlock.replaceAll("\\{\\{service\\." + GlobalConfig.SUBSCRIPTION_FIELD_NAME + "\\}\\}",
                "{{" + serviceKey + "." + GlobalConfig.SUBSCRIPTION_FIELD_NAME + "}}");
        // Replace all other service placeholders
        result = result.replaceAll("\\{\\{service\\.", "{{" + serviceKey + ".");
        return result;
    }


    /**
     * Group services by subscription type
     */
    private static Map<String, Set<String>> groupServicesBySubscriptionType(Map<String, Object> serviceMap)
    {
        Map<String, Set<String>> groups = new HashMap<>();
        if (GlobalConfig.FORCE_SINGLE_SUBSCRIPTION_GROUP)
        {
            // Force all services into single group using first service's subscription
            // type
            _log.debug("Forcing all services into single subscription group");
            String firstServiceKey = serviceMap.keySet().iterator().next();
            Object firstServiceObj = serviceMap.get(firstServiceKey);
            String subscriptionType = extractFieldValue(firstServiceObj, GlobalConfig.SUBSCRIPTION_FIELD_VARIATIONS);
            if (subscriptionType != null)
            {
                Set<String> allServices = new HashSet<>(serviceMap.keySet());
                groups.put(subscriptionType, allServices);
                _log.debug("Grouped all services under subscription type: " + subscriptionType);
            }
        }
        else
        {
            // Normal grouping by subscription type
            for (Map.Entry<String, Object> entry : serviceMap.entrySet())
            {
                String serviceKey = entry.getKey();
                Object serviceObj = entry.getValue();
                String subscriptionType = extractFieldValue(serviceObj, GlobalConfig.SUBSCRIPTION_FIELD_VARIATIONS);
                if (subscriptionType != null)
                {
                    groups.computeIfAbsent(subscriptionType, k -> new HashSet<>()).add(serviceKey);
                    _log.debug("Service " + serviceKey + " has subscription type: " + subscriptionType);
                }
                else
                {
                    _log.warn("Could not find subscription type for service: " + serviceKey);
                }
            }
        }
        return groups;
    }


    /**
     * Process a subscription group (services with same subscription type)
     */
    private static String processSubscriptionGroup(String subscriptionBlock, Set<String> servicesInGroup)
    {
        _log.debug("Processing subscription group with services: " + servicesInGroup);
        // Use representative service for subscription type
        String representativeService = servicesInGroup.iterator().next();
        _log.debug("Using representative service: " + representativeService);
        // Replace subscription type placeholder with representative service
        String result = subscriptionBlock.replaceAll("\\{\\{service\\." + GlobalConfig.SUBSCRIPTION_FIELD_NAME + "\\}\\}",
                "{{" + representativeService + "." + GlobalConfig.SUBSCRIPTION_FIELD_NAME + "}}");
        // Process inner service blocks based on configuration
        if (GlobalConfig.USE_NESTED_STRUCTURE)
        {
            _log.debug("Using nested structure processing");
            result = processNestedStructure(result, servicesInGroup);
        }
        else
        {
            _log.debug("Using direct content structure processing");
            result = processDirectContentStructure(result, servicesInGroup);
        }
        _log.debug("Processed subscription group result: " + result.replaceAll("\\s+", " "));
        return result;
    }


    /**
     * Process nested structure: "{{service.field}}": {...}
     */
    private static String processNestedStructure(String subscriptionBlock, Set<String> servicesInGroup)
    {
        Pattern innerServicePattern = Pattern.compile(GlobalConfig.getInnerServicePattern());
        Matcher matcher = innerServicePattern.matcher(subscriptionBlock);
        if (!matcher.find())
        {
            _log.debug("No nested service pattern found");
            return subscriptionBlock;
        }
        // Find the service block
        int blockStart = matcher.start();
        int blockEnd = findMatchingBrace(subscriptionBlock, matcher.end() - 1);
        if (blockEnd == -1)
        {
            _log.warn("Could not find matching brace for nested service block");
            return subscriptionBlock;
        }
        String serviceBlock = subscriptionBlock.substring(blockStart, blockEnd + 1);
        // Create blocks for each service
        StringBuilder replacement = new StringBuilder();
        boolean firstService = true;
        List<String> sortedServices = new ArrayList<>(servicesInGroup);
        Collections.sort(sortedServices);
        for (String serviceKey : sortedServices)
        {
            if (!firstService)
            {
                replacement.append(",\n");
            }
            String serviceSpecificBlock = serviceBlock.replaceAll("\\{\\{service\\.", "{{" + serviceKey + ".");
            replacement.append(serviceSpecificBlock);
            firstService = false;
        }
        String before = subscriptionBlock.substring(0, blockStart);
        String after = subscriptionBlock.substring(blockEnd + 1);
        return before + replacement.toString() + after;
    }


    /**
     * Process direct content structure: "field": "{{service.value}}"
     */
    private static String processDirectContentStructure(String subscriptionBlock, Set<String> servicesInGroup)
    {
        _log.debug("Processing direct content structure for services: " + servicesInGroup);
        if (GlobalConfig.USE_ARRAY_STRUCTURE)
        {
            return processArrayStructure(subscriptionBlock, servicesInGroup);
        }
        else
        {
            return processObjectStructure(subscriptionBlock, servicesInGroup);
        }
    }


    /**
     * Process array structure: "subscription": [{ content }, { content }]
     */
    private static String processArrayStructure(String subscriptionBlock, Set<String> servicesInGroup)
    {
        _log.debug("Processing array structure for services: " + servicesInGroup);
        // Find content inside subscription block (between [ and ])
        int contentStart = subscriptionBlock.indexOf('[');
        int contentEnd = findMatchingBracket(subscriptionBlock, contentStart);
        if (contentStart == -1 || contentEnd == -1)
        {
            _log.warn("Could not find array bounds in subscription block");
            return subscriptionBlock;
        }
        // Find the first object within the array
        String innerContent = subscriptionBlock.substring(contentStart + 1, contentEnd);
        _log.debug("Found inner array content: " + innerContent.trim());
        // Find the first object in the array template
        int objStart = innerContent.indexOf('{');
        int objEnd = findMatchingBrace(innerContent, objStart);
        if (objStart == -1 || objEnd == -1)
        {
            _log.warn("Could not find object bounds in array content");
            return subscriptionBlock;
        }
        String objectTemplate = innerContent.substring(objStart, objEnd + 1);
        _log.debug("Found object template: " + objectTemplate.trim());
        // Check if content has service patterns
        Pattern servicePattern = Pattern.compile("\\{\\{service\\.[^}]+\\}\\}");
        if (!servicePattern.matcher(objectTemplate).find())
        {
            _log.debug("No service patterns found in object template");
            return subscriptionBlock;
        }
        // Create array elements for each service
        StringBuilder replacement = new StringBuilder();
        boolean firstService = true;
        List<String> sortedServices = new ArrayList<>(servicesInGroup);
        Collections.sort(sortedServices);
        for (String serviceKey : sortedServices)
        {
            if (!firstService)
            {
                replacement.append(",\n");
            }
            // Replace service placeholders in the object template
            String serviceSpecificObject = objectTemplate.replaceAll("\\{\\{service\\.", "{{" + serviceKey + ".");
            replacement.append(serviceSpecificObject);
            firstService = false;
        }
        String before = subscriptionBlock.substring(0, contentStart + 1);
        String after = subscriptionBlock.substring(contentEnd);
        String result = before + "\n" + replacement.toString() + "\n" + after;
        _log.debug("Array structure result: " + result.replaceAll("\\s+", " "));
        return result;
    }


    /**
     * Process object structure: "subscription": { "key1": { content }, "key2": { content
     * } }
     */
    private static String processObjectStructure(String subscriptionBlock, Set<String> servicesInGroup)
    {
        _log.debug("Processing object structure for services: " + servicesInGroup);
        // Find content inside subscription block (between { and })
        int contentStart = subscriptionBlock.indexOf('{');
        int contentEnd = findMatchingBrace(subscriptionBlock, contentStart);
        if (contentStart == -1 || contentEnd == -1)
        {
            _log.warn("Could not find object bounds in subscription block");
            return subscriptionBlock;
        }
        String innerContent = subscriptionBlock.substring(contentStart + 1, contentEnd);
        _log.debug("Found inner object content: " + innerContent.trim());
        // Check if content has service patterns
        Pattern servicePattern = Pattern.compile("\\{\\{service\\.[^}]+\\}\\}");
        if (!servicePattern.matcher(innerContent).find())
        {
            _log.debug("No service patterns found in inner content");
            return subscriptionBlock;
        }
        // Create object properties for each service
        StringBuilder replacement = new StringBuilder();
        boolean firstService = true;
        List<String> sortedServices = new ArrayList<>(servicesInGroup);
        Collections.sort(sortedServices);
        for (String serviceKey : sortedServices)
        {
            if (!firstService)
            {
                replacement.append(",\n");
            }
            String serviceContent = innerContent.replaceAll("\\{\\{service\\.", "{{" + serviceKey + ".");
            replacement.append("\"{{").append(serviceKey).append(".").append(GlobalConfig.SERVICE_TRANSACTION_FIELD_NAME).append("}}\": {\n");
            replacement.append(serviceContent);
            replacement.append("\n}");
            firstService = false;
        }
        String before = subscriptionBlock.substring(0, contentStart + 1);
        String after = subscriptionBlock.substring(contentEnd);
        String result = before + "\n" + replacement.toString() + "\n" + after;
        _log.debug("Object structure result: " + result.replaceAll("\\s+", " "));
        return result;
    }


    /**
     * Extract field value from service object
     */
    private static String extractFieldValue(Object serviceObj, String... fieldNames)
    {
        if (serviceObj instanceof Map)
        {
            Map<?, ?> map = (Map<?, ?>) serviceObj;
            for (String fieldName : fieldNames)
            {
                for (Object key : map.keySet())
                {
                    String keyStr = String.valueOf(key);
                    if (isFieldMatch(keyStr, fieldName))
                    {
                        Object value = map.get(key);
                        return value != null ? String.valueOf(value) : null;
                    }
                }
            }
        }
        else if (serviceObj instanceof JSONObject)
        {
            JSONObject json = (JSONObject) serviceObj;
            for (String fieldName : fieldNames)
            {
                for (String key : json.keySet())
                {
                    if (isFieldMatch(key, fieldName))
                    {
                        Object value = json.get(key);
                        return value != null ? String.valueOf(value) : null;
                    }
                }
            }
        }
        return null;
    }


    /**
     * Check if field names match (case insensitive, underscore flexible)
     */
    private static boolean isFieldMatch(String fieldName, String targetField)
    {
        return fieldName.equalsIgnoreCase(targetField) || fieldName.toLowerCase().replace("_", "").equals(targetField.toLowerCase().replace("_", ""));
    }


    /**
     * Find matching closing brace
     */
    private static int findMatchingBrace(String text, int openPos)
    {
        int braceCount = 1;
        for (int i = openPos + 1; i < text.length(); i++)
        {
            char c = text.charAt(i);
            if (c == '{')
            {
                braceCount++;
            }
            else if (c == '}')
            {
                braceCount--;
                if (braceCount == 0)
                {
                    return i;
                }
            }
        }
        return -1;
    }


    /**
     * Find matching closing bracket
     */
    private static int findMatchingBracket(String text, int openPos)
    {
        int bracketCount = 1;
        for (int i = openPos + 1; i < text.length(); i++)
        {
            char c = text.charAt(i);
            if (c == '[')
            {
                bracketCount++;
            }
            else if (c == ']')
            {
                bracketCount--;
                if (bracketCount == 0)
                {
                    return i;
                }
            }
        }
        return -1;
    }


    /**
     * Remove service blocks when no services found
     */
    private static String removeServiceBlocks(String template)
    {
        try
        {
            Pattern pattern = Pattern.compile(GlobalConfig.getSubscriptionBlockPattern());
            Matcher matcher = pattern.matcher(template);
            if (matcher.find())
            {
                int blockStart = matcher.start();
                int blockEnd = findMatchingBrace(template, matcher.end() - 1);
                if (blockEnd != -1)
                {
                    String before = template.substring(0, blockStart).replaceAll(",\\s*$", "");
                    String after = template.substring(blockEnd + 1).replaceAll("^\\s*,", "");
                    template = before + after;
                }
            }
            // Remove remaining service placeholders
            template = template.replaceAll("\\{\\{service\\.[^}]+\\}\\}", "");
            return template;
        }
        catch (Exception e)
        {
            _log.error("Error removing service blocks: " + e.getMessage(), e);
            return template;
        }
    }


    /**
     * Replace all placeholders with actual values
     */
    private static String replacePlaceholders(String template, Map<String, Object> context)
    {
        StringBuffer result = new StringBuffer();
        Matcher matcher = TEMPLATE_PATTERN.matcher(template);
        while (matcher.find())
        {
            String variable = matcher.group(1);
            String[] parts = variable.split("\\.");
            Object value = context;
            for (String part : parts)
            {
                if (value instanceof Map)
                {
                    value = ((Map<?, ?>) value).get(part);
                }
                else if (value instanceof JSONObject)
                {
                    value = ((JSONObject) value).get(part);
                }
                else
                {
                    value = null;
                    break;
                }
            }
            String replacement = (value != null) ? value.toString() : "";
            matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(result);
        return result.toString();
    }


    /**
     * Creates a pending webhook result
     */
    public static WebhookResult createPendingResult(String message)
    {
        WebhookResult result = new WebhookResult();
        result.setSuccess(false);
        result.setResponseCode(-1);
        result.setResponse(message != null ? message : "Pending execution");
        return result;
    }


    public static Map<String, Object> addJSONContext(Map<String, Object> modelObject, String modelName)
    {
        Map<String, Object> context = new HashMap<>();
        try
        {
            JSONObject modelJson = JSONFactoryUtil.createJSONObject();
            for (Map.Entry<String, Object> entry : modelObject.entrySet())
            {
                Object value = entry.getValue();
                // Handle nested Maps properly (like tokens and parameters)
                if (value instanceof Map)
                {
                    JSONObject nestedJson = JSONFactoryUtil.createJSONObject();
                    Map<?, ?> nestedMap = (Map<?, ?>) value;
                    for (Map.Entry<?, ?> nestedEntry : nestedMap.entrySet())
                    {
                        nestedJson.put(String.valueOf(nestedEntry.getKey()), String.valueOf(nestedEntry.getValue()));
                    }
                    modelJson.put(entry.getKey(), nestedJson);
                }
                else
                {
                    modelJson.put(entry.getKey(), String.valueOf(value));
                }
            }
            context.put(modelName, modelJson);
        }
        catch (Exception e)
        {
            _log.error("Error creating json context: for model" + modelName, e);
        }
        return context;
    }


    /**
     * Process templates for a webhook configuration
     */
    public static ProcessedWebhookData processWebhookTemplates(WebhookConfig webhook, Map<String, Object> context)
    {
        ProcessedWebhookData data = new ProcessedWebhookData();
        try
        {
            data.setProcessedUrl(processTemplate(webhook.getUrl(), context));
            data.setProcessedBody(processTemplate(webhook.getHttpBody(), context));
        }
        catch (Exception e)
        {
            _log.error("Error processing webhook templates: " + e.getMessage(), e);
        }
        return data;
    }

    /**
     * Data class to hold processed webhook templates
     */
    public static class ProcessedWebhookData
    {

        private String processedUrl;
        private String processedBody;

        public String getProcessedUrl()
        {
            return processedUrl;
        }


        public void setProcessedUrl(String url)
        {
            this.processedUrl = url;
        }


        public String getProcessedBody()
        {
            return processedBody;
        }


        public void setProcessedBody(String body)
        {
            this.processedBody = body;
        }
    }
}