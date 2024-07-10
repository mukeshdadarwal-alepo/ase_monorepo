package com.alepo.se.utils.constants;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeSet;


/**
 * The CronExpressionExt class represents a cron expression and provides functionality to
 * determine the next scheduled time. It implements Serializable and Cloneable to allow
 * cron expressions to be serialized and cloned.
 *
 * @AIGeneratedComment.
 *
 * @author lovish.kalra
 */
public class CronExpressionExt implements Serializable, Cloneable
{

    private static final long serialVersionUID = 12423409423L;
    protected static final int SECOND = 0;
    protected static final int MINUTE = 1;
    protected static final int HOUR = 2;
    protected static final int DAY_OF_MONTH = 3;
    protected static final int MONTH = 4;
    protected static final int DAY_OF_WEEK = 5;
    protected static final int YEAR = 6;
    protected static final int ALL_SPEC_INT = 99;
    protected static final int NO_SPEC_INT = 98;
    protected static final Integer ALL_SPEC = Integer.valueOf(ALL_SPEC_INT);
    protected static final Integer NO_SPEC = Integer.valueOf(NO_SPEC_INT);
    /**
     * A static map to associate month names with their integer values. Initialized with a
     * capacity of 20 entries.
     *
     * @AIGeneratedComment.
     */
    protected static final Map<String, Integer> monthMap = new HashMap<>(20);
    /**
     * A static map to associate day names with their integer values. Initialized with a
     * capacity of 60 entries.
     *
     * @AIGeneratedComment.
     */
    protected static final Map<String, Integer> dayMap = new HashMap<>(60);
    private final String cronExpression;
    private TimeZone timeZone = null;
    protected transient TreeSet<Integer> seconds;
    protected transient TreeSet<Integer> minutes;
    protected transient TreeSet<Integer> hours;
    protected transient TreeSet<Integer> daysOfMonth;
    protected transient TreeSet<Integer> months;
    protected transient TreeSet<Integer> daysOfWeek;
    protected transient TreeSet<Integer> years;
    protected transient boolean lastdayOfWeek = false;
    protected transient int nthdayOfWeek = 0;
    protected transient boolean lastdayOfMonth = false;
    protected transient boolean nearestWeekday = false;
    protected transient int lastdayOffset = 0;
    public static final int MAX_YEAR = Calendar.getInstance().get(Calendar.YEAR) + 100;
    static
    {
        monthMap.put("JAN", 0);
        monthMap.put("FEB", 1);
        monthMap.put("MAR", 2);
        monthMap.put("APR", 3);
        monthMap.put("MAY", 4);
        monthMap.put("JUN", 5);
        monthMap.put("JUL", 6);
        monthMap.put("AUG", 7);
        monthMap.put("SEP", 8);
        monthMap.put("OCT", 9);
        monthMap.put("NOV", 10);
        monthMap.put("DEC", 11);
        dayMap.put("SUN", 1);
        dayMap.put("MON", 2);
        dayMap.put("TUE", 3);
        dayMap.put("WED", 4);
        dayMap.put("THU", 5);
        dayMap.put("FRI", 6);
        dayMap.put("SAT", 7);
    }


    /**
     * Constructs a new CronExpressionExt object with the specified cron expression
     * string.
     *
     * @param cronExpression The cron expression string to build the CronExpressionExt
     *            object.
     * @throws ParseException if the cron expression string is invalid.
     *
     * @AIGeneratedComment.
     */
    public CronExpressionExt(String cronExpression) throws ParseException
    {
        if (cronExpression == null)
        {
            throw new IllegalArgumentException("cronExpression cannot be null");
        }
        this.cronExpression = cronExpression.toUpperCase(Locale.US);
        buildExpression(this.cronExpression);
    }


    /**
     * Retrieves the next valid time after the specified date according to the cron
     * expression.
     *
     * @param date The Date object from which to calculate the next valid time.
     * @return The next valid Date according to the cron expression, or null if there is
     *         no next valid time.
     *
     * @AIGeneratedComment.
     */
    public Date getNextValidTimeAfter(Date date)
    {
        return getTimeAfter(date);
    }


