/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.StringPoolExt;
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
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.TextFormatter;

import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;


/**
 * The class AjaxHelper is a utility class containing Ajax search related utility
 * functions.
 */
public class AjaxHelper
{

    private static TreeMap<String, String> miscMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "Misc");
    /** The logger. */
    private static String GLOBAL_DATE_FORMAT = GetterUtil.getString(miscMap.get("admin.date.format")).trim();
    private static String GLOBAL_TIME_FORMAT = GetterUtil.getString(miscMap.get("admin.time.format")).trim();
    private static final String CONFIG_DATE_FORMAT = GLOBAL_DATE_FORMAT + StringPool.SPACE + GLOBAL_TIME_FORMAT;
    /** The Constant logger. */
    private static final Log LOGGER = LogFactoryUtil.getLog(AjaxHelper.class);
    /** The _config date format. This variable is used for db date date conversion */
    public static String DATABASE_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static String ORACLE_DATE_FORMAT = "dd-MMM-yyyy HH:mm:ss";
    /** The service package. */
    public static final String SERVICE_PACKAGE = "com.alepo.se.administrator.service.";
    //
    private static final String apidateFormat = GetterUtil.getString(miscMap.get("api.date.format"), GLOBAL_DATE_FORMAT);
    private static final String apitimeFormat = GetterUtil.getString(miscMap.get("api.time.format"), GLOBAL_TIME_FORMAT);
    //
    private static final String MARIADB_DATE_FORMAT_TO_CONVERT_DATE_TO_STR = "%M %d, %Y %H:%i:%s";
    private static final String ORACLE_DATE_FORMAT_TO_CONVERT_DATE_TO_STR = "dd-Mon-yyyy HH24:MI:SS";
    // TODO: this needs to be fixed by checking the commits in 11.3.6.10
    private static final DateFormat SQL_DABABASE_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static String ORACLE_TO_JAVA_DATE_FORMAT = GetterUtil.getString(miscMap.get("oracle.date.format"), ORACLE_DATE_FORMAT);


    /**
     * Returns the search criteria.
     * 
     * @param searchCondition the search condition
     * @param property the property
     * @param value the value
     * @return the criteria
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
     * Returns the SQL operator.
     * 
     * @param searchCondition the search condition
     * @return the SQL operator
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
     * Returns the value based on type.
     * 
     * @param returnType the return type
     * @param searchValue the search value
     * @return the value by type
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
            value = GetterUtil.getDate(searchValue, new SimpleDateFormat(AjaxHelper.CONFIG_DATE_FORMAT));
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
     * Returns the getter method.
     * 
     * @param entityClass the entity class
     * @return the getter methods
     * @throws Exception the exception
     */
    public static Map<String, Method> getGetterMethods(Class<?> entityClass)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = entityClass.getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            if (mth[i].getName().startsWith(StringPoolExt.GET) && !mth[i].getName().equalsIgnoreCase("getExpandoBridge"))
            {
                String columnName = mth[i].getName().replaceFirst(StringPoolExt.GET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Returns the setter method.
     * 
     * @param entityClass the entity class
     * @return the setter methods
     * @throws Exception the exception
     */
    public static Map<String, Method> getSetterMethods(Class<?> entityClass) throws Exception
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = entityClass.getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            if (mth[i].getName().startsWith(StringPoolExt.SET) && !mth[i].getName().equalsIgnoreCase("setExpandoBridge"))
            {
                String columnName = mth[i].getName().replace(StringPoolExt.SET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Returns the finder method in util.
     * 
     * @param entityClass the entity class
     * @return the finder methods in util
     * @throws Exception the exception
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
     * Returns the start value.
     * 
     * @param sStart the s start
     * @return the start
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
     * Returns the count.
     * 
     * @param sAmount the s amount
     * @return the count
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
     * Returns the query result.
     * 
     * @param query the query
     * @param modelClass the model class
     * @return the query result
     * @throws Exception the exception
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
     * Returns the total record count.
     * 
     * @param appCriteria the app criteria
     * @param modelClass the model class
     * @return the total records count
     * @throws Exception the exception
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
     * Returns the total count.
     * 
     * @param modelClass the model class
     * @return the total count
     * @throws Exception the exception
     */
    public static int getTotalCount(Class<?> modelClass) throws Exception
    {
        Class<?> localServiceUtil = Class
                .forName(getServicePackage(modelClass.getPackage().getName()) + modelClass.getSimpleName() + "LocalServiceUtil");
        String methodName = StringPoolExt.GET + TextFormatter.formatPlural(modelClass.getSimpleName()) + "Count";
        return (Integer) localServiceUtil.getMethod(methodName).invoke(localServiceUtil);
    }


    /**
     * Returns the DB date format.
     *
     * @param date the date
     * @return the db date format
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
     * Returns the DB date format.
     * 
     * @param date the date
     * @return the db date format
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
     * Converts the MS to string date.
     * 
     * @param milliseconds the milliseconds
     * @return the string
     */
    public static String convertMStoStringDate(String milliseconds)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(Long.parseLong(milliseconds));
        Date date = cal.getTime();
        return formatDate(date);
    }


    /**
     * Converts the date to string.
     * 
     * @param columnName the column name
     * @return the string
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
     * Formats the date.
     * 
     * @param d the d
     * @return the string
     */
    public static String formatDate(Date d)
    {
        try
        {
            return new SimpleDateFormat(AjaxHelper.CONFIG_DATE_FORMAT).format(d);
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


    /**
     * Parses the date.
     *
     * @param dateToParse the date to parse
     * @return the string
     * @throws ParseException the parse exception
     */
    public static Date parseDate(String dateToParse) throws ParseException
    {
        return new SimpleDateFormat(AjaxHelper.CONFIG_DATE_FORMAT).parse(dateToParse);
    }


    /**
     * Returns the value with condition.
     *
     * @param entityName the entity name
     * @param searchConditionVal the search condition val
     * @param valueObj the value obj
     * @return the value with condition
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
     * Returns the actual entity.
     * 
     * @param entity the entity
     * @return the actual entity
     */
    public static String getActualEntity(String entity)
    {
        return entity.replace("table.", StringPool.BLANK).replace("[d]", StringPool.BLANK).replace("[ip]", StringPool.BLANK).replace("[ms]",
                StringPool.BLANK);
    }


    /**
     * Returns the service package.
     * 
     * @param packageName the package name
     * @return the service package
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
     * Converts the string to date.
     *
     * @param dateValue the date value
     * @return the date
     * @throws AlepoCustomException
     */
    public static Date convertStringToDate(String dateValue) throws AlepoCustomException
    {
        Date date = null;
        try
        {
            date = new SimpleDateFormat(AjaxHelper.CONFIG_DATE_FORMAT, Locale.getDefault()).parse(dateValue);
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
     * Returns the Alepo date time format.
     *
     * @return the alepo date time format
     */
    public static String getAlepoDateTimeFormat()
    {
        return AjaxHelper.CONFIG_DATE_FORMAT;
    }


    /**
     * Returns the Alepo date format.
     *
     * @return the alepo date format
     */
    public static String getAlepoDateFormat()
    {
        return GetterUtil.getString(ConfUtil.get("admin.date.format")).trim();
    }


    /**
     * Returns the Alepo date format.
     *
     * @return the alepo date format
     */
    public static String getAlepoJavaScriptDateFormat()
    {
        return GetterUtil.getString(ConfUtil.get("admin.javascript.dateformat")).trim();
    }


    /**
     * This function convert given date into ONLY Alepo date format. E.g. Date like
     * 2018-13-06 12:02:45 which is converted to 2018-13-06
     * 
     * @param dateValue
     * @return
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
     * Returns the Alepo time format.
     *
     * @return the alepo time format
     */
    public static String getAlepoTimeFormat()
    {
        return GetterUtil.getString(ConfUtil.get("admin.time.format")).trim();
    }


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


    public static Date validateAndParseDate(String dateToValidate) throws AlepoCustomException
    {
        java.util.Date date = null;
        try
        {
            // check whether time part exist or not
            String[] temp = dateToValidate.split(" ");
            if (temp.length == 1)
            {  // no space in passed value
                dateToValidate = dateToValidate + " " + "00:00:00";
            }
            SimpleDateFormat format = new SimpleDateFormat();
            format = new SimpleDateFormat(apidateFormat + " " + apitimeFormat);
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
     * @param date
     * @return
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
