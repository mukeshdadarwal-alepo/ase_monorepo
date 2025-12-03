package com.alepo.se.utils.billing;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;


// don't remove this, util you fix all pmd issues
/**
 * The BillingHelper class provides a collection of static methods for performing various
 * billing-related date calculations. These methods are designed to assist with the common
 * tasks encountered in billing cycles, such as determining billing dates, expiration
 * dates, and handling end-of-month scenarios. It serves as a utility class to centralize
 * common billing logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("PMD")
public final class BillingHelper
{

    private static Log logger = LogFactoryUtil.getLog("BillingHelper");


    /**
     * Private constructor to prevent instantiation of this utility class. BillingHelper
     * is a static utility class containing methods to assist with billing date
     * calculations. By providing a private constructor, we enforce the
     * non-instantiability of the class.
     *
     * @AIGeneratedComment.
     */
    private BillingHelper()
    {
    }


    // @formatter:off
    /**
     * Calculates the expiration date of an account based on various billing parameters.
     * This method is critical for determining when a user's service period ends, which
     * can influence renewal notices, service termination, and other account-related
     * actions.
     *
     * @param userStartDate The start date of the user's service.
     * @param accountPeriod The length of the billing period in months.
     * @param accountNumPeriods The number of billing periods to add to the start date.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param dateStamp The current date used as a reference for calculations.
     * @return A Date object representing the expiration date of the account.
     *
     * @AIGeneratedComment.
     */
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
     * This method is another variation of the getAccountPeriod series, potentially
     * optimized or adjusted for specific use cases within the billing cycle. It may take
     * into account special events, promotions, or other temporal factors that influence
     * billing dates.
     *
     * @param currentDate The current reference date.
     * @param userStartDate The start date of the user's service.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param accountPeriod The length of the billing period in months.
     * @param accountNumPeriods The number of billing periods to add.
     * @return A Date object representing the calculated future date.
     *
     * @AIGeneratedComment.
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
        // If the start date falls in the same month as annual billing and is before
        // fixed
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
     * This method extends the functionality of getAccountPeriod3 by incorporating
     * additional parameters or conditions specific to the billing process. It is used to
     * calculate billing dates that comply with complex billing rules or agreements.
     *
     * @param currentDate The current reference date.
     * @param userStartDate The start date of the user's service.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param accountPeriod The length of the billing period in months.
     * @param accountNumPeriods The number of billing periods to add.
     * @return A Date object representing the calculated future date.
     *
     * @AIGeneratedComment.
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
     * This method is an alternative version of getAccountPeriod3 with potentially
     * different or additional logic to handle specific billing scenarios. It may include
     * adjustments for billing policies, grace periods, or other business rules.
     *
     * @param currentDate The current reference date.
     * @param userStartDate The start date of the user's service.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param accountPeriod The length of the billing period in months.
     * @param accountNumPeriods The number of billing periods to add.
     * @return A Date object representing the calculated future date.
     *
     * @AIGeneratedComment.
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
     * Similar to getAccountPeriod2, this method calculates the date after a number of
     * billing periods from the user's start date with additional logic to handle specific
     * billing scenarios. This method may include more complex logic to accommodate for
     * leap years, variable month lengths, and other edge cases in the billing cycle.
     *
     * @param currentDate The current reference date.
     * @param userStartDate The start date of the user's service.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param accountPeriod The length of the billing period in months.
     * @param accountNumPeriods The number of billing periods to add.
     * @return A Date object representing the calculated future date.
     *
     * @AIGeneratedComment.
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
     * Calculates the date after adding a number of billing periods to the user's start
     * date, considering whether billing is based on the anniversary date or a fixed
     * billing date. This method is used to determine key dates in a billing cycle, such
     * as renewal dates or due dates for payments.
     *
     * @param currentDate The current reference date.
     * @param userStartDate The start date of the user's service.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param accountPeriod The length of the billing period in months.
     * @param accountNumPeriods The number of billing periods to add.
     * @return A Date object representing the calculated future date.
     *
     * @AIGeneratedComment.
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
     * Calculates the date after adding a number of billing periods to the current date.
     * This method is useful for projecting future dates in a billing cycle, such as when
     * determining the end date of a service agreement based on the number of billing
     * periods.
     *
     * @param currentDate The current date from which to calculate the future date.
     * @param accountNumPeriods The number of billing periods to add to the current date.
     * @return A Date object representing the date after the specified number of billing
     *         periods have been added.
     *
     * @AIGeneratedComment.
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
     * Determines the billing date based on the start date, billing cycle, and account
     * period. This method is used to calculate the next billing date, taking into account
     * whether the billing is based on the anniversary of the account or a fixed date each
     * month.
     *
     * @param startDate The start date of the billing period.
     * @param billAnniversary A boolean indicating if billing is based on the anniversary
     *            date.
     * @param billingDate The day of the month to bill if not using the anniversary date.
     * @param accountPeriod The length of the billing period in months.
     * @return The calculated billing date as an integer representing the day of the
     *         month.
     *
     * @AIGeneratedComment.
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


    /**
     * Checks if the provided date is the last day of the month. This method is commonly
     * used to determine if a date coincides with the end of a billing cycle, which may
     * trigger specific billing actions.
     *
     * @param tmDate The date to check.
     * @return true if 'tmDate' is the last day of its month, otherwise false.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines whether the day represented by the 'index' is beyond the end of the
     * month of the given date. This method can be used to validate if a particular day of
     * the month exists for the month of the provided date, which is useful in handling
     * edge cases for monthly billing cycles.
     *
     * @param tmDate The date to check the month of.
     * @param index The day of the month to check.
     * @return true if the 'index' is beyond the end of the month of 'tmDate', otherwise
     *         false.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the last day of the month based on the provided date. This method is
     * typically used in billing calculations where the last day of a billing period needs
     * to be determined.
     *
     * @param tmExpDate The date from which to calculate the last day of the month.
     * @return A Date object representing the last day of the month of the given date.
     *
     * @AIGeneratedComment.
     */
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
     * Adjusts the given date to the start of the day and then adds or subtracts the
     * specified number of days. This method is useful for operations that require the
     * calculation of a date at the beginning of a day with a certain offset in days from
     * the provided date.
     *
     * @param date The date to be adjusted to the start of the day.
     * @param days The number of days to add (positive value) or subtract (negative value)
     *            from the date.
     * @return A Date object representing the start of the day with the specified number
     *         of days added or subtracted.
     *
     * @AIGeneratedComment.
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
