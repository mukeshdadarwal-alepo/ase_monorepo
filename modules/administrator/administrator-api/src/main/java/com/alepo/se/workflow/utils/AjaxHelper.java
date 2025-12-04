package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.dao.orm.Criterion;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Junction;
import com.liferay.portal.kernel.dao.orm.Property;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.TextFormatter;

import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.zone.ZoneRulesException;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;


/**
 * The AjaxHelper class is a utility class that provides methods to send asynchronous HTTP
 * requests. It encapsulates the complexity of making AJAX calls and is typically used to
 * improve the user interface by updating it asynchronously as data is processed in the
 * background. This class may contain methods for various HTTP methods like GET, POST,
 * PUT, DELETE and handle the construction and sending of requests, as well as processing
 * of responses.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AjaxHelper
{

    private static final Log LOGGER = LogFactoryUtil.getLog(AjaxHelper.class);
    public static String DATABASE_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static String OBJECT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss.S";
    //
    public static String ORACLE_TO_MARIADB_DATE_FORMAT = "MMM dd, yyyy HH:mm:ss";
    public static String ORACLE_TO_JAVA_DATE_FORMAT = "dd-MMM-yyyy HH:mm:ss";
    public static final String SERVICE_PACKAGE = "com.alepo.se.administrator.service.";
    //
    private static final String MARIADB_DATE_FORMAT_TO_CONVERT_DATE_TO_STR = "%M %d, %Y %H:%i:%s";
    private static final String ORACLE_DATE_FORMAT_TO_CONVERT_DATE_TO_STR = "dd-Mon-yyyy HH24:MI:SS";
    /**
     * Defines the date format used for SQL database operations. This format is consistent
     * with the standard SQL datetime format, which is often required when interacting
     * with databases. The pattern "yyyy-MM-dd HH:mm:ss" is used to ensure compatibility
     * with SQL datetime data types.
     *
     * @AIGeneratedComment.
     */
    // TODO: this needs to be fixed by checking the commits in 11.3.6.10
    private static final DateFormat SQL_DABABASE_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    public static TreeMap<String, String> getMiscMap()
    {
        return (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "Misc");
    }


    public static String getGlobalDateFormat()
    {
        return GetterUtil.getString(getMiscMap().get("admin.date.format")).trim();
    }


    public static String getGlobalTimeFormat()
    {
        return GetterUtil.getString(getMiscMap().get("admin.time.format")).trim();
    }


    public static String getApiDateFormat()
    {
        return GetterUtil.getString(getMiscMap().get("api.date.format"), getGlobalDateFormat());
    }


    public static String getApiTimeFormat()
    {
        return GetterUtil.getString(getMiscMap().get("api.time.format"), getGlobalTimeFormat());
    }


    public static String getConfigDateFormat()
    {
        return getGlobalDateFormat() + StringPool.SPACE + getGlobalTimeFormat();
    }


    /**
     * Builds a Criterion object based on the provided search condition, property, and
     * value. A Criterion is typically used in ORM frameworks to represent a single clause
     * in a database query. This method simplifies the creation of such criteria for query
     * building purposes.
     *
     * @param searchCondition The condition under which the property should be evaluated.
     * @param property The property to be evaluated.
     * @param value The value against which the property should be compared.
     * @return A Criterion object representing the specified condition and value for the
     *         property.
     *
     * @AIGeneratedComment.
     */
    public static Criterion getCriteria(String searchCondition, Property property, Object value)
    {
        try
        {
            LOGGER.info("searchCondition : " + searchCondition + " property:  " + property.toString() + " value :: " + value);
            Method m = null;
            if ((StringUtils.isEmpty(searchCondition) || searchCondition.equalsIgnoreCase(StringPoolExt.LIKE)) && value instanceof String)
            {
                m = Property.class.getMethod(StringPoolExt.LIKE, Object.class);
                return (Criterion) m.invoke(property, StringPool.PERCENT + value + StringPool.PERCENT);
            }
            else if ((StringUtils.isEmpty(searchCondition) || searchCondition.equalsIgnoreCase(StringPoolExt.LIKE)) && !(value instanceof String))
            {
                m = Property.class.getMethod(StringPoolExt.EQ, Object.class);
                return (Criterion) m.invoke(property, value);
            }
            else if (searchCondition.equals(StringPoolExt.EQ) || searchCondition.equals(StringPoolExt.LIKE)
                    || searchCondition.equals(StringPoolExt.LE) || searchCondition.equals(StringPoolExt.GE)
                    || searchCondition.equals(StringPoolExt.NE) || searchCondition.equals(StringPoolExt.GT)
                    || searchCondition.equals(StringPoolExt.LT))
            {
                m = Property.class.getMethod(searchCondition, Object.class);
            }
            else if (searchCondition.equals(StringPoolExt.IN))
            {
                m = Property.class.getMethod(searchCondition, Collection.class);
            }
            else
            {
                LOGGER.warn("invalid search condition=" + searchCondition + " for Property=" + property.toString() + " value=" + value);
            }
            if (m == null)
            {
                return null;
            }
            else
            {
                return (Criterion) m.invoke(property, value);
            }
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Maps a search condition to its corresponding SQL operator. This method is used to
     * translate user-friendly search conditions into SQL syntax for query construction.
     *
     * @param searchCondition The search condition to be translated.
     * @return The SQL operator as a string corresponding to the input search condition.
     *
     * @AIGeneratedComment.
     */
    public static String getSQLOperator(String searchCondition)
    {
        if (searchCondition.equalsIgnoreCase(StringPoolExt.IN))
        {
            return StringPoolExt.IN;
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.EQ))
        {
            return StringPool.EQUAL;
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.NE))
        {
            return "<>";
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.LT))
        {
            return "<";
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.LE) || searchCondition.equalsIgnoreCase(StringPoolExt.LTE))
        {
            return "<=";
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.GT))
        {
            return ">";
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.GE) || searchCondition.equalsIgnoreCase(StringPoolExt.GTE))
        {
            return ">=";
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.LIKE))
        {
            return StringPoolExt.LIKE;
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.SW))
        {
            return StringPoolExt.SW;
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.EW))
        {
            return StringPoolExt.EW;
        }
        return StringPool.EQUAL;
    }


    /**
     * Converts a string value to an object of the specified return type. This method is
     * useful for type casting values when dynamically processing fields of various data
     * types, such as those found in database records.
     *
     * @param returnType The Class object representing the desired return type.
     * @param searchValue The string value to convert.
     * @return An object of the specified return type containing the converted value.
     *
     * @AIGeneratedComment.
     */
    public static Object getValueByType(Class<?> returnType, String searchValue)
    {
        Object value = searchValue;
        if (returnType.equals(long.class) || returnType.equals(Long.class))
        {
            value = GetterUtil.getLong(searchValue);
        }
        else if (returnType.equals(int.class) || returnType.equals(Integer.class))
        {
            value = GetterUtil.getInteger(searchValue);
        }
        else if (returnType.equals(short.class) || returnType.equals(Short.class))
        {
            value = GetterUtil.getShort(searchValue);
        }
        else if (returnType.equals(float.class) || returnType.equals(Float.class))
        {
            value = GetterUtil.getFloat(searchValue);
        }
        else if (returnType.equals(double.class) || returnType.equals(Double.class))
        {
            value = GetterUtil.getDouble(searchValue);
        }
        else if (returnType.equals(boolean.class) || returnType.equals(Boolean.class))
        {
            value = GetterUtil.getBoolean(searchValue);
        }
        else if (returnType.equals(Date.class))
        {
            value = GetterUtil.getDate(searchValue, new SimpleDateFormat(getConfigDateFormat()));
        }
        else if (returnType.getSimpleName().endsWith("PK"))
        {
            try
            {
                String[] pkValues = searchValue.split(StringPool.COMMA);
                Map<String, Object> pkValueMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
                for (String pkValue : pkValues)
                {
                    String[] fieldValues = pkValue.split(StringPool.EQUAL, -1);
                    pkValueMap.put(fieldValues[0], fieldValues[1]);
                }
                value = UIHelper.getObject(pkValueMap, returnType);
            }
            catch (Exception ex)
            {
                LOGGER.error("failed to create instance of Primary key");
            }
        }
        return value;
    }


    /**
     * Retrieves a map of getter method names to their corresponding Method objects for a
     * given entity class. This utility facilitates the dynamic invocation of getter
     * methods, which is common in tasks such as serialization or object inspection.
     *
     * @param entityClass The class from which to extract getter methods.
     * @return A map of getter method names to Method objects, indicative of the getters
     *         present in the entity class.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, Method> getGetterMethods(Class<?> entityClass)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = entityClass.getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            String methodName = mth[i].getName();
            if (UIHelper.isValidGetterMethod(methodName))
            {
                String columnName = methodName.replaceFirst(StringPoolExt.GET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Retrieves a map of setter method names to their corresponding Method objects for a
     * given entity class. This utility is useful for dynamically invoking setter methods
     * on objects, particularly during object mapping or data binding tasks.
     *
     * @param entityClass The class from which to extract setter methods.
     * @return A map of setter method names to Method objects, representing the setters
     *         available in the entity class.
     * @throws Exception If reflection fails or methods are not accessible.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, Method> getSetterMethods(Class<?> entityClass) throws Exception
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = entityClass.getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            String methodName = mth[i].getName();
            if (UIHelper.isValidSetterMethod(methodName))
            {
                String columnName = methodName.replace(StringPoolExt.SET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Retrieves a mapping of finder method names to Method objects for a given entity
     * class. Finder methods are typically used to retrieve data from a database, and this
     * utility helps in identifying such methods in a class.
     *
     * @param entityClass The class from which to extract finder methods.
     * @return A map where the keys are method names and the values are Method objects
     *         representing the finder methods in the entity class.
     * @throws Exception If introspection fails or methods cannot be accessed.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, Method> getFinderMethodsInUtil(Class<?> entityClass) throws Exception
    {
        String utilClass = entityClass.getName();
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = Class.forName(utilClass).getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            if (mth[i].getName().startsWith("findBy"))
            {
                String columnName = mth[i].getName().replace("findBy", StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Parses the provided string representing a starting index and converts it into an
     * integer. This method is typically used for pagination purposes, to determine the
     * starting point of a dataset to be fetched.
     *
     * @param sStart The string representation of the starting index.
     * @return The integer starting index derived from the string input.
     *
     * @AIGeneratedComment.
     */
    public static int getStart(String sStart)
    {
        int start = 0;
        if (!StringUtils.isEmpty(sStart))
        {
            start = Integer.parseInt(sStart);
            if (start < 0)
            {
                start = 0;
            }
        }
        return start;
    }


    /**
     * Parses the provided string representing an amount and converts it into an integer
     * count. This can be used to interpret string data as numerical values for further
     * processing.
     *
     * @param sAmount The string representation of an amount that needs to be converted to
     *            an integer.
     * @return The integer count equivalent of the string amount.
     *
     * @AIGeneratedComment.
     */
    public static int getCount(String sAmount)
    {
        int amount = 1;
        if (sAmount != null)
        {
            amount = Integer.parseInt(sAmount);
            if (amount < 1)
            {
                amount = 1;
            }
        }
        return amount;
    }


    /**
     * Executes the given dynamic query and retrieves the result as a list of objects of
     * the specified model class. This method is a utility to abstract the execution of
     * database queries and mapping the results to a list of model class instances.
     *
     * @param query The dynamic query to be executed.
     * @param modelClass The class of the model to which the results should be mapped.
     * @return A list of objects of the specified model class, representing the result of
     *         the query.
     * @throws Exception If any error occurs during the query execution or result mapping
     *             process.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public static List<Object> getQueryResult(DynamicQuery query, Class<?> modelClass) throws Exception
    {
        Class<?> localServiceUtil = Class
                .forName(getServicePackage(modelClass.getPackage().getName()) + modelClass.getSimpleName() + "LocalServiceUtil");
        long startTime = System.currentTimeMillis();
        List<Object> items = (List<Object>) localServiceUtil.getMethod("dynamicQuery", DynamicQuery.class).invoke(localServiceUtil,
                new Object[]{query});
        long endTime = System.currentTimeMillis();
        LOGGER.info(localServiceUtil.getName() + " - Resultset Size:" + items.size() + " - Total Time Taken:" + (endTime - startTime) + " ms.");
        return items;
    }


    /**
     * Retrieves the total count of records that match a set of application-specific
     * criteria. This method applies a Junction, which represents a complex search
     * criteria, to a model class and returns the count of records that match the
     * criteria. It is particularly useful for filtering and aggregating data based on
     * dynamic conditions.
     *
     * @param appCriteria The application-specific criteria to apply to the record count.
     * @param modelClass The model class representing the database table to be queried.
     * @return The count of records matching the criteria for the specified model class.
     * @throws Exception If the criteria application or database query encounters an
     *             error.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public static int getTotalRecordsCount(Junction appCriteria, Class<?> modelClass) throws Exception
    {
        if (appCriteria == null)
        {
            return getTotalCount(modelClass);
        }
        DynamicQuery query = DynamicQueryFactoryUtil.forClass(modelClass, AjaxHelper.class.getClassLoader()).add(appCriteria);
        Class<?> localServiceUtil = Class
                .forName(getServicePackage(modelClass.getPackage().getName()) + modelClass.getSimpleName() + "LocalServiceUtil");
        long startTime = System.currentTimeMillis();
        List<Object> items = (List<Object>) localServiceUtil.getMethod("dynamicQuery", DynamicQuery.class).invoke(localServiceUtil,
                new Object[]{query});
        long endTime = System.currentTimeMillis();
        LOGGER.info(localServiceUtil.getName() + " - Calculating Total Records Size:" + items.size() + " - Total Time Taken:" + (endTime - startTime)
                + " ms.");
        return items.size();
    }


    /**
     * Calculates the total count of records for a given model class. This method is used
     * to determine the number of records that exist in the database for a specific model
     * class, which is often a representation of a database table. It is useful for
     * pagination and reporting purposes where the total record count is required.
     *
     * @param modelClass The model class representing the database table to count records
     *            from.
     * @return The total count of records for the specified model class.
     * @throws Exception If there is an issue accessing the database or the query fails.
     *
     * @AIGeneratedComment.
     */
    public static int getTotalCount(Class<?> modelClass) throws Exception
    {
        Class<?> localServiceUtil = Class
                .forName(getServicePackage(modelClass.getPackage().getName()) + modelClass.getSimpleName() + "LocalServiceUtil");
        String methodName = StringPoolExt.GET + TextFormatter.formatPlural(modelClass.getSimpleName()) + "Count";
        return (Integer) localServiceUtil.getMethod(methodName).invoke(localServiceUtil);
    }


    /**
     * Converts a string representation of a date into a database-friendly format. This
     * method takes a date string, possibly in a user-friendly format, and converts it
     * into a format that is suitable for database operations. It is useful when handling
     * date strings that need to be stored or queried within a database.
     *
     * @param date The string representation of the date to be formatted for the database.
     * @return A database-friendly formatted date string.
     * @throws AlepoCustomException If the date string cannot be converted to the database
     *             format.
     *
     * @AIGeneratedComment.
     */
    public static String getDbDateFormat(String date) throws AlepoCustomException
    {
        String ret = date;
        try
        {
            return getDbDateFormat(convertStringToDate(date));
        }
        catch (AlepoCustomException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(AjaxHelper.class).error(e);
        }
        return ret;
    }


    /**
     * Formats a Date object into a database-friendly string representation. This method
     * is designed to format dates in a manner compatible with database date formats,
     * facilitating the insertion or comparison of dates within database queries.
     *
     * @param date The Date object to be formatted for database use.
     * @return A string representation of the date in a format suitable for database
     *         operations.
     *
     * @AIGeneratedComment.
     */
    public static String getDbDateFormat(Date date)
    {
        String ret = StringPool.BLANK;
        try
        {
            if (DBManagerUtil.getDB().getDBType() == DBType.MARIADB)
            {
                ret = "STR_TO_DATE('" + new SimpleDateFormat(DATABASE_DATE_FORMAT).format(date) + "', '" + "%Y-%m-%d %H:%i:%s" + "')";
            }
            else if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE || DBManagerUtil.getDB().getDBType() == DBType.POSTGRESQL)
            {
                ret = "TO_DATE('" + new SimpleDateFormat(DATABASE_DATE_FORMAT).format(date) + "', '" + "YYYY-MM-dd HH24:MI:SS" + "')";
            }
            else
            {
                LOGGER.error("Database Type: " + DBManagerUtil.getDB().getDBType().getName() + " Not Supported");
            }
        }
        catch (RuntimeException e)
        {
            LOGGER.error(e);
        }
        return ret;
    }


    /**
     * Converts milliseconds to a string representation of a date. This method is used to
     * transform time in milliseconds since the epoch (January 1, 1970 00:00:00 UTC) into
     * a human-readable date format. It is useful for displaying timestamps stored in
     * milliseconds.
     *
     * @param milliseconds The number of milliseconds since the epoch to be converted into
     *            a date string.
     * @return A string representation of the date corresponding to the given
     *         milliseconds.
     *
     * @AIGeneratedComment.
     */
    public static String convertMStoStringDate(String milliseconds)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(Long.parseLong(milliseconds));
        Date date = cal.getTime();
        return formatDate(date);
    }


    /**
     * Converts a database column date to a string representation. This method is utilized
     * when a date from a database column needs to be represented as a string, often for
     * the purpose of display or logging. The columnName parameter typically refers to the
     * name of the column from which the date is retrieved.
     *
     * @param columnName The name of the database column containing the date to convert.
     * @return A string representation of the date retrieved from the specified column.
     *
     * @AIGeneratedComment.
     */
    public static String convertDateToString(String columnName)
    {
        if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE || DBManagerUtil.getDB().getDBType() == DBType.POSTGRESQL)
        {
            return "TO_CHAR(" + columnName + ", '" + ORACLE_DATE_FORMAT_TO_CONVERT_DATE_TO_STR + "')";
        }
        else if (DBManagerUtil.getDB().getDBType() == DBType.MARIADB)
        {
            return "DATE_FORMAT(" + columnName + ", '" + MARIADB_DATE_FORMAT_TO_CONVERT_DATE_TO_STR + "')";
        }
        else
        {
            return columnName;
        }
    }


    /**
     * Formats a Date object into a string representation. This method is typically used
     * to convert Date objects into a standardized string format for display, reporting,
     * or serialization purposes.
     *
     * @param d The Date object to be formatted into a string.
     * @return A string representation of the Date object in a standardized format.
     *
     * @AIGeneratedComment.
     */
    public static String formatDate(Date date)
    {
        if (date == null)
        {
            return ""; // TODO:
        }
        User user = UserObjectThreadLocal.getObject().getUser();
        if (user != null)
        {
            LOGGER.info("Formating date for user with time zone info. ");
            return getTenantDateTime(date, getConfigDateFormat());
        }
        else
        {
            LOGGER.info("We did not find the user. ");
            SimpleDateFormat sdt = new SimpleDateFormat(getConfigDateFormat());
            return sdt.format(date);
        }
    }


    public static String formatDate(Date d, String timezone)
    {
        if (timezone == null)
        {
            return formatDate(d);
        }
        else
        {
            LocalDateTime localDateTime = getTenantLocalDateTime(d, timezone);
            String returnValue = localDateTime.format(DateTimeFormatter.ofPattern(getConfigDateFormat()));
            LOGGER.info("UI value - " + returnValue);
            return returnValue;
        }
    }


    /**
     * Converts a string representation of a date to a Date object. This method is
     * commonly used to parse date strings from user input or external data sources into
     * Date objects for internal processing, storage, or further manipulation.
     *
     * @param dateToParse The date string to be parsed into a Date object.
     * @return The Date object representing the parsed date string.
     * @throws ParseException If the date string cannot be parsed into a valid date.
     *
     * @AIGeneratedComment.
     */
    public static Date parseDate(String dateToParse) throws ParseException
    {
        return new SimpleDateFormat(getConfigDateFormat()).parse(dateToParse);
    }


    /*
     * Utility Methods to support Time Zones - Start
     * 
     * (date)(date) (date)(date, format) ---------------------------- (str)(date)
     * (str)(date, format) ---------------------------- (str)(str) (str)(str, format)
     * ---------------------------- (date)(str) (date)(str, format)
     * ---------------------------- (date)() (date)(format) ----------------------------
     * (str)() (str)(format)
     */
    public static LocalDateTime getTenantLocalDateTime(Date date, String tenantTimezone)
    {
        Instant instant = date.toInstant();
        ZoneId tenantZoneId = ZoneId.of("UTC");
        try
        {
            tenantZoneId = ZoneId.of(tenantTimezone);
        }
        catch (ZoneRulesException e)
        {
            LOGGER.error("wrong tenantTimezone captured " + tenantTimezone);
        }
        ZonedDateTime tenantDateTime = ZonedDateTime.ofInstant(instant, tenantZoneId);
        LOGGER.info("TenantDateTime - " + tenantDateTime);
        LocalDateTime ldt = tenantDateTime.toLocalDateTime();
        return ldt;
    }


    /*-----------------------------------------------------------------------------------*/
    public static String getTenantDateTime(Date date)
    {
        if (date != null)
            return getTenantDateTime(date, getConfigDateFormat());
        return "";
    }


    public static String getTenantDateTime(Date date, String dateFormat)
    {
        String tenantTimezone = UserObjectThreadLocal.getObject().getUser().getTimeZoneId();
        LocalDateTime localDateTime = getTenantLocalDateTime(date, tenantTimezone);
        String returnValue = localDateTime.format(DateTimeFormatter.ofPattern(dateFormat));
        LOGGER.info("UI value - " + returnValue);
        return returnValue;
    }


    /*-----------------------------------------------------------------------------------*/
    public static Date getTenantDateTimeAsDate(Date date)
    {
        if (date != null)
            return getTenantDateTimeAsDate(date, getConfigDateFormat());
        return null;
    }


    public static Date getTenantDateTimeAsDate(Date date, String format)
    {
        String strDate = getTenantDateTime(date, format);
        try
        {
            return new SimpleDateFormat(format).parse(strDate);
        }
        catch (ParseException e)
        {
            LOGGER.error(e);
            return new Date();
        }
    }


    /*--------------------------------------------------------------------------------------*/
    public static String getTenantDateTime(String dateToParse)
    {
        return getTenantDateTime(dateToParse, getConfigDateFormat());
    }


    public static String getTenantDateTime(String dateToParse, String srcformat)
    {
        Date date = null;
        try
        {
            date = new SimpleDateFormat(srcformat).parse(dateToParse);
        }
        catch (ParseException e)
        {
            LOGGER.error(e);
        }
        String tenantTimezone = UserObjectThreadLocal.getObject().getUser().getTimeZoneId();
        if (tenantTimezone != null)
        {
            LocalDateTime localDateTime = getTenantLocalDateTime(date, tenantTimezone);
            return localDateTime.format(DateTimeFormatter.ofPattern(getConfigDateFormat()));
        }
        else
        {
            // Fallback if timezone is not available
            return new SimpleDateFormat(getConfigDateFormat()).format(date);
        }
    }


    public static String getTenantDateTime(String dateToParse, String srcformat, String targetFormat)
    {
        Date date = null;
        try
        {
            date = new SimpleDateFormat(srcformat).parse(dateToParse);
        }
        catch (ParseException e)
        {
            LOGGER.error(e);
        }
        String tenantTimezone = UserObjectThreadLocal.getObject().getUser().getTimeZoneId();
        if (tenantTimezone != null)
        {
            LocalDateTime localDateTime = AjaxHelper.getTenantLocalDateTime(date, tenantTimezone);
            return localDateTime.format(DateTimeFormatter.ofPattern(targetFormat));
        }
        else
        {
            // Fallback if timezone is not available
            return new SimpleDateFormat(targetFormat).format(date);
        }
    }


    /*--------------------------------------------------------------------------------------*/
    public static Date getTenantDateTimeAsDate(String dateToParse)
    {
        Date date = null;
        String format = getConfigDateFormat();
        try
        {
            date = new SimpleDateFormat(format).parse(dateToParse);
        }
        catch (ParseException e)
        {
            LOGGER.error(e);
            getCurrentDateTime();
        }
        return getTenantDateTimeAsDate(date, format);
    }


    public static Date getTenantDateTimeAsDate(String dateToParse, String format)
    {
        Date date = null;
        try
        {
            date = new SimpleDateFormat(format).parse(dateToParse);
        }
        catch (ParseException e)
        {
            LOGGER.error(e);
        }
        return getTenantDateTimeAsDate(date, format);
    }
    /*--------------------------------------------------------------------------------------*/


    public static String getCurrentDateTimeAsString()
    {
        return getCurrentDateTimeAsString(getConfigDateFormat());
    }


    public static String getCurrentDateTimeAsString(String format)
    {
        String tenantTimezone = UserObjectThreadLocal.getObject().getUser().getTimeZoneId();
        if (tenantTimezone == StringPool.BLANK)
        {
            tenantTimezone = "UTC";
        }
        LOGGER.info("tenantTimezone = " + tenantTimezone);
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of(tenantTimezone));
        return DateTimeFormatter.ofPattern(format).format(zonedDateTime);
    }


    /*--------------------------------------------------------------------------------------*/
    public static Date getCurrentDateTime()
    {
        return getCurrentDateTime(getConfigDateFormat());
    }


    public static Date getCurrentDateTime(String format)
    {
        String strDate = getCurrentDateTimeAsString(format);
        try
        {
            return new SimpleDateFormat(format).parse(strDate);
        }
        catch (ParseException e)
        {
            LOGGER.error(e);
            return new Date();
        }
    }


    /*
     * Utility Methods to support Time Zones - Stop
     */
    /**
     * Fetches a value from an entity based on a specified condition. This method is used
     * to retrieve a specific value from an entity where the search condition matches. It
     * is useful for queries where conditional logic is applied to retrieve data.
     *
     * @param entityName The name of the entity from which to retrieve the value.
     * @param searchConditionVal The value of the condition to be matched for retrieval.
     * @param valueObj The object that represents the value to be fetched.
     * @return The retrieved value as a String if the condition is met, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public static String getValueWithCondition(String entityName, String searchConditionVal, String valueObj)
    {
        String entity = AjaxHelper.getActualEntity(entityName);
        String searchCondition = getSQLOperator(searchConditionVal);
        if (searchCondition.equalsIgnoreCase(StringPoolExt.LIKE) && valueObj != null)
        {
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.APOSTROPHE);
            builder.append(StringPool.PERCENT);
            builder.append(valueObj.replaceAll(StringPool.APOSTROPHE, StringPool.BLANK));
            builder.append(StringPool.PERCENT);
            builder.append(StringPool.APOSTROPHE);
            return " upper(" + entity + ") " + StringPool.SPACE + searchCondition + StringPool.SPACE
                    + builder.toString().toUpperCase(Locale.getDefault());
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.SW) && valueObj != null)
        {
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.APOSTROPHE);
            builder.append(valueObj.replaceAll(StringPool.APOSTROPHE, StringPool.BLANK));
            builder.append(StringPool.PERCENT);
            builder.append(StringPool.APOSTROPHE);
            searchCondition = StringPoolExt.LIKE;
            return " upper(" + entity + ") " + StringPool.SPACE + searchCondition + StringPool.SPACE
                    + builder.toString().toUpperCase(Locale.getDefault());
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.EW) && valueObj != null)
        {
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.APOSTROPHE);
            builder.append(StringPool.PERCENT);
            builder.append(valueObj.replaceAll(StringPool.APOSTROPHE, StringPool.BLANK));
            builder.append(StringPool.APOSTROPHE);
            searchCondition = StringPoolExt.LIKE;
            return " upper(" + entity + ") " + StringPool.SPACE + searchCondition + StringPool.SPACE
                    + builder.toString().toUpperCase(Locale.getDefault());
        }
        else if (searchCondition.equalsIgnoreCase(StringPoolExt.IN) && !StringUtils.isEmpty(valueObj))
        {
            String newValue = valueObj.replaceAll(StringPool.APOSTROPHE, StringPool.BLANK);
            String[] inValues = newValue.split(StringPool.AT);
            StringBuilder value = new StringBuilder();
            value.append(StringPool.OPEN_PARENTHESIS);
            for (int j = 0; j < inValues.length; j++)
            {
                value.append(StringPool.APOSTROPHE);
                value.append(inValues[j]);
                value.append(StringPool.APOSTROPHE);
                if (j + 1 < inValues.length)
                {
                    value.append(StringPool.COMMA);
                }
            }
            value.append(StringPool.CLOSE_PARENTHESIS);
            return entity + StringPool.SPACE + searchCondition + StringPool.SPACE + value.toString();
        }
        else if ("<>".equals(searchCondition))
        {
            String value = valueObj + " OR " + entity + "  IS NULL";
            return StringPool.OPEN_PARENTHESIS + entity + StringPool.SPACE + searchCondition + StringPool.SPACE + value
                    + StringPool.CLOSE_PARENTHESIS;
        }
        return entity + StringPool.SPACE + searchCondition + StringPool.SPACE + valueObj;
    }


    /**
     * Retrieves the actual entity name from a given alias or identifier. This method is
     * typically used to map user-friendly or context-specific entity names to their
     * corresponding system-recognized names.
     *
     * @param entity The alias or identifier for which the actual entity name is to be
     *            retrieved.
     * @return The actual entity name corresponding to the given alias or identifier.
     *
     * @AIGeneratedComment.
     */
    public static String getActualEntity(String entity)
    {
        return entity.replace("table.", StringPool.BLANK).replace("[d]", StringPool.BLANK).replace("[ip]", StringPool.BLANK).replace("[ms]",
                StringPool.BLANK);
    }


    /**
     * Retrieves the service package details based on the provided package name. This
     * method queries the system for the package details associated with the given package
     * name and returns them.
     *
     * @param packageName The name of the service package to retrieve details for.
     * @return A string containing the details of the service package.
     *
     * @AIGeneratedComment.
     */
    public static String getServicePackage(String packageName)
    {
        if (!StringUtils.isEmpty(packageName))
        {
            if (packageName.toLowerCase(Locale.getDefault()).contains(".impl"))
            {
                return packageName.replace(".model.impl", ".service.");
            }
            return packageName.replace(".model", ".service.");
        }
        return SERVICE_PACKAGE;
    }


    /**
     * Converts a string representation of a date into a Date object. The method parses
     * the input string and creates a Date object if the string is in a valid date format.
     * If the string is not a valid date, an AlepoCustomException is thrown.
     *
     * @param dateValue The string representation of the date to be converted.
     * @return The Date object created from the input string.
     * @throws AlepoCustomException If the string cannot be parsed into a valid date.
     *
     * @AIGeneratedComment.
     */
    public static Date convertStringToDate(String dateValue) throws AlepoCustomException
    {
        Date date = null;
        try
        {
            date = new SimpleDateFormat(getConfigDateFormat(), Locale.getDefault()).parse(dateValue);
        }
        catch (ParseException e)
        {
            try
            {
                date = validateAndParseDate(dateValue);
            }
            catch (AlepoCustomException e1)
            {
                LOGGER.trace("When parse string to date format for that value : " + dateValue);
                LOGGER.trace(e.getCause());
                throw e1;
            }
        }
        return date;
    }


    /**
     * Retrieves the standard date and time format used by Alepo systems. This method
     * returns a string representing the combined date and time format that conforms to
     * Alepo's standards.
     *
     * @return A string representing Alepo's standard date and time format.
     *
     * @AIGeneratedComment.
     */
    public static String getAlepoDateTimeFormat()
    {
        return getConfigDateFormat();
    }


    /**
     * Retrieves the standard date format used by Alepo systems. This method returns a
     * string representing the date format that conforms to Alepo's standards.
     *
     * @return A string representing Alepo's standard date format.
     *
     * @AIGeneratedComment.
     */
    public static String getAlepoDateFormat()
    {
        return GetterUtil.getString(ConfUtil.get("admin.date.format")).trim();
    }


    /**
     * Provides the date format string used in Alepo's JavaScript code. This method
     * returns the format string that is compatible with date representations in Alepo's
     * JavaScript applications.
     *
     * @return A string representing the JavaScript date format used by Alepo.
     *
     * @AIGeneratedComment.
     */
    public static String getAlepoJavaScriptDateFormat()
    {
        return GetterUtil.getString(ConfUtil.get("admin.javascript.dateformat")).trim();
    }


    /**
     * Converts a Date object into Alepo's proprietary date format. The method takes a
     * Date object and converts it to conform with the date format standards used within
     * Alepo systems.
     *
     * @param dateValue The Date object to be converted into Alepo's date format.
     * @return The Date object formatted according to Alepo's standards.
     *
     * @AIGeneratedComment.
     */
    public static Date convertDateIntoAlepoDateFormat(Date dateValue)
    {
        DateFormat dateFormat = new SimpleDateFormat(getAlepoDateFormat(), Locale.getDefault());
        try
        {
            return dateFormat.parse(formatDate(dateValue));
        }
        catch (ParseException e)
        {
            LOGGER.trace(e);
            LOGGER.debug(e.getCause());
            return new Date();
        }
    }


    /**
     * Retrieves the standard time format used by Alepo systems. This method returns a
     * string representing the time format that conforms to Alepo's standards.
     *
     * @return A string representing Alepo's standard time format.
     *
     * @AIGeneratedComment.
     */
    public static String getAlepoTimeFormat()
    {
        return GetterUtil.getString(ConfUtil.get("admin.time.format")).trim();
    }


    /**
     * Calculates the difference in months between two Date objects. The method computes
     * the number of months between the 'fromDate' and 'toDate'.
     *
     * @param fromDate The starting date for the calculation.
     * @param toDate The ending date for the calculation.
     * @return The number of months between the two dates.
     *
     * @AIGeneratedComment.
     */
    public static long getDateDifferenceBetweenMonths(Date fromDate, Date toDate)
    {
        try
        {
            LocalDate fromLocalDate = fromDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate toLocalDate = toDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            return ChronoUnit.MONTHS.between(fromLocalDate, toLocalDate);
        }
        catch (Exception e)
        {
            LOGGER.trace(e);
            LOGGER.debug(e.getCause());
            return 0;
        }
    }


    /**
     * Validates the provided date string and parses it into a Date object. If the date
     * string is not in a valid format, an AlepoCustomException is thrown.
     *
     * @param dateToValidate The string representation of the date to be validated and
     *            parsed
     * @return The Date object parsed from the input string
     * @throws AlepoCustomException If the date string is invalid, empty, or cannot be
     *             parsed
     */
    @Deprecated
    public static Date validateAndParseDate(String dateToValidate) throws AlepoCustomException
    {
        java.util.Date date = null;
        try
        {
            // check whether time part exist or not
            String[] temp = dateToValidate.split(" ");
            if (temp.length == 1)
            { // no space in passed value
                dateToValidate = dateToValidate + " " + "00:00:00";
            }
            SimpleDateFormat format = new SimpleDateFormat();
            format = new SimpleDateFormat(getApiDateFormat() + " " + getApiTimeFormat());
            format.setLenient(false);
            date = format.parse(dateToValidate);
        }
        catch (ParseException e)
        {
            throw new AlepoCustomException("invalidDateFormat", AdminErrorCodes.KEY_INVALID_DATE_FORMAT);
        }
        return date;
    }


    /**
     * Converts a Date object into a string formatted for SQL database operations. The
     * method formats the provided Date object according to the SQL database's expected
     * date format.
     *
     * @param date The Date object to be formatted.
     * @return A string representation of the date in SQL database format.
     *
     * @AIGeneratedComment.
     */
    public static String getSQLdbDateFormate(Date date)
    {
        try
        {
            return SQL_DABABASE_DATE_FORMAT.format(date);
        }
        catch (Exception e)
        {
            LOGGER.trace(e);
        }
        return null;
    }
}
