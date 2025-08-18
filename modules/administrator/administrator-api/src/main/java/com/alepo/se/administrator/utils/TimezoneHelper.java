package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;

import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;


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
    // Cache for user timezones to avoid repeated lookups
    // Key: userId, Value: TimeZone
    private static final Map<Long, TimeZone> timezoneCache = new ConcurrentHashMap<>();
    // Cache for configuration check (valid for 5 minutes)
    private static volatile Boolean conversionEnabled = null;
    private static volatile long configCheckTime = 0;
    private static final long CONFIG_CACHE_DURATION = 5 * 60 * 1000; // 5 minutes


    /**
     * Private constructor to prevent instantiation
     */
    private TimezoneHelper()
    {
        // Utility class
    }


    /**
     * Check if timezone conversion feature is enabled. Result is cached for 5 minutes to
     * avoid repeated database lookups.
     * 
     * @return true if timezone conversion is enabled, false otherwise
     */
    public static boolean isTimezoneConversionEnabled()
    {
        // Fast path - check cached value first
        if (conversionEnabled != null)
        {
            long currentTime = System.currentTimeMillis();
            if ((currentTime - configCheckTime) < CONFIG_CACHE_DURATION)
            {
                return conversionEnabled;
            }
        }
        // Slow path - refresh cache
        synchronized (TimezoneHelper.class)
        {
            // Double-check in case another thread just refreshed
            long currentTime = System.currentTimeMillis();
            if (conversionEnabled != null && (currentTime - configCheckTime) < CONFIG_CACHE_DURATION)
            {
                return conversionEnabled;
            }
            try
            {
                Map<String, String> config = SystemConfigurationsLocalServiceUtil.getConfiguration(CONFIG_CATEGORY, CONFIG_SUBCATEGORY);
                String enabled = config.get(CONFIG_KEY);
                conversionEnabled = "true".equalsIgnoreCase(enabled);
                configCheckTime = currentTime;
                return conversionEnabled;
            }
            catch (Exception e)
            {
                logger.warn("Could not read timezone configuration, defaulting to disabled", e);
                conversionEnabled = false;
                configCheckTime = currentTime;
                return false;
            }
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
            // Check cache first
            if (timezoneCache.containsKey(userId))
            {
                TimeZone cachedTz = timezoneCache.get(userId);
                if (cachedTz == null)
                {
                    logger.trace("Cached: User timezone matches system - no conversion needed");
                }
                else
                {
                    logger.trace("Using cached timezone for userId: " + userId);
                }
                return cachedTz;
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
                // Cache null to avoid repeated lookups for same-timezone users
                timezoneCache.put(userId, null);
                return null;
            }
            // Cache the timezone
            timezoneCache.put(userId, userTz);
            logger.info("User timezone: " + userTz.getID() + " (System: " + systemTz.getID() + ")");
            return userTz;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Check if timezone context is available.
     * 
     * @return true if user timezone is available and conversion is enabled
     */
    public static boolean hasTimezoneContext()
    {
        return getCurrentUserTimezone() != null;
    }


    /**
     * Clear the timezone cache. Useful when system timezone changes or for testing
     * purposes.
     */
    public static void clearCache()
    {
        timezoneCache.clear();
        conversionEnabled = null;
        configCheckTime = 0;
        logger.info("Timezone cache cleared");
    }


    /**
     * Check if timezone conversion is needed for a specific timezone. Returns false if
     * the timezone matches system timezone.
     * 
     * @param userTz User's timezone to check
     * @return true if conversion is needed, false otherwise
     */
    public static boolean isConversionNeeded(TimeZone userTz)
    {
        if (userTz == null || !isTimezoneConversionEnabled())
        {
            return false;
        }
        TimeZone systemTz = TimeZone.getDefault();
        boolean needed = !userTz.equals(systemTz) && !userTz.getID().equals(systemTz.getID());
        if (!needed)
        {
        }
        return needed;
    }
}