    /**
     * Calculates the next valid time after the given date that satisfies the cron
     * expression.
     *
     * @param afterTime The Date object from which to start the search for the next valid
     *            time.
     * @return The next valid Date that satisfies the cron expression, or null if no such
     *         time exists.
     *
     * @AIGeneratedComment.
     */
    public Date getTimeAfter(Date afterTime)
    {
        Calendar cl = new GregorianCalendar(getTimeZone());
        afterTime = new Date(afterTime.getTime() + 1000L);
        cl.setTime(afterTime);
        cl.set(Calendar.MILLISECOND, 0);
        boolean gotOne = false;
        while (!gotOne)
        {
            if (cl.get(Calendar.YEAR) > 2999)
            {
                return null;
            }
            SortedSet<Integer> st;
            int t;
            int sec = cl.get(Calendar.SECOND);
            int min = cl.get(Calendar.MINUTE);
            // Evaluate seconds
            st = seconds.tailSet(sec);
            if (st.size() != 0)
            {
                sec = st.first();
            }
            else
            {
                sec = seconds.first();
                min++;
                cl.set(Calendar.MINUTE, min);
            }
            cl.set(Calendar.SECOND, sec);
            min = cl.get(Calendar.MINUTE);
            int hr = cl.get(Calendar.HOUR_OF_DAY);
            t = -1;
            // Evaluate minutes
            st = minutes.tailSet(min);
            if (st.size() != 0)
            {
                t = min;
                min = st.first();
            }
            else
            {
                min = minutes.first();
                hr++;
            }
            if (min != t)
            {
                cl.set(Calendar.SECOND, 0);
                cl.set(Calendar.MINUTE, min);
                setCalendarHour(cl, hr);
                continue;
            }
            cl.set(Calendar.MINUTE, min);
            hr = cl.get(Calendar.HOUR_OF_DAY);
            int day = cl.get(Calendar.DAY_OF_MONTH);
            t = -1;
            // Evaluate hours
            st = hours.tailSet(hr);
            if (st.size() != 0)
            {
                t = hr;
                hr = st.first();
            }
            else
            {
                hr = hours.first();
                day++;
            }
            if (hr != t)
            {
                cl.set(Calendar.SECOND, 0);
                cl.set(Calendar.MINUTE, 0);
                cl.set(Calendar.DAY_OF_MONTH, day);
                setCalendarHour(cl, hr);
                continue;
            }
            cl.set(Calendar.HOUR_OF_DAY, hr);
            day = cl.get(Calendar.DAY_OF_MONTH);
            int mon = cl.get(Calendar.MONTH) + 1;
            // Test if day of month is set
            if ((daysOfMonth.size() != 0 && !daysOfMonth.contains(ALL_SPEC_INT)) && !daysOfMonth.contains(NO_SPEC_INT))
            {
                t = day;
                day = getNextDayOfMonth(cl, daysOfMonth);
                if (day != t || mon != cl.get(Calendar.MONTH) + 1)
                {
                    cl.set(Calendar.SECOND, 0);
                    cl.set(Calendar.MINUTE, 0);
                    cl.set(Calendar.HOUR_OF_DAY, 0);
                    cl.set(Calendar.DAY_OF_MONTH, day);
                    cl.set(Calendar.MONTH, mon - 1);
                    continue;
                }
            }
            else if ((daysOfWeek.size() != 0 && !daysOfWeek.contains(ALL_SPEC_INT)) && !daysOfWeek.contains(NO_SPEC_INT))
            {
                t = day;
                day = getNextDayOfWeek(cl, daysOfWeek);
                if (day != t || mon != cl.get(Calendar.MONTH) + 1)
                {
                    cl.set(Calendar.SECOND, 0);
                    cl.set(Calendar.MINUTE, 0);
                    cl.set(Calendar.HOUR_OF_DAY, 0);
                    cl.set(Calendar.DAY_OF_MONTH, day);
                    cl.set(Calendar.MONTH, mon - 1);
                    continue;
                }
            }
            cl.set(Calendar.DAY_OF_MONTH, day);
            mon = cl.get(Calendar.MONTH) + 1;
            int year = cl.get(Calendar.YEAR);
            t = mon;
            // Evaluate months
            st = months.tailSet(mon);
            if (st.size() != 0)
            {
                t = mon;
                mon = st.first();
            }
            else
            {
                mon = months.first();
                year++;
            }
            if (mon != t)
            {
                cl.set(Calendar.SECOND, 0);
                cl.set(Calendar.MINUTE, 0);
                cl.set(Calendar.HOUR_OF_DAY, 0);
                cl.set(Calendar.DAY_OF_MONTH, 1);
                cl.set(Calendar.MONTH, mon - 1);
                cl.set(Calendar.YEAR, year);
                continue;
            }
            cl.set(Calendar.MONTH, mon - 1);
            // Evaluate years
            st = years.tailSet(year);
            if (st.size() != 0)
            {
                t = year;
                year = st.first();
            }
            else
            {
                return null;
            }
            if (year != t)
            {
                cl.set(Calendar.SECOND, 0);
                cl.set(Calendar.MINUTE, 0);
                cl.set(Calendar.HOUR_OF_DAY, 0);
                cl.set(Calendar.DAY_OF_MONTH, 1);
                cl.set(Calendar.MONTH, 0);
                cl.set(Calendar.YEAR, year);
                continue;
            }
            cl.set(Calendar.YEAR, year);
            gotOne = true;
        }
        return cl.getTime();
    }


