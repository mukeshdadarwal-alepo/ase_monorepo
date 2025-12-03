package com.alepo.se.utils.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import com.alepo.se.utils.billing.BillingHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class BillingHelperTest
{

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");


    public void testCalculateExpirationDateGeneric(int accountPeriod, int accountNumPeriods, String startDateStr, String expectedDateStr)
    {
        testCalculateExpirationDateGeneric(accountPeriod, accountNumPeriods, startDateStr, expectedDateStr, false, 1);
    }


    public void testCalculateExpirationDateGeneric(int accountPeriod, int accountNumPeriods, String startDateStr, String expectedDateStr,
            boolean billAnniversary, int billingDate)
    {
        Date userStartDate = parseDate(startDateStr);
        Date expectedExpireDate = parseDate(expectedDateStr);
        // Assuming dateStamp is the userStartDate for simplicity
        Date dateStamp = userStartDate;
        Date actualExpireDate = BillingHelper.calculateExpirationDate(userStartDate, accountPeriod, accountNumPeriods, billAnniversary, billingDate,
                dateStamp);
        System.out.println("expectedExpireDate :" + expectedExpireDate + ", actualExpireDate :" + actualExpireDate);
        assertEquals(expectedExpireDate.getTime(), actualExpireDate.getTime());
    }


    private Date parseDate(String dateStr)
    {
        try
        {
            return sdf.parse(dateStr);
        }
        catch (ParseException e)
        {
            fail("Failed to parse date: " + dateStr);
            // This line is never reached; it's just here to satisfy the compiler.
            return null;
        }
    }


    @BeforeEach
    public void setUp()
    {
    }


    @AfterEach
    public void tearDown()
    {
    }


    @Test
    public void testCalculateExpirationDateForDailyBilling()
    {
        // Setup
        Date userStartDate = new GregorianCalendar(2023, Calendar.JANUARY, 1).getTime();
        int accountNumPeriods = 10; // 10 days
        boolean billAnniversary = false;
        int billingDate = 1; // Not used for daily billing
        Date dateStamp = userStartDate;
        // Expected expiration date
        Date expectedExpireDate = new GregorianCalendar(2023, Calendar.JANUARY, 11).getTime();
        // Execute
        Date actualExpireDate = BillingHelper.calculateExpirationDate(userStartDate, 1, accountNumPeriods, billAnniversary, billingDate, dateStamp);
        // Verify
        assertEquals(expectedExpireDate.getTime(), actualExpireDate.getTime());
    }


    @Test
    public void testGetStartOfDay()
    {
        // Setup
        // Midday of March 15, 2023
        Date inputDate = new GregorianCalendar(2023, Calendar.MARCH, 15, 10, 30).getTime();
        int daysToAdd = 1; // Adding one day
        // Expected result is the start of March 16, 2023
        Date expectedDate = new GregorianCalendar(2023, Calendar.MARCH, 16).getTime();
        // Execute
        Date actualDate = BillingHelper.getStartOfDay(inputDate, daysToAdd);
        // Verify
        assertEquals(expectedDate.getTime(), actualDate.getTime());
    }


    @Test
    public void testCalculateExpirationDateForDailyBilling_SingleDay()
    {
        testCalculateExpirationDateGeneric(1, 1, "2023-01-01", "2023-01-02");
    }


    // 1. Daily (accountPeriod = 1)
    @Test
    public void testCalculateExpirationDateForDailyBilling_MultipleDays()
    {
        testCalculateExpirationDateGeneric(1, 10, "2023-01-01", "2023-01-11");
    }


    @Test
    public void testCalculateExpirationDateForWeeklyBilling_StartOfWeek()
    {
        // Assuming Monday start of the week
        testCalculateExpirationDateGeneric(2, 1, "2023-01-02", "2023-01-08");
    }


    // 2. Weekly (accountPeriod = 2)
    @Test
    public void testCalculateExpirationDateForWeeklyBilling_MidOfWeek()
    {
        // Starting from Wednesday
        testCalculateExpirationDateGeneric(2, 2, "2023-01-04", "2023-01-18");
    }


    // 3. Monthly (accountPeriod = 3)
    @Test
    public void testCalculateExpirationDateForMonthlyBilling_SingleMonth()
    {
        testCalculateExpirationDateGeneric(3, 1, "2023-01-15", "2023-01-31");
    }


    @Test
    public void testCalculateExpirationDateForMonthlyBilling_SingleMonth_StartOfTheMonth()
    {
        testCalculateExpirationDateGeneric(3, 1, "2023-01-01", "2023-01-31");
    }


    @Test
    public void testCalculateExpirationDateForMonthlyBilling_MultipleMonths()
    {
        // Handling end of month
        testCalculateExpirationDateGeneric(3, 3, "2023-01-31", "2023-04-30");
    }


    @Test
    public void testCalculateExpirationDateForMonthlyBilling_SingleMonth_Anniversary()
    {
        testCalculateExpirationDateGeneric(3, 1, "2023-01-15", "2023-02-15", true, 1);
    }


    // 4. Semi-Annually (accountPeriod = 4)
    @Test
    public void testCalculateExpirationDateForSemiAnnuallyBilling_MidYear()
    {
        testCalculateExpirationDateGeneric(4, 1, "2023-06-15", "2023-12-15");
    }


    @Test
    public void testCalculateExpirationDateForSemiAnnuallyBilling_EndOfYear()
    {
        testCalculateExpirationDateGeneric(4, 2, "2023-07-01", "2024-07-01");
    }


    // 5. Annually (accountPeriod = 5)
    @Test
    public void testCalculateExpirationDateForAnnuallyBilling()
    {
        testCalculateExpirationDateGeneric(5, 1, "2023-01-01", "2024-01-01");
    }


    @Test
    public void testCalculateExpirationDateForAnnuallyBilling_LeapYear()
    {
        // Handling leap year
        testCalculateExpirationDateGeneric(5, 1, "2024-02-29", "2025-02-28");
    }


    // 6. Quarterly (accountPeriod = 6)
    @Test
    public void testCalculateExpirationDateForQuarterlyBilling_StartingMidQuarter()
    {
        testCalculateExpirationDateGeneric(6, 1, "2023-02-15", "2023-05-15");
    }


    @Test
    public void testCalculateExpirationDateForQuarterlyBilling_MultipleQuarters()
    {
        // Full year, but quarterly
        testCalculateExpirationDateGeneric(6, 4, "2023-01-01", "2024-01-01");
    }
}
