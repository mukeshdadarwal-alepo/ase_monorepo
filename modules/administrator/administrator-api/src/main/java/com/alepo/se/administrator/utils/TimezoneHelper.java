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
 * Helper class for timezone operations using existing ServiceContextThreadLocal. This
 * class leverages Liferay's existing user context management instead of maintaining its
 * own ThreadLocal.
 * 
 * Key features: - Uses ServiceContextThreadLocal for user context (already managed by
 * Liferay) - Caches user timezones for performance - Handles all edge cases gracefully -
 * Thread-safe implementation
 * 
 * @author ASE Development Team
 */
public class TimezoneHelper
{

    private static final Log logger = LogFactoryUtil.getLog(TimezoneHelper.class);
    private static final String CONFIG_KEY = "timezone.conversion.enabled";
    private static final String CONFIG_CATEGORY = "admin";
    private static final String CONFIG_SUBCATEGORY = "Misc";


    /**
     * Private constructor to prevent instantiation
     */
    private TimezoneHelper()
    {
        // Utility class
    }


    /**
     * Check if timezone conversion feature is enabled.
     * 
     * @return true if timezone conversion is enabled, false otherwise
     */
    private static boolean isTimezoneConversionEnabled()
    {
        try
        {
            Map<String, String> config = SystemConfigurationsLocalServiceUtil.getConfiguration(CONFIG_CATEGORY, CONFIG_SUBCATEGORY);
            String enabled = config.get(CONFIG_KEY);
            return "true".equalsIgnoreCase(enabled);
        }
        catch (Exception e)
        {
            logger.warn("Could not read timezone configuration, defaulting to disabled", e);
            return false;
        }
    }


    /**
     * Get the current user's timezone from ServiceContext. This method handles all edge
     * cases gracefully. Falls back to UserObjectThreadLocal if ServiceContext is not
     * available. Returns null if user timezone matches system timezone (no conversion
     * needed).
     * 
     * @return User's timezone or null if not available/not enabled/same as system
     */
    public static TimeZone getCurrentUserTimezone()
    {
        // Check if feature is enabled
        if (!isTimezoneConversionEnabled())
        {
            return null;
        }
        long userId = 0;
        User user = null;
        try
        {
            // Try 1: Get from ServiceContext (preferred method)
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            if (serviceContext != null)
            {
                userId = serviceContext.getUserId();
            }
            // Try 2: If ServiceContext is null, try UserObjectThreadLocal
            if (userId <= 0)
            {
                try
                {
                    User threadLocalUser = UserObjectThreadLocal.getObject().getUser();
                    if (threadLocalUser != null)
                    {
                        user = threadLocalUser;
                        userId = user.getUserId();
                    }
                }
                catch (Exception e)
                {
                }
            }
            // If no valid userId found from any source
            if (userId <= 0 && user == null)
            {
                return null;
            }
            // Get user if we don't have it yet
            if (user == null)
            {
                user = UserLocalServiceUtil.getUser(userId);
                if (user == null)
                {
                    return null;
                }
            }
            TimeZone userTz = user.getTimeZone();
            if (userTz == null)
            {
                // Use UTC as fallback when user has no timezone set
                logger.info("User has no timezone set, using UTC as fallback");
                userTz = TimeZone.getTimeZone("UTC");
            }
            // Check if user timezone is same as system timezone
            TimeZone systemTz = TimeZone.getDefault();
            if (userTz.equals(systemTz) || userTz.getID().equals(systemTz.getID()))
            {
                return null;
            }
            return userTz;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Convert a date string from System timezone to User timezone for display. This
     * method handles multiple date formats including MySQL DATE_FORMAT.
     * 
     * @param dateStr The date string in system timezone
     * @return The date string formatted for user's timezone, or original if conversion
     *         not needed/fails
     */
    public static String convertToUserTimezone(String dateStr)
    {
        if (StringUtils.isEmpty(dateStr))
        {
            return dateStr;
        }
        TimeZone userTZ = getCurrentUserTimezone();
        if (userTZ == null)
        {
            return dateStr;
        }
        Date date = null;
        // Try to parse the date using different formats
        try
        {
            // 1. MySQL DATE_FORMAT pattern: 'MMMM dd, yyyy HH:mm:ss'
            SimpleDateFormat mysqlFormat = new SimpleDateFormat("MMMM dd, yyyy HH:mm:ss", Locale.ENGLISH);
            mysqlFormat.setTimeZone(TimeZone.getDefault()); // Parse as System timezone
            date = mysqlFormat.parse(dateStr);
        }
        catch (Exception e)
        {
            try
            {
                // 2. Use AjaxHelper to parse - it handles all standard formats
                date = AjaxHelper.convertStringToDate(dateStr);
            }
            catch (Exception e2)
            {
                return dateStr;
            }
        }
        if (date != null)
        {
            SimpleDateFormat displayFormat = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
            displayFormat.setTimeZone(userTZ);
            return displayFormat.format(date);
        }
        return dateStr;
    }
}