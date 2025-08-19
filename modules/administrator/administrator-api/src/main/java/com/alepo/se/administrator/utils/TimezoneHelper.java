package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import org.apache.commons.lang.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;


/**
 * Simple helper class for timezone date conversion.
 * 
 * @author ASE Development Team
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
        Date date = null;
        try
        {
            SimpleDateFormat mysqlFormat = new SimpleDateFormat("MMMM dd, yyyy HH:mm:ss", Locale.ENGLISH);
            mysqlFormat.setTimeZone(TimeZone.getDefault());
            date = mysqlFormat.parse(dateStr);
            logger.debug("Successfully parsed date with MySQL format: " + dateStr);
        }
        catch (Exception e)
        {
            try
            {
                date = AjaxHelper.convertStringToDate(dateStr);
                logger.debug("Successfully parsed date with AjaxHelper: " + dateStr);
            }
            catch (Exception e2)
            {
                logger.info("Could not parse date: " + dateStr);
                return dateStr;
            }
        }
        if (date != null)
        {
            SimpleDateFormat displayFormat = new SimpleDateFormat(AjaxHelper.getConfigDateFormat(), Locale.ENGLISH);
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
            // Parse in user timezone
            SimpleDateFormat userSdf = new SimpleDateFormat(AjaxHelper.getConfigDateFormat(), Locale.ENGLISH);
            userSdf.setTimeZone(userTZ);
            Date date = userSdf.parse(dateStr);
            // Format in system timezone
            SimpleDateFormat systemSdf = new SimpleDateFormat(AjaxHelper.getConfigDateFormat(), Locale.ENGLISH);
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
        // Check if timezone conversion is enabled
        if (!isTimezoneConversionEnabled())
        {
            return null;
        }
        // Get user ID
        long userId = getCurrentUserId();
        if (userId <= 0)
        {
            return null;
        }
        // Get user timezone
        return getUserTimezoneById(userId);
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


    /**
     * Get current user ID.
     */
    private static long getCurrentUserId()
    {
        try
        {
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            if (serviceContext != null)
            {
                return serviceContext.getUserId();
            }
            User user = UserObjectThreadLocal.getObject().getUser();
            if (user != null)
            {
                return user.getUserId();
            }
        }
        catch (Exception e)
        {
            // Ignore exceptions
        }
        return 0;
    }


    /**
     * Get user timezone by user ID.
     */
    private static TimeZone getUserTimezoneById(long userId)
    {
        try
        {
            User user = UserLocalServiceUtil.getUser(userId);
            if (user == null)
            {
                return null;
            }
            TimeZone userTz = user.getTimeZone();
            if (userTz == null)
            {
                userTz = TimeZone.getTimeZone("UTC");
            }
            // Return null if same as system timezone
            TimeZone systemTz = TimeZone.getDefault();
            return userTz.equals(systemTz) ? null : userTz;
        }
        catch (Exception e)
        {
            return null;
        }
    }
}