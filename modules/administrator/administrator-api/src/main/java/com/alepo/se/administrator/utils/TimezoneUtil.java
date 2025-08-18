package com.alepo.se.administrator.utils;

import java.util.Date;
import java.util.TimeZone;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

/**
 * Utility class for timezone conversions between System timezone and user timezones.
 * All database operations store dates in System timezone (JVM default), 
 * while display operations show dates in the user's local timezone.
 * 
 * This utility provides methods to:
 * - Convert dates from user timezone to System timezone (for storage)
 * - Convert dates from System timezone to user timezone (for display)
 * 
 * @author ASE Development Team
 */
public class TimezoneUtil {
    
    private static final Log logger = LogFactoryUtil.getLog(TimezoneUtil.class);
    private static final TimeZone SYSTEM_TIMEZONE = TimeZone.getDefault();
    
    /**
     * Convert date from user timezone to System timezone for database storage/search.
     * Date objects in Java already represent moments in time correctly.
     * No conversion needed - the Date is already correct.
     * 
     * @param date The date parsed in user's timezone (already represents correct moment)
     * @param userTZ The user's timezone (for validation only)
     * @return Same date object - no conversion needed
     */
    public static Date toSystemTimezone(Date date, TimeZone userTZ) {
        // Date objects are timezone-agnostic and already represent the correct moment
        return date;
    }
    
    /**
     * Convert date from System timezone to user timezone for display.
     * Date objects in Java already represent moments in time correctly.
     * No conversion needed - the Date is already correct.
     * 
     * @param date The date from database (already represents correct moment)
     * @param userTZ The user's timezone (for validation only)
     * @return Same date object - no conversion needed
     */
    public static Date fromSystemTimezone(Date date, TimeZone userTZ) {
        // Date objects are timezone-agnostic and already represent the correct moment
        return date;
    }
    
    /**
     * Keep the old method names for backward compatibility but redirect to new methods
     */
    public static Date toUTC(Date date, TimeZone fromTZ) {
        return toSystemTimezone(date, fromTZ);
    }
    
    public static Date fromUTC(Date date, TimeZone toTZ) {
        return fromSystemTimezone(date, toTZ);
    }
    
    
}