    /**
     * Retrieves the time zone associated with this CronExpressionExt instance.
     *
     * @return The current TimeZone object.
     *
     * @AIGeneratedComment.
     */
    public TimeZone getTimeZone()
    {
        if (timeZone == null)
        {
            timeZone = TimeZone.getDefault();
        }
        return timeZone;
    }


    /**
     * Sets the time zone for this CronExpressionExt instance.
     *
     * @param timeZone The TimeZone object to be set.
     *
     * @AIGeneratedComment.
     */
    public void setTimeZone(TimeZone timeZone)
    {
        this.timeZone = timeZone;
    }


    /**
     * Parses the given cron expression string and builds the internal representation of
     * the cron schedule.
     *
     * @param expression The cron expression string to parse.
     * @throws ParseException if the cron expression is invalid.
     *
     * @AIGeneratedComment.
     */
    protected void buildExpression(String expression) throws ParseException
    {
        try
        {
            if (seconds == null)
            {
                seconds = new TreeSet<>();
            }
            if (minutes == null)
            {
                minutes = new TreeSet<>();
            }
            if (hours == null)
            {
                hours = new TreeSet<>();
            }
            if (daysOfMonth == null)
            {
                daysOfMonth = new TreeSet<>();
            }
            if (months == null)
            {
                months = new TreeSet<>();
            }
            if (daysOfWeek == null)
            {
                daysOfWeek = new TreeSet<>();
            }
            if (years == null)
            {
                years = new TreeSet<>();
            }
            int exprOn = 0;
            StringTokenizer exprsTok = new StringTokenizer(expression, " \t", false);
            while (exprsTok.hasMoreTokens() && exprOn <= 6)
            {
                String expr = exprsTok.nextToken().trim();
                if (expr.equals("*"))
                {
                    expr = ALL_SPEC_INT + "";
                }
                else if (expr.equals("?"))
                {
                    expr = NO_SPEC_INT + "";
                }
                StringTokenizer vTok = new StringTokenizer(expr, ",");
                while (vTok.hasMoreTokens())
                {
                    String v = vTok.nextToken();
                    storeExpressionVals(0, v, exprOn);
                }
                exprOn++;
            }
            if (exprOn <= 5)
            {
                throw new ParseException("Unexpected end of expression.", expression.length());
            }
            if (exprOn <= 6)
            {
                storeExpressionVals(0, "*", 6);
            }
        }
        catch (ParseException pe)
        {
            throw pe;
        }
        catch (Exception e)
        {
            throw new ParseException("Illegal cron expression format (" + e.toString() + ")", 0);
        }
    }


