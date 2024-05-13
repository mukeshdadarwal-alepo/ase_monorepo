/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.processor.list;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.NoRecordFoundException;
import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.datatable.list.DatatableUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SQLQueryPlaceHolderUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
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

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.springframework.util.LinkedCaseInsensitiveMap;

import com.liferay.portal.kernel.exception.SystemException;


/**
 * The class SqlTableProcessor processes and executes the Sql table queries from either
 * system or database.
 */
@Component(service = RequestProcessorAbstract.class)
public abstract class SqlTableProcessor extends RequestProcessorAbstract
{

    /** The Constant REQUEST. */
    protected final static String REQUEST = "request";
    /** The Constant RESPONSE. */
    protected final static String RESPONSE = "response";
    /** The Constant WITHOUTWHERE. */
    protected final static String WITHOUTWHERE = "isWithoutWhere";
    /** The _request map. */
    protected Map<String, TableData> _requestMap = null;
    /** The _response map. */
    protected Map<String, String> _responseMap = null;
    /** The _without where allowed. */
    boolean _withoutWhereAllowed = false;
    /** The _query. */
    private String _query;
    /** The ipstring. */
    private static String IPSTRING = "[ip]";
    /** The SERIAL_NUMBER_STRING_LIST */
    private static List<String> SERIAL_NUMBER_STRING_LIST = new ArrayList<String>(Arrays.asList("SERIALNUMBERFROM", "SERIALNUMBERTO"));
    //
    private List<String> strictInputOperationList = new ArrayList<>();


    /**
     * Instantiates a new Sql table processor.
     *
     * @param propertyName the property name
     * @param check the check
     * @throws AlepoCustomException the alepo custom exception
     */
    protected SqlTableProcessor(String propertyName, boolean check) throws AlepoCustomException
    {
        super(propertyName, check);
    }


    /**
     * Instantiates a new Sql table processor.
     * 
     * @param propertyName the property name
     * @throws Exception the exception
     */
    public SqlTableProcessor(String propertyName) throws Exception
    {
        super(propertyName, false);
    }


    /**
     * Returns the request map.
     * 
     * @return the request map
     * @throws Exception the exception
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
     * Returns the response map.
     * 
     * @return the responset map
     * @throws Exception the exception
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
     * Processes the query.
     * 
     * @param inputMap the input map
     * @return the string
     * @throws AlepoCustomException
     * @throws Exception the exception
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
     * Returns the maximum fetch size.
     * 
     * @param inputMap the input map
     * @return the max fetch size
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
     * Processes the response.
     * 
     * @param inputMapTemp the input map temp
     * @return the delegate response
     * @throws QueryNotFoundException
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
                    String prccessedKey = processKey(responseParameters[0]);
                    tempMap.put(prccessedKey, processedValue);
                }
                else
                {
                    Object[] values = (Object[]) item;
                    int j = 0;
                    for (Object value : values)
                    {
                        String processedValue = processValue(responseParameters[j], value);
                        String prccessedKey = processKey(responseParameters[j]);
                        tempMap.put(prccessedKey, processedValue);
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


    private void getTotalMatchedRecordsCount(DelegateResponse delegateResponse, String resultQuery, long totalRecords)
    {
        boolean returnTotalRecordsCount = GetterUtil.getBoolean(ConfUtil.get("returnTotalRecordsCount"), true);
        if (returnTotalRecordsCount)
        {
            try
            {
                delegateResponse.setValue("totalRecords", DatatableUtil.getTotalRecordsCount(_query, resultQuery));
            }
            catch (SystemException | QueryNotFoundException e)
            {
                logger_.warn("Failed to get total records count :" + e.getMessage());
            }
        }
    }


    private List<Object> getItems(String resultQuery, int startIndex, int maxCount) throws SystemException, QueryNotFoundException
    {
        QueryContext queryContext = new QueryContextImpl(_query);
        queryContext.setCustomQuery(resultQuery);
        queryContext.setStartCount(startIndex);
        queryContext.setMaxCount(maxCount);
        return CustomQueryLocalServiceUtil.queryResultSet(queryContext);
    }


    /**
     * Processes the key.
     * 
     * @param key the key
     * @return the string
     */
    protected String processKey(String key)
    {
        return key.replace(IPSTRING, "").replace("[d]", "").replace("[b]", "");
    }


