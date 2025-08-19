package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.TimezoneHelper;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Map;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TreeMap;


/**
 * Utility class DateParserHelper provides methods for parsing date strings and adjusting
 * their time values based on specific conditions. It supports both GLOBAL and API format
 * configurations which are statically loaded from a configuration map at initialization.
 * The parseDate method is the primary public interface that attempts to parse given date
 * strings first using global formats, falling back to API formats if necessary, and then
 * adjusts the time component as per conditions defined.
 *
 * @author jitendra.jaware
 * 
 * 
 * @AIGeneratedComment.
 */
public class DateParserHelper
{

    private String globalDateFormat;
    private String globalTimeFormat;
    private String apiDateFormat;
    private String apiTimeFormat;
    private SimpleDateFormat globalDateTimeFormat;
    private SimpleDateFormat apiDateTimeFormat;
    private SimpleDateFormat globalDateOnlyFormat;
    private SimpleDateFormat apiDateOnlyFormat;


    private DateParserHelper()
    {
        initialize();
    }


    public static DateParserHelper getInstance()
    {
        return new DateParserHelper();
    }


    private void initialize()
    {
        Map<String, String> miscMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Misc");
        globalDateFormat = GetterUtil.getString(miscMap.get("admin.date.format")).trim();
        globalTimeFormat = GetterUtil.getString(miscMap.get("admin.time.format")).trim();
        apiDateFormat = GetterUtil.getString(miscMap.get("api.date.format"), globalDateFormat);
        apiTimeFormat = GetterUtil.getString(miscMap.get("api.time.format"), globalTimeFormat);
        globalDateTimeFormat = new SimpleDateFormat(globalDateFormat + StringPoolExt.SPACE + globalTimeFormat, Locale.ENGLISH);
        apiDateTimeFormat = new SimpleDateFormat(apiDateFormat + StringPoolExt.SPACE + apiTimeFormat, Locale.ENGLISH);
        globalDateOnlyFormat = new SimpleDateFormat(globalDateFormat.replace(StringPoolExt.COMMA, StringPoolExt.BLANK), Locale.ENGLISH);
        apiDateOnlyFormat = new SimpleDateFormat(apiDateFormat.replace(StringPoolExt.COMMA, StringPoolExt.BLANK), Locale.ENGLISH);
    }


    /**
     * Parses a date string according to pre-defined global or API date and time formats.
     * If the input contains time information (denoted by ":"), then date-time formats are
     * used; otherwise, date-only formats are employed. Additionally, the time part of the
     * parsed date may be adjusted based on the specified condition, with options to set
     * it to the start or end of the day represented by the date string.
     *
     * @param actualValue The string representation of the date (and possibly time) to be
     *            parsed.
     * @param columnCondition A condition keyword (e.g., 'GE', 'GT', 'LE', 'LT') which
     *            influences how the time component of the date is adjusted.
     * @return The parsed Date object with potential adjustments made to the time
     *         component.
     * @throws AlepoCustomException if the date string cannot be parsed in any of the
     *             known formats.
     * 
     * 
     * @AIGeneratedComment.
     */
    public Date parseDate(String actualValue, String columnCondition, String columnName) throws AlepoCustomException
    {
        Date dateValue;
        // Remove any leading or trailing whitespace
        actualValue = actualValue.trim();
        // Get user's timezone if available for timezone conversion
        TimeZone userTZ = TimezoneHelper.getCurrentUserTimezone();
        // Try parsing with GLOBAL format first, then API format
        try
        {
            if (actualValue.contains(":"))
            {
                // Set user timezone if available
                if (userTZ != null)
                {
                    globalDateTimeFormat.setTimeZone(userTZ);
                }
                dateValue = parseWithFormat(actualValue, globalDateTimeFormat);
                // Reset to default timezone
                if (userTZ != null)
                {
                    globalDateTimeFormat.setTimeZone(TimeZone.getDefault());
                }
            }
            else
            {
                // Set user timezone if available
                if (userTZ != null)
                {
                    globalDateOnlyFormat.setTimeZone(userTZ);
                }
                dateValue = parseWithFormat(actualValue, globalDateOnlyFormat);
                // Reset to default timezone
                if (userTZ != null)
                {
                    globalDateOnlyFormat.setTimeZone(TimeZone.getDefault());
                }
                dateValue = adjustTimeBasedOnCondition(dateValue, columnCondition);
            }
        }
        catch (ParseException e)
        {
            try
            {
                if (actualValue.contains(":"))
                {
                    // Set user timezone if available
                    if (userTZ != null)
                    {
                        apiDateTimeFormat.setTimeZone(userTZ);
                    }
                    dateValue = parseWithFormat(actualValue, apiDateTimeFormat);
                    // Reset to default timezone
                    if (userTZ != null)
                    {
                        apiDateTimeFormat.setTimeZone(TimeZone.getDefault());
                    }
                }
                else
                {
                    // Set user timezone if available
                    if (userTZ != null)
                    {
                        apiDateOnlyFormat.setTimeZone(userTZ);
                    }
                    dateValue = parseWithFormat(actualValue, apiDateOnlyFormat);
                    // Reset to default timezone
                    if (userTZ != null)
                    {
                        apiDateOnlyFormat.setTimeZone(TimeZone.getDefault());
                    }
                    dateValue = adjustTimeBasedOnCondition(dateValue, columnCondition);
                }
            }
            catch (ParseException e2)
            {
                throw new AlepoCustomException("invalidDateFormat", AdminErrorCodes.KEY_INVALID_DATE_FORMAT, columnName);
            }
        }
        return dateValue;
    }