    /**
     * Parses and stores the values for a specific cron field from the cron expression
     * string.
     *
     * @param pos The position to start parsing from in the cron expression string.
     * @param s The cron expression string.
     * @param type The cron field type to store the values for.
     * @throws ParseException if the values in the expression are invalid.
     *
     * @AIGeneratedComment.
     */
    protected int storeExpressionVals(int pos, String s, int type) throws ParseException
    {
        int incr = 1;
        int i = skipWhiteSpace(pos, s);
        if (i >= s.length())
        {
            return i;
        }
        char c = s.charAt(i);
        if ((c >= 'A') && (c <= 'Z') && (!s.equals("L")) && (!s.equals("LW")))
        {
            String sub = s.substring(i, i + 3);
            int sval = -1;
            int eval = -1;
            if (type == 4)
            {
                sval = getMonthNumber(sub) + 1;
                if (sval <= 0)
                {
                    throw new ParseException("Invalid Month value: '" + sub + "'", i);
                }
                if (s.length() > i + 3)
                {
                    c = s.charAt(i + 3);
                    if (c == '-')
                    {
                        i += 4;
                        sub = s.substring(i, i + 3);
                        eval = getMonthNumber(sub) + 1;
                        if (eval <= 0)
                        {
                            throw new ParseException("Invalid Month value: '" + sub + "'", i);
                        }
                    }
                }
            }
            else if (type == 5)
            {
                sval = getDayOfWeekNumber(sub);
                if (sval < 0)
                {
                    throw new ParseException("Invalid Day-of-Week value: '" + sub + "'", i);
                }
                if (s.length() > i + 3)
                {
                    c = s.charAt(i + 3);
                    if (c == '-')
                    {
                        i += 4;
                        sub = s.substring(i, i + 3);
                        eval = getDayOfWeekNumber(sub);
                        if (eval < 0)
                        {
                            throw new ParseException("Invalid Day-of-Week value: '" + sub + "'", i);
                        }
                    }
                }
            }
            else
            {
                throw new ParseException("Illegal characters for this position: '" + sub + "'", i);
            }
            if (eval != -1)
            {
                incr = 1;
            }
            addToSet(sval, eval, incr, type);
            return (i + 3);
        }
        if (c == '*' || c == '/')
        {
            if (c == '*' && (i + 1) >= s.length())
            {
                addToSet(ALL_SPEC_INT, -1, incr, type);
                return i + 1;
            }
            else if (c == '/' && ((i + 1) >= s.length() || s.charAt(i + 1) == ' ' || s.charAt(i + 1) == '\t'))
            {
                throw new ParseException("'/' must be followed by an integer.", i);
            }
            else if (c == '*')
            {
                i++;
            }
            c = s.charAt(i);
            if (c == '/')
            {
                i++;
                if (i >= s.length())
                {
                    throw new ParseException("Unexpected end of string.", i);
                }
                incr = getNumericValue(s, i);
                i++;
                if (incr > 10)
                {
                    i++;
                }
                checkIncrementRange(incr, type, i);
            }
            else
            {
                incr = 1;
            }
            addToSet(ALL_SPEC_INT, -1, incr, type);
            return i;
        }
        else if (c >= '0' && c <= '9')
        {
            int val = Integer.parseInt(String.valueOf(c));
            i++;
            if (i >= s.length())
            {
                addToSet(val, -1, -1, type);
            }
            else
            {
                c = s.charAt(i);
                if (c >= '0' && c <= '9')
                {
                    ValueSet vs = getValue(val, s, i);
                    val = vs.value;
                    i = vs.pos;
                }
                i = checkNext(i, s, val, type);
                return i;
            }
        }
        else
        {
            throw new ParseException("Unexpected character: " + c, i);
        }
        return i;
    }


    /**
     * Skips over any white space in the cron expression string starting from a given
     * index.
     *
     * @param i The index to start skipping white space from in the cron expression
     *            string.
     * @param s The cron expression string.
     * @return The index of the first non-white space character after the given index.
     *
     * @AIGeneratedComment.
     */
    protected int skipWhiteSpace(int i, String s)
    {
        for (; i < s.length() && (s.charAt(i) == ' ' || s.charAt(i) == '\t'); i++)
        {
            // do nothing, just skip white space
        }
        return i;
    }