    /**
     * Reads the configuration and gets the queries from file system/database.
     * 
     * @param query the query
     * @param inputMap the input map
     * @return the string
     * @throws AlepoCustomException
     * @throws Exception the exception
     */
    protected String appendWhereClause(String query, Map<String, String> inputMap) throws AlepoCustomException
    {
        if (!_withoutWhereAllowed && (_requestMap == null || _requestMap.isEmpty()))
        {
            logger_.debug("no criteria to add to where clause");
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, _requestMap.keySet().toString());
        }
        String whereClause = "";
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
                    String actualValue = inputMap.get(inputEntry.getKey());
                    if (columnData.getCondition().equals("like"))
                    {
                        whereClause = whereClause + " AND " + columnData.getColumnName() + " like '%" + actualValue + "%' ";
                    }
                    else
                    {
                        if (columnData.getColumnName().contains("[d]"))
                        {
                            logger_.trace("date element appending to_date ");
                            try
                            {
                                if (columnData.getCondition().equalsIgnoreCase("le") && actualValue.split(StringPoolExt.SPACE).length == 1)
                                {
                                    actualValue = actualValue + " 23:59:59";
                                }
                                actualValue = AjaxHelper.getDbDateFormat(actualValue);
                            }
                            catch (AlepoCustomException e1)
                            {
                                throw new AlepoCustomException(e1.getOperation(), e1.getErrorKey(), e1,
                                        inputEntry.getKey().replaceAll("\\[[a-z]*\\]", ""));
                            }
                            whereClause = whereClause + "and " + columnData.getColumnName().replace("[d]", "") + " "
                                    + AjaxHelper.getSQLOperator(columnData.getCondition()) + " " + actualValue + " ";
                        }
                        else if (columnData.getColumnName().contains(IPSTRING))
                        {
                            logger_.trace("got ip in request ip=" + actualValue + ", converting it to integer="
                                    + CommonUtils.getInstance().convertIpIntoLong(actualValue));
                            whereClause = whereClause + "and " + columnData.getColumnName().replace(IPSTRING, "") + " "
                                    + AjaxHelper.getSQLOperator(columnData.getCondition()) + " '"
                                    + CommonUtils.getInstance().convertIpIntoLong(actualValue) + "' ";
                        }
                        else
                        {
                            if (AjaxHelper.getSQLOperator(columnData.getCondition()).equals("in"))
                            {
                                if (actualValue.contains(","))
                                {
                                    actualValue = actualValue.replaceAll(StringPool.SPACE, StringPool.BLANK).replaceAll(StringPool.COMMA, "','");
                                }
                                if (StringUtils.isEmpty(actualValue))
                                {
                                    continue;
                                }
                                whereClause = whereClause + "and " + columnData.getColumnName() + " "
                                        + AjaxHelper.getSQLOperator(columnData.getCondition()) + "( '" + actualValue + "' )";
                            }
                            else if (SERIAL_NUMBER_STRING_LIST.contains(inputEntry.getKey().toUpperCase()))
                            {
                                String modifiedvalue = "cast(" + actualValue + " as int)";
                                whereClause = whereClause + "and " + columnData.getColumnName() + " "
                                        + AjaxHelper.getSQLOperator(columnData.getCondition()) + modifiedvalue + " ";
                            }
                            else
                            {
                                whereClause = whereClause + "and " + columnData.getColumnName() + " "
                                        + AjaxHelper.getSQLOperator(columnData.getCondition()) + " '" + actualValue + "' ";
                            }
                        }
                    }
                }
            }
        }
        logger_.trace("{where clause appended: " + whereClause + "}");
        // if no fields found to filter , throw
        // MandatoryParameterMissingException
        if (!_withoutWhereAllowed)
        {
            if (StringUtils.isEmpty(whereClause))
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, _requestMap.keySet().toString());
            }
        }
        return query.replaceAll("\\[WHERE_CLAUSE\\]", Matcher.quoteReplacement(whereClause));
    }


    /**
     * This method is added to remove APIMetaKeys from the inputMap which are not required
     * for the sql query processing e.g. process_datestamp
     *
     * @param inputMap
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
     * Adds the selection criteria.
     * 
     * @param query the query
     * @return the string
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
     * Processes the selection parameter.
     * 
     * @param sqlValue the sql value
     * @param requestValue the request value
     * @return the string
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
     * Returns the response parameter.
     * 
     * @return the response parameters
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
     * Adds the order.
     * 
     * @param query the query
     * @param forcedOrder the forced order
     * @return the string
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
     * Adds the order.
     * 
     * @param query the query
     * @return the string
     */
    protected String addOrder(String query)
    {
        return addOrder(query, null);
    }


    /**
     * Processes the value.
     * 
     * @param key the key
     * @param value the value
     * @return the string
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
                    return AjaxHelper.formatDate(new SimpleDateFormat(AjaxHelper.ORACLE_TO_JAVA_DATE_FORMAT).parse(String.valueOf(value)));
                }
                else if (DBManagerUtil.getDB().getDBType() == DBType.MARIADB)
                {
                    return AjaxHelper.formatDate(new SimpleDateFormat(AjaxHelper.ORACLE_TO_MARIADB_DATE_FORMAT).parse(String.valueOf(value)));
                }
                else
                {
                    return String.valueOf(value);
                }
            }
            else if (key.contains("[b]"))
            {
                return String.valueOf(GetterUtil.getBoolean(value));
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


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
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
     * Loads the selected queries from database table - SQLQuery.
     * 
     * @param _query the new query id
     */
    protected void setQueryId(String _query)
    {
        this._query = _query;
    }


    /**
     * Validates a date range restriction for a specific operation. The range restriction
     * value is retrieved from System Configuration. The start and end dates are extracted
     * from given input maps, then the difference between dates is calculated. If this
     * difference exceeds the configured range restriction, an AlepoCustomException is
     * thrown.
     *
     * @param operation the name of the operation for which date range restriction is to
     *            be validated
     * @param _requestMap a map containing table data with date conditions
     * @param inputMap a map containing start and end dates as string values
     * @throws AlepoCustomException if there is a ParseException or if the difference in
     *             days exceeds the configured range restriction
     */
    public void validateDateRangeRestriction(String operation, Map<String, TableData> _requestMap, Map<String, String> inputMap)
            throws AlepoCustomException
    {
        long configuredRangeRestriction = GetterUtil
                .getLong(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ListDaysLimitRestriction", operation), -1);
        if (configuredRangeRestriction <= 0)
            return;
        SimpleDateFormat sdf = new SimpleDateFormat(AjaxHelper.API_DATE_FORMAT);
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
        String startDateString = GetterUtil.getString(inputMap.get(startDateColumn), StringPool.SPACE);
        String endDateString = GetterUtil.getString(inputMap.get(endDateColumn), StringPool.SPACE);
        //
        if (datePresent && (StringUtils.isBlank(startDateString) || StringUtils.isBlank(endDateString)))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION_ONE_OF_THE_DATE_IS_NOT_PROVIDED,
                    startDateColumn, startDateString, endDateColumn, endDateString);
        }
        // Check if both values are not null
        if (startDateString != null && endDateString != null)
        {
            Date startDate = null;
            Date endDate = null;
            try
            {
                startDate = sdf.parse(startDateString);
                endDate = sdf.parse(endDateString);
            }
            catch (ParseException e)
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, e.getMessage());
            }
            //
            // Convert java.util.Date to java.time.LocalDate
            LocalDate localDate1 = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate localDate2 = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            // Calculate difference in days
            long daysBetween = ChronoUnit.DAYS.between(localDate1, localDate2);
            if (daysBetween > configuredRangeRestriction)
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED_DUE_TO_DAYS_LIMIT_RESTRICTION,
                        String.valueOf(configuredRangeRestriction));
        }
    }
}