/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

// TODO: Auto-generated Javadoc
/**
 * The class TimeConversionUtil converts time into different units. For example, hour into second or second into minute.
 * 
 * 
 */
public final class TimeConversionUtil
{

    /** The convert data. */
    private static TimeConversionUtil convertData = new TimeConversionUtil();
    
    /** The logger. */
    private final Log logger = LogFactoryUtil.getLog(TimeConversionUtil.class);


    /**
     * Instantiates a new time conversion util.
     */
    private TimeConversionUtil()
    {
    }


    /**
     * Returns the single instance of time conversion util.
     *
     * @return single instance of TimeConversionUtil
     */
    public static TimeConversionUtil getInstance()
    {
        return convertData;
    }


    /**
     * Converts hours into seconds.
     *
     * @param hour the hour
     * @return the double
     */
    public double convertHoursIntoSeconds(double hour)
    {
        double sec;
        sec = hour * 3600;
        logger.debug("Time in seconds : " + sec);
        return sec;
    }


    /**
     * Converts minutes into seconds.
     *
     * @param minutes the minutes
     * @return the double
     */
    public double convertMinutesIntoSeconds(double minutes)
    {
        double sec;
        sec = minutes * 60;
        logger.debug("Time in seconds : " + sec);
        return sec;
    }


    /**
     * Converts seconds into minutes.
     *
     * @param seconds the seconds
     * @return the double
     */
    public double convertSecondsIntoMinutes(double seconds)
    {
        double minutes;
        minutes = seconds / 60;
        logger.debug("Time in Minutes : " + minutes);
        return minutes;
    }


    /**
     * Converts seconds into hours.
     *
     * @param seconds the seconds
     * @return the double
     */
    public double convertSecondsIntoHours(double seconds)
    {
        double hours;
        hours = seconds / 3600;
        logger.debug("Time in Hours : " + hours);
        return hours;
    }
}