    /**
     * Checks the next value in the cron expression string starting from a given position.
     *
     * @param pos The position to start checking from in the cron expression string.
     * @param s The cron expression string.
     * @param val The current value being checked.
     * @param type The cron field type.
     * @throws ParseException if the next value is invalid.
     *
     * @AIGeneratedComment.
     */
    protected int checkNext(int pos, String s, int val, int type) throws ParseException
    {
        int end = -1;
        int i = pos;
        if (i >= s.length())
        {
            addToSet(val, end, -1, type);
            return i;
        }
        char c = s.charAt(pos);
        if (c == 'L')
        {
            if (type == 5)
            {
                if (val < 1 || val > 7)
                    throw new ParseException("Day-of-Week values must be between 1 and 7", -1);
            }
            else
            {
                throw new ParseException("'L' option is not valid here. (pos=" + i + ")", i);
            }
            TreeSet<Integer> set = getSet(type);
            set.add(val);
            i++;
            return i;
        }
        if (c == '-')
        {
            i++;
            c = s.charAt(i);
            int v = Integer.parseInt(String.valueOf(c));
            end = v;
            i++;
            if (i >= s.length())
            {
                addToSet(val, end, 1, type);
                return i;
            }
            c = s.charAt(i);
            if (c >= '0' && c <= '9')
            {
                ValueSet vs = getValue(v, s, i);
                end = vs.value;
                i = vs.pos;
            }
            if (i < s.length() && ((c = s.charAt(i)) == '/'))
            {
                i++;
                c = s.charAt(i);
                int v2 = Integer.parseInt(String.valueOf(c));
                i++;
                if (i >= s.length())
                {
                    addToSet(val, end, v2, type);
                    return i;
                }
                c = s.charAt(i);
                if (c >= '0' && c <= '9')
                {
                    ValueSet vs = getValue(v2, s, i);
                    int v3 = vs.value;
                    addToSet(val, end, v3, type);
                    i = vs.pos;
                    return i;
                }
                else
                {
                    addToSet(val, end, v2, type);
                    return i;
                }
            }
            else
            {
                addToSet(val, end, 1, type);
                return i;
            }
        }
        if (c == '/')
        {
            i++;
            c = s.charAt(i);
            int v2 = Integer.parseInt(String.valueOf(c));
            i++;
            if (i >= s.length())
            {
                checkIncrementRange(v2, type, i);
                addToSet(val, end, v2, type);
                return i;
            }
            c = s.charAt(i);
            if (c >= '0' && c <= '9')
            {
                ValueSet vs = getValue(v2, s, i);
                int v3 = vs.value;
                checkIncrementRange(v3, type, i);
                addToSet(val, end, v3, type);
                i = vs.pos;
                return i;
            }
            else
            {
                throw new ParseException("Unexpected character '" + c + "' after '/'", i);
            }
        }
        addToSet(val, end, 0, type);
        i++;
        return i;
    }


    /**
     * Retrieves the cron expression that this instance represents.
     *
     * @return The cron expression as a string.
     *
     * @AIGeneratedComment.
     */
    public String getCronExpression()
    {
        return cronExpression;
    }


    /**
     * Converts a month string to its corresponding integer value.
     *
     * @param s The month string (e.g., 'JAN', 'FEB', etc.).
     * @return The integer value corresponding to the month, or -1 if the string is not
     *         recognized.
     *
     * @AIGeneratedComment.
     */
    protected int getMonthNumber(String s)
    {
        Integer integer = monthMap.get(s);
        return (integer == null) ? -1 : integer;
    }


    /**
     * Converts a day of the week string to its corresponding integer value.
     *
     * @param s The day of the week string (e.g., 'SUN', 'MON', etc.).
     * @return The integer value corresponding to the day of the week, or -1 if the string
     *         is not recognized.
     *
     * @AIGeneratedComment.
     */
    protected int getDayOfWeekNumber(String s)
    {
        Integer integer = dayMap.get(s);
        return (integer == null) ? -1 : integer;
    }


