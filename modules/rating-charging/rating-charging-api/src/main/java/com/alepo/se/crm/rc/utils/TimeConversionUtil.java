package com.alepo.se.crm.rc.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * Provides utility methods for time conversion between seconds, minutes, and hours. As a
 * final class, it cannot be subclassed. It follows the singleton pattern to provide a
 * single instance for time conversion utilities.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class TimeConversionUtil
{

    /**
     * The single instance of TimeConversionUtil created and stored upon class loading.
     * This instance is returned by getInstance() method.
     *
     * @AIGeneratedComment.
     */
    private static TimeConversionUtil convertData = new TimeConversionUtil();
    private final Log logger = LogFactoryUtil.getLog(TimeConversionUtil.class);


    /**
     * Private constructor to prevent instantiation from outside the class. This is part
     * of the singleton pattern to ensure only one instance of the class is created.
     *
     * @AIGeneratedComment.
     */
    private TimeConversionUtil()
    {
    }


    /**
     * Provides access to the singleton instance of the TimeConversionUtil class.
     *
     * @return The singleton instance of TimeConversionUtil.
     *
     * @AIGeneratedComment.
     */
    public static TimeConversionUtil getInstance()
    {
        return convertData;
    }


    /**
     * Converts a time value from hours to seconds.
     *
     * @param hour The time value in hours to convert.
     * @return The equivalent time in seconds.
     *
     * @AIGeneratedComment.
     */
    public double convertHoursIntoSeconds(double hour)
    {
        double sec;
        sec = hour * 3600;
        logger.debug("Time in seconds : " + sec);
        return sec;
    }


    /**
     * Converts a time value from minutes to seconds.
     *
     * @param minutes The time value in minutes to convert.
     * @return The equivalent time in seconds.
     *
     * @AIGeneratedComment.
     */
    public double convertMinutesIntoSeconds(double minutes)
    {
        double sec;
        sec = minutes * 60;
        logger.debug("Time in seconds : " + sec);
        return sec;
    }


    /**
     * Converts a time value from seconds to minutes.
     *
     * @param seconds The time value in seconds to convert.
     * @return The equivalent time in minutes.
     *
     * @AIGeneratedComment.
     */
    public double convertSecondsIntoMinutes(double seconds)
    {
        double minutes;
        minutes = seconds / 60;
        logger.debug("Time in Minutes : " + minutes);
        return minutes;
    }


    /**
     * Converts a time value from seconds to hours.
     *
     * @param seconds The time value in seconds to convert.
     * @return The equivalent time in hours.
     *
     * @AIGeneratedComment.
     */
    public double convertSecondsIntoHours(double seconds)
    {
        double hours;
        hours = seconds / 3600;
        logger.debug("Time in Hours : " + hours);
        return hours;
    }
}