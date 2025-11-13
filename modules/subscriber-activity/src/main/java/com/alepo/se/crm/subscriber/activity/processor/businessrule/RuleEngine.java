package com.alepo.se.crm.subscriber.activity.processor.businessrule;

import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Validator;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


/**
 * Core rule evaluation engine that evaluates business rules against subscriber data.
 *
 * Supports operators: - Comparison: =, !=, >, <, >=, <= - Set operations: IN, NOT_IN,
 * BETWEEN - String operations: CONTAINS, STARTS_WITH, ENDS_WITH - Date functions:
 * AGE_GREATER_THAN, AGE_LESS_THAN, AGE_BETWEEN
 */
public class RuleEngine
{

    private static final Log _log = LogFactoryUtil.getLog(RuleEngine.class);


    /**
     * Evaluates a single business rule against subscriber data
     */
    public static boolean evaluateRule(BusinessRule rule, Subscriber subscriber)
    {
        try
        {
            // Extract attribute value from subscriber
            Object attributeValue = extractAttributeValue(rule.getAttributeName(), subscriber);
            // Get rule value and type
            String ruleValue = rule.getValue();
            String valueType = rule.getValueType();
            String operator = rule.getOperator();
            // Perform comparison
            return performComparison(attributeValue, ruleValue, valueType, operator);
        }
        catch (Exception e)
        {
            _log.error("Error evaluating rule: " + rule.getRuleId(), e);
            return false; // Fail closed - deny if rule evaluation errors
        }
    }


    /**
     * Extracts the attribute value from subscriber based on attribute name
     * 
     * @throws PortalException
     */
    private static Object extractAttributeValue(String attributeName, Subscriber subscriber) throws PortalException
    {
        if (Validator.isNull(attributeName) || subscriber == null)
        {
            return null;
        }
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        // Location attributes
        if ("city".equalsIgnoreCase(attributeName))
        {
            return subscriberDetail.getCity();
        }
        else if ("state".equalsIgnoreCase(attributeName))
        {
            return subscriberDetail.getState();
        }
        else if ("country".equalsIgnoreCase(attributeName))
        {
            return subscriberDetail.getCountryName();
        }
        else if ("zipCode".equalsIgnoreCase(attributeName))
        {
            return subscriberDetail.getZip();
        }
        // Demographic attributes
        else if ("age".equalsIgnoreCase(attributeName))
        {
            return calculateAge(subscriberDetail.getDateOfBirth());
        }
        else if ("dateOfBirth".equalsIgnoreCase(attributeName))
        {
            return subscriberDetail.getDateOfBirth();
        }
        // Account status
        else if ("subscriberState".equalsIgnoreCase(attributeName))
        {
            return subscriber.getAccountStatus();
        }
        else if ("lockoutFlag".equalsIgnoreCase(attributeName))
        {
            return subscriber.getLockout();
        }
        // Custom fields (1-10)
        else if (attributeName.toLowerCase().startsWith("customfield"))
        {
            return extractCustomField(attributeName, subscriber);
        }
        else
        {
            _log.warn("Unknown attribute name: " + attributeName);
            return null;
        }
    }


    /**
     * Performs comparison based on operator and value types
     */
    private static boolean performComparison(Object attributeValue, String ruleValue, String valueType, String operator)
    {
        if (attributeValue == null)
        {
            return false;
        }
        if (Validator.isNull(valueType))
        {
            valueType = "STRING"; // Default to string
        }
        switch (valueType.toUpperCase())
        {
            case "STRING" :
                return compareStrings(String.valueOf(attributeValue), ruleValue, operator);
            case "INTEGER" :
                return compareIntegers(attributeValue, ruleValue, operator);
            case "DECIMAL" :
                return compareDecimals(attributeValue, ruleValue, operator);
            case "DATE" :
                return compareDates(attributeValue, ruleValue, operator);
            default :
                _log.warn("Unknown value type: " + valueType);
                return false;
        }
    }