    /**
     * Checks if the increment value is within the valid range for the specified cron
     * field type.
     *
     * @param incr The increment value to check.
     * @param type The cron field type (e.g., seconds, minutes, hours, etc.).
     * @param idxPos The position index of the field in the cron expression.
     * @throws ParseException if the increment value is out of range.
     *
     * @AIGeneratedComment.
     */
    protected void checkIncrementRange(int incr, int type, int idxPos) throws ParseException
    {
        if (incr > 59 && (type == 0 || type == 1))
            throw new ParseException("Increment > 60 : " + incr, idxPos);
        if (incr > 23 && (type == 2))
            throw new ParseException("Increment > 24 : " + incr, idxPos);
        if (incr > 31 && (type == 3))
            throw new ParseException("Increment > 31 : " + incr, idxPos);
        if (incr > 7 && (type == 5))
            throw new ParseException("Increment > 7 : " + incr, idxPos);
        if (incr > 12 && (type == 4))
            throw new ParseException("Increment > 12 : " + incr, idxPos);
    }


    /**
     * Adds a range of values to a set associated with a specific cron field type.
     *
     * @param val The start value of the range to add to the set.
     * @param end The end value of the range to add to the set (inclusive).
     * @param incr The increment to apply within the range.
     * @param type The cron field type to which the values are added.
     *
     * @AIGeneratedComment.
     */
    protected void addToSet(int val, int end, int incr, int type)
    {
        TreeSet<Integer> set = getSet(type);
        if (type == 0 || type == 1)
        {
            if ((val < 0 || val > 59 || end > 59) && (val != ALL_SPEC_INT))
                throw new IllegalArgumentException("Minute and Second values must be between 0 and 59");
        }
        else if (type == 2)
        {
            if ((val < 0 || val > 23 || end > 23) && (val != ALL_SPEC_INT))
                throw new IllegalArgumentException("Hour values must be between 0 and 23");
        }
        else if (type == 3)
        {
            if ((val < 1 || val > 31 || end > 31) && (val != ALL_SPEC_INT) && (val != NO_SPEC_INT))
                throw new IllegalArgumentException("Day of month values must be between 1 and 31");
        }
        else if (type == 4)
        {
            if ((val < 1 || val > 12 || end > 12) && (val != ALL_SPEC_INT))
                throw new IllegalArgumentException("Month values must be between 1 and 12");
        }
        else if (type == 5)
        {
            if ((val < 1 || val > 7 || end > 7) && (val != ALL_SPEC_INT) && (val != NO_SPEC_INT))
                throw new IllegalArgumentException("Day-of-Week values must be between 1 and 7");
        }
        if ((incr == 0 || incr == -1) && val != ALL_SPEC_INT)
        {
            if (val != -1)
                set.add(val);
            else
                set.add(NO_SPEC);
            return;
        }
        int startAt = val;
        int stopAt = end;
        if (val == ALL_SPEC_INT && incr <= 0)
        {
            incr = 1;
            set.add(ALL_SPEC); // put in a marker, but also fill values
        }
        if (type == 0 || type == 1)
        {
            if (stopAt == -1)
                stopAt = 59;
            if (startAt == -1 || startAt == ALL_SPEC_INT)
                startAt = 0;
        }
        else if (type == 2)
        {
            if (stopAt == -1)
                stopAt = 23;
            if (startAt == -1 || startAt == ALL_SPEC_INT)
                startAt = 0;
        }
        else if (type == 3)
        {
            if (stopAt == -1)
                stopAt = 31;
            if (startAt == -1 || startAt == ALL_SPEC_INT)
                startAt = 1;
        }
        else if (type == 4)
        {
            if (stopAt == -1)
                stopAt = 12;
            if (startAt == -1 || startAt == ALL_SPEC_INT)
                startAt = 1;
        }
        else if (type == 5)
        {
            if (stopAt == -1)
                stopAt = 7;
            if (startAt == -1 || startAt == ALL_SPEC_INT)
                startAt = 1;
        }
        else if (type == 6)
        {
            if (stopAt == -1)
                stopAt = 2099;
            if (startAt == -1 || startAt == ALL_SPEC_INT)
                startAt = 1970;
        }
        // if the end of the range is before the start, then we need to overflow into
        // the next day, month etc. This is done by adding the maximum amount for that
        // type, and using modulus max to determine the value being added.
        int max = -1;
        if (stopAt < startAt)
        {
            switch (type)
            {
                case 0 :
                case 1 :
                    max = 60;
                    break;
                case 2 :
                    max = 24;
                    break;
                case 3 :
                    max = 31;
                    break;
                case 4 :
                    max = 12;
                    break;
                case 5 :
                    max = 7;
                    break;
                case 6 :
                    throw new IllegalArgumentException("Start year must be less than stop year");
                default :
                    throw new IllegalArgumentException("Unexpected type encountered");
            }
            stopAt += max;
        }
        for (int i = startAt; i <= stopAt; i += incr)
        {
            if (max == -1)
            {
                // ie: there's no max to overflow over
                set.add(i);
            }
            else
            {
                // take the modulus to get the real value
                int i2 = i % max;
                // 1-indexed ranges should not include 0, and should include their max
                if (i2 == 0 && (type == 4 || type == 5 || type == 3))
                {
                    i2 = max;
                }
                set.add(i2);
            }
        }
    }


