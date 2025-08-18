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
 * Helper class for timezone operations using existing ServiceContextThreadLocal.
 * This class leverages Liferay's existing user context management instead of
 * maintaining its own ThreadLocal.
 * 
 * Key features:
 * - Uses ServiceContextThreadLocal for user context (already managed by Liferay)
 * - Caches user timezones for performance
 * - Handles all edge cases gracefully
 * - Thread-safe implementation
 * 
 * @author ASE Development Team
 */
public class TimezoneHelper {
    
    private static final Log logger = LogFactoryUtil.getLog(TimezoneHelper.class);
    private static final String UTC_TIMEZONE = "UTC";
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
    private TimezoneHelper() {
        // Utility class
    }
    
    /**
     * Check if timezone conversion feature is enabled.
     * Result is cached for 5 minutes to avoid repeated database lookups.
     * 
     * @return true if timezone conversion is enabled, false otherwise
     */
    public static boolean isTimezoneConversionEnabled() {
        long currentTime = System.currentTimeMillis();
        
        // Check if cached value is still valid
        if (conversionEnabled != null && (currentTime - configCheckTime) < CONFIG_CACHE_DURATION) {
            return conversionEnabled;
        }
        
        // Refresh cache
        try {
            Map<String, String> config = SystemConfigurationsLocalServiceUtil
                .getConfiguration(CONFIG_CATEGORY, CONFIG_SUBCATEGORY);
            String enabled = config.get(CONFIG_KEY);
            conversionEnabled = "true".equalsIgnoreCase(enabled);
            configCheckTime = currentTime;
            
            logger.info("Timezone conversion enabled check: " + conversionEnabled);
            return conversionEnabled;
            
        } catch (Exception e) {
            logger.warn("Could not read timezone configuration, defaulting to disabled", e);
            conversionEnabled = false;
            configCheckTime = currentTime;
            return false;
        }
    }
    
    /**
     * Get the current user's timezone from ServiceContext.
     * This method handles all edge cases gracefully.
     * Falls back to UserObjectThreadLocal if ServiceContext is not available.
     * 
     * @return User's timezone or null if not available/not enabled
     */
    public static TimeZone getCurrentUserTimezone() {
        // Check if feature is enabled
        if (!isTimezoneConversionEnabled()) {
            logger.debug("Timezone conversion is disabled");
            return null;
        }
        
        long userId = 0;
        User user = null;
        
        try {
            // Try 1: Get from ServiceContext (preferred method)
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            if (serviceContext != null) {
                userId = serviceContext.getUserId();
                logger.debug("Got userId from ServiceContext: " + userId);
            }
            
            // Try 2: If ServiceContext is null, try UserObjectThreadLocal
            if (userId <= 0) {
                try {
                    User threadLocalUser = UserObjectThreadLocal.getObject().getUser();
                    if (threadLocalUser != null) {
                        user = threadLocalUser;
                        userId = user.getUserId();
                        logger.debug("Got user from UserObjectThreadLocal: " + user.getScreenName() + " (userId: " + userId + ")");
                    }
                } catch (Exception e) {
                    logger.debug("Could not get user from UserObjectThreadLocal: " + e.getMessage());
                }
            }
            
            // If no valid userId found from any source
            if (userId <= 0 && user == null) {
                logger.debug("No valid user found from any source");
                return null;
            }
            
            // Check cache first
            TimeZone cachedTz = timezoneCache.get(userId);
            if (cachedTz != null) {
                logger.debug("Using cached timezone for userId: " + userId);
                return cachedTz;
            }
            
            // Get user if we don't have it yet
            if (user == null) {
                user = UserLocalServiceUtil.getUser(userId);
                if (user == null) {
                    logger.debug("User not found for userId: " + userId);
                    return null;
                }
            }
            
            TimeZone userTz = user.getTimeZone();
            if (userTz == null) {
                logger.info("User " + user.getScreenName() + " has no timezone set, using UTC");
                userTz = TimeZone.getTimeZone(UTC_TIMEZONE);
            }
            
            // Cache the timezone
            timezoneCache.put(userId, userTz);
            
            logger.info("Retrieved timezone " + userTz.getID() + 
                      " for user " + user.getScreenName() + " (userId: " + userId + ")");
            
            return userTz;
            
        } catch (Exception e) {
            logger.debug("Error getting user timezone: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Check if timezone context is available.
     * 
     * @return true if user timezone is available and conversion is enabled
     */
    public static boolean hasTimezoneContext() {
        return getCurrentUserTimezone() != null;
    }
    
    /**
     * Clear cached timezone for a specific user.
     * Useful when user changes their timezone preference.
     * 
     * @param userId The user ID to clear from cache
     */
    public static void clearUserTimezoneCache(long userId) {
        timezoneCache.remove(userId);
        logger.info("Cleared timezone cache for userId: " + userId);
    }
    
    /**
     * Clear all cached timezones.
     * Useful for administrative purposes or testing.
     */
    public static void clearAllTimezoneCache() {
        timezoneCache.clear();
        logger.info("Cleared all timezone cache");
    }
    
    /**
     * Clear configuration cache to force re-check.
     */
    public static void clearConfigCache() {
        conversionEnabled = null;
        configCheckTime = 0;
        logger.info("Cleared configuration cache");
    }
    
    /**
     * Get cache statistics for monitoring.
     * 
     * @return String with cache statistics
     */
    public static String getCacheStatistics() {
        return String.format("Cache stats - Timezone cache size: %d, Config cached: %s", 
                           timezoneCache.size(), 
                           conversionEnabled != null ? "Yes" : "No");
    }
    
    /**
     * Get timezone information for logging/debugging.
     * 
     * @return String representation of current timezone context
     */
    public static String getTimezoneInfo() {
        TimeZone tz = getCurrentUserTimezone();
        if (tz == null) {
            return "No timezone context available";
        }
        return String.format("Current timezone: %s (UTC%s%d)", 
                           tz.getID(),
                           tz.getRawOffset() >= 0 ? "+" : "",
                           tz.getRawOffset() / 3600000);
    }
}