    private static boolean compareStrings(String actualValue, String expectedValue, String operator)
    {
        if (actualValue == null)
            return false;
        switch (operator)
        {
            case "=" :
            case "EQUALS" :
                return actualValue.equalsIgnoreCase(expectedValue);
            case "!=" :
            case "NOT_EQUALS" :
                return !actualValue.equalsIgnoreCase(expectedValue);
            case "IN" :
                String[] values = expectedValue.split(",");
                for (String val : values)
                {
                    if (actualValue.equalsIgnoreCase(val.trim()))
                    {
                        return true;
                    }
                }
                return false;
            case "NOT_IN" :
                String[] notInValues = expectedValue.split(",");
                for (String val : notInValues)
                {
                    if (actualValue.equalsIgnoreCase(val.trim()))
                    {
                        return false;
                    }
                }
                return true;
            case "CONTAINS" :
                return actualValue.toLowerCase().contains(expectedValue.toLowerCase());
            case "STARTS_WITH" :
                return actualValue.toLowerCase().startsWith(expectedValue.toLowerCase());
            case "ENDS_WITH" :
                return actualValue.toLowerCase().endsWith(expectedValue.toLowerCase());
            default :
                return false;
        }
    }


    private static boolean compareIntegers(Object actualValue, String expectedValue, String operator)
    {
        try
        {
            long actual = getLongValue(actualValue);
            switch (operator)
            {
                case "=" :
                case "EQUALS" :
                    return actual == Long.parseLong(expectedValue);
                case "!=" :
                case "NOT_EQUALS" :
                    return actual != Long.parseLong(expectedValue);
                case ">" :
                case "GREATER_THAN" :
                    return actual > Long.parseLong(expectedValue);
                case "<" :
                case "LESS_THAN" :
                    return actual < Long.parseLong(expectedValue);
                case ">=" :
                case "GREATER_THAN_OR_EQUAL" :
                    return actual >= Long.parseLong(expectedValue);
                case "<=" :
                case "LESS_THAN_OR_EQUAL" :
                    return actual <= Long.parseLong(expectedValue);
                case "BETWEEN" :
                    String[] range = expectedValue.split(",");
                    long min = Long.parseLong(range[0].trim());
                    long max = Long.parseLong(range[1].trim());
                    return actual >= min && actual <= max;
                case "IN" :
                    String[] values = expectedValue.split(",");
                    for (String val : values)
                    {
                        if (actual == Long.parseLong(val.trim()))
                        {
                            return true;
                        }
                    }
                    return false;
                default :
                    return false;
            }
        }
        catch (NumberFormatException e)
        {
            _log.error("Error parsing integer value", e);
            return false;
        }
    }


    private static boolean compareDecimals(Object actualValue, String expectedValue, String operator)
    {
        try
        {
            BigDecimal actual = getBigDecimalValue(actualValue);
            switch (operator)
            {
                case "=" :
                case "EQUALS" :
                    return actual.compareTo(new BigDecimal(expectedValue)) == 0;
                case "!=" :
                case "NOT_EQUALS" :
                    return actual.compareTo(new BigDecimal(expectedValue)) != 0;
                case ">" :
                case "GREATER_THAN" :
                    return actual.compareTo(new BigDecimal(expectedValue)) > 0;
                case "<" :
                case "LESS_THAN" :
                    return actual.compareTo(new BigDecimal(expectedValue)) < 0;
                case ">=" :
                case "GREATER_THAN_OR_EQUAL" :
                    return actual.compareTo(new BigDecimal(expectedValue)) >= 0;
                case "<=" :
                case "LESS_THAN_OR_EQUAL" :
                    return actual.compareTo(new BigDecimal(expectedValue)) <= 0;
                case "BETWEEN" :
                    String[] range = expectedValue.split(",");
                    BigDecimal min = new BigDecimal(range[0].trim());
                    BigDecimal max = new BigDecimal(range[1].trim());
                    return actual.compareTo(min) >= 0 && actual.compareTo(max) <= 0;
                default :
                    return false;
            }
        }
        catch (NumberFormatException e)
        {
            _log.error("Error parsing decimal value", e);
            return false;
        }
    }


