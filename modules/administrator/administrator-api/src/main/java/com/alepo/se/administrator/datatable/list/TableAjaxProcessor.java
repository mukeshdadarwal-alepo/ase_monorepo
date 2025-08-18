package com.alepo.se.administrator.datatable.list;

import static com.alepo.se.utils.constants.StringPoolExt.*;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.TimezoneHelper;
import com.alepo.se.administrator.utils.TimezoneUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.DateParserHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * Provides an abstract base for AJAX request processors that handle DataTables-related
 * operations. Subclasses of TableAjaxProcessor are expected to implement methods for
 * processing requests, building queries, and other DataTables-specific logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public abstract class TableAjaxProcessor
{

    protected static final Log logger = LogFactoryUtil.getLog(DataTableAjaxProcessor.class);
    /**
     * A concurrent hash map to hold instances of DataTableAjaxProcessor associated with
     * their respective keys. This map acts as a registry or cache to store and retrieve
     * processor instances for handling AJAX requests in a thread-safe manner.
     *
     * @AIGeneratedComment.
     */
    protected static final Map<String, DataTableAjaxProcessor> processorMap = new ConcurrentHashMap<String, DataTableAjaxProcessor>();
    private static boolean isDbType = true;


    /**
     * Retrieves the current database type flag set in the processor. This flag is used to
     * determine the processor's behavior based on the type of database.
     *
     * @return The current state of the database type flag.
     *
     * @AIGeneratedComment.
     */
    public static boolean getIsDbType()
    {
        return isDbType;
    }


    /**
     * Sets the database type flag used by the processor. This method allows for dynamic
     * adjustment of the processor's behavior based on the type of database being
     * interacted with.
     *
     * @param isDbType The flag indicating the type of database (true for one type, false
     *            for another).
     *
     * @AIGeneratedComment.
     */
    public static void setDbType(boolean isDbType)
    {
        TableAjaxProcessor.isDbType = isDbType;
    }


    /**
     * Processes an incoming HTTP request to perform operations based on a specified query
     * ID. The method should handle the request, execute the associated query, and return
     * the result as a JSONObject.
     *
     * @param request The HTTP request to process.
     * @param queryId The identifier of the query to be executed.
     * @return A JSONObject containing the result of processing the request.
     *
     * @AIGeneratedComment.
     */
    public abstract JSONObject processRequest(HttpServletRequest request, String queryId);


    /**
     * Constructs a SQL query based on the parameters provided by the DataTableRequest and
     * the HttpServletRequest. This method should be implemented to translate the web
     * request parameters into a valid SQL query that can be executed to fetch the
     * required data.
     *
     * @param request The HTTP request containing parameters for the query construction.
     * @param columns The list of column names to be included in the query.
     * @param query The base query to be augmented.
     * @param dataTableRequest The DataTableRequest object containing additional
     *            information for query construction.
     * @return The fully constructed SQL query string.
     *
     * @AIGeneratedComment.
     */
    public abstract String buildQuery(HttpServletRequest request, List<String> columns, String query, DataTableRequest dataTableRequest)
            throws AlepoCustomException;


    /**
     * Clears any internal state or cached data within the processor. This method should
     * be called to reset the processor's state before starting a new processing task.
     *
     * @AIGeneratedComment.
     */
    protected void clear()
    {
        processorMap.clear();
    }


    /**
     * Replaces commas in the input string with a safe delimiter to prevent issues in SQL
     * queries. This method is typically used to sanitize input that will be used in a
     * comma-separated context within SQL statements.
     *
     * @param value The string to be sanitized by replacing commas.
     * @return A string with commas replaced by a predefined safe delimiter.
     *
     * @AIGeneratedComment.
     */
    protected String replaceCOMMA(String value)
    {
        String resultValue = value;
        if (!StringUtils.isEmpty(resultValue))
        {
            resultValue = resultValue.replace(AT + COMMA + AT, COMMA);
        }
        return resultValue;
    }


    /**
     * Substitutes parameters in a SQL query with values from an HTTP request. This method
     * scans the provided query for placeholders and replaces them with actual values from
     * the request parameters, effectively customizing the query before execution.
     *
     * @param request The HTTP request containing parameters to replace in the query.
     * @param query The SQL query with placeholders for parameters.
     * @return The query with parameters replaced by actual values from the request.
     * @throws AlepoCustomException If parameter replacement fails.
     *
     * @AIGeneratedComment.
     */
    public String replaceParameters(HttpServletRequest request, String query)
    {
        String resultQuery = query;
        String replaceValues = ParamUtil.getString(request, "replaceValues", null);
        if (!StringUtils.isEmpty(replaceValues))
        {
            String[] arrKeyValues = replaceValues.split(COMMA, -1);
            for (String keyValues : arrKeyValues)
            {
                String[] keyValue = keyValues.split("=", -1);
                String key = keyValue[0];
                String value = BLANK;
                if (keyValue.length > 1)
                {
                    value = keyValue[1];
                }
                logger.trace("replacing " + key + ", by: " + value);
                resultQuery = resultQuery.replaceAll(AT + key + AT, value);
            }
        }
        return resultQuery;
    }


    /**
     * Generates filter criteria for SQL queries based on HTTP request parameters and a
     * predefined set of columns. This method interprets the request to extract filter
     * conditions and appends them to the existing criteria string, ensuring that the
     * resulting SQL query reflects the specified filters.
     *
     * @param request The HTTP request containing filter parameters.
     * @param columns The list of columns to consider for filtering.
     * @param criteria The initial filter criteria to be augmented.
     * @return The enhanced filter criteria as a String.
     * @throws AlepoCustomException If there is an error in generating the filter
     *             criteria.
     *
     * @AIGeneratedComment.
     */
    protected String getFilterCriteria(HttpServletRequest request, List<String> columns, String criteria) throws AlepoCustomException
    {
        String resultCriteria = criteria;
        String appFilter = null;
        String filter = ParamUtil.getString(request, APP_FILTER);
        if (StringUtils.isEmpty(filter))
        {
            logger.trace("Application Filter Not Required.. Returning");
            return resultCriteria;
        }
        List<String> filterList = Arrays.asList(filter.split(COMMA));
        logger.info("appFilter List=" + filterList);
        for (String filterString : filterList)
        {
            String[] keyVal = filterString.split(COLON);
            if (keyVal.length > 0)
            {
                String column = keyVal[0];
                String entityAttr = column;
                if (entityAttr.startsWith("table.") && keyVal.length > 1 && !StringUtils.isEmpty(keyVal[1]))
                {
                    // WIND-45 - To support ipv6 address search
                    // input format should be
                    // <column-name>:[ipv6]<search-string>:<condition>
                    // This code snippet taken from EMS - start
                    if (keyVal[1].startsWith("[ipv6]") && keyVal.length > 2)
                    {
                        keyVal[1] = filterString.substring(filterString.indexOf(COLON) + 1, filterString.lastIndexOf(COLON));
                        keyVal[2] = filterString.substring(filterString.lastIndexOf(COLON) + 1);
                        keyVal[2] = keyVal[2].equalsIgnoreCase(EQ) ? " = " : keyVal[2];
                    }
                    // This code snippet taken from EMS - end
                    String value = valueToSearch(entityAttr, keyVal[1]);
                    logger.trace("AppFilter Key Value key=" + keyVal[0] + ", value=" + value);
                    String condition = EQUALS_TO;
                    if (keyVal.length > 2)
                    {
                        condition = SPACE + keyVal[2] + SPACE;
                    }
                    if (IN.equalsIgnoreCase(condition.trim()))
                    {
                        value = value.replace(AT, COMMA);
                        value = value.replace(APOSTROPHE, BLANK);
                    }
                    else if (condition.trim().startsWith("customFilter"))
                    {
                        value = value.replace(APOSTROPHE, BLANK);
                        value = executeAndDerive(value);
                        condition = SPACE + condition.split("\\$")[1] + SPACE;
                    }
                    entityAttr = entityAttr.replace("table.", BLANK);
                    if (appFilter == null)
                    {
                        appFilter = StringEscapeUtils.escapeSql(entityAttr) + condition + value;
                    }
                    else
                    {
                        if (OR.equalsIgnoreCase(condition.trim()))
                        {
                            appFilter += " or " + StringEscapeUtils.escapeSql(entityAttr) + EQUAL + value;
                        }
                        else
                        {
                            appFilter += " and " + StringEscapeUtils.escapeSql(entityAttr) + condition + value;
                        }
                    }
                }
            }
        }
        if (appFilter != null)
        {
            resultCriteria += " and (" + appFilter + ")";
        }
        return resultCriteria;
    }


    /**
     * Executes a predefined operation on the provided value and derives a new value. This
     * method may involve calling external services, applying algorithms, or performing
     * calculations based on the input value to produce the derived value.
     *
     * @param value The input value to be processed.
     * @return The derived value as a result of the operation.
     *
     * @AIGeneratedComment.
     */
    private String executeAndDerive(String value)
    {
        try
        {
            String[] executeInfo = value.split(AT);
            if (executeInfo.length == 3)
            {
                return (String) Class.forName(executeInfo[0]).getMethod(executeInfo[1], String.class).invoke(null, executeInfo[2]);
            }
        }
        catch (NoSuchMethodException | SecurityException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug(e.getMessage());
        }
        return BLANK;
    }


    /**
     * Builds a complex search criteria string for SQL queries based on HTTP request
     * parameters and a list of columns. This method is used to construct advanced search
     * conditions, combining user inputs from the request with the specified columns to
     * form a comprehensive search criteria.
     *
     * @param request The HTTP request containing advanced search parameters.
     * @param columns The list of database columns to be included in the search.
     * @param criteria The initial search criteria to which the advanced conditions will
     *            be appended.
     * @return The complete search criteria as a String.
     * @throws AlepoCustomException If there is an issue constructing the search criteria.
     *
     * @AIGeneratedComment.
     */
    protected String getAdvancedSearchCriteria(HttpServletRequest request, List<String> columns, String criteria) throws AlepoCustomException
    {
        String resultCriteria = criteria;
        String columnFilter = null;
        String aColumn = ParamUtil.getString(request, "searchColumns");
        String aValues = ParamUtil.getString(request, "searchValues");
        String aCondition = ParamUtil.getString(request, "searchConditions");
        List<String> searchColumns = Arrays.asList(aColumn.split(COMMA));
        List<String> searchValues = Arrays.asList(aValues.split(COMMA));
        List<String> searchConditions = Arrays.asList(aCondition.split(COMMA));
        logger.info("searchColumns=" + searchColumns + "\n searchConditions=" + searchConditions + "\n" + "searchValues=" + searchValues);
        if (searchValues == null || searchValues.size() == 0)
        {
            logger.trace("Advanced Search Not Required.. Returning");
            return resultCriteria;
        }
        for (int i = 0; i < searchColumns.size(); i++)
        {
            String columnName = searchColumns.get(i);
            String entityAttr = columnName;
            String searchValue = BLANK;
            if (searchValues.size() > i)
            {
                searchValue = searchValues.get(i);
            }
            if (!StringUtils.isEmpty(columnName))
            {
                if (entityAttr.startsWith("table."))
                {
                    String searchCondition = "=";
                    if (searchConditions.size() > i)
                    {
                        searchCondition = searchConditions.get(i);
                    }
                    if (searchValue.trim().startsWith("[dib]"))
                    {
                        String dateInBetweenCond = getDateInBetween(columnName, searchValue);
                        columnFilter = StringUtils.isBlank(columnFilter) ? dateInBetweenCond : (columnFilter + " AND " + dateInBetweenCond);
                        continue;
                    }
                    String value;
                    try
                    {
                        value = valueToSearch(entityAttr, searchValue);
                    }
                    catch (AlepoCustomException e1)
                    {
                        throw new AlepoCustomException(e1.getOperation(), e1.getErrorKey(), e1, entityAttr);
                    }
                    String searchKeys = BLANK;
                    try
                    {
                        searchKeys = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "search Filters",
                                AjaxHelper.getActualEntity(entityAttr));
                    }
                    catch (SystemException e)
                    {
                        logger.debug("error accour in fetching fileter");
                    }
                    if (!StringUtils.isEmpty(searchKeys))
                    {
                        String[] orKeys = searchKeys.split(COMMA);
                        if (orKeys.length > 0)
                        {
                            StringBuilder phoneFilter = new StringBuilder(" ( ");
                            for (int k = 0; k < orKeys.length; k++)
                            {
                                logger.debug("columnFilter : " + columnFilter);
                                if (!phoneFilter.toString().equals(" ( "))
                                {
                                    phoneFilter.append(OR);
                                }
                                phoneFilter.append(AjaxHelper.getValueWithCondition(orKeys[k], searchCondition, value));
                            }
                            phoneFilter.append(" ) ");
                            columnFilter = StringUtils.isBlank(columnFilter) ? phoneFilter.toString() : (columnFilter + " and " + phoneFilter);
                        }
                    }
                    else
                    {
                        columnFilter = StringUtils.isBlank(columnFilter)
                                ? AjaxHelper.getValueWithCondition(entityAttr, searchCondition, value)
                                : (columnFilter + " AND " + AjaxHelper.getValueWithCondition(entityAttr, searchCondition, value));
                    }
                }
            }
        }
        if (StringUtils.isNotBlank(columnFilter))
        {
            resultCriteria = resultCriteria + " and (" + columnFilter + ")";
        }
        logger.debug("Criteria ::" + resultCriteria);
        return resultCriteria;
    }


    /**
     * Creates a SQL condition to search for records where a date column falls between two
     * dates. This method is used to generate the 'BETWEEN' clause for date columns based
     * on a range specified by the valueToSearch.
     *
     * @param columnName The name of the date column in the database.
     * @param valueToSearch The range of dates to search between, typically in the format
     *            'startDate to endDate'.
     * @return A SQL 'BETWEEN' clause as a String.
     * @throws AlepoCustomException If the input format is incorrect or the clause cannot
     *             be constructed.
     *
     * @AIGeneratedComment.
     */
    private String getDateInBetween(String columnName, String valueToSearch) throws AlepoCustomException
    {
        String[] values = valueToSearch.split("&&");
        columnName = columnName.replace("table.", BLANK);
        
        // Process start and end dates with timezone conversion
        String startDateStr = valueToSearch(columnName, values[0]);
        String endDateStr = valueToSearch(columnName, values[1]);
        
        // If timezone context is active and these are date values, adjust the range
        TimeZone userTZ = TimezoneHelper.getCurrentUserTimezone();
        if (userTZ != null && values[0].contains("[dib]"))
        {
            try
            {
                
                // Parse the dates from the converted strings
                String cleanStartDate = values[0].replace("[dib]", BLANK).trim();
                String cleanEndDate = values[1].replace("[dib]", BLANK).trim();
                
                Date startDate = AjaxHelper.convertStringToDate(cleanStartDate);
                Date endDate = AjaxHelper.convertStringToDate(cleanEndDate);
                
                // Get start of day in UTC for start date
                Date utcStartOfDay = TimezoneUtil.getStartOfDayUTC(startDate, userTZ);
                // Get end of day in UTC for end date
                Date utcEndOfDay = TimezoneUtil.getEndOfDayUTC(endDate, userTZ);
                
                startDateStr = APOSTROPHE + AjaxHelper.getSQLdbDateFormate(utcStartOfDay) + APOSTROPHE;
                endDateStr = APOSTROPHE + AjaxHelper.getSQLdbDateFormate(utcEndOfDay) + APOSTROPHE;
                
                logger.info("[SEARCH-DATE-RANGE-TO-UTC] Date range converted: " + 
                          cleanStartDate + " - " + cleanEndDate + " [" + userTZ.getID() + 
                          "] -> " + utcStartOfDay + " - " + utcEndOfDay + " [UTC]");
            }
            catch (Exception e)
            {
                logger.warn("Failed to convert date range with timezone, using original values", e);
                // Keep the original converted values
            }
        }
        
        String whereCondition = columnName + " BETWEEN " + startDateStr + " AND " + endDateStr;
        return whereCondition;
    }


    /**
     * Transforms a value into a format suitable for search operations in the database.
     * This method takes user input and converts it into a standardized format that can be
     * used to perform search queries against the database, potentially applying
     * validation and conversion logic.
     *
     * @param key The key representing the type of the value to be transformed.
     * @param value The user input value to be transformed for search.
     * @return The transformed value as a String.
     * @throws AlepoCustomException If the transformation process fails.
     *
     * @AIGeneratedComment.
     */
    protected String valueToSearch(String key, String value) throws AlepoCustomException
    {
        String resultValue = value;
        if (resultValue.trim().startsWith("[d]"))
        {
            resultValue = resultValue.replace("[d]", BLANK).trim();
            
            // Convert date to UTC if timezone context is active
            TimeZone userTZ = TimezoneHelper.getCurrentUserTimezone();
            if (userTZ != null)
            {
                try
                {
                    DateParserHelper dateParser = DateParserHelper.getInstance();
                    // Parse date in user timezone and convert to UTC
                    Date parsedDate = dateParser.parseDate(resultValue, "=", "searchDate");
                    String dbFormat = AjaxHelper.getSQLdbDateFormate(parsedDate);
                    
                    logger.info("Converting search date: '" + resultValue + 
                              "' [" + userTZ.getID() + "] -> '" + dbFormat + "' [UTC]");
                    
                    // Quote the date string to prevent Hibernate from interpreting colons as parameters
                    return "'" + dbFormat + "'";
                }
                catch (Exception e)
                {
                    logger.warn("Failed to parse date with timezone conversion: " + resultValue, e);
                    // Fallback to original behavior
                    return AjaxHelper.getDbDateFormat(resultValue);
                }
            }
            else
            {
                logger.debug("No timezone context - using date as-is: " + resultValue);
            }
            
            return AjaxHelper.getDbDateFormat(resultValue);
        }
        if (resultValue.trim().startsWith("[dib]"))
        {
            resultValue = resultValue.replace("[dib]", BLANK).trim();
            
            // Convert date to UTC if timezone context is active
            TimeZone userTZ2 = TimezoneHelper.getCurrentUserTimezone();
            if (userTZ2 != null)
            {
                try
                {
                    Date convertedDate = AjaxHelper.convertStringToDate(resultValue);
                    // The date is in user timezone, convert to UTC
                    Date utcDate = TimezoneUtil.toUTC(convertedDate, userTZ2);
                    // Quote the date string to prevent Hibernate from interpreting colons as parameters
                    return "'" + AjaxHelper.getSQLdbDateFormate(utcDate) + "'";
                }
                catch (Exception e)
                {
                    logger.warn("Failed to convert date with timezone: " + resultValue, e);
                    // Fallback to original behavior
                    return AjaxHelper.getSQLdbDateFormate(AjaxHelper.convertStringToDate(resultValue));
                }
            }
            
            return AjaxHelper.getSQLdbDateFormate(AjaxHelper.convertStringToDate(resultValue));
        }
        if (resultValue.trim().startsWith("[ms]"))
        {
            resultValue = resultValue.replace("[ms]", BLANK).trim();
            
            // Convert milliseconds date to UTC if timezone context is active
            TimeZone userTZ3 = TimezoneHelper.getCurrentUserTimezone();
            if (userTZ3 != null)
            {
                try
                {
                    DateParserHelper dateParser = DateParserHelper.getInstance();
                    // Parse date in user timezone and convert to UTC
                    Date parsedDate = dateParser.parseDate(resultValue, "=", "searchDate");
                    // Format back to DB format string
                    return AjaxHelper.getSQLdbDateFormate(parsedDate);
                }
                catch (Exception e)
                {
                    logger.warn("[MS-DATE-ERROR] Failed to parse milliseconds date with timezone conversion: " + resultValue, e);
                    // Fallback to original behavior
                    return AjaxHelper.getDbDateFormat(resultValue);
                }
            }
            
            return AjaxHelper.getDbDateFormat(resultValue);
        }
        if (resultValue.trim().startsWith("[ip]"))
        {
            resultValue = resultValue.replace("[ip]", BLANK);
            try
            {
                resultValue = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(resultValue));
            }
            catch (Exception e)
            {
                logger.error(e);
                resultValue = "-1";
            }
        }
        if (resultValue.trim().startsWith("[aip]"))
        {
            resultValue = resultValue.replace("[aip]", BLANK);
            try
            {
                resultValue = String.valueOf(CommonUtils.getInstance().ipToLong(resultValue));
            }
            catch (Exception e)
            {
                logger.error(e);
                resultValue = "-1";
            }
        }
        else if (resultValue.trim().startsWith("[ipv6]"))
        {
            return APOSTROPHE + resultValue.replace("[ipv6]", BLANK) + APOSTROPHE;
        }
        return APOSTROPHE + StringEscapeUtils.escapeSql(resultValue) + APOSTROPHE;
    }


    /**
     * Formats a value for display based on the key provided. This method applies
     * formatting rules to the value parameter to prepare it for presentation to the user.
     * Formatting may include localization, applying display templates, or other
     * transformations.
     *
     * @param key The key that determines how the value should be formatted.
     * @param value The value to be formatted for display.
     * @return The formatted value as a String.
     *
     * @AIGeneratedComment.
     */
    protected String valueToDisplay(String key, String value)
    {
        String resultValue = value;
        String resulrKey = key.trim().replace("table.", BLANK);
        try
        {
            if (resulrKey.startsWith("[ip]") || resulrKey.startsWith("[aip]"))
            {
                logger.trace("key=" + resulrKey + ", value=" + resultValue);
                if (!StringUtils.isEmpty(resultValue) && null != resultValue)
                {
                    resultValue = CommonUtils.getInstance().convertIpToString(Long.parseLong(resultValue));
                }
                else
                {
                    resultValue = BLANK;
                }
            }
            if (resulrKey.startsWith("[ms]"))
            {
                logger.trace("key=" + resulrKey + ", value=" + resultValue);
                if (!StringUtils.isEmpty(resultValue) && null != resultValue)
                {
                    resultValue = AjaxHelper.convertMStoStringDate(resultValue);
                }
                else
                {
                    resultValue = BLANK;
                }
            }
            // Handle date columns marked with [d] prefix - convert from UTC to user timezone
            if (resulrKey.startsWith("[d]"))
            {
                logger.trace("key=" + resulrKey + ", value=" + resultValue);
                if (!StringUtils.isEmpty(resultValue) && null != resultValue)
                {
                    TimeZone userTZ = TimezoneHelper.getCurrentUserTimezone();
                    if (userTZ != null)
                    {
                        try
                        {
                            Date utcDate = null;
                            
                            // Try to parse the date using different formats
                            try {
                                // First try: Parse using configured date format
                                SimpleDateFormat configFormat = new SimpleDateFormat(AjaxHelper.getConfigDateFormat());
                                configFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                                utcDate = configFormat.parse(resultValue);
                            } catch (Exception e1) {
                                try {
                                    // Second try: Parse using database date format
                                    SimpleDateFormat dbFormat = new SimpleDateFormat(AjaxHelper.DATABASE_DATE_FORMAT);
                                    dbFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                                    utcDate = dbFormat.parse(resultValue);
                                } catch (Exception e2) {
                                    try {
                                        // Third try: Parse using Oracle to MariaDB format
                                        SimpleDateFormat oracleFormat = new SimpleDateFormat(AjaxHelper.ORACLE_TO_MARIADB_DATE_FORMAT);
                                        oracleFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                                        utcDate = oracleFormat.parse(resultValue);
                                    } catch (Exception e3) {
                                        // Final fallback: Use AjaxHelper's convertStringToDate
                                        utcDate = AjaxHelper.convertStringToDate(resultValue);
                                    }
                                }
                            }
                            
                            if (utcDate != null) {
                                // Convert from UTC to user's timezone for display
                                Date localDate = TimezoneUtil.fromUTC(utcDate, userTZ);
                                // Format for display using configured format
                                resultValue = AjaxHelper.formatDate(localDate);
                                
                                logger.debug("Converting display date: '" + value + 
                                          "' [UTC] -> '" + resultValue + "' [" + userTZ.getID() + "]");
                            }
                        }
                        catch (Exception e)
                        {
                            logger.warn("Failed to convert date from UTC: " + resultValue, e);
                            // Keep original value if conversion fails
                        }
                    }
                    else
                    {
                        logger.trace("No timezone context - displaying UTC date as-is: " + resultValue);
                    }
                }
                else
                {
                    resultValue = BLANK;
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return resultValue;
    }


    /**
     * Retrieves the corresponding database column name for a given search field. This
     * method is used to map user-friendly search field names to their actual database
     * column names.
     *
     * @param coumnName The name of the search field.
     * @return The database column name associated with the search field.
     *
     * @AIGeneratedComment.
     */
    protected String getSearchColumn(String coumnName)
    {
        String resultCoumnName = coumnName.trim().replace("table.", BLANK);
        if (resultCoumnName.startsWith("[d]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[d]", BLANK);
            if (resultCoumnName.contains("@"))
            {
                // Splitting the resultColumnName by '@'
                String[] parts = resultCoumnName.split("@");
                // Handling the case when there's something to append (i.e., more than one
                // part)
                if (parts.length > 1)
                {
                    resultCoumnName = AjaxHelper.convertDateToString(parts[0].trim());
                    // Appending the part after '@' with "As"
                    resultCoumnName = resultCoumnName + " AS " + parts[1].trim();
                }
                else
                {
                    // if there is nothing after '@', just use the first part
                    resultCoumnName = AjaxHelper.convertDateToString(parts[0].trim());
                }
            }
            else
            {
                resultCoumnName = AjaxHelper.convertDateToString(resultCoumnName);
            }
        }
        if (resultCoumnName.startsWith("[ms]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[ms]", BLANK);
            // resultCoumnName = AjaxHelper.convertMStoStringDate(resultCoumnName);
        }
        if (resultCoumnName.startsWith("[ip]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[ip]", BLANK);
        }
        if (resultCoumnName.startsWith("[aip]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[aip]", BLANK);
        }
        return resultCoumnName;
    }


    /**
     * Generates a bulk processing SQL query based on parameters provided within an HTTP
     * request. This method parses the request to extract relevant query parameters and
     * constructs a SQL query to perform bulk operations on database records.
     *
     * @param request The HTTP request containing query parameters.
     * @return A SQL query string for bulk processing.
     * @throws Exception If there is an error in parsing the request or constructing the
     *             query.
     *
     * @AIGeneratedComment.
     */
    protected String createBulkProcesingQuery(HttpServletRequest request) throws Exception
    {
        String queryId = request.getParameter("queryId");
        String query = SqlQueriesUtil.getInstance().getQuery(queryId);
        if (StringUtils.isEmpty(query))
        {
            logger.error("No Query Found for QueryId : " + queryId);
            return BLANK;
        }
        String sColumnList = request.getParameter("sColumns");
        List<String> sColumns = Arrays.asList(sColumnList.split(COMMA));
        logger.trace("sCoumns=" + sColumns);
        String newQuery = buildQuery(request, sColumns, query, null);
        logger.trace("newQuery=" + newQuery);
        if (newQuery != null)
        {
            query = newQuery;
            logger.debug("ADD_NO_SELECT = " + request.getParameter("ADD_NO_SELECT"));
            if (request.getParameter("ADD_NO_SELECT") == null)
            {
                logger.debug("Selected columns needs to be mofied..with one passed from datatable");
                StringBuilder selectClause = new StringBuilder("Select ");
                for (String entityAttr : sColumns)
                {
                    if (entityAttr.startsWith("table.") || entityAttr.startsWith("[d]table.") || entityAttr.startsWith("[ip]table."))
                    {
                        selectClause.append(getSearchColumn(entityAttr).replace(AT, " AS ") + ", ");
                    }
                }
                query = query.replaceFirst("(?i)select", selectClause.toString());
                query = query.replaceFirst("SELECT_CLAUSE", "1");
            }
            logger.debug("Executing Query : " + query);
        }
        return query;
    }


    /**
     * Constructs an 'ORDER BY' clause for SQL queries based on the entity attribute, sort
     * direction, and a default order. This method ensures that the resulting SQL query
     * will order the results according to the specified parameters. If 'orderBy' is not
     * provided or is empty, it defaults to ordering by the entity attribute.
     *
     * @param entityAttr The entity attribute to sort by.
     * @param sSortDir The direction of sorting ('asc' or 'desc').
     * @param orderBy The default order by clause if no entityAttr is provided.
     * @return The constructed 'ORDER BY' clause for SQL queries.
     *
     * @AIGeneratedComment.
     */
    protected String getOrderBy(String entityAttr, String sSortDir, String orderBy)
    {
        if (entityAttr.startsWith("table.") || entityAttr.startsWith("[ip]table.") || entityAttr.startsWith("[aip]table.")
                || entityAttr.startsWith("[d]table."))
        {
            if (orderBy == null || orderBy == StringPool.BLANK)
            {
                orderBy = "order by " + AjaxHelper.getActualEntity(entityAttr);
            }
            else
            {
                orderBy = orderBy + ", " + AjaxHelper.getActualEntity(entityAttr);
            }
            if (!StringUtils.isEmpty(orderBy) && orderBy != null && orderBy.contains(AT))
            {
                String[] arr = orderBy.split(AT);
                orderBy = arr[0];
            }
            if (sSortDir.equalsIgnoreCase("asc"))
            {
                orderBy = orderBy + " asc";
            }
            else
            {
                orderBy = orderBy + " desc";
            }
        }
        return orderBy;
    }
}
