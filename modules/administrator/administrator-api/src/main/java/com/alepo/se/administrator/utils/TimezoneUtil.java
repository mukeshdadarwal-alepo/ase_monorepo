package com.alepo.se.administrator.utils;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import javax.servlet.http.HttpServletRequest;

/**
 * Utility class for timezone conversions between UTC and user timezones.
 * All database operations store dates in UTC, while display operations
 * show dates in the user's local timezone.
 * 
 * This utility provides methods to:
 * - Convert dates from user timezone to UTC (for storage)
 * - Convert dates from UTC to user timezone (for display)
 * - Handle day boundaries in different timezones
 * - Cache timezone objects for performance
 * 
 * @author ASE Development Team
 */
public class TimezoneUtil {
    
    private static final Log logger = LogFactoryUtil.getLog(TimezoneUtil.class);
    private static final String UTC = "UTC";
    private static final ConcurrentMap<String, TimeZone> timezoneCache = new ConcurrentHashMap<>();
    
    // Performance metrics
    private static long totalConversions = 0;
    private static long totalConversionTime = 0;
    
    static {
        // Pre-cache common timezones
        timezoneCache.put(UTC, TimeZone.getTimeZone(UTC));
        timezoneCache.put("America/New_York", TimeZone.getTimeZone("America/New_York"));
        timezoneCache.put("Europe/London", TimeZone.getTimeZone("Europe/London"));
        timezoneCache.put("Asia/Dubai", TimeZone.getTimeZone("Asia/Dubai"));
        timezoneCache.put("Asia/Kolkata", TimeZone.getTimeZone("Asia/Kolkata"));
    }
    
    /**
     * Convert date from user timezone to UTC for database storage.
     * 
     * Example: Dec 25 10:00 EST → Dec 25 15:00 UTC
     * 
     * @param date The date in user's timezone
     * @param fromTZ The user's timezone
     * @return Date converted to UTC, or original date if conversion not needed
     */
    public static Date toUTC(Date date, TimeZone fromTZ) {
        if (date == null || fromTZ == null || UTC.equals(fromTZ.getID())) {
            return date;
        }
        
        long startTime = System.currentTimeMillis();
        
        try {
            // Calculate the offset from UTC
            int offset = fromTZ.getOffset(date.getTime());
            
            // Subtract offset to get UTC time
            Date utcDate = new Date(date.getTime() - offset);
            
            if (logger.isTraceEnabled()) {
                logger.trace(String.format("ToUTC: %tc [%s] → %tc [UTC]", 
                    date, fromTZ.getID(), utcDate));
            }
            
            // Update metrics
            totalConversions++;
            totalConversionTime += (System.currentTimeMillis() - startTime);
            
            return utcDate;
            
        } catch (Exception e) {
            logger.error("Error converting date to UTC: " + date + " from timezone: " + fromTZ.getID(), e);
            return date; // Return original on error
        }
    }
    
    /**
     * Convert date from UTC to user timezone for display.
     * 
     * Example: Dec 25 15:00 UTC → Dec 25 10:00 EST
     * 
     * @param date The date in UTC
     * @param toTZ The user's timezone
     * @return Date converted to user's timezone, or original date if conversion not needed
     */
    public static Date fromUTC(Date date, TimeZone toTZ) {
        if (date == null || toTZ == null || UTC.equals(toTZ.getID())) {
            return date;
        }
        
        long startTime = System.currentTimeMillis();
        
        try {
            // Calculate the offset from UTC
            int offset = toTZ.getOffset(date.getTime());
            
            // Add offset to get local time
            Date localDate = new Date(date.getTime() + offset);
            
            if (logger.isTraceEnabled()) {
                logger.trace(String.format("FromUTC: %tc [UTC] → %tc [%s]", 
                    date, localDate, toTZ.getID()));
            }
            
            // Update metrics
            totalConversions++;
            totalConversionTime += (System.currentTimeMillis() - startTime);
            
            return localDate;
            
        } catch (Exception e) {
            logger.error("Error converting date from UTC: " + date + " to timezone: " + toTZ.getID(), e);
            return date; // Return original on error
        }
    }
    
    /**
     * Get start of day (00:00:00) in UTC for a given date in user timezone.
     * This is useful for date range queries.
     * 
     * @param date The date in user's timezone
     * @param userTZ The user's timezone
     * @return Start of day in UTC
     */
    public static Date getStartOfDayUTC(Date date, TimeZone userTZ) {
        if (date == null || userTZ == null) {
            return date;
        }
        
        Calendar cal = Calendar.getInstance(userTZ);
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        
        return toUTC(cal.getTime(), userTZ);
    }
    
    /**
     * Get end of day (23:59:59.999) in UTC for a given date in user timezone.
     * This is useful for date range queries.
     * 
     * @param date The date in user's timezone
     * @param userTZ The user's timezone
     * @return End of day in UTC
     */
    public static Date getEndOfDayUTC(Date date, TimeZone userTZ) {
        if (date == null || userTZ == null) {
            return date;
        }
        
        Calendar cal = Calendar.getInstance(userTZ);
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        
        return toUTC(cal.getTime(), userTZ);
    }
    
    /**
     * Get cached timezone object for better performance.
     * 
     * @param timezoneId The timezone ID
     * @return Cached TimeZone object
     */
    public static TimeZone getCachedTimezone(String timezoneId) {
        if (timezoneId == null) {
            return TimeZone.getTimeZone(UTC);
        }
        
        return timezoneCache.computeIfAbsent(timezoneId, TimeZone::getTimeZone);
    }
    
    /**
     * Get user's timezone from ThemeDisplay.
     * 
     * @param themeDisplay The ThemeDisplay object
     * @return User's timezone or UTC if not available
     */
    public static TimeZone getUserTimeZone(ThemeDisplay themeDisplay) {
        if (themeDisplay == null || themeDisplay.getUser() == null) {
            return getCachedTimezone(UTC);
        }
        
        TimeZone userTZ = themeDisplay.getUser().getTimeZone();
        return userTZ != null ? userTZ : getCachedTimezone(UTC);
    }
    
    /**
     * Get user's timezone from HttpServletRequest.
     * 
     * @param request The HTTP request
     * @return User's timezone or UTC if not available
     */
    public static TimeZone getUserTimeZone(HttpServletRequest request) {
        ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
        return getUserTimeZone(themeDisplay);
    }
    
    /**
     * Check if two dates are on the same day in the given timezone.
     * 
     * @param date1 First date
     * @param date2 Second date
     * @param timezone The timezone to use for comparison
     * @return true if dates are on the same day
     */
    public static boolean isSameDay(Date date1, Date date2, TimeZone timezone) {
        if (date1 == null || date2 == null || timezone == null) {
            return false;
        }
        
        Calendar cal1 = Calendar.getInstance(timezone);
        cal1.setTime(date1);
        
        Calendar cal2 = Calendar.getInstance(timezone);
        cal2.setTime(date2);
        
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
    }
    
    /**
     * Get performance metrics for monitoring.
     * 
     * @return String with conversion statistics
     */
    public static String getPerformanceMetrics() {
        if (totalConversions == 0) {
            return "No timezone conversions performed yet";
        }
        
        double avgTime = (double) totalConversionTime / totalConversions;
        return String.format("Timezone conversions: %d, Average time: %.2f ms", 
                           totalConversions, avgTime);
    }
    
    /**
     * Reset performance metrics.
     */
    public static void resetMetrics() {
        totalConversions = 0;
        totalConversionTime = 0;
    }
}