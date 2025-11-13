package com.alepo.se.crm.subscriber.activity.processor.businessrule;

import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


/**
 * Core rule evaluation engine that evaluates business rules against subscriber data from DelegateContext.
 *
 * This engine is decoupled from the Subscriber entity and works with form data in the context,
 * making it suitable for both new subscriber creation (addSubscriber) and existing subscriber updates.
 *
 * Form data keys match the column names from Subscriber and SubscriberDetail entities in service.xml.
 *
 * Supported operators:
 * - Comparison: =, !=, >, <, >=, <=
 * - Set operations: IN, NOT_IN, BETWEEN
 * - String operations: CONTAINS, STARTS_WITH, ENDS_WITH
 * - Date functions: AGE_GREATER_THAN, AGE_LESS_THAN, AGE_BETWEEN
 */
public class RuleEngine
{

    private static final Log _log = LogFactoryUtil.getLog(RuleEngine.class);


    /**
     * Evaluates a single business rule against subscriber data from DelegateContext.
     *
     * @param rule The business rule to evaluate
     * @param ctx The delegate context containing subscriber form data
     * @return true if the rule passes, false otherwise
     */
    public static boolean evaluateRule(BusinessRule rule, DelegateContext ctx)
    {
        try
        {
            // Extract attribute value from context
            Object attributeValue = extractAttributeValue(rule.getAttributeName(), ctx);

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
     * Extracts the attribute value from DelegateContext based on attribute name.
     * Column names match those defined in Subscriber and SubscriberDetail entities.
     *
     * @param attributeName The name of the attribute to extract (matches column name from service.xml)
     * @param ctx The delegate context containing form data
     * @return The attribute value, or null if not found
     */
    private static Object extractAttributeValue(String attributeName, DelegateContext ctx)
    {
        if (Validator.isNull(attributeName) || ctx == null)
        {
            return null;
        }

        // Direct lookup from context using column name
        Object value = ctx.getValue(attributeName);

        // Handle special cases for age calculation
        if ("age".equalsIgnoreCase(attributeName))
        {
            // Age is calculated from dateOfBirth
            Object dob = ctx.getValue("dateOfBirth");
            if (dob != null)
            {
                Date dateOfBirth = null;
                if (dob instanceof Date)
                {
                    dateOfBirth = (Date) dob;
                }
                else if (dob instanceof String)
                {
                    try
                    {
                        dateOfBirth = new SimpleDateFormat("yyyy-MM-dd").parse((String) dob);
                    }
                    catch (ParseException e)
                    {
                        _log.warn("Unable to parse dateOfBirth: " + dob);
                    }
                }
                if (dateOfBirth != null)
                {
                    return calculateAge(dateOfBirth);
                }
            }
        }

        // Handle boolean conversion for lockout field
        if ("lockout".equalsIgnoreCase(attributeName) || "lockoutFlag".equalsIgnoreCase(attributeName))
        {
            value = ctx.getValue("lockout");
            if (value != null)
            {
                return GetterUtil.getBoolean(value);
            }
        }

        // Handle subscriber state / active status
        if ("subscriberState".equalsIgnoreCase(attributeName))
        {
            // Check userActive field
            Object userActive = ctx.getValue("userActive");
            if (userActive != null)
            {
                boolean isActive = GetterUtil.getBoolean(userActive);
                return isActive ? "ACTIVE" : "INACTIVE";
            }
        }

        return value;
    }


    /**
     * Performs comparison based on operator and value type
     */
    private static boolean performComparison(Object attributeValue, String ruleValue, String valueType, String operator)
    {
        if (attributeValue == null)
        {
            _log.debug("Attribute value is null, returning false");
            return false;
        }

        try
        {
            switch (valueType.toUpperCase())
            {
                case "STRING":
                    return compareStrings(String.valueOf(attributeValue), ruleValue, operator);
                case "INTEGER":
                    return compareIntegers(attributeValue, ruleValue, operator);
                case "DECIMAL":
                    return compareDecimals(attributeValue, ruleValue, operator);
                case "DATE":
                    return compareDates(attributeValue, ruleValue, operator);
                default:
                    _log.error("Unknown value type: " + valueType);
                    return false;
            }
        }
        catch (Exception e)
        {
            _log.error("Error performing comparison", e);
            return false;
        }
    }


    /**
     * String comparison operations
     */
    private static boolean compareStrings(String actualValue, String expectedValue, String operator)
    {
        if (actualValue == null)
        {
            return false;
        }

        switch (operator.toUpperCase())
        {
            case "=":
            case "EQUALS":
                return actualValue.equalsIgnoreCase(expectedValue);

            case "!=":
            case "NOT_EQUALS":
                return !actualValue.equalsIgnoreCase(expectedValue);

            case "IN":
                String[] values = expectedValue.split(",");
                for (String value : values)
                {
                    if (actualValue.equalsIgnoreCase(value.trim()))
                    {
                        return true;
                    }
                }
                return false;

            case "NOT_IN":
                String[] notInValues = expectedValue.split(",");
                for (String value : notInValues)
                {
                    if (actualValue.equalsIgnoreCase(value.trim()))
                    {
                        return false;
                    }
                }
                return true;

            case "CONTAINS":
                return actualValue.toLowerCase().contains(expectedValue.toLowerCase());

            case "STARTS_WITH":
                return actualValue.toLowerCase().startsWith(expectedValue.toLowerCase());

            case "ENDS_WITH":
                return actualValue.toLowerCase().endsWith(expectedValue.toLowerCase());

            default:
                _log.error("Unknown string operator: " + operator);
                return false;
        }
    }


    /**
     * Integer/Long comparison operations
     */
    private static boolean compareIntegers(Object actualValue, String expectedValue, String operator)
    {
        long actual;
        if (actualValue instanceof Number)
        {
            actual = ((Number) actualValue).longValue();
        }
        else
        {
            actual = GetterUtil.getLong(String.valueOf(actualValue));
        }

        switch (operator.toUpperCase())
        {
            case "=":
            case "EQUALS":
                return actual == Long.parseLong(expectedValue);

            case "!=":
            case "NOT_EQUALS":
                return actual != Long.parseLong(expectedValue);

            case ">":
            case "GREATER_THAN":
                return actual > Long.parseLong(expectedValue);

            case "<":
            case "LESS_THAN":
                return actual < Long.parseLong(expectedValue);

            case ">=":
            case "GREATER_THAN_OR_EQUAL":
                return actual >= Long.parseLong(expectedValue);

            case "<=":
            case "LESS_THAN_OR_EQUAL":
                return actual <= Long.parseLong(expectedValue);

            case "BETWEEN":
                String[] range = expectedValue.split(",");
                if (range.length == 2)
                {
                    long min = Long.parseLong(range[0].trim());
                    long max = Long.parseLong(range[1].trim());
                    return actual >= min && actual <= max;
                }
                return false;

            case "IN":
                String[] inValues = expectedValue.split(",");
                for (String value : inValues)
                {
                    if (actual == Long.parseLong(value.trim()))
                    {
                        return true;
                    }
                }
                return false;

            default:
                _log.error("Unknown integer operator: " + operator);
                return false;
        }
    }


    /**
     * Decimal/Double comparison operations
     */
    private static boolean compareDecimals(Object actualValue, String expectedValue, String operator)
    {
        BigDecimal actual;
        if (actualValue instanceof BigDecimal)
        {
            actual = (BigDecimal) actualValue;
        }
        else if (actualValue instanceof Number)
        {
            actual = BigDecimal.valueOf(((Number) actualValue).doubleValue());
        }
        else
        {
            actual = new BigDecimal(String.valueOf(actualValue));
        }

        BigDecimal expected = new BigDecimal(expectedValue);

        switch (operator.toUpperCase())
        {
            case "=":
            case "EQUALS":
                return actual.compareTo(expected) == 0;

            case "!=":
            case "NOT_EQUALS":
                return actual.compareTo(expected) != 0;

            case ">":
            case "GREATER_THAN":
                return actual.compareTo(expected) > 0;

            case "<":
            case "LESS_THAN":
                return actual.compareTo(expected) < 0;

            case ">=":
            case "GREATER_THAN_OR_EQUAL":
                return actual.compareTo(expected) >= 0;

            case "<=":
            case "LESS_THAN_OR_EQUAL":
                return actual.compareTo(expected) <= 0;

            case "BETWEEN":
                String[] range = expectedValue.split(",");
                if (range.length == 2)
                {
                    BigDecimal min = new BigDecimal(range[0].trim());
                    BigDecimal max = new BigDecimal(range[1].trim());
                    return actual.compareTo(min) >= 0 && actual.compareTo(max) <= 0;
                }
                return false;

            default:
                _log.error("Unknown decimal operator: " + operator);
                return false;
        }
    }


    /**
     * Date comparison operations (supports age-based comparisons)
     */
    private static boolean compareDates(Object actualValue, String expectedValue, String operator)
    {
        Date actualDate = null;

        if (actualValue instanceof Date)
        {
            actualDate = (Date) actualValue;
        }
        else if (actualValue instanceof Number)
        {
            // If it's an integer (age), convert to date
            int age = ((Number) actualValue).intValue();
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.YEAR, -age);
            actualDate = cal.getTime();
        }
        else if (actualValue instanceof String)
        {
            try
            {
                actualDate = new SimpleDateFormat("yyyy-MM-dd").parse((String) actualValue);
            }
            catch (ParseException e)
            {
                _log.warn("Unable to parse date: " + actualValue);
                return false;
            }
        }

        if (actualDate == null)
        {
            return false;
        }

        switch (operator.toUpperCase())
        {
            case "AGE_GREATER_THAN":
                int minAge = Integer.parseInt(expectedValue);
                int actualAge = calculateAge(actualDate);
                return actualAge > minAge;

            case "AGE_LESS_THAN":
                int maxAge = Integer.parseInt(expectedValue);
                actualAge = calculateAge(actualDate);
                return actualAge < maxAge;

            case "AGE_BETWEEN":
                String[] ageRange = expectedValue.split(",");
                if (ageRange.length == 2)
                {
                    int minAgeRange = Integer.parseInt(ageRange[0].trim());
                    int maxAgeRange = Integer.parseInt(ageRange[1].trim());
                    actualAge = calculateAge(actualDate);
                    return actualAge >= minAgeRange && actualAge <= maxAgeRange;
                }
                return false;

            case "=":
            case "EQUALS":
                try
                {
                    Date expected = new SimpleDateFormat("yyyy-MM-dd").parse(expectedValue);
                    return actualDate.compareTo(expected) == 0;
                }
                catch (ParseException e)
                {
                    return false;
                }

            case ">":
            case "AFTER":
                try
                {
                    Date expected = new SimpleDateFormat("yyyy-MM-dd").parse(expectedValue);
                    return actualDate.after(expected);
                }
                catch (ParseException e)
                {
                    return false;
                }

            case "<":
            case "BEFORE":
                try
                {
                    Date expected = new SimpleDateFormat("yyyy-MM-dd").parse(expectedValue);
                    return actualDate.before(expected);
                }
                catch (ParseException e)
                {
                    return false;
                }

            default:
                _log.error("Unknown date operator: " + operator);
                return false;
        }
    }


    /**
     * Calculates age from date of birth
     */
    private static int calculateAge(Date dateOfBirth)
    {
        if (dateOfBirth == null)
        {
            return 0;
        }

        Calendar birthCal = Calendar.getInstance();
        birthCal.setTime(dateOfBirth);

        Calendar today = Calendar.getInstance();

        int age = today.get(Calendar.YEAR) - birthCal.get(Calendar.YEAR);

        // Adjust if birthday hasn't occurred this year
        if (today.get(Calendar.DAY_OF_YEAR) < birthCal.get(Calendar.DAY_OF_YEAR))
        {
            age--;
        }

        return age;
    }
}