    /**
     * Formats a given Date object into a date string using the globalDateOnlyFormat. If
     * formatting with globalDateOnlyFormat fails, it falls back to apiDateOnlyFormat.
     *
     * @param date The Date object to format.
     * @return A formatted date string.
     */
    public String getFormattedDateOnly(Date date)
    {
        if (date == null)
        {
            return "";
        }
        String formattedDate;
        try
        {
            formattedDate = globalDateOnlyFormat.format(date);
        }
        catch (Exception e)
        {
            formattedDate = apiDateOnlyFormat.format(date);
        }
        return formattedDate;
    }


    /**
     * Formats a given Date object into a date string using the globalDateTimeFormat. If
     * formatting with globalDateTimeFormat fails, it falls back to apiDateTimeFormat.
     *
     * @param date The Date object to format.
     * @return A formatted date string.
     */
    public String getFormattedDateTime(Date date)
    {
        if (date == null)
        {
            return "";
        }
        try
        {
            return globalDateTimeFormat.format(date);
        }
        catch (Exception e)
        {
            return apiDateTimeFormat.format(date);
        }
    }


    /**
     * Attempts to parse a date string using the provided SimpleDateFormat. This method is
     * synchronized on the format object to prevent concurrent modifications that could
     * lead to inconsistent parsing behavior in a multi-threaded environment.
     *
     * @param value The string representation of the date to be parsed.
     * @param format The SimpleDateFormat instance to use for parsing the date string.
     * @return Parsed Date object if successful.
     * @throws ParseException if the date string cannot be parsed using the provided
     *             format.
     * 
     * 
     * @AIGeneratedComment.
     */
    private Date parseWithFormat(String value, SimpleDateFormat format) throws ParseException
    {
        synchronized (format)
        {
            return format.parse(value);
        }
    }


    /**
     * Adjusts the time component of a given Date object based on a specified condition.
     * If conditions such as 'GE' or 'GT' are provided, the time is set to the start of
     * the day (00:00:00), while 'LE' or 'LT' will result in the time being set to the end
     * of the day (23:59:59.999).
     *
     * @param date The Date object to adjust the time component of.
     * @param columnCondition The condition that dictates how the time is adjusted.
     * @return The Date object with its time component modified according to the given
     *         condition.
     * 
     * 
     * @AIGeneratedComment.
     */
    private Date adjustTimeBasedOnCondition(Date date, String columnCondition)
    {
        long time = date.getTime();
        if (columnCondition.equalsIgnoreCase(StringPoolExt.GE) || columnCondition.equalsIgnoreCase(StringPoolExt.GT))
        {
            // Set time to start of day (00:00:00)
            time = time - (time % 86400000);
        }
        else if (columnCondition.equalsIgnoreCase(StringPoolExt.LE) || columnCondition.equalsIgnoreCase(StringPoolExt.LT))
        {
            // Set time to end of day (23:59:59.999)
            time = time - (time % 86400000) + 86399999;
        }
        ZonedDateTime zonedDateTime = ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.of("UTC"));
        return Date.from(zonedDateTime.toInstant());
    }


    /**
     * Generates a date-time string representing the start of the day for a given date
     * string. The date is first parsed, then the time is set to "00:00:00" to denote the
     * beginning of the day.
     *
     * @param dateString The string representation of the date for which to generate the
     *            start time string.
     * @return A date-time string for the start of the day based on the input date string.
     * @throws AlepoCustomException if the input date string cannot be parsed.
     * 
     * 
     * @AIGeneratedComment.
     */
    public String getDateWithStartTime(String dateString) throws AlepoCustomException
    {
        Date date = parseDate(dateString, StringPoolExt.GE, StringPoolExt.BLANK);
        return formatDateWithTime(date, "00:00:00");
    }


    /**
     * Generates a date-time string representing the end of the day for a given date
     * string. The date is first parsed, then the time is adjusted to "23:59:59" to denote
     * the end of the day.
     *
     * @param dateString The string representation of the date for which to generate the
     *            end time string.
     * @return A date-time string for the end of the day based on the input date string.
     * @throws AlepoCustomException if the input date string cannot be parsed.
     * 
     * 
     * @AIGeneratedComment.
     */
    public String getDateWithEndTime(String dateString) throws AlepoCustomException
    {
        Date date = parseDate(dateString, StringPoolExt.LE, StringPoolExt.BLANK);
        return formatDateWithTime(date, "23:59:59");
    }


    /**
     * Formats a given Date object into a date-time string using the GLOBAL_DATE_FORMAT
     * and replaces the time component with the specified time string.
     *
     * @param date The Date object to format.
     * @param time The specific time string to append to the formatted date string.
     * @return A date-time string with the specified time appended.
     * 
     * 
     * @AIGeneratedComment.
     */
    private String formatDateWithTime(Date date, String time)
    {
        SimpleDateFormat sdf = new SimpleDateFormat(globalDateFormat + " HH:mm:ss");
        return sdf.format(date).substring(0, sdf.format(date).length() - 8) + time;
    }
    /**
     * Formats a given Date object into a date-time string using the specified timezone.
     * This method is used when timezone conversion is active.
     *
     * @param date The Date object to format
     * @param time The specific time string to append
     * @param timezone The timezone to use for formatting
     * @return A date-time string with the specified time appended
     */
}