    /**
     * Retrieves a sorted set of integers that represent the allowed values for a given
     * cron field type.
     *
     * @param type The cron field type (e.g., seconds, minutes, hours, etc.)
     * @return A TreeSet of integers representing allowed values for the specified type.
     *
     * @AIGeneratedComment.
     */
    protected TreeSet<Integer> getSet(int type)
    {
        switch (type)
        {
            case 0 :
                return seconds;
            case 1 :
                return minutes;
            case 2 :
                return hours;
            case 3 :
                return daysOfMonth;
            case 4 :
                return months;
            case 5 :
                return daysOfWeek;
            case 6 :
                return years;
            default :
                return null;
        }
    }


    /**
     * Extracts a ValueSet from the provided string, starting at the specified index,
     * based on a given integer value. This method is typically used to parse and store a
     * set of values from a formatted string.
     *
     * @param v The integer value used as part of the extraction logic.
     * @param s The string to extract the ValueSet from.
     * @param i The index in the string at which to begin extraction.
     * @return A ValueSet object containing the extracted values.
     *
     * @AIGeneratedComment.
     */
    protected ValueSet getValue(int v, String s, int i)
    {
        /**
         * Initializes a new StringBuilder with the string representation of the provided
         * integer value. This is often used to perform operations or manipulations on the
         * string representation of a number.
         *
         * @AIGeneratedComment.
         */
        StringBuilder s1 = new StringBuilder(String.valueOf(v));
        char c = s.charAt(i);
        while (c >= '0' && c <= '9')
        {
            s1.append(c);
            i++;
            if (i >= s.length())
            {
                break;
            }
            c = s.charAt(i);
        }
        ValueSet val = new ValueSet();
        val.pos = (i < s.length()) ? i : i + 1;
        val.value = Integer.parseInt(s1.toString());
        return val;
    }


    /**
     * Retrieves the numeric value of the character at the specified index in a string.
     * This method is typically used to convert a digit character into its numerical
     * equivalent.
     *
     * @param s The string containing the character.
     * @param i The index of the character in the string.
     * @return The numeric value of the character, or -1 if the character is not a digit.
     *
     * @AIGeneratedComment.
     */
    protected int getNumericValue(String s, int i)
    {
        int endOfVal = findNextWhiteSpace(i, s);
        String val = s.substring(i, endOfVal);
        return Integer.parseInt(val);
    }


    /**
     * Locates the index of the next whitespace character in a string starting from a
     * given index. This method is used for parsing tasks where the separation of tokens
     * in a string is determined by whitespace.
     *
     * @param i The index to start the search from.
     * @param s The string in which to search for whitespace.
     * @return The index of the next whitespace character, or -1 if no whitespace is found
     *         after the given index.
     *
     * @AIGeneratedComment.
     */
    protected int findNextWhiteSpace(int i, String s)
    {
        for (; i < s.length() && (s.charAt(i) != ' ' || s.charAt(i) != '\t'); i++)
        {
            // do nothing, just increment
        }
        return i;
    }


