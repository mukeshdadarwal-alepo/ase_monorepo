package com.alepo.se.administrator.utils;

import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.apache.commons.lang.StringUtils;


/**
 * Utility class for converting dates between system and user-preferred timezones.
 * Provides methods to format dates for display in user timezone and convert user timezone
 * dates to system timezone for storage or search.
 *
 * @author mukesh.dadarwal
 */
public class TimeZoneHelper
{

    private static final Log logger = LogFactoryUtil.getLog(TimeZoneHelper.class);


    /**
     * Converts a date string from system timezone (UTC) to the user's preferred timezone
     * using the default system date format.
     *
     * @param dateStr the date string in system timezone (UTC)
     * @return the formatted date string in user's timezone, or original string if
     *         conversion fails
     */
    public static String convertDateToTenantPreferredTimeZone(String dateStr)
    {
        String format = AjaxHelper.getConfigDateFormat();
        return convertDateToTenantPreferredTimeZone(dateStr, format);
    }


    /**
     * Converts a date string from system timezone (UTC) to the user's preferred timezone
     * using the specified format.
     *
     * @param dateStr the date string in system timezone (UTC)
     * @param format the desired date format pattern (e.g., "yyyy-MM-dd HH:mm:ss")
     * @return the formatted date string in user's timezone, or original string if
     *         conversion fails
     */
    public static String convertDateToTenantPreferredTimeZone(String dateStr, String format)
    {
        TimeZone userTZ = getUserTimeZone();
        return convertDateToTenantPreferredTimeZone(dateStr, userTZ, format);
    }


    /**
     * Converts a date string from system timezone (UTC) to the specified timezone.
     *
     * @param dateStr the date string in system timezone (UTC)
     * @param tenantTZ the target timezone for conversion
     * @param format the desired date format pattern (e.g., "yyyy-MM-dd HH:mm:ss")
     * @return the formatted date string in the specified timezone, or original string if
     *         conversion fails
     */
    public static String convertDateToTenantPreferredTimeZone(String dateStr, TimeZone tenantTZ, String format)
    {
        if (tenantTZ == null)
        {
            logger.info("Timezone conversion skipped - no user timezone available for date: " + dateStr);
            return dateStr;
        }
        try
        {
            Date date = AjaxHelper.convertStringToDate(dateStr);
            logger.debug("Successfully parsed date: " + dateStr);
            if (date != null)
            {
                SimpleDateFormat displayFormat = new SimpleDateFormat(format);
                displayFormat.setTimeZone(tenantTZ);
                String convertedDate = displayFormat.format(date);
                logger.info("Converted date from system to user timezone: " + dateStr + " -> " + convertedDate + " (tenant TZ: " + tenantTZ.getID()
                        + ")");
                return convertedDate;
            }
        }
        catch (Exception e)
        {
            logger.info("Could not parse date: " + dateStr);
            return dateStr;
        }
        return dateStr;
    }


    /**
     * Converts a Date object to a formatted string in the user's preferred timezone using
     * the default system date format.
     *
     * @param date the Date object to convert
     * @return formatted date string in user's timezone, or empty string if date is null
     */
    public static String convertDateToTenantPreferredTimeZone(Date date)
    {
        String format = AjaxHelper.getConfigDateFormat();
        return convertDateToTenantPreferredTimeZone(date, format);
    }


    /**
     * Converts a Date object to a formatted string in the user's preferred timezone using
     * the default system date format.
     *
     * @param date the Date object to convert
     * @param tenantTimeZone the tenantTimeZone of the Tenant
     * @return formatted date string in user's timezone, or empty string if date is null
     */
    public static String convertDateToTenantPreferredTimeZone(Date date, TimeZone tenantTimeZone)
    {
        String format = AjaxHelper.getConfigDateFormat();
        return convertDateToTenantPreferredTimeZone(date, tenantTimeZone, format);
    }


    /**
     * Converts a Date object to a formatted string in the user's preferred timezone using
     * the default system date format.
     *
     * @param date the Date object to convert
     * @param format the desired date format pattern, or system default
     * @return formatted date string in user's timezone, or empty string if date is null
     */
    public static String convertDateToTenantPreferredTimeZone(Date date, String format)
    {
        TimeZone userTZ = getUserTimeZone();
        return convertDateToTenantPreferredTimeZone(date, userTZ, format);
    }


    /**
     * Converts a Date object to a formatted string in the user's preferred timezone.
     *
     * @param date the Date object to convert
     * @param format the desired date format pattern, or system default
     * @return formatted date string in user's timezone, or empty string if date is null
     */
    public static String convertDateToTenantPreferredTimeZone(Date date, TimeZone tenantTimeZone, String format)
    {
        if (date == null)
        {
            return StringPoolExt.BLANK;
        }
        SimpleDateFormat displayFormat = new SimpleDateFormat(format);
        if (tenantTimeZone != null)
        {
            displayFormat.setTimeZone(tenantTimeZone);
        }
        String formattedDate = displayFormat.format(date);
        logger.info("Formatted date: " + formattedDate + " (TZ: " + (tenantTimeZone != null ? tenantTimeZone.getID() : "system") + ")");
        return formattedDate;
    }


    /**
     * Converts a date string from user timezone to system timezone (UTC) for storage or
     * search.
     *
     * @param dateStr the date string in user timezone
     * @return the date string in system timezone, or original if conversion fails
     */
    public static String convertToSystemTimeZone(String dateStr)
    {
        TimeZone userTZ = getUserTimeZone();
        return convertToSystemTimeZone(dateStr, userTZ);
    }


    /**
     * Converts a date string from user timezone to system timezone (UTC) for storage or
     * search.
     *
     * @param dateStr the date string in user timezone
     * @param tenantTimeZone the TimeZone of the Tenant
     * @return the date string in system timezone, or original if conversion fails
     */
    public static String convertToSystemTimeZone(String dateStr, TimeZone tenantTimeZone)
    {
        if (StringUtils.isEmpty(dateStr))
        {
            return dateStr;
        }
        if (tenantTimeZone == null)
        {
            logger.info("Timezone conversion skipped - no user timezone available for date: " + dateStr);
            return dateStr;
        }
        try
        {
            SimpleDateFormat userSdf = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            userSdf.setTimeZone(tenantTimeZone);
            Date date = userSdf.parse(dateStr);
            SimpleDateFormat systemSdf = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            systemSdf.setTimeZone(TimeZone.getDefault());
            String convertedDate = systemSdf.format(date);
            logger.info("Converted date from user to system timezone: " + dateStr + " -> " + convertedDate + " (Tenant TZ: " + tenantTimeZone.getID()
                    + " -> System TZ: " + TimeZone.getDefault().getID() + ")");
            return convertedDate;
        }
        catch (Exception e)
        {
            logger.debug("Could not convert to system timezone: " + dateStr, e);
            logger.info("Timezone conversion failed, returning original date: " + dateStr);
            return dateStr;
        }
    }


    /**
     * Retrieves the current user's timezone from service context or user object.
     *
     * @return the user's timezone, or null if not available or same as system timezone
     */
    private static TimeZone getUserTimeZone()
    {
        TimeZone userTZ = null;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        if (serviceContext != null)
        {
            userTZ = serviceContext.getTimeZone();
        }
        else
        {
            User user = UserObjectThreadLocal.getObject().getUser();
            if (user != null)
            {
                userTZ = user.getTimeZone();
            }
        }
        if (userTZ == null || userTZ.equals(TimeZone.getDefault()))
        {
            return null;
        }
        return userTZ;
    }
}