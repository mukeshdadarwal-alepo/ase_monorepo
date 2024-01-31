/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class DateUtil acts as a suite of utility surrounding the use of date object.
 */
public final class DateUtil
{

    /**
     * Instantiates a new date util.
     */
    private DateUtil()
    {
    }


    /**
     * This function return date if calculated validity date which is after the cutrrent
     * date. If not then it will throw an exception CAN_NOT_ADJUST_DAYS.
     * 
     * 
     * @param currentValidityDate the current validity date
     * @param transactionType the transaction type will be Credit/Debit
     * @param durationOption the duration option
     * @param duration the duration
     * @return the date
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Return the calculated date which is based on the validity date, duration option and
     * transaction type.
     * 
     * <pre>
     *      Transaction Type : Will be Credit/Debit
     *      
     *      Duration Option : SECOND, MINUTES, DAYS, MONTHS
     * </pre>
     * 
     * @param currentValidityDate the current validity date
     * @param transactionType the transaction type
     * @param durationOption the duration option
     * @param duration the duration
     * @return the date
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Calculates and returns the difference in days based on service start date and end
     * date.
     * 
     * @param serviceStartDate
     * @param serviceEndDate
     * @return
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
     * Calculate reward point expire date
     * 
     * @param contextDate
     * @return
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
