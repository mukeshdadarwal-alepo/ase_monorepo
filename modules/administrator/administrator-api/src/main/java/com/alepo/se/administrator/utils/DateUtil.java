package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.apache.commons.lang.StringUtils;


/**
 * Provides utility methods for date calculations and manipulations. This class contains
 * static methods that perform various operations on dates such as calculating the number
 * of days between dates, determining expiration dates, and adjusting validity dates.
 * These methods are commonly used throughout the application wherever date-related
 * operations are required.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class DateUtil
{

    /**
     * Private constructor to prevent instantiation of the utility class. Since DateUtil
     * is a utility class containing static methods, it should not be instantiated. This
     * constructor is private to enforce the utility class pattern.
     *
     * @AIGeneratedComment.
     */
    private DateUtil()
    {
    }


    /**
     * Determines the new validity date for a transaction based on the current validity
     * date, transaction type, and duration. This method is used to extend or modify the
     * validity period of a transaction, subscription, or similar entity.
     *
     * @param currentValidityDate The current validity date that needs to be adjusted.
     * @param transactionType The type of transaction that influences how the validity
     *            date should be adjusted.
     * @param durationOption The unit of time (e.g., days, months, years) for the
     *            duration.
     * @param duration The amount of time to adjust the validity date by.
     * @return The adjusted validity date based on the given parameters.
     *
     * @AIGeneratedComment.
     */
    public static Date calculateValidityDate(Date currentValidityDate, String transactionType, String durationOption, String duration)
            throws AlepoRollBackException
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(calculateDate(currentValidityDate, transactionType, durationOption, duration));
        if (cal.getTime().after(new Date()))
        {
            return cal.getTime();
        }
        else
        {
            throw new AlepoRollBackException("CAN_NOT_ADJUST_DAYS");
        }
    }


    /**
     * Calculates a new date based on the specified transaction type, duration option, and
     * duration. This method is typically used for adjusting dates in financial or
     * subscription-based transactions. It throws an exception if the calculation cannot
     * be performed due to invalid parameters or other issues.
     *
     * @param date The initial date to use for calculation.
     * @param transactionType The type of transaction which dictates how the date should
     *            be adjusted.
     * @param durationOption The unit of time (e.g., days, months, years) to be used for
     *            the duration.
     * @param duration The amount of time to adjust the date by.
     * @return The newly calculated date after applying the transaction type and duration.
     * @throws AlepoRollBackException If the date calculation fails due to invalid input
     *             or other internal issues.
     *
     * @AIGeneratedComment.
     */
    public static Date calculateDate(Date date, String transactionType, String durationOption, String duration) throws AlepoRollBackException
    {
        int durationDays = 0, durationMonths = 0, durationMinutes = 0, durationSecond = 0;
        if (StringUtils.isNotBlank(duration))
        {
            if (durationOption.equalsIgnoreCase("Days"))
            {
                durationDays = Integer.parseInt(duration);
            }
            else if (durationOption.equalsIgnoreCase("Months"))
            {
                durationMonths = Integer.parseInt(duration);
            }
            else if (durationOption.equalsIgnoreCase("Minutes"))
            {
                durationMinutes = Integer.parseInt(duration);
            }
            else
            {
                durationSecond = Integer.parseInt(duration);
            }
        }
        Calendar cal = Calendar.getInstance();
        Date currentDate = new Date();
        cal.setTime(date);
        if (StringUtils.equalsIgnoreCase("Credit", transactionType))
        {
            if (date.before(currentDate))
            {
                cal.setTime(currentDate);
            }
        }
        else
        {
            durationDays = -durationDays;
            durationMonths = -durationMonths;
            durationMinutes = -durationMinutes;
            durationSecond = -durationSecond;
        }
        cal.add(Calendar.DATE, durationDays);
        cal.add(Calendar.MONTH, durationMonths);
        cal.add(Calendar.MINUTE, durationMinutes);
        cal.add(Calendar.SECOND, durationSecond);
        return cal.getTime();
    }


    /**
     * Computes the number of days between two dates. This method is useful for
     * calculating the duration of a service or a subscription. It takes into account the
     * possibility of leap years when computing the days.
     *
     * @param serviceStartDate The start date of the service or subscription.
     * @param serviceEndDate The end date of the service or subscription.
     * @return The total number of days between the start and end dates.
     *
     * @AIGeneratedComment.
     */
    public static int daysBetween(Date serviceStartDate, Date serviceEndDate)
    {
        Calendar serviceStartDateCalender = Calendar.getInstance();
        serviceStartDateCalender.setTime(serviceStartDate);
        Calendar serviceEndDateCalender = Calendar.getInstance();
        serviceEndDateCalender.setTime(serviceEndDate);
        Calendar startDate = (Calendar) serviceStartDateCalender.clone();
        Calendar endDate = (Calendar) serviceEndDateCalender.clone();
        if (startDate.get(Calendar.YEAR) == endDate.get(Calendar.YEAR))
        {
            return Math.abs(startDate.get(Calendar.DAY_OF_YEAR) - endDate.get(Calendar.DAY_OF_YEAR));
        }
        else
        {
            if (endDate.get(Calendar.YEAR) > startDate.get(Calendar.YEAR))
            {
                Calendar temp = startDate;
                startDate = endDate;
                endDate = temp;
            }
            int extraDays = 0;
            int dayOneOriginalYearDays = startDate.get(Calendar.DAY_OF_YEAR);
            while (startDate.get(Calendar.YEAR) > endDate.get(Calendar.YEAR))
            {
                startDate.add(Calendar.YEAR, -1);
                extraDays += startDate.getActualMaximum(Calendar.DAY_OF_YEAR);
            }
            return extraDays - endDate.get(Calendar.DAY_OF_YEAR) + dayOneOriginalYearDays;
        }
    }


    /**
     * Calculates the expiration date for reward points based on a given context date. The
     * business logic for the calculation of the expiration date is encapsulated within
     * this method. The method uses the context date as a reference point to determine the
     * expiration date for the reward points.
     *
     * @param contextDate The reference date from which the reward points expiration date
     *            is calculated.
     * @return The calculated expiration date for the reward points.
     *
     * @AIGeneratedComment.
     */
    public static Date calculateRewordPointExpireDate(Date contextDate)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(contextDate);
        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd-MM");
        Calendar compareDate = new GregorianCalendar(cal.get(Calendar.YEAR), Calendar.JUNE, 30);
        Calendar returnDate = new GregorianCalendar(cal.get(Calendar.YEAR), Calendar.DECEMBER, 31);
        try
        {
            Date todayDate = dateFormatter.parse(dateFormatter.format(contextDate));
            Date comapreableDate = dateFormatter.parse(dateFormatter.format(compareDate.getTime()));
            if (todayDate.after(comapreableDate))
            {
                returnDate.add(Calendar.YEAR, 1);
                return returnDate.getTime();
            }
            else
            {
                return returnDate.getTime();
            }
        }
        catch (ParseException e)
        {
        }
        return null;
    }
}
