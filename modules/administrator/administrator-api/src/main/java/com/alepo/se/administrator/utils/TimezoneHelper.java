package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang.StringUtils;


/**
 * Simple helper class for timezone date conversion.
 * 
 * 
 * @author mukesh.dadarwal
 *
 */
public class TimezoneHelper
{

    private static final Log logger = LogFactoryUtil.getLog(TimezoneHelper.class);


    /**
     * Convert date from system timezone to user timezone for display.
     * 
     * @param dateStr Date string in system timezone
     * @return Date string in user timezone, or original if conversion not needed
     */
    public static String convertToUserTimezone(String dateStr)
    {
        TimeZone userTZ = getUserTimezone();
        if (userTZ == null)
        {
            logger.info("Timezone conversion skipped - no user timezone available for date: " + dateStr);
            return dateStr;
        }
        Date date = null;
        try
        {
            date = AjaxHelper.convertStringToDate(dateStr);
            logger.debug("Successfully parsed date: " + dateStr);
        }
        catch (Exception e)
        {
            logger.info("Could not parse date: " + dateStr);
            return dateStr;
        }
        if (date != null)
        {
            SimpleDateFormat displayFormat = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            displayFormat.setTimeZone(userTZ);
            String convertedDate = displayFormat.format(date);
            logger.info("Converted date from system to user timezone: " + dateStr + " -> " + convertedDate + " (User TZ: " + userTZ.getID() + ")");
            return convertedDate;
        }
        return dateStr;
    }


    /**
     * Convert date from user timezone to system timezone for search.
     * 
     * @param dateStr Date string in user timezone
     * @return Date string in system timezone, or original if conversion not needed
     */
    public static String convertToSystemTimezone(String dateStr)
    {
        if (StringUtils.isEmpty(dateStr))
        {
            return dateStr;
        }
        TimeZone userTZ = getUserTimezone();
        if (userTZ == null)
        {
            logger.info("Timezone conversion skipped - no user timezone available for date: " + dateStr);
            return dateStr;
        }
        try
        {
            SimpleDateFormat userSdf = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            userSdf.setTimeZone(userTZ);
            Date date = userSdf.parse(dateStr);
            SimpleDateFormat systemSdf = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            systemSdf.setTimeZone(TimeZone.getDefault());
            String convertedDate = systemSdf.format(date);
            logger.info("Converted date from user to system timezone: " + dateStr + " -> " + convertedDate + " (User TZ: " + userTZ.getID()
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
     * Get current user's timezone.
     */
    private static TimeZone getUserTimezone()
    {
        if (!isTimezoneConversionEnabled())
        {
            return null;
        }
        TimeZone userTz = null;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        if (serviceContext != null)
        {
            userTz = serviceContext.getTimeZone();
        }
        else
        {
            User user = UserObjectThreadLocal.getObject().getUser();
            if (user != null)
            {
                userTz = user.getTimeZone();
            }
        }
        if (userTz == null)
        {
            return null;
        }
        TimeZone systemTz = TimeZone.getDefault();
        return userTz.equals(systemTz) ? null : userTz;
    }


    /**
     * Check if timezone conversion is enabled.
     */
    private static boolean isTimezoneConversionEnabled()
    {
        try
        {
            Map<String, String> config = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Misc");
            String enabled = config.get("timezone.conversion.enabled");
            return "true".equalsIgnoreCase(enabled);
        }
        catch (Exception e)
        {
            return false;
        }
    }
}