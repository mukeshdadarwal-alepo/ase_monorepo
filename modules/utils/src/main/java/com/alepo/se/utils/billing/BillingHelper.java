/*
 * Alepo Copyright
 */
package com.alepo.se.utils.billing;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The class BillingHelper contains the utility methods which are used in calculating the
 * service expiration date for a subscriber.
 */
// don't remove this, util you fix all pmd issues
@SuppressWarnings("PMD")
public final class BillingHelper
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog("BillingHelper");


    /**
     * Instantiates a new billing helper.
     */
    private BillingHelper()
    {
    }


    /**
     * ********************************************* Function : CalculateExpirationDate
     * Description :Determines the expiration date of the account. The expiration date is
     * a single day after which the account duration expires.
     *
     * @param userStartDate the user start date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param dateStamp the date stamp
     * @return expireDate returns the expireDate.
     *         *********************************************
     */
    // @formatter:off
    @SuppressWarnings({"static-access", "deprecation"})
    public static Date calculateExpirationDate(Date userStartDate, int accountPeriod, int accountNumPeriods, boolean billAnniversary, int billingDate,
            Date dateStamp)
    {
        Date expireDate = null;
        try
        {
            logger.debug("Number of account periods: " + accountNumPeriods);
            switch (accountPeriod)
            {
                case 1 :
                    expireDate = getAccountPeriod1(dateStamp, accountNumPeriods);
                    logger.info("Expire Date in Daily : " + expireDate);
                    break;
                case 2 :
                    expireDate = getAccountPeriod2(dateStamp, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.info("Expire Date in Weekly : " + expireDate);
                    break;
                case 3 :
                    expireDate = getAccountPeriod3(dateStamp, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.info("Expire Date in Monthly : " + expireDate);
                    break;
                case 6 :
                    expireDate = getAccountPeriod6(dateStamp, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.info("Expire Date in Quarterly : " + expireDate);
                    break;
                case 4 :
                    expireDate = getAccountPeriod4(dateStamp, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.info("Expire Date in Semi-Annually : " + expireDate);
                    break;
                case 5 :
                    expireDate = getAccountPeriod5(dateStamp, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.info("Expire Date in Annually : " + expireDate);
                    break;
                default :
                    expireDate = dateStamp;
                    break;
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
        }
        // If the expiration date is beyond the end of its month,
        // then adjust it.
        if (expireDate != null)
        {
            Calendar tmExpDateCalendar = new GregorianCalendar();
            tmExpDateCalendar.setTime(expireDate);
            if (isDayBeyondEndOfMonth(expireDate, tmExpDateCalendar.get(tmExpDateCalendar.DAY_OF_MONTH)))
            {
                expireDate = getLastDayOfMonth(expireDate);
            }
            logger.debug("Expire Date : " + expireDate);
            expireDate.setHours(0);
            expireDate.setMinutes(0);
            expireDate.setSeconds(0);
            logger.debug("Expire Date update : " + expireDate);
        }
        return expireDate;
    }


    /**
     * Returns the account period5.
     *
     * @param currentDate the current date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period5
     */
    private static Date getAccountPeriod5(Date currentDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        // Cycle Duration (accountPeriod) is 5 for Annually
        logger.debug("Annually Billing Policy");
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(userStartDate);
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(currentDate);
        // If the start date falls in the same month as annual billing and is before fixed
        // billing date, reduce the number of years to be added by 1
        if (tmExpDateCalendar.get(Calendar.MONTH) == Calendar.JANUARY && tmExpDateCalendar.get(Calendar.DAY_OF_MONTH) < billingDate)
        {
            accountNumPeriods -= 1;
        }
        tmExpDateCalendar.add(Calendar.YEAR, accountNumPeriods);
        if (!billAnniversary)
        {
            // Fixed Date Billing, so setting it as January.
            logger.debug("Fixed Date Billing, so setting the billing month as January.");
            tmExpDateCalendar.set(Calendar.MONTH, Calendar.JANUARY);
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, billingDate);
        }
        else
        {
            // Setting the month and day based on the user's start date for anniversary
            // billing.
            logger.debug("Billing on Anniversary, so setting it based on user's start date.");
            tmExpDateCalendar.set(Calendar.MONTH, userStartDateCalendar.get(Calendar.MONTH));
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, userStartDateCalendar.get(Calendar.DAY_OF_MONTH));
        }
        // Set all time-related fields to zero.
        tmExpDateCalendar.set(Calendar.HOUR_OF_DAY, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        tmExpDateCalendar.set(Calendar.MILLISECOND, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period4.
     *
     * @param currentDate the current date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period4
     */
    private static Date getAccountPeriod4(Date currentDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        // Cycle Duration (accountPeriod) is 4 for Semi-Annually
        logger.debug("Semi-Annually Billing Policy");
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(userStartDate);
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(currentDate);
        int monthsToAdd = 0;
        if (accountNumPeriods % 2 != 0)
        {
            monthsToAdd = 6;
            accountNumPeriods -= 1;
        }
        tmExpDateCalendar.add(Calendar.YEAR, accountNumPeriods / 2);
        tmExpDateCalendar.add(Calendar.MONTH, monthsToAdd);
        if (billAnniversary)
        {
            // Setting the month and day based on the user's start date for anniversary
            // billing.
            logger.debug("Billing on Anniversary, so setting it based on user's start date.");
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, userStartDateCalendar.get(Calendar.DAY_OF_MONTH));
        }
        else
        {
            // Fixed Date Billing, so setting it as January or July
            logger.debug("Fixed Date Billing, so setting the billing month as January or July.");
            int billingMonth = tmExpDateCalendar.get(Calendar.MONTH);
            int changesInMonthRequired = 0;
            if (billingMonth == 0 || billingMonth == 6)
            {
                changesInMonthRequired = (userStartDateCalendar.get(Calendar.DAY_OF_MONTH) < billingDate) ? -6 : 0;
            }
            else if ((billingMonth > 0 && billingMonth < 6) || (billingMonth > 6 && billingMonth < 12))
            {
                changesInMonthRequired = -(billingMonth % 6);
            }
            tmExpDateCalendar.add(Calendar.MONTH, changesInMonthRequired);
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, billingDate);
        }
        // Set all time-related fields to zero.
        tmExpDateCalendar.set(Calendar.HOUR_OF_DAY, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        tmExpDateCalendar.set(Calendar.MILLISECOND, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period6.
     *
     * @param currentDate the current date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period6
     */
    private static Date getAccountPeriod6(Date currentDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        // Cycle Duration (accountPeriod) is 6 for Quarterly
        logger.debug("Quarterly Billing Policy");
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(userStartDate);
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(currentDate);
        int dayOfMonth = billAnniversary ? userStartDateCalendar.get(Calendar.DAY_OF_MONTH) : billingDate;
        int monthsToAdd = (tmExpDateCalendar.get(Calendar.MONTH) - userStartDateCalendar.get(Calendar.MONTH))
                + (tmExpDateCalendar.get(Calendar.YEAR) - userStartDateCalendar.get(Calendar.YEAR)) * 12;
        if (tmExpDateCalendar.get(Calendar.DAY_OF_MONTH) >= dayOfMonth || isEndOfMonth(tmExpDateCalendar.getTime()))
        {
            monthsToAdd++;
        }
        if (monthsToAdd % (accountNumPeriods * 3) != 0)
        {
            monthsToAdd = (monthsToAdd / (accountNumPeriods * 3) + 1) * (accountNumPeriods * 3);
        }
        // Update the months to add to be valid from the beginning of the year.
        monthsToAdd += userStartDateCalendar.get(Calendar.MONTH);
        // Calculate the number of years to add.
        int yearsToAdd = monthsToAdd / 12;
        tmExpDateCalendar.add(Calendar.YEAR, yearsToAdd);
        if (!billAnniversary)
        {
            // Fixed Date Billing, so setting it as January or April or July or October.
            logger.debug("Fixed Date Billing, so setting the billing month as January or April or July or October.");
            int months = monthsToAdd % 12;
            tmExpDateCalendar.set(Calendar.MONTH, months - (months % 3));
            if (userStartDateCalendar.get(Calendar.MONTH) % 3 == 0 && userStartDateCalendar.get(Calendar.DAY_OF_MONTH) < billingDate)
            {
                tmExpDateCalendar.add(Calendar.MONTH, -3);
            }
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, billingDate);
        }
        else
        {
            // Setting the month and day based on the user's start date for anniversary
            // billing.
            logger.debug("Billing on Anniversary, so setting it based on user's start date.");
            tmExpDateCalendar.set(Calendar.MONTH, monthsToAdd % 12);
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, userStartDateCalendar.get(Calendar.DAY_OF_MONTH));
        }
        // Set all time-related fields to zero.
        tmExpDateCalendar.set(Calendar.HOUR_OF_DAY, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        tmExpDateCalendar.set(Calendar.MILLISECOND, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period3.
     *
     * @param currentDate the current date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period3
     */
    private static Date getAccountPeriod3(Date currentDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        // Cycle Duration (accountPeriod) is 3 for Monthly
        logger.debug("Monthly Billing Policy");
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(currentDate);
        logger.debug("It is " + (billAnniversary ? "Billing on Anniversary, so setting it based on user's start date." : "Fixed Date Billing."));
        int dayOfMonth = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod);
        int monthsUntilExpiration = dayOfMonth > tmExpDateCalendar.get(Calendar.DAY_OF_MONTH) && isEndOfMonth(tmExpDateCalendar.getTime())
                ? accountNumPeriods - 1
                : accountNumPeriods;
        // Add the months until expiration
        tmExpDateCalendar.add(Calendar.MONTH, monthsUntilExpiration);
        tmExpDateCalendar.set(Calendar.DAY_OF_MONTH,
                dayOfMonth > tmExpDateCalendar.getActualMaximum(Calendar.DATE) ? tmExpDateCalendar.getActualMaximum(Calendar.DATE) : dayOfMonth);
        // Set all time-related fields to zero.
        tmExpDateCalendar.set(Calendar.HOUR_OF_DAY, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        tmExpDateCalendar.set(Calendar.MILLISECOND, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period2.
     *
     * @param currentDate the current date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period2
     */
    private static Date getAccountPeriod2(Date currentDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        // Cycle Duration (accountPeriod) is 2 for Weekly
        logger.debug("Weekly Billing Policy");
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(currentDate);
        logger.debug("It is " + (billAnniversary ? "Billing on Anniversary, so setting it based on user's start date." : "Fixed Date Billing."));
        tmExpDateCalendar.set(Calendar.HOUR, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        tmExpDateCalendar.set(Calendar.MILLISECOND, 0);
        int daysUntilBilling = (getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod)
                - tmExpDateCalendar.get(Calendar.DAY_OF_WEEK) + 7) % 7;
        daysUntilBilling = daysUntilBilling == 0 ? 7 : daysUntilBilling;
        tmExpDateCalendar.add(Calendar.SECOND, ((86400 * daysUntilBilling) + (86400 * 7 * (accountNumPeriods - 1))));
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period1.
     *
     * @param currentDate the current date
     * @param accountNumPeriods the account num periods
     * @return the account period1
     */
    private static Date getAccountPeriod1(Date currentDate, int accountNumPeriods)
    {
        // Cycle Duration (accountPeriod) is 1 for Daily
        logger.debug("Daily Billing Policy");
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(currentDate);
        tmExpDateCalendar.set(Calendar.HOUR, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        tmExpDateCalendar.set(Calendar.MILLISECOND, 0);
        tmExpDateCalendar.add(Calendar.SECOND, (86400 * accountNumPeriods));
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the billing date.
     * 
     * @param startDate the start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @return the billing date
     */
    private static int getBillingDate(Date startDate, boolean billAnniversary, int billingDate, int accountPeriod)
    {
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(startDate);
        int billingDateNumber = 0;
        if (!billAnniversary)
        {
            return billingDate;
        }
        else
        {
            switch (accountPeriod)
            {
                case 1 :
                    billingDateNumber = 0;
                    break;
                case 2 :
                    billingDateNumber = userStartDateCalendar.get(Calendar.DAY_OF_WEEK);
                    break;
                case 3 :
                    billingDateNumber = userStartDateCalendar.get(Calendar.DAY_OF_MONTH);
                    break;
                default :
                    billingDateNumber = 0;
                    break;
            }
            logger.debug("Returning Bill Date as " + billingDateNumber);
            return (billingDateNumber);
        }
    }


    // *******************************************************************
    // Function : IsEndOfMonth
    //
    // Description:
    // Test whether a given date is the last day of the month.
    //
    // Parameters:
    // tmDate - The given date.
    //
    // Returns:
    // true - The given date is the last day of the month.
    // false - Otherwise.
    /**
     * Checks whether it is end of the month.
     *
     * @param tmDate the tm date
     * @return true, if is end of month
     */
    // *******************************************************************
    private static boolean isEndOfMonth(Date tmDate)
    {
        logger.debug("Date received : " + tmDate);
        Calendar objCalendar = new GregorianCalendar();
        objCalendar.setTime(tmDate);
        int dayOfMonth = objCalendar.get(Calendar.DAY_OF_MONTH);
        logger.debug("dayOfMonth : " + dayOfMonth);
        int lastDate = objCalendar.getActualMaximum(Calendar.DATE);
        logger.debug("lastDate : " + lastDate);
        if (dayOfMonth != lastDate)
        {
            return true;
        }
        return false;
    }


    // *******************************************************************
    // Function : IsDayBeyondEndOfMonth
    //
    // Description:
    // Test whether a given day is beyond the end of a given month.
    //
    // Parameters:
    // tmDate - A struct tm object, representing the given month.
    // iDay - The given day.
    //
    // Note:
    // This function is needed since the number of days in a month
    // varies between 28-31.
    //
    // Returns:
    // true - The given day is beyond the end of the given month.
    // false - Otherwise.
    /**
     * Checks if the day is beyond end of month.
     *
     * @param tmDate the tm date
     * @param index the i
     * @return true, if is day beyond end of month
     */
    // *******************************************************************
    @SuppressWarnings("deprecation")
    private static boolean isDayBeyondEndOfMonth(Date tmDate, int index)
    {
        Calendar objCalendar = Calendar.getInstance();
        objCalendar.set(Calendar.YEAR, tmDate.getYear());
        objCalendar.set(Calendar.MONTH, tmDate.getMonth());
        objCalendar.set(Calendar.DAY_OF_MONTH, index);
        if (objCalendar.get(Calendar.DAY_OF_MONTH) != index)
        {
            return (true);
        }
        else
        {
            return (false);
        }
    }


    // *******************************************************************
    // Function : GetLastDayOfMonth
    //
    // Description:
    // Calculate the last day of a given month.
    //
    // Parameters:
    // tmDate - A struct tm object, representing the given month.
    // The function will set the tm_mday field of this
    // object to the last day of the month.
    /**
     * Returns the last day of month.
     *
     * @param tmExpDate the tm exp date
     * @return the last day of month
     */
    // *******************************************************************
    @SuppressWarnings("static-access")
    private static Date getLastDayOfMonth(Date tmExpDate)
    {
        // Set the day to 28, which can be the last day for feb.
        int lastDayCalValue = 28;
        Calendar tmExpDateCalendar = new GregorianCalendar();
        tmExpDateCalendar.setTime(tmExpDate);
        // Repeatedly call Call IsDayBeyondEndOfMonth() until we get beyond
        // the end of the given month.
        while (!isDayBeyondEndOfMonth(tmExpDate, lastDayCalValue))
        {
            lastDayCalValue++;
        }
        // Set the day to a day before the one we found.
        tmExpDateCalendar.set(tmExpDateCalendar.DAY_OF_MONTH, lastDayCalValue - 1);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Return the start of date and time
     * 
     * @param date
     * @return
     */
    public static Date getStartOfDay(Date date, int days)
    {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }
}
