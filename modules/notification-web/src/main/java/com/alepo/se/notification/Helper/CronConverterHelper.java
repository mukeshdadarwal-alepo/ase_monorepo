package com.alepo.se.notification.Helper;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.CronExpressionExt;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Helper class for converting Quartz-format cron expressions between time zones.
 *
 * This helper provides the ability to compute the next execution time of a cron in a
 * source time zone and translate the cron fields so that the equivalent schedule is
 * represented in a target time zone. Core scheduling logic remains unchanged; only
 * logging and structure adhere to legacy standards.
 *
 * @author mukesh.dadarwal
 *
 */
public class CronConverterHelper
{

    private static final Logger LOGGER = LoggerFactory.getLogger(CronConverterHelper.class);


    /**
     * convertCron converts a Quartz-format cron expression from a source time zone to a
     * target time zone.
     *
     * This method parses the provided cron with the {@code currentTimeZone}, determines
     * the next execution time, and adjusts non-interval fields so the resulting cron
     * fires at the equivalent instant in {@code targetTimeZone}.
     *
     * @param cronExpression the input cron expression (e.g., "0 10 2 * * ?")
     * @param currentTimeZone the source time zone (e.g.,
     *            {@code TimeZone.getTimeZone("Asia/Kolkata")})
     * @param targetTimeZone the target time zone (e.g.,
     *            {@code TimeZone.getTimeZone("UTC")})
     * @return a valid Quartz-format cron string in the target time zone, or the original
     *         cron expression if conversion fails
     */
    public static String convertCron(String cronExpression, TimeZone currentTimeZone, TimeZone targetTimeZone)
    {
        boolean enabled = GetterUtil.getBoolean(SystemConfigurationsLocalServiceUtil.get("timezone.conversion.enabled"));
        if (!enabled)
        {
            return cronExpression;
        }
        LOGGER.info("Starting cron conversion: {} from {} to {}", cronExpression, currentTimeZone != null ? currentTimeZone.getID() : "null",
                targetTimeZone != null ? targetTimeZone.getID() : "null");
        if (cronExpression == null || cronExpression.trim().isEmpty())
        {
            LOGGER.error("Cron expression is null or empty");
            return cronExpression;
        }
        if (currentTimeZone == null || targetTimeZone == null)
        {
            LOGGER.error("Time zone is null: currentTimeZone={}, targetTimeZone={}", currentTimeZone, targetTimeZone);
            return cronExpression;
        }
        try
        {
            String[] parts = cronExpression.split(" ");
            if (parts.length != 6 && parts.length != 7)
            {
                LOGGER.error("Invalid cron expression: expected 6 or 7 fields, found {}", parts.length);
                return cronExpression;
            }
            LOGGER.info("Input cron expression validated: {}", cronExpression);
            CronExpressionExt cron = new CronExpressionExt(cronExpression);
            cron.setTimeZone(currentTimeZone);
            LOGGER.info("Cron expression parsed with time zone: {}", currentTimeZone.getID());
            Date referenceDate = new Date();
            Date nextFireTime = cron.getNextValidTimeAfter(referenceDate);
            if (nextFireTime == null)
            {
                LOGGER.error("No next fire time found for cron: {}", cronExpression);
                return cronExpression;
            }
            LOGGER.info("Next fire time calculated: {}", nextFireTime);
            ZoneId currentZoneId = currentTimeZone.toZoneId();
            ZoneId targetZoneId = targetTimeZone.toZoneId();
            ZonedDateTime sourceDateTime = ZonedDateTime.ofInstant(nextFireTime.toInstant(), currentZoneId);
            ZonedDateTime targetDateTime = sourceDateTime.withZoneSameInstant(targetZoneId);
            LOGGER.info("Converted time from {} ({}) to {} ({})", sourceDateTime, currentZoneId, targetDateTime, targetZoneId);
            String seconds = parts[0];
            String minute = parts[1];
            String hour = parts[2];
            String dayOfMonth = parts[3];
            String month = parts[4];
            String dayOfWeek = parts[5];
            String year = parts.length == 7 ? parts[6] : "*";
            LOGGER.info("Cron components extracted: seconds={}, minute={}, hour={}, dayOfMonth={}, month={}, dayOfWeek={}, year={}", seconds, minute,
                    hour, dayOfMonth, month, dayOfWeek, year);
            if (!minute.equals("*") && !minute.contains("/"))
            {
                minute = String.valueOf(targetDateTime.getMinute());
                LOGGER.info("Adjusted minute to: {}", minute);
            }
            if (!hour.equals("*") && !hour.contains("/"))
            {
                hour = String.valueOf(targetDateTime.getHour());
                LOGGER.info("Adjusted hour to: {}", hour);
            }
            if (!dayOfMonth.equals("*") && !dayOfMonth.equals("?") && !dayOfMonth.contains("/"))
            {
                int dayShift = targetDateTime.getDayOfMonth() - sourceDateTime.getDayOfMonth();
                if (dayOfMonth.contains("-"))
                {
                    String[] range = dayOfMonth.split("-");
                    int start = Integer.parseInt(range[0]) + dayShift;
                    int end = Integer.parseInt(range[1]) + dayShift;
                    start = Math.max(1, Math.min(31, start));
                    end = Math.max(1, Math.min(31, end));
                    dayOfMonth = start + "-" + end;
                    LOGGER.info("Adjusted day-of-month range from {} to {}", parts[3], dayOfMonth);
                }
                else if (dayOfMonth.contains(","))
                {
                    dayOfMonth = Arrays.stream(dayOfMonth.split(",")).mapToInt(Integer::parseInt)
                            .map(day -> Math.max(1, Math.min(31, day + dayShift))).distinct().sorted().mapToObj(String::valueOf)
                            .collect(Collectors.joining(","));
                    LOGGER.info("Adjusted day-of-month list from {} to {}", parts[3], dayOfMonth);
                }
                else
                {
                    dayOfMonth = String.valueOf(Math.max(1, Math.min(31, targetDateTime.getDayOfMonth())));
                    LOGGER.info("Adjusted day-of-month to: {}", dayOfMonth);
                }
            }
            if (!month.equals("*") && !month.contains("/"))
            {
                month = String.valueOf(targetDateTime.getMonthValue());
                LOGGER.info("Adjusted month to: {}", month);
            }
            if (!dayOfWeek.equals("?") && !dayOfWeek.equals("*"))
            {
                int dayShift = targetDateTime.getDayOfWeek().getValue() - sourceDateTime.getDayOfWeek().getValue();
                if (dayShift != 0)
                {
                    if (dayOfWeek.contains("-"))
                    {
                        String[] range = dayOfWeek.split("-");
                        String startDay = range[0].matches("\\d+") ? toDayName(Integer.parseInt(range[0])) : range[0];
                        String endDay = range[1].matches("\\d+") ? toDayName(Integer.parseInt(range[1])) : range[1];
                        String[] days = expandDayOfWeekRange(startDay, endDay);
                        dayOfWeek = Arrays.stream(days).map(day -> shiftDayOfWeek(day, dayShift)).distinct().sorted()
                                .collect(Collectors.joining(","));
                        LOGGER.info("Adjusted day-of-week range from {} to {}", parts[5], dayOfWeek);
                    }
                    else
                    {
                        String[] days = dayOfWeek.split(",");
                        dayOfWeek = Arrays.stream(days).map(day -> day.matches("\\d+") ? toDayName(Integer.parseInt(day)) : day)
                                .map(day -> shiftDayOfWeek(day, dayShift)).distinct().sorted().collect(Collectors.joining(","));
                        LOGGER.info("Adjusted day-of-week list from {} to {}", parts[5], dayOfWeek);
                    }
                }
            }
            String result = parts.length == 7
                    ? String.format("%s %s %s %s %s %s %s", seconds, minute, hour, dayOfMonth, month, dayOfWeek, year)
                    : String.format("%s %s %s %s %s %s", seconds, minute, hour, dayOfMonth, month, dayOfWeek);
            LOGGER.info("Cron conversion successful: {} -> {}", cronExpression, result);
            return result;
        }
        catch (Throwable t)
        {
            LOGGER.error("Unexpected error during cron conversion: {}", t.getMessage());
            return cronExpression;
        }
    }