    /**
     * Sets the hour for the given calendar instance. This method is used to adjust the
     * calendar to a specific hour without changing the minutes, seconds, and milliseconds
     * fields.
     *
     * @param cal The calendar instance to be adjusted.
     * @param hour The hour to set on the given calendar instance.
     *
     * @AIGeneratedComment.
     */
    protected void setCalendarHour(Calendar cal, int hour)
    {
        cal.set(Calendar.HOUR_OF_DAY, hour);
        if (cal.get(Calendar.HOUR_OF_DAY) != hour && hour != 24)
        {
            cal.set(Calendar.HOUR_OF_DAY, hour + 1);
        }
    }


    /**
     * Determines the next valid day of the week based on the provided calendar instance
     * and set of possible days. This method is used to calculate the next occurrence of
     * an event that repeats on specific days of the week.
     *
     * @param cal The calendar instance representing the current date and time.
     * @param daysOfWeek A TreeSet of integers representing the possible days of the week
     *            for the event to occur.
     * @return The next valid day of the week as an integer, or -1 if no valid day is
     *         found.
     *
     * @AIGeneratedComment.
     */
    protected int getNextDayOfWeek(Calendar cal, TreeSet<Integer> daysOfWeek)
    {
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        SortedSet<Integer> sortedSet = daysOfWeek.tailSet(dayOfWeek);
        if (sortedSet.size() > 0)
        {
            return sortedSet.first();
        }
        return daysOfWeek.first();
    }


    /**
     * Determines the next valid day of the month based on the provided calendar instance
     * and set of possible days. This method is used to calculate the next occurrence of
     * an event that repeats on specific days of the month.
     *
     * @param cal The calendar instance representing the current date and time.
     * @param daysOfMonth A TreeSet of integers representing the possible days of the
     *            month for the event to occur.
     * @return The next valid day of the month as an integer, or -1 if no valid day is
     *         found.
     *
     * @AIGeneratedComment.
     */
    protected int getNextDayOfMonth(Calendar cal, TreeSet<Integer> daysOfMonth)
    {
        int dayOfMonth = cal.get(Calendar.DAY_OF_MONTH);
        SortedSet<Integer> sortedSet = daysOfMonth.tailSet(dayOfMonth);
        if (sortedSet.size() > 0)
        {
            return sortedSet.first();
        }
        return daysOfMonth.first();
    }


    /**
     * Determines whether the specified year is a leap year. A leap year occurs every 4
     * years to add an extra day to February, which compensates for the approximately
     * 365.25 days that make up a solar year.
     *
     * @param year The year to check for leap year status.
     * @return True if the year is a leap year, false otherwise.
     *
     * @AIGeneratedComment.
     */
    protected boolean isLeapYear(int year)
    {
        return ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0));
    }


    /**
     * Calculates the last day of the specified month and year. This method takes into
     * account variations such as leap years when calculating the last day of February.
     *
     * @param monthNum The numeric representation of the month (1-12).
     * @param year The year to consider for the calculation.
     * @return The last day of the month as an integer.
     *
     * @AIGeneratedComment.
     */
    protected int getLastDayOfMonth(int monthNum, int year)
    {
        switch (monthNum)
        {
            case 1 :
                return 31;
            case 2 :
                return (isLeapYear(year)) ? 29 : 28;
            case 3 :
                return 31;
            case 4 :
                return 30;
            case 5 :
                return 31;
            case 6 :
                return 30;
            case 7 :
                return 31;
            case 8 :
                return 31;
            case 9 :
                return 30;
            case 10 :
                return 31;
            case 11 :
                return 30;
            case 12 :
                return 31;
            default :
                throw new IllegalArgumentException("Illegal month number: " + monthNum);
        }
    }

    /**
     * The ValueSet class is a private helper class used to store and manage a set of
     * values. It is typically used within the enclosing class to maintain a collection of
     * related data points that need to be accessed or manipulated together.
     *
     * @AIGeneratedComment.
     *
     * @author lovish.kalra
     */
    private class ValueSet
    {

        public int value;
        public int pos;
    }
}
