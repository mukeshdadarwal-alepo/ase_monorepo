package com.alepo.se.administrator.processor.list;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.NoRecordFoundException;
import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.datatable.list.DatatableUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.DateParserHelper;
import com.alepo.se.workflow.utils.SQLQueryPlaceHolderUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.administrator.utils.TimezoneHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.springframework.util.LinkedCaseInsensitiveMap;


/**
 * The SqlTableProcessor class is an abstract class that extends RequestProcessorAbstract,
 * providing a framework for processing SQL table-related requests.
 *
 * This class is designed to be subclassed by specific SQL table processors which
 * implement the abstract methods to handle various types of SQL operations such as
 * insert, update, delete, and query. It provides common functionalities and structures
 * that are shared across different SQL table processors.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public abstract class SqlTableProcessor extends RequestProcessorAbstract
{

    protected final static String REQUEST = "request";
    protected final static String RESPONSE = "response";
    protected final static String WITHOUTWHERE = "isWithoutWhere";
    protected Map<String, TableData> _requestMap = null;
    protected Map<String, String> _responseMap = null;
    boolean _withoutWhereAllowed = false;
    private String _query;
    private static String IPSTRING = "[ip]";
    private List<String> filterParameters;
    /**
     * A static list of strings representing the range of serial numbers. This list is
     * used to define the starting and ending serial number fields that are commonly used
     * in SQL table operations involving inventory or batch processing.
     *
     * @AIGeneratedComment.
     */
    private static List<String> SERIAL_NUMBER_STRING_LIST = new ArrayList<String>(Arrays.asList("SERIALNUMBERFROM", "SERIALNUMBERTO"));
    /**
     * A list of strict input operations that the SqlTableProcessor will enforce. This
     * list is used to hold operation names that need to be strictly checked during
     * processing, ensuring that only valid operations are performed on the SQL table.
     *
     * @AIGeneratedComment.
     */
    //
    private List<String> strictInputOperationList = new ArrayList<>();


    /**
     * Constructs a SqlTableProcessor with the specified property name and a flag to check
     * conditions. This constructor initializes the processor with the property name
     * provided, which is typically used to reference a specific SQL table configuration.
     * The check flag indicates whether certain conditions should be verified during
     * processing.
     *
     * @param propertyName The name of the property to be used in the processor.
     * @param check A boolean flag indicating whether to perform additional checks.
     * @throws AlepoCustomException if any custom exception occurs during the
     *             initialization process.
     *
     * @AIGeneratedComment.
     */
    protected SqlTableProcessor(String propertyName, boolean check) throws AlepoCustomException
    {
        super(propertyName, check);
    }


    /**
     * Constructs a new SqlTableProcessor instance using the provided propertyName. The
     * propertyName is used to configure and initialize the processor with specific
     * settings required for SQL table processing.
     *
     * @param propertyName The name of the property used to configure the processor.
     * @throws Exception if there is an error during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public SqlTableProcessor(String propertyName) throws Exception
    {
        super(propertyName, false);
    }


    /**
     * Retrieves a map that represents the structure and data of a request. This method is
     * used to obtain a predefined map that can be populated with data to form the request
     * to a database or service.
     *
     * @return A map representing the structure of a request.
     * @throws Exception if there is an error in retrieving the request map.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, TableData> getRequestMap() throws Exception
    {
        Map<String, TableData> map = new HashMap<String, TableData>();
        String requestStr = getProperty(getConfigurationParamName() + "." + REQUEST);
        _withoutWhereAllowed = GetterUtil.getBoolean(getProperty(getConfigurationParamName() + "." + WITHOUTWHERE));
        if (!_withoutWhereAllowed)
        {
            if (StringUtils.isEmpty(requestStr))
            {
                logger_.error("\"request\" parameter not found in Properties");
                throw new Exception("\"request\" parameter not found in Properties");
            }
            for (String entity : requestStr.split(";"))
            {
                String columns[] = entity.split(":");
                if (columns.length != 3)
                {
                    throw new Exception("Invalid Input in pipeline:[" + entity + "], expected: [<requestKey>:<tableColumn>:[ge/le/gt/lt/eq]]");
                }
                map.put(columns[0], TableData.setKeyValue(columns[1].trim(), columns[2].trim()));
            }
        }
        return map;
    }


    /**
     * Retrieves a map that represents the structure and data of a response. This method
     * is used to obtain a predefined map that can be populated with data to form the
     * response to a client or service request.
     *
     * @return A map representing the structure of a response.
     * @throws Exception if there is an error in retrieving the response map.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> getResponsetMap() throws Exception
    {
        Map<String, String> map = new HashMap<String, String>();
        String requestStr = getProperty(getConfigurationParamName() + "." + RESPONSE);
        if (StringUtils.isEmpty(requestStr))
        {
            logger_.error("\"request\" parameter not found in Properties");
            throw new Exception("\"request\" parameter not found in Properties");
        }
        for (String entity : requestStr.split(";"))
        {
            String columns[] = entity.split(":");
            if (columns.length != 2)
            {
                throw new Exception("Invalid Input in pipeline:[" + entity + "], expected: [<tableColumn>:<responseKey>]");
            }
            if (!columns[1].contains("[d]") && columns[0].contains("[d]"))
            {
                map.put(columns[0].replace("[COL]", ":"), columns[1].replace("[COL]", ":") + "[d]");
            }
            else
            {
                map.put(columns[0].replace("[COL]", ":"), columns[1].replace("[COL]", ":"));
            }
        }
        return map;
    }


    /**
     * Constructs an SQL query based on the inputMap containing query parameters. This
     * method interprets the inputMap to build a query string that includes WHERE
     * conditions, ordering, and other SQL clauses as necessary.
     *
     * @param inputMap A map containing key-value pairs representing various query
     *            parameters and values.
     * @return The constructed SQL query string.
     * @throws AlepoCustomException if there is an error in constructing the query.
     *
     * @AIGeneratedComment.
     */
    protected String processQuery(Map<String, String> inputMap) throws AlepoCustomException
    {
        String resultQuery = SqlQueriesUtil.getInstance().getQuery(_query);
        logger_.debug("============ QID : " + _query + " Query : " + resultQuery);
        if (StringUtils.isEmpty(resultQuery))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_NO_QUERY_LISTED, resultQuery);
        }
        resultQuery = appendWhereClause(resultQuery, inputMap);
        resultQuery = addSelectionCriteria(resultQuery);
        if (inputMap.containsKey("order"))
        {
            if (inputMap.get("order") != null && inputMap.get("order").equalsIgnoreCase("asc"))
            {
                logger_.trace("overriding default order, appending order as 'asc'");
                resultQuery = addOrder(resultQuery, "asc");
            }
            else if (inputMap.get("order") != null && inputMap.get("order").equalsIgnoreCase("desc"))
            {
                logger_.trace("overriding default order, appending order as 'desc'");
                resultQuery = addOrder(resultQuery, "desc");
            }
            else
            {
                logger_.trace("loading default order");
                resultQuery = addOrder(resultQuery);
            }
        }
        if (inputMap.containsKey("mode"))
        {
            if ("first".equalsIgnoreCase(inputMap.get("mode")))
            {
                logger_.trace("mode value: first, hence processing accordingly");
                resultQuery = addOrder(resultQuery, "asc");
            }
            else if ("last".equalsIgnoreCase(inputMap.get("mode")))
            {
                logger_.trace("mode value: last, hence processing accordingly");
                resultQuery = addOrder(resultQuery, "desc");
            }
            else
            {
                logger_.trace("No Mode present.. ");
                resultQuery = addOrder(resultQuery);
            }
        }
        else
        {
            logger_.trace("mode not passed in input parameters, processing default");
            resultQuery = addOrder(resultQuery);
        }
        resultQuery = SQLQueryPlaceHolderUtil.parseQueryPlaceHolders(inputMap, resultQuery);
        logger_.trace(StringPool.NEW_LINE + _query + " =  " + StringPool.NEW_LINE + resultQuery + StringPool.NEW_LINE);
        return resultQuery;
    }


    /**
     * Determines the maximum fetch size for a database query based on the input
     * parameters provided in the inputMap. This method interprets the inputMap to extract
     * parameters that dictate the number of records to be fetched from the database.
     *
     * @param inputMap A map containing key-value pairs where keys may include parameters
     *            related to fetch size.
     * @return The maximum number of records to fetch as determined by the inputMap
     *         parameters.
     *
     * @AIGeneratedComment.
     */
    protected int getMaxFetchSize(Map<String, String> inputMap)
    {
        int maxFetchSize = 1000;
        try
        {
            maxFetchSize = Integer.parseInt(getProperty(getConfigurationParamName() + ".max.resultset"));
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        if ("first".equalsIgnoreCase(inputMap.get("mode")) || "last".equalsIgnoreCase(inputMap.get("mode")))
        {
            logger_.trace("mode value: first, hence processing accordingly");
            maxFetchSize = 1;
        }
        else if (!StringUtils.isEmpty(inputMap.get("MaxCount")))
        {
            logger_.trace("overriding default MaxCount, Maxcount=" + inputMap.get("MaxCount"));
            try
            {
                maxFetchSize = Integer.parseInt(inputMap.get("MaxCount"));
            }
            catch (Exception e)
            {
                logger_.error(e);
            }
        }
        return maxFetchSize;
    }


    /**
     * Processes the inputMapTemp to generate a DelegateResponse containing the results of
     * the SQL query execution. This method orchestrates various steps such as parsing the
     * input map, constructing the query, executing it, and packaging the results.
     *
     * @param inputMapTemp A map containing the input parameters required to construct and
     *            execute the SQL query.
     * @return A DelegateResponse object containing the results of the query execution.
     * @throws QueryNotFoundException if the query constructed from the inputMapTemp is
     *             not found.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public DelegateResponse process(Map<String, Object> inputMapTemp) throws QueryNotFoundException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Map<String, String> inputMap = CommonUtils.getStringStringMap(inputMapTemp);
            String resultQuery = processQuery(inputMap);
            strictInputOperationList = Arrays
                    .asList(GetterUtil.getString(ConfUtil.get("strictInputOperationList"), StringPool.BLANK).split(StringPool.COMMA));
            Map<String, Object> responseMap = new HashMap<String, Object>();
            String[] responseParameters = getResponseParameters();
            int startIndex = AjaxHelper.getStart(inputMap.get("startIndex"));
            if (resultQuery.toUpperCase().contains("APPLICATION_DATE"))
            {
                Date date = new Date();
                SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
                String dbDate = AjaxHelper.getDbDateFormat(dateFormat.format(date));
                resultQuery = resultQuery.replace("@APPLICATION_DATE@", dbDate);
            }
            logger_.debug("Query to execute : " + resultQuery);
            List<Object> items = getItems(resultQuery, startIndex, getMaxFetchSize(inputMap));
            logger_.trace("{ rowCount: " + items.size() + "}");
            if (items.isEmpty())
            {
                throw new NoRecordFoundException(operation);
            }
            int i = 0;
            Map<String, String>[] rowMap = new Map[items.size()];
            for (Object item : items)
            {
                Map<String, String> tempMap = new LinkedCaseInsensitiveMap(items.size());
                if (item instanceof String)
                {
                    String processedValue = processValue(responseParameters[0], item);
                    String processedKey = processKey(responseParameters[0]);
                    tempMap.put(processedKey, processedValue);
                }
                else
                {
                    Object[] values = (Object[]) item;
                    int j = 0;
                    for (Object value : values)
                    {
                        String processedValue = processValue(responseParameters[j], value);
                        String processedKey = processKey(responseParameters[j]);
                        tempMap.put(processedKey, processedValue);
                        j++;
                    }
                }
                logger_.trace(" [" + i + "] : " + tempMap);
                rowMap[i++] = tempMap;
            }
            responseMap.put("rowMap", rowMap);
            delegateResponse.putKeyparamMap(responseMap);
            getTotalMatchedRecordsCount(delegateResponse, resultQuery, rowMap.length);
            logger_.trace("{ responseMap: " + responseMap + " }");
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (NoRecordFoundException noRecordFoundException)
        {
            logger_.error("No records found " + noRecordFoundException.getMessage());
            delegateResponse.setStatus(noRecordFoundException);
        }
        catch (AlepoCustomException alepoCustomException)
        {
            logger_.error(alepoCustomException.getMessage());
            logger_.debug(alepoCustomException.getCause());
            delegateResponse.setStatus(alepoCustomException);
        }
        catch (RuntimeException th)
        {
            logger_.error(" Error occurred while processing the request:" + th.getMessage());
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_UNABLE_TO_EXECUTE_QUERY, th.getMessage());
        }
        return delegateResponse;
    }


    /**
     * Updates the delegateResponse with the total number of records matched by the
     * resultQuery. This method is typically used to provide additional metadata about the
     * results of a query, such as the total number of records available for pagination.
     *
     * @param delegateResponse The response object to be updated with the total records
     *            count.
     * @param resultQuery The SQL query used to determine the total number of matched
     *            records.
     * @param totalRecords The total number of records to set in the delegateResponse.
     *
     * @AIGeneratedComment.
     */
    private void getTotalMatchedRecordsCount(DelegateResponse delegateResponse, String resultQuery, long totalRecords)
    {
        boolean returnTotalRecordsCount = GetterUtil.getBoolean(ConfUtil.get("returnTotalRecordsCount"), true);
        if (returnTotalRecordsCount)
        {
            try
            {
                delegateResponse.setValue("totalRecords", getTotalRecordsCount(resultQuery));
            }
            catch (SystemException | QueryNotFoundException e)
            {
                logger_.warn("Failed to get total records count :" + e.getMessage());
            }
        }
    }


    /**
     * Retrieves the total number of records based on the provided result query.
     *
     * @param resultQuery the SQL query to retrieve the count of records.
     * @return the total number of records.
     * @throws SystemException if a system exception occurred.
     * @throws QueryNotFoundException if the query was not found.
     */
    private long getTotalRecordsCount(String resultQuery) throws SystemException, QueryNotFoundException
    {
        List<Object> countQueryResult = CustomQueryLocalServiceUtil.queryResultSet(DatatableUtil.getCountQuery(resultQuery),
                filterParameters.toArray(new String[0]), null, null, 0, 1);
        return countQueryResult.isEmpty() ? 0 : ((Number) countQueryResult.get(0)).longValue();
    }


    /**
     * Retrieves a list of items from the database based on the resultQuery, starting at
     * the specified index and up to the maxCount. This method is used to paginate through
     * results of a database query.
     *
     * @param resultQuery The SQL query used to retrieve the items.
     * @param startIndex The starting index for pagination.
     * @param maxCount The maximum number of items to retrieve.
     * @return A list of objects representing the items retrieved from the database.
     * @throws SystemException if there is a system-level error during the database
     *             access.
     * @throws QueryNotFoundException if the resultQuery is not found or invalid.
     *
     * @AIGeneratedComment.
     */
    private List<Object> getItems(String resultQuery, int startIndex, int maxCount) throws SystemException, QueryNotFoundException
    {
        // Execute the parameterized query with filters
        logger_.info("filterParameters: " + filterParameters.toString());
        List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(resultQuery, filterParameters.toArray(new String[0]), null, null, startIndex,
                maxCount);
        return items;
    }


    /**
     * Processes a given key to ensure it is properly formatted for use in an SQL query.
     * This may involve sanitizing the key to prevent SQL injection or formatting it to
     * adhere to SQL syntax standards.
     *
     * @param key The key to be processed for SQL query usage.
     * @return The processed key suitable for inclusion in an SQL query.
     *
     * @AIGeneratedComment.
     */
    protected String processKey(String key)
    {
        return key.replace(IPSTRING, "").replace("[d]", "").replace("[b]", "");
    }


    /**
     * Appends a WHERE clause to a given SQL query based on the key-value pairs provided
     * in the inputMap. The method constructs the WHERE clause by iterating over the
     * inputMap and appending each key-value pair as a condition. If the inputMap is
     * empty, the original query is returned unmodified.
     *
     * @param query The base SQL query to which the WHERE clause should be appended.
     * @param inputMap A map containing key-value pairs representing column names and
     *            their corresponding filter values.
     * @return The modified SQL query with the WHERE clause appended.
     * @throws AlepoCustomException if there is an issue constructing the WHERE clause.
     *
     * @AIGeneratedComment.
     */
    protected String appendWhereClause(String query, Map<String, String> inputMap) throws AlepoCustomException
    {
        List<String> filterParametersList = new ArrayList<>();
        if (!_withoutWhereAllowed && (_requestMap == null || _requestMap.isEmpty()))
        {
            logger_.debug("no criteria to add to where clause");
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, _requestMap.keySet().toString());
        }
        StringBuilder whereClause = new StringBuilder();
        removeGenericNotRequiredColumn(inputMap);
        validateDateRangeRestriction(operation, _requestMap, inputMap);
        for (Entry<String, TableData> inputEntry : _requestMap.entrySet())
        {
            if (strictInputOperationList.contains(operation) && !_requestMap.containsKey(inputEntry.getKey()))
            {
                logger_.trace(
                        "The operation is checking for strict input parameters, only input parameters configured in the pipeline request are allowed");
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INVALID_PARAMETER_PASSED, inputEntry.getKey());
            }
            else
            {
                if (inputMap.containsKey(inputEntry.getKey()))
                {
                    TableData columnData = inputEntry.getValue();
                    if (columnData == null)
                    {
                        continue;
                    }
                    String columnName = columnData.getColumnName();
                    String columnCondition = columnData.getCondition();
                    String actualValue = inputMap.get(inputEntry.getKey());
                    if (columnCondition.equals("like"))
                    {
                        whereClause.append(" AND ").append(columnName).append(" like ?");
                        filterParametersList.add("%" + actualValue + "%");
                    }
                    else
                    {
                        if (columnName.contains("[d]"))
                        {
                            logger_.trace("date element appending to_date ");
                            String dateFunction = StringPool.BLANK;
                            if (DBManagerUtil.getDB().getDBType() == DBType.MARIADB)
                            {
                                dateFunction = " STR_TO_DATE(?, '%Y-%m-%d %H:%i:%s')";
                            }
                            else if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE || DBManagerUtil.getDB().getDBType() == DBType.POSTGRESQL)
                            {
                                dateFunction = " TO_DATE(?, 'YYYY-MM-dd HH24:MI:SS')";
                            }
                            else
                            {
                                logger_.error("Database Type: " + DBManagerUtil.getDB().getDBType().getName() + " Not Supported");
                            }
                            if (StringUtils.isEmpty(actualValue))
                            {
                                continue;
                            }
                            whereClause.append(" AND ").append(columnName.replace("[d]", "")).append(" ")
                                    .append(AjaxHelper.getSQLOperator(columnCondition)).append(dateFunction);
                            filterParametersList.add(new SimpleDateFormat(AjaxHelper.DATABASE_DATE_FORMAT)
                                    .format(DateParserHelper.getInstance().parseDate(actualValue, columnCondition, inputEntry.getKey())));
                        }
                        else if (columnName.contains(IPSTRING))
                        {
                            logger_.trace("got ip in request ip=" + actualValue + ", converting it to integer="
                                    + CommonUtils.getInstance().convertIpIntoLong(actualValue));
                            whereClause.append(" AND ").append(columnName.replace(IPSTRING, "")).append(" ")
                                    .append(AjaxHelper.getSQLOperator(columnCondition)).append(" ?");
                            filterParametersList.add(String.valueOf(CommonUtils.getInstance().convertIpIntoLong(actualValue)));
                        }
                        else
                        {
                            if (AjaxHelper.getSQLOperator(columnCondition).equals("in"))
                            {
                                if (StringUtils.isEmpty(actualValue))
                                {
                                    continue;
                                }
                                List<String> valuesList = new ArrayList<>();
                                if (actualValue.contains(","))
                                {
                                    actualValue = actualValue.replaceAll(StringPool.SPACE, StringPool.BLANK);
                                    valuesList = Arrays.asList(actualValue.split(","));
                                }
                                else
                                {
                                    valuesList.add(actualValue);
                                }
                                whereClause.append(" AND ").append(columnName).append(" ").append(AjaxHelper.getSQLOperator(columnCondition))
                                        .append(" (");
                                for (int i = 0; i < valuesList.size(); i++)
                                {
                                    whereClause.append("?");
                                    if (i < valuesList.size() - 1)
                                    {
                                        whereClause.append(",");
                                    }
                                    filterParametersList.add(valuesList.get(i));
                                }
                                whereClause.append(")");
                            }
                            else if (SERIAL_NUMBER_STRING_LIST.contains(inputEntry.getKey().toUpperCase()))
                            {
                                String modifiedvalue = "cast(? as int)";
                                whereClause.append(" AND ").append(columnName).append(" ").append(AjaxHelper.getSQLOperator(columnCondition))
                                        .append(" ").append(modifiedvalue);
                                filterParametersList.add(actualValue);
                            }
                            else
                            {
                                whereClause.append(" AND ").append(columnName).append(" ").append(AjaxHelper.getSQLOperator(columnCondition))
                                        .append(" ?");
                                filterParametersList.add(actualValue);
                            }
                        }
                    }
                }
            }
        }
        logger_.trace("{where clause appended: " + whereClause + "}");
        // if no fields found to filter , throw MandatoryParameterMissingException
        if (!_withoutWhereAllowed)
        {
            if (StringUtils.isEmpty(whereClause.toString()))
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, _requestMap.keySet().toString());
            }
        }
        Pattern pattern = Pattern.compile("\\[WHERE_CLAUSE\\]");
        Matcher matcher = pattern.matcher(query);
        if (filterParameters != null)
        {
            filterParameters.clear();
        }
        else
        {
            filterParameters = new ArrayList<>();
        }
        if (matcher.results().count() > 1)
        {
            matcher.reset();  // Reset the matcher
            while (matcher.find())
            {
                filterParameters.addAll(filterParametersList);
            }
        }
        else
        {
            this.filterParameters = filterParametersList;
        }
        return query.replaceAll("\\[WHERE_CLAUSE\\]", Matcher.quoteReplacement(whereClause.toString()));
    }


    /**
     * Removes columns from the inputMap that are not required for the current operation.
     * This method is used to clean up the inputMap by eliminating any entries that are
     * not necessary for processing, thereby streamlining the data that will be used.
     *
     * @param inputMap A map containing input parameters which may include unnecessary
     *            columns.
     *
     * @AIGeneratedComment.
     */
    private void removeGenericNotRequiredColumn(Map<String, String> inputMap)
    {
        String apiMetaKeys = GetterUtil.get(ConfUtil.get("APIMetaKeysToSkipForQuery"), StringPoolExt.DEFAULT_API_META_KEYS);
        List<String> apiMetaKeysList = Arrays.asList(apiMetaKeys.split(","));
        for (String key : apiMetaKeysList)
        {
            inputMap.remove(key);
        }
    }


    /**
     * Adds selection criteria to the given SQL query based on predefined rules. This
     * method is responsible for modifying the query to include WHERE clauses or other
     * forms of selection based on the context or parameters of the request. It ensures
     * that the results returned by the query meet the necessary conditions.
     *
     * @param query The SQL query to which the selection criteria should be added.
     * @return The modified query string with the selection criteria included.
     *
     * @AIGeneratedComment.
     */
    protected String addSelectionCriteria(String query)
    {
        if (_responseMap == null || _responseMap.isEmpty())
        {
            logger_.error("no column to select");
            return null;
        }
        StringBuilder selectStatement = new StringBuilder();
        boolean isFirst = true;
        for (Entry<String, String> e : _responseMap.entrySet())
        {
            if (isFirst)
            {
                isFirst = false;
                selectStatement.setLength(0);
                selectStatement.append(processSelectionParameters(e.getKey(), e.getValue()));
            }
            else
            {
                selectStatement.append(StringPool.COMMA).append(processSelectionParameters(e.getKey(), e.getValue()));
            }
        }
        logger_.trace("{columns to select : " + selectStatement + "}");
        return query.replace("[SELECT_CLAUSE]", selectStatement.toString());
    }


    /**
     * Processes selection parameters used in SQL queries by comparing the sqlValue and
     * requestValue. This method ensures that the selection criteria provided in the
     * requestValue are valid and applicable to the corresponding sqlValue. It may modify
     * or format the value to fit the SQL syntax or business logic requirements.
     *
     * @param sqlValue The value from the SQL query to be compared or processed.
     * @param requestValue The value provided in the request that may alter the SQL query.
     * @return A string representing the processed or validated selection parameter.
     *
     * @AIGeneratedComment.
     */
    protected String processSelectionParameters(String sqlValue, String requestValue)
    {
        if (sqlValue.contains("[d]"))
        {
            return AjaxHelper.convertDateToString(sqlValue.replace("[d]", StringPool.BLANK));
        }
        else if (sqlValue.contains(IPSTRING))
        {
            return sqlValue.replace(IPSTRING, StringPool.BLANK);
        }
        return sqlValue;
    }


    /**
     * Retrieves an array of response parameter names that are expected in the result.
     * This method defines which parameters should be present in the response after
     * processing a request. It is used to construct the response object with the
     * appropriate structure and content.
     *
     * @return An array of strings representing the names of the response parameters.
     *
     * @AIGeneratedComment.
     */
    protected String[] getResponseParameters()
    {
        String[] responseParameters = new String[_responseMap.size()];
        int i = 0;
        for (Entry<String, String> e : _responseMap.entrySet())
        {
            responseParameters[i++] = e.getValue();
        }
        return responseParameters;
    }


    /**
     * Adds an ORDER BY clause to the given query using the specified order. This method
     * allows for explicit control over the ordering of results by accepting a forcedOrder
     * parameter that dictates the ordering criteria.
     *
     * @param query The SQL query to which the ORDER BY clause should be added.
     * @param forcedOrder A string specifying the columns and order direction (e.g. 'id
     *            DESC').
     * @return The modified query string with the ORDER BY clause included.
     *
     * @AIGeneratedComment.
     */
    protected String addOrder(String query, String forcedOrder)
    {
        String order = getProperty(getConfigurationParamName() + ".orderby.default");
        if (!StringUtils.isEmpty(forcedOrder))
        {
            logger_.trace("{ order taken from forcedOrder: " + forcedOrder + "}");
            order = forcedOrder;
        }
        return query.replace("[ORDERBY_CLAUSE]", order);
    }


    /**
     * Adds an ORDER BY clause to the given query based on predefined criteria. This
     * method is used to append an order specification to a query to ensure that the
     * results are returned in a specific order. The criteria for ordering are determined
     * by the implementation.
     *
     * @param query The SQL query to which the ORDER BY clause should be added.
     * @return The modified query string with the ORDER BY clause included.
     *
     * @AIGeneratedComment.
     */
    protected String addOrder(String query)
    {
        return addOrder(query, null);
    }


    /**
     * Processes a given value associated with a key and returns a string representation.
     * This method is typically used to convert or format values before they are used in a
     * query or stored in a database. It ensures that the value is properly handled
     * according to the business logic associated with the key.
     *
     * @param key The key associated with the value to be processed.
     * @param value The value to be processed.
     * @return A string representation of the processed value.
     *
     * @AIGeneratedComment.
     */
    protected String processValue(String key, Object value)
    {
        if (value == null || StringUtils.isEmpty(String.valueOf(value)))
        {
            return "";
        }
        try
        {
            if (key.contains("[d]"))
            {
                if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE || DBManagerUtil.getDB().getDBType() == DBType.POSTGRESQL)
                {
                    return TimezoneHelper.convertToUserTimezone(
                            AjaxHelper.formatDate(new SimpleDateFormat(AjaxHelper.ORACLE_TO_JAVA_DATE_FORMAT).parse(String.valueOf(value))));
                }
                else if (DBManagerUtil.getDB().getDBType() == DBType.MARIADB)
                {
                    return TimezoneHelper.convertToUserTimezone(
                            AjaxHelper.formatDate(new SimpleDateFormat(AjaxHelper.ORACLE_TO_MARIADB_DATE_FORMAT).parse(String.valueOf(value))));
                }
                else
                {
                    return String.valueOf(value);
                }
            }
            else if (key.contains("[b]"))
            {
                return String.valueOf(GetterUtil.getBoolean(String.valueOf(value)));
            }
            else if (String.valueOf(value).startsWith("$"))
            {
                return String.valueOf(value);
            }
            else if (key.contains(IPSTRING))
            {
                return CommonUtils.getInstance().convertIpToString(Long.parseLong(value + ""));
            }
            return value + "";
        }
        catch (Exception e)
        {
            logger_.debug(e);
            logger_.warn(e.getMessage());
            return StringPool.BLANK;
        }
    }


    /**
     * Processes the incoming request and returns a response. This method is the entry
     * point for handling requests and is responsible for orchestrating the flow of data
     * through various processing stages. It ensures that the context is prepared and
     * processed correctly, producing a DelegateResponse.
     *
     * @param ctx The context of the current request, containing necessary data and state.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            return process(ctx.getKeyparamMap());
        }
        catch (Throwable th)
        {
            logger_.error(th.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Sets the query identifier for the current database operation. This method is used
     * to assign a specific query ID which will be used for subsequent database
     * interactions within the same transaction or operation.
     *
     * @param _query The query identifier to be set.
     *
     * @AIGeneratedComment.
     */
    protected void setQueryId(String _query)
    {
        this._query = _query;
    }


    /**
     * Validates the date range restrictions based on the operation provided. It checks
     * the request data against the configured restrictions to ensure that the operation
     * can be performed within the allowed date range. If the restriction is violated, an
     * appropriate exception is thrown.
     *
     * @param operation The type of operation which requires date range validation.
     * @param _requestMap A map containing the request data with table names as keys.
     * @param inputMap A map containing input parameters which may include date range
     *            information.
     * @throws IllegalArgumentException If the date range is invalid or restrictions are
     *             violated.
     *
     * @AIGeneratedComment.
     */
    public void validateDateRangeRestriction(String operation, Map<String, TableData> _requestMap, Map<String, String> inputMap)
            throws AlepoCustomException
    {
        long configuredRangeRestriction = GetterUtil
                .getLong(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ListDaysLimitRestriction", operation), -1);
        if (configuredRangeRestriction <= 0)
            return;
        String startDateColumn = null;
        String endDateColumn = null;
        boolean datePresent = false;
        // Iterate over map to find start and end date columns
        for (Map.Entry<String, TableData> entry : _requestMap.entrySet())
        {
            if (entry.getValue().getColumnName().contains("[d]") && entry.getValue().getCondition().equals("ge"))
            {
                startDateColumn = entry.getKey();
                datePresent = true;
            }
            if (entry.getValue().getColumnName().contains("[d]") && entry.getValue().getCondition().equals("le"))
            {
                endDateColumn = entry.getKey();
                datePresent = true;
            }
        }
        // Extract actual dates from inputMap using column names
        String startDateString = GetterUtil.getString(inputMap.get(startDateColumn), StringPool.BLANK);
        String endDateString = GetterUtil.getString(inputMap.get(endDateColumn), StringPool.BLANK);
        if (datePresent && (StringUtils.isBlank(startDateString) || StringUtils.isBlank(endDateString)))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION_ONE_OF_THE_DATE_IS_NOT_PROVIDED,
                    startDateColumn, startDateString, endDateColumn, endDateString);
        }
        // Check if both values are not null
        if (StringUtils.isNotBlank(startDateString) && StringUtils.isNotBlank(endDateString))
        {
            Date startDate;
            Date endDate;
            try
            {
                startDate = DateParserHelper.getInstance().parseDate(startDateString, StringPoolExt.GE, startDateColumn);
                endDate = DateParserHelper.getInstance().parseDate(endDateString, StringPoolExt.LE, endDateColumn);
            }
            catch (AlepoCustomException e)
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, e.getMessage());
            }
            // Convert java.util.Date to java.time.LocalDate
            LocalDate localStartDate = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate localEndDate = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            // Calculate difference in days
            long daysBetween = ChronoUnit.DAYS.between(localStartDate, localEndDate);
            if (daysBetween > configuredRangeRestriction)
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED_DUE_TO_DAYS_LIMIT_RESTRICTION,
                        String.valueOf(configuredRangeRestriction));
        }
    }
}