    /**
     * toDayName maps numeric day-of-week (1-7) to Quartz day names (MON-SUN).
     *
     * @param dayNumber the numeric day where 1=MON ... 7=SUN
     * @return the three-letter Quartz day abbreviation, defaults to MON for invalid
     *         values
     */
    private static String toDayName(int dayNumber)
    {
        if (dayNumber >= 1 && dayNumber <= 7)
        {
            return DAY_NAME_ARRAY[dayNumber];
        }
        LOGGER.warn("Invalid day number: {}, defaulting to MON", dayNumber);
        return "MON";
    }


    /**
     * shiftDayOfWeek shifts a day of the week by the given day shift.
     *
     * @param day the source three-letter day abbreviation (e.g., MON)
     * @param dayShift the shift to apply, positive or negative
     * @return the shifted three-letter day abbreviation
     */
    private static String shiftDayOfWeek(String day, int dayShift)
    {
        int dayIndex = DAY_NAMES_CSV.indexOf(day) / 4;
        if (dayIndex == -1)
        {
            LOGGER.warn("Invalid day of week: {}, defaulting to MON", day);
            return "MON";
        }
        int newDayIndex = (dayIndex + dayShift + 7) % 7;
        return DAY_NAMES_CSV.substring(newDayIndex * 4, newDayIndex * 4 + 3);
    }


    /**
     * expandDayOfWeekRange expands a day-of-week range (e.g., MON-FRI) into individual
     * days.
     *
     * @param startDay the start day (three-letter abbreviation)
     * @param endDay the end day (three-letter abbreviation)
     * @return an array of three-letter day abbreviations representing the inclusive range
     */
    private static String[] expandDayOfWeekRange(String startDay, String endDay)
    {
        int startIndex = DAY_NAMES_CSV.indexOf(startDay) / 4;
        int endIndex = DAY_NAMES_CSV.indexOf(endDay) / 4;
        if (startIndex == -1 || endIndex == -1)
        {
            LOGGER.warn("Invalid day-of-week range: {}-{}, defaulting to MON", startDay, endDay);
            return new String[]{"MON"};
        }
        if (endIndex < startIndex)
        {
            endIndex += 7;
        }
        String[] days = new String[endIndex - startIndex + 1];
        for (int i = 0; i < days.length; i++)
        {
            days[i] = DAY_NAMES_CSV.substring(((startIndex + i) % 7) * 4, ((startIndex + i) % 7) * 4 + 3);
        }
        return days;
    }

    private static final String DAY_NAMES_CSV = "MON,TUE,WED,THU,FRI,SAT,SUN";
    private static final String[] DAY_NAME_ARRAY = {"", "MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN"};
}