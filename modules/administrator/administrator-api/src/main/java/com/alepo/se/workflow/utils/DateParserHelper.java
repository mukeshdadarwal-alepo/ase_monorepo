package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;
import java.util.TreeMap;


public class DateParserHelper
{

    private static TreeMap<String, String> miscMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", StringPoolExt.BLANK, "Misc");
    public static String GLOBAL_DATE_FORMAT = GetterUtil.getString(miscMap.get("admin.date.format")).trim();
    public static String GLOBAL_TIME_FORMAT = GetterUtil.getString(miscMap.get("admin.time.format")).trim();
    public static final String API_DATE_FORMAT = GetterUtil.getString(miscMap.get("api.date.format"), GLOBAL_DATE_FORMAT);
    public static final String API_TIME_FORMAT = GetterUtil.getString(miscMap.get("api.time.format"), GLOBAL_TIME_FORMAT);
    //
    private static final SimpleDateFormat GLOBAL_DATE_TIME_FORMAT = new SimpleDateFormat(
            GLOBAL_DATE_FORMAT + StringPoolExt.SPACE + GLOBAL_TIME_FORMAT, Locale.ENGLISH);
    private static final SimpleDateFormat API_DATE_TIME_FORMAT = new SimpleDateFormat(API_DATE_FORMAT + StringPoolExt.SPACE + API_TIME_FORMAT,
            Locale.ENGLISH);
    private static final SimpleDateFormat GLOBAL_DATE_ONLY_FORMAT = new SimpleDateFormat(GLOBAL_DATE_FORMAT, Locale.ENGLISH);
    private static final SimpleDateFormat API_DATE_ONLY_FORMAT = new SimpleDateFormat(
            API_DATE_FORMAT.replace(StringPoolExt.COMMA, StringPoolExt.BLANK), Locale.ENGLISH);


    public static Date parseDate(String actualValue, String columnCondition) throws AlepoCustomException
    {
        Date dateValue;
        // Remove any leading or trailing whitespace
        actualValue = actualValue.trim();
        // Try parsing with GLOBAL format first, then API format
        try
        {
            if (actualValue.contains(":"))
            {
                dateValue = parseWithFormat(actualValue, GLOBAL_DATE_TIME_FORMAT);
            }
            else
            {
                dateValue = parseWithFormat(actualValue, GLOBAL_DATE_ONLY_FORMAT);
                dateValue = adjustTimeBasedOnCondition(dateValue, columnCondition);
            }
        }
        catch (ParseException e)
        {
            try
            {
                if (actualValue.contains(":"))
                {
                    dateValue = parseWithFormat(actualValue, API_DATE_TIME_FORMAT);
                }
                else
                {
                    dateValue = parseWithFormat(actualValue, API_DATE_ONLY_FORMAT);
                    dateValue = adjustTimeBasedOnCondition(dateValue, columnCondition);
                }
            }
            catch (ParseException e2)
            {
                throw new AlepoCustomException("invalidDateFormat", AdminErrorCodes.KEY_INVALID_DATE_FORMAT);
            }
        }
        return dateValue;
    }


    private static Date parseWithFormat(String value, SimpleDateFormat format) throws ParseException
    {
        synchronized (format)
        {
            return format.parse(value);
        }
    }


    private static Date adjustTimeBasedOnCondition(Date date, String columnCondition)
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


    // New methods to handle start and end times for date ranges
    public static String getDateWithStartTime(String dateString) throws AlepoCustomException
    {
        Date date = parseDate(dateString, StringPoolExt.GE);
        return formatDateWithTime(date, "00:00:00");
    }


    public static String getDateWithEndTime(String dateString) throws AlepoCustomException
    {
        Date date = parseDate(dateString, StringPoolExt.LE);
        return formatDateWithTime(date, "23:59:59");
    }


    private static String formatDateWithTime(Date date, String time)
    {
        SimpleDateFormat sdf = new SimpleDateFormat(GLOBAL_DATE_FORMAT + " HH:mm:ss");
        return sdf.format(date).substring(0, sdf.format(date).length() - 8) + time;
    }
}