    private static boolean compareDates(Object actualValue, String expectedValue, String operator)
    {
        try
        {
            Date actual = getDateValue(actualValue);
            if (actual == null)
                return false;
            switch (operator)
            {
                case "AGE_GREATER_THAN" :
                    int minAge = Integer.parseInt(expectedValue);
                    int age = calculateAge(actual);
                    return age > minAge;
                case "AGE_LESS_THAN" :
                    int maxAge = Integer.parseInt(expectedValue);
                    int subscriberAge = calculateAge(actual);
                    return subscriberAge < maxAge;
                case "AGE_BETWEEN" :
                    String[] ageRange = expectedValue.split(",");
                    int minAgeRange = Integer.parseInt(ageRange[0].trim());
                    int maxAgeRange = Integer.parseInt(ageRange[1].trim());
                    int currentAge = calculateAge(actual);
                    return currentAge >= minAgeRange && currentAge <= maxAgeRange;
                default :
                    return false;
            }
        }
        catch (Exception e)
        {
            _log.error("Error comparing dates", e);
            return false;
        }
    }


    // Helper methods for type conversion
    private static long getLongValue(Object value)
    {
        if (value instanceof Long)
            return (Long) value;
        if (value instanceof Integer)
            return ((Integer) value).longValue();
        if (value instanceof String)
            return Long.parseLong((String) value);
        return 0L;
    }


    private static BigDecimal getBigDecimalValue(Object value)
    {
        if (value instanceof BigDecimal)
            return (BigDecimal) value;
        if (value instanceof Double)
            return BigDecimal.valueOf((Double) value);
        if (value instanceof String)
            return new BigDecimal((String) value);
        return BigDecimal.ZERO;
    }


    private static Date getDateValue(Object value)
    {
        if (value instanceof Date)
            return (Date) value;
        if (value instanceof String)
            return parseDate((String) value);
        return null;
    }


    private static Date parseDate(String dateStr)
    {
        // Support multiple date formats
        SimpleDateFormat[] formats = {new SimpleDateFormat("yyyy-MM-dd"), new SimpleDateFormat("dd/MM/yyyy"), new SimpleDateFormat("MM/dd/yyyy")};
        for (SimpleDateFormat format : formats)
        {
            try
            {
                return format.parse(dateStr);
            }
            catch (ParseException e)
            {
                // Try next format
            }
        }
        return null;
    }


    private static int calculateAge(Date dateOfBirth)
    {
        if (dateOfBirth == null)
            return 0;
        Calendar birthDate = Calendar.getInstance();
        birthDate.setTime(dateOfBirth);
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < birthDate.get(Calendar.DAY_OF_YEAR))
        {
            age--;
        }
        return age;
    }


    private static Object extractCustomField(String attributeName, Subscriber subscriber)
    {
        // Extract field number from "customField1", "customField2", etc.
        String fieldNum = attributeName.toLowerCase().replace("customfield", "");
        int fieldNumber = Integer.parseInt(fieldNum);
        switch (fieldNumber)
        {
            case 1 :
                return subscriber.getCustomField1();
            case 2 :
                return subscriber.getCustomField2();
            case 3 :
                return subscriber.getCustomField3();
            case 4 :
                return subscriber.getCustomField4();
            case 5 :
                return subscriber.getCustomField5();
            case 6 :
                return subscriber.getCustomField6();
            case 7 :
                return subscriber.getCustomField7();
            case 8 :
                return subscriber.getCustomField8();
            case 9 :
                return subscriber.getCustomField9();
            case 10 :
                return subscriber.getCustomField10();
            default :
                return null;
        }
    }
}
