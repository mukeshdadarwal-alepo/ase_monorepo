package com.alepo.se.utils;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;
import java.util.StringJoiner;
import java.util.concurrent.TimeUnit;


/**
 * The StringHelper class provides a collection of static utility methods for string
 * manipulation. These methods include converting CSV strings to properties, adding or
 * removing elements from CSV strings, replacing parts of a CSV string, and more. This
 * class is intended to simplify common string operations encountered in various
 * programming scenarios.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class StringHelper
{

    final protected static Log logger = LogFactoryUtil.getLog(StringHelper.class);
    final static String FRAMED_ROUTE = "Framed-Route";


    /**
     * Removes an element from a CSV string and returns the updated CSV. This method is
     * useful for managing lists represented as comma-separated strings, allowing for item
     * removal without affecting the rest of the list.
     *
     * @param csvString The original CSV string from which an element will be removed.
     * @param toRemove The element to be removed from the CSV string.
     * @return The CSV string with the specified element removed.
     *
     * @AIGeneratedComment.
     */
    public static String removeFromCSV(String csvString, String toRemove)
    {
        if (csvString == null || csvString.isEmpty())
        {
            return "";
        }
        if (toRemove == null || toRemove.isEmpty())
        {
            return csvString;
        }
        Set<String> csvSet = new HashSet<>();
        String[] csvArray = csvString.split(",");
        for (String item : csvArray)
        {
            csvSet.add(item);
        }
        String[] toRemoveArray = toRemove.split(",");
        for (String item : toRemoveArray)
        {
            if (csvSet.contains(item))
            {
                csvSet.remove(item);
            }
        }
        StringJoiner joiner = new StringJoiner(",");
        for (String element : csvSet)
        {
            joiner.add(element);
        }
        return joiner.toString();
    }


    /**
     * Evaluates a string to determine if it meets a certain condition. The specifics of
     * the condition are not detailed, as they depend on the business logic implemented
     * within the method.
     *
     * @param toManipulate The string to be evaluated against the condition.
     * @return A boolean indicating whether the string meets the condition.
     *
     * @AIGeneratedComment.
     */
    public static boolean checkCondition(String toManipulate)
    {
        if (toManipulate.startsWith(StringPool.SLASH))
        {
            return false;
        }
        else
        {
            String arr[] = toManipulate.split(StringPool.SLASH);
            if (arr[0].equalsIgnoreCase(StringPool.NULL))
            {
                return false;
            }
            else
            {
                if (arr[1].startsWith(StringPool.SPACE))
                {
                    return false;
                }
                else
                {
                    if (arr[1].split(StringPool.SPACE)[0].equalsIgnoreCase(StringPool.NULL))
                    {
                        return false;
                    }
                    else
                    {
                        if (arr[1].trim().split(StringPool.SPACE).length <= 1)
                        {
                            return false;
                        }
                        else if (arr[1].split(StringPool.SPACE)[1].equalsIgnoreCase(StringPool.NULL))
                        {
                            return false;
                        }
                        else
                            return true;
                    }
                }
            }
        }
    }


    /**
     * Adds a new element to a CSV string and returns the updated CSV. This method ensures
     * that the new element is added in a manner consistent with CSV formatting.
     *
     * @param csvString The original CSV string to which the new element will be added.
     * @param toManipulate The new element to be added to the CSV string.
     * @return The CSV string with the new element added.
     *
     * @AIGeneratedComment.
     */
    public static String addToCSV(String csvString, String toManipulate)
    {
        try
        {
            StringBuilder stringCSV = new StringBuilder();
            String[] array = toManipulate.split(StringPool.COMMA);
            Map<String, String> manipulateMap = new LinkedHashMap<String, String>();
            for (int i = 0; i < array.length; i++)
            {
                String[] manArr = array[i].split(StringPool.EQUAL);
                if (manArr[0].equalsIgnoreCase(FRAMED_ROUTE) && checkCondition(manArr[1]))
                {
                    manipulateMap.put(manArr[0], manArr[1]);
                }
                else if (manArr[0].equalsIgnoreCase(FRAMED_ROUTE))
                {
                    manipulateMap.put(manArr[0], StringPool.BLANK);
                }
                else if (!manArr[0].equalsIgnoreCase(FRAMED_ROUTE))
                {
                    manipulateMap.put(manArr[0], manArr[1]);
                }
            }
            logger.debug("manipulateMap====" + manipulateMap);
            String[] array1 = csvString.split(StringPool.COMMA);
            Map<String, String> csvMap = new LinkedHashMap<String, String>();
            for (int i = 0; i < array1.length; i++)
            {
                String[] manArr = array1[i].split(StringPool.EQUAL);
                csvMap.put(manArr[0], manArr[1]);
            }
            logger.debug("csvMap====" + csvMap);
            for (Entry<String, String> entrySet : manipulateMap.entrySet())
            {
                String str = entrySet.getKey();
                if (manipulateMap.get(str).equals(StringPool.BLANK) && str.equalsIgnoreCase(FRAMED_ROUTE))
                {
                    logger.debug("removingFramed-Route====");
                    csvMap.remove(str);
                }
                else
                {
                    logger.debug("stringCSV.toString()1" + stringCSV.toString());
                    csvMap.put(str, manipulateMap.get(str));
                }
            }
            for (Entry<String, String> entrySet : manipulateMap.entrySet())
            {
                if (stringCSV.length() > 0)
                {
                    stringCSV.append(StringPool.COMMA);
                    stringCSV.append(entrySet.getKey());
                    stringCSV.append(StringPool.EQUAL);
                    stringCSV.append(entrySet.getValue());
                }
                else
                {
                    stringCSV.append(entrySet.getKey());
                    stringCSV.append(StringPool.EQUAL);
                    stringCSV.append(entrySet.getValue());
                }
            }
            logger.debug("stringCSV.toString();" + stringCSV.toString());
            return stringCSV.toString();
        }
        catch (Exception e)
        {
            logger.error("Error occurred: " + e.getMessage());
        }
        return null;
    }


    /**
     * Provides a human-readable breakdown of a duration from milliseconds into hours,
     * minutes, seconds, and milliseconds. This method is useful for logging, debugging,
     * or displaying elapsed time in a format that is easy to understand.
     *
     * @param millis The duration in milliseconds to be broken down.
     * @return A string representing the duration broken down into larger time units.
     *
     * @AIGeneratedComment.
     */
    public static String getDurationBreakdown(long millis)
    {
        long _millis = millis;
        if (millis < 0)
        {
            throw new IllegalArgumentException("Duration must be greater than zero!");
        }
        long days = TimeUnit.MILLISECONDS.toDays(_millis);
        _millis = millis - TimeUnit.DAYS.toMillis(days);
        long hours = TimeUnit.MILLISECONDS.toHours(_millis);
        _millis -= TimeUnit.HOURS.toMillis(hours);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(_millis);
        _millis -= TimeUnit.MINUTES.toMillis(minutes);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(_millis);
        StringBuilder sb = new StringBuilder();
        if (days > 0)
        {
            sb.append(days);
            sb.append(pluralize("Day", days));
        }
        if (hours > 0)
        {
            sb.append(hours);
            sb.append(pluralize("Hour", hours));
        }
        if (minutes > 0)
        {
            sb.append(minutes);
            sb.append(pluralize("Minute", minutes));
        }
        if (seconds > 0)
        {
            sb.append(seconds);
            sb.append(pluralize("Second", seconds));
        }
        return sb.toString();
    }


    /**
     * Returns the plural form of a given string based on the size. If the size is greater
     * than 1, an 's' is appended to the string to indicate plurality.
     *
     * @param string The string to potentially pluralize.
     * @param size The count that determines if the string should be pluralized.
     * @return The pluralized string if size is greater than 1, otherwise the original
     *         string.
     *
     * @AIGeneratedComment.
     */
    private static String pluralize(String string, long size)
    {
        if (size > 1)
        {
            return StringPool.SPACE + string + "s ";
        }
        return StringPool.SPACE + string + StringPool.SPACE;
    }


    /**
     * Replaces a substring within a CSV string with another substring and returns the
     * modified CSV string. This method is typically used when updating a list of
     * comma-separated values without altering the rest of the CSV content.
     *
     * @param csvString The original CSV string.
     * @param csvToReplace The substring within the CSV that needs to be replaced.
     * @return The updated CSV string after the replacement.
     * @throws IOException If an I/O error occurs during the replacement process.
     *
     * @AIGeneratedComment.
     */
    public static String replaceInCSV(String csvString, String csvToReplace) throws IOException
    {
        logger.debug("csvString:" + csvString);
        logger.debug("csvToReplace:" + csvToReplace);
        Properties csvStringProp = commaDelimitedListToProperties(csvString);
        Properties csvToReplaceProp = commaDelimitedListToProperties(csvToReplace);
        for (Object key : csvToReplaceProp.keySet())
        {
            String value = csvStringProp.getProperty((String) key);
            csvStringProp.setProperty((String) key, csvToReplaceProp.getProperty((String) key));
        }
        List<String> csvList = new ArrayList<String>();
        for (Object key : csvStringProp.keySet())
        {
            String val = csvStringProp.getProperty((String) key);
            if (org.apache.commons.lang.StringUtils.isNotEmpty(val))
            {
                csvList.add(key + StringPool.EQUAL + csvStringProp.getProperty((String) key));
            }
            else
            {
                csvList.add((String) key);
            }
        }
        return org.apache.commons.lang.StringUtils.join(csvList.iterator(), StringPool.COMMA);
    }


    /**
     * Converts a comma-delimited String to a Properties object where each key-value pair
     * is separated by a comma. This method is useful for parsing configuration settings
     * from a CSV formatted string.
     *
     * @param csvString The comma-delimited String to be converted into Properties.
     * @return A Properties object containing the key-value pairs extracted from the
     *         csvString.
     * @throws IOException If an I/O error occurs during the parsing of the csvString.
     *
     * @AIGeneratedComment.
     */
    public static Properties commaDelimitedListToProperties(String csvString) throws IOException
    {
        Properties properties = new Properties();
        try
        {
            String propertiesFormat = csvString.replaceAll(StringPool.COMMA, "\n");
            properties.load(new StringReader(propertiesFormat));
            logger.debug(properties);
        }
        catch (Exception e)
        {
            logger.error("Error occurred: " + e.getMessage());
        }
        return properties;
    }
}
