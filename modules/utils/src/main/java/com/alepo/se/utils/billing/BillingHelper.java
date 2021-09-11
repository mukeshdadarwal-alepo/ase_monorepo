/*
 * Alepo Copyright
 */
package com.alepo.se.utils.billing;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class BillingHelper contains the utility methods which are used in calculating the service expiration date for a subscriber.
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
     * ***************************************************************** Function : CalculateExpirationDate Description :Determines the expiration
     * date of the account. The expiration date is a single day after which the account duration expires.
     *
     * @param userStartDate the user start date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param dateStamp the date stamp
     * @return expireDate returns the expireDate. * * * * * * * * * * * * * * * * * * * * *********************************************
     */
    // @formatter:off
    @SuppressWarnings({"static-access", "deprecation"})
    public static Date calculateExpirationDate(Date userStartDate, int accountPeriod, int accountNumPeriods, boolean billAnniversary, int billingDate,
            Date dateStamp)
    {
        Date expireDate = null;
        Date currentDate = dateStamp;
        try
        {
            // AccountTypes objAccountTypes =
            // AccountTypesLocalServiceUtil.getAccountTypes(new Long(accountIndex));
            logger.debug("AccountPeriod : " + accountPeriod);
            logger.debug("Account Num Periods : " + accountNumPeriods);
            switch (accountPeriod)
            {
                case 1 :
                    expireDate = getAccountPeriod1(currentDate, accountNumPeriods);
                    logger.debug("Expire Date in Daily : " + expireDate);
                    break;
                case 2 :
                    expireDate = getAccountPeriod2(currentDate, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.debug("Expire Date in Weekly : " + expireDate);
                    break;
                case 3 :
                    expireDate = getAccountPeriod3(currentDate, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.debug("Expire Date in Monthly : " + expireDate);
                    break;
                case 6 :
                    expireDate = getAccountPeriod4(currentDate, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.debug("Expire Date in Quarterly : " + expireDate);
                    break;
                case 4 :
                    expireDate = getAccountPeriod5(currentDate, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.debug("Expire Date in Semi-Annually : " + expireDate);
                    break;
                case 5 :
                    expireDate = getAccountPeriod6(currentDate, userStartDate, billAnniversary, billingDate, accountPeriod, accountNumPeriods);
                    logger.debug("Expire Date in Annually : " + expireDate);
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
        Date tempDate = currentDate;
        Calendar tempCalendar = Calendar.getInstance();
        tempCalendar.setTime(tempDate);
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(userStartDate);
        logger.debug("objAccountTypes.getBillAnniversary() : " + billAnniversary);
        logger.debug("tempCalendar.get(Calendar.MONTH) : " + tempCalendar.get(Calendar.MONTH));
        int yearsUntilExpiration = accountNumPeriods;
        logger.debug("iYearsUntilExpiration in else : " + yearsUntilExpiration);
        // Add the years.
        Date tmExpDate = tempCalendar.getTime();
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(tmExpDate);
        tmExpDateCalendar.add(tmExpDateCalendar.YEAR, yearsUntilExpiration); // tmExpDate.tm_year
        // tmExpDateCalendar.set(tmExpDateCalendar.MONTH,
        // GetBillingDate(userStartDate, objAccountTypes) - 1); //
        // tmExpDate.tm_mon
        tmExpDateCalendar.set(tmExpDateCalendar.DAY_OF_MONTH, userStartDateCalendar.get(Calendar.DAY_OF_MONTH)); // tmExpDate.tm_mday
        tmExpDateCalendar.set(tmExpDateCalendar.HOUR, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.MINUTE, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.SECOND, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.DST_OFFSET, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period5.
     *
     * @param tempDate the temp date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period5
     */
    private static Date getAccountPeriod5(Date tempDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        Calendar tempCalendar = Calendar.getInstance();
        tempCalendar.setTime(tempDate);
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(userStartDate);
        // Get the billing month (1-6).
        int billMonth = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod);
        logger.debug("iBillMonth : " + billMonth);
        // Determine the expiration month and the number of years to
        // add according to three possible conditions of the month of
        // the given date.
        int expMonth;
        int yearsToAdd;
        if (tempCalendar.get(Calendar.MONTH) + 1 < billMonth)
        {
            if (accountNumPeriods % 2 == 0)
            {
                expMonth = 6 + billMonth;
                yearsToAdd = accountNumPeriods / 2;
            }
            else
            {
                expMonth = billMonth;
                yearsToAdd = (accountNumPeriods - 1) / 2;
            }
        }
        else if (tempCalendar.get(Calendar.MONTH) + 1 >= billMonth && (tempCalendar.get(Calendar.MONTH) + 1) < 6 + billMonth)
        {
            if (accountNumPeriods % 2 == 0)
            {
                expMonth = billMonth;
                yearsToAdd = accountNumPeriods / 2;
            }
            else
            {
                expMonth = 6 + billMonth;
                yearsToAdd = (accountNumPeriods - 1) / 2;
            }
        }
        else
        { // tmDate.tm_mon + 1 >= 6 + iBillMonth.
            if (accountNumPeriods % 2 == 0)
            {
                expMonth = 6 + billMonth;
                yearsToAdd = accountNumPeriods / 2;
            }
            else
            {
                expMonth = billMonth;
                yearsToAdd = 1 + (accountNumPeriods - 1) / 2;
            }
        }
        // Add the years and set the month.
        Date tmExpDate = tempCalendar.getTime();
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(tmExpDate);
        tmExpDateCalendar.add(tmExpDateCalendar.YEAR, yearsToAdd); // tmExpDate.tm_year
        // +=
        // iYearsToAdd;
        tmExpDateCalendar.set(tmExpDateCalendar.MONTH, expMonth - 1); // tmExpDate.tm_mon
        // =
        // iExpMonth
        // - 1;
        // Set the exipration day as the billing day.
        if (!billAnniversary)
        {
            tmExpDateCalendar.set(tmExpDateCalendar.DAY_OF_MONTH, 1); // tmExpDate.tm_mday
            // = 1;
        }
        else
        {
            tmExpDateCalendar.set(tmExpDateCalendar.DAY_OF_MONTH, userStartDateCalendar.get(userStartDateCalendar.DAY_OF_MONTH)); // tmExpDate.tm_mday
        }
        // =
        // tmStartDate.tm_mday;
        // Reset the time fields.
        tmExpDateCalendar.set(tmExpDateCalendar.HOUR, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.MINUTE, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.SECOND, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.DST_OFFSET, 0);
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
        Date tempDate = currentDate;
        Calendar tempCalendar = new GregorianCalendar();
        tempCalendar.setTime(tempDate);
        Calendar userStartDateCalendar = Calendar.getInstance();
        userStartDateCalendar.setTime(userStartDate);
        // Get the number of months from the start to now.
        logger.debug("tempCalendar.get(Calendar.MONTH) : " + tempCalendar.get(Calendar.MONTH));
        logger.debug("userStartDateCalendar.get(Calendar.MONTH) : " + userStartDateCalendar.get(Calendar.MONTH));
        logger.debug("tempCalendar.get(Calendar.YEAR) : " + tempCalendar.get(Calendar.YEAR));
        logger.debug("userStartDateCalendar.get(Calendar.YEAR) : " + userStartDateCalendar.get(Calendar.YEAR));
        int monthsToAdd = (tempCalendar.get(Calendar.MONTH) - userStartDateCalendar.get(Calendar.MONTH))
                + (tempCalendar.get(Calendar.YEAR) - userStartDateCalendar.get(Calendar.YEAR)) * 12;
        logger.debug("iMonthsToAdd : " + monthsToAdd);
        logger.debug("tempCalendar.get(Calendar.DAY_OF_MONTH) : " + tempCalendar.get(Calendar.DAY_OF_MONTH));
        logger.debug("GetBillingDate(userStartDate,objAccountTypes) : " + getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod));
        logger.debug("IsEndOfMonth(tempCalendar.getTime()) : " + isEndOfMonth(tempCalendar.getTime()));
        if (tempCalendar.get(Calendar.DAY_OF_MONTH) >= getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod)
                || isEndOfMonth(tempCalendar.getTime()))
        {
            monthsToAdd++;
        }
        logger.debug("iMonthsToAdd : " + monthsToAdd);
        // In case it's not exactly a devision of 3 months, round it up
        // to be divided by 3.
        logger.debug("accountNumPeriod : " + accountNumPeriods);
        if (monthsToAdd % (accountNumPeriods * 3) != 0)
        {
            monthsToAdd = (monthsToAdd / (accountNumPeriods * 3) + 1) * (accountNumPeriods * 3);
            logger.debug("in if iMonthsToAdd : " + monthsToAdd);
        }
        logger.debug("iMonthsToAdd : " + monthsToAdd);
        // Update the months to add to be valid from the begining of the year.
        monthsToAdd += userStartDateCalendar.get(Calendar.MONTH);
        // Calculat the number of years to add.
        int yearsToAdd = monthsToAdd / 12;
        logger.debug("iYearsToAdd : " + yearsToAdd);
        // Set the expiration date.
        Date tmExpDate = userStartDateCalendar.getTime();
        Calendar tmExpDateCalendar = Calendar.getInstance();
        tmExpDateCalendar.setTime(tmExpDate);
        tmExpDateCalendar.add(tmExpDateCalendar.YEAR, yearsToAdd); // tmExpDate.tm_year
        // +=
        // iYearsToAdd;
        tmExpDateCalendar.set(tmExpDateCalendar.MONTH, monthsToAdd % 12); // tmExpDate.tm_mon
        // =
        // (iMonthsToAdd
        // %
        // ut::MONTHS_IN_YEAR);
        tmExpDateCalendar.set(tmExpDateCalendar.DAY_OF_MONTH, userStartDateCalendar.get(Calendar.DAY_OF_MONTH)); // tmExpDate.tm_mday
        // =
        // tmStartDate.tm_mday;
        // Reset the time fields.
        tmExpDateCalendar.set(tmExpDateCalendar.HOUR, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.MINUTE, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.SECOND, 0);
        tmExpDateCalendar.set(tmExpDateCalendar.DST_OFFSET, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period3.
     *
     * @param tempDate the temp date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period3
     */
    private static Date getAccountPeriod3(Date tempDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        Calendar calender = Calendar.getInstance();
        calender.setTime(tempDate);
        int monthsUntilExpiration;
        int billingDate2 = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod);
        if (billingDate2 > calender.get(Calendar.DAY_OF_MONTH) && isEndOfMonth(calender.getTime()))
        {
            monthsUntilExpiration = accountNumPeriods - 1;
            logger.debug("iMonthsUntilExpiration in if : " + monthsUntilExpiration);
        }
        else
        {
            monthsUntilExpiration = accountNumPeriods;
            logger.debug("iMonthsUntilExpiration in else : " + monthsUntilExpiration);
        }
        // Add the months.
        Calendar tmExpDateCalendar = new GregorianCalendar();
        tmExpDateCalendar.clear();
        int month = (calender.get(tmExpDateCalendar.MONTH) + (monthsUntilExpiration % 12));
        tmExpDateCalendar.set(Calendar.MONTH, (month) % 12);
        tmExpDateCalendar.set(Calendar.YEAR, calender.get(Calendar.YEAR));
        tmExpDateCalendar.add(Calendar.YEAR, monthsUntilExpiration / 12);
        if ((calender.get(Calendar.MONTH) + (monthsUntilExpiration % 12)) > 11)
        {
            tmExpDateCalendar.add(tmExpDateCalendar.YEAR, 1);
        }
        // Set the expiration day as the billing day.
        int billingDate4 = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod);
        if (billingDate4 > tmExpDateCalendar.getActualMaximum(Calendar.DATE))
        {
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, tmExpDateCalendar.getActualMaximum(Calendar.DATE));
        }
        else
        {
            int billingDate3 = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod);
            tmExpDateCalendar.set(Calendar.DAY_OF_MONTH, billingDate3); // tmExpDate.tm_mday
            // =
            // GetBillingDate(tmStartDate);
        }
        // Reset the time fields.
        tmExpDateCalendar.set(Calendar.HOUR, 0);
        tmExpDateCalendar.set(Calendar.MINUTE, 0);
        tmExpDateCalendar.set(Calendar.SECOND, 0);
        return tmExpDateCalendar.getTime();
    }


    /**
     * Returns the account period2.
     *
     * @param tempDate the temp date
     * @param userStartDate the user start date
     * @param billAnniversary the bill anniversary
     * @param billingDate the billing date
     * @param accountPeriod the account period
     * @param accountNumPeriods the account num periods
     * @return the account period2
     */
    private static Date getAccountPeriod2(Date tempDate, Date userStartDate, boolean billAnniversary, int billingDate, int accountPeriod,
            int accountNumPeriods)
    {
        Calendar tempCalendar = new GregorianCalendar();
        tempCalendar.setTime(tempDate);
        tempCalendar.set(Calendar.HOUR, 0);
        tempCalendar.set(Calendar.MINUTE, 0);
        tempCalendar.set(Calendar.SECOND, 0);
        tempCalendar.set(Calendar.DST_OFFSET, 0);
        // Find the number of days until the next billing date.
        logger.debug("Weekly Period : tempDate " + tempCalendar.getTime());
        int daysUntilBilling = 0;
        logger.debug("Weekly Period : GetBillingDate Function -- " + getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod));
        logger.debug("Weekly Period : Day of week " + tempCalendar.get(Calendar.DAY_OF_WEEK));
        if (getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod) > tempCalendar.get(Calendar.DAY_OF_WEEK))
        {
            daysUntilBilling = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod) - (tempCalendar.get(Calendar.DAY_OF_WEEK));
            logger.debug("iDayUntilBilling in if; " + daysUntilBilling);
        }
        else
        {
            daysUntilBilling = getBillingDate(userStartDate, billAnniversary, billingDate, accountPeriod) + 7
                    - (tempCalendar.get(Calendar.DAY_OF_WEEK));
            logger.debug("iDayUntilBilling in else; " + daysUntilBilling);
        }
        logger.debug("Weekly Period : iDaysUntilBilling : " + daysUntilBilling);
        logger.debug("Account Num Periods : " + accountNumPeriods);
        tempCalendar.add(Calendar.SECOND, ((86400 * daysUntilBilling) + (86400 * 7 * (accountNumPeriods - 1))));
        logger.debug("tempCalender : " + tempCalendar.get(Calendar.SECOND));
        return tempCalendar.getTime();
    }


    /**
     * Returns the account period1.
     *
     * @param tempDate the temp date
     * @param accountNumPeriods the account num periods
     * @return the account period1
     */
    private static Date getAccountPeriod1(Date tempDate, int accountNumPeriods)
    {
        Calendar tempCalendar = new GregorianCalendar();
        tempCalendar.setTime(tempDate);
        tempCalendar.set(tempCalendar.HOUR, 0);
        tempCalendar.set(tempCalendar.MINUTE, 0);
        tempCalendar.set(tempCalendar.SECOND, 0);
        tempCalendar.set(tempCalendar.DST_OFFSET, 0);
        tempCalendar.add(tempCalendar.SECOND, (86400 * accountNumPeriods));
        return tempCalendar.getTime();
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
        Calendar calendarStartDate = new GregorianCalendar();
        calendarStartDate.setTime(startDate);
        logger.debug("BillAnniversary()    " + billAnniversary);
        int billingDateNumber = 0;
        if (!(billAnniversary))
        {
            return (billingDate);
        }
        else
        {
            switch (accountPeriod)
            {
                case 1 :
                    billingDateNumber = 0;
                    break;
                case 2 :
                    billingDateNumber = calendarStartDate.get(Calendar.DAY_OF_WEEK);
                    break;
                // The billing date denotes which month (1-6).
                case 3 :
                case 6 :
                    billingDateNumber = calendarStartDate.get(Calendar.DAY_OF_MONTH);
                    break;
                case 4 :
                    billingDateNumber = (calendarStartDate.get(Calendar.MONTH) % 6) + 1;
                    break;
                // The billing date denotes which month (1-12).
                case 5 :
                    billingDateNumber = calendarStartDate.get(Calendar.MONTH) + 1;
                    break;
                default :
                    billingDateNumber = 0;
                    break;
            }
            logger.debug("returning Bill date---------------" + billingDateNumber);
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
