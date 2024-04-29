package com.alepo.se.administrator.datatable.list;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.stream.Collectors;
import java.util.StringJoiner;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;


public class DataTableAjaxProcessor
{

    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(DataTableAjaxProcessor.class);
    /** The processor map. */
    protected static final Map<String, DataTableAjaxProcessor> processorMap = new ConcurrentHashMap<String, DataTableAjaxProcessor>();
    /** The is db type. */
    static boolean isDbType = true;


    /**
     * Clears the data.
     */
    protected void clear()
    {
        processorMap.clear();
    }


    /**
     * Instantiates a new SQL table Ajax processor.
     * 
     * @param propertyFile the property file
     * @throws Exception the exception
     */
    protected DataTableAjaxProcessor() throws Exception
    {
        SqlQueriesUtil.getInstance().fetchQueriesFromDataBase();
    }


    /**
     * Returns the single instance of SQL table Ajax processor.
     * 
     * @param propertyFile the property file
     * @return single instance of SQLTableAjaxProcessor
     * @throws Exception the exception
     */
    public static synchronized DataTableAjaxProcessor getInstance() throws Exception
    {
        return new DataTableAjaxProcessor();
    }


    /**
     * Processes the request.
     * 
     * @param request the request
     * @param queryId the query id
     * @return the JSON object
     */
    // TODO modify this method to get the query from map
    public JSONObject processRequest(HttpServletRequest request, String queryId)
    {
        JSONObject result = new JSONObject();
        result.put("data", new JSONArray());
        result.put("recordsTotal", 0);
        result.put("recordsFiltered", 0);
        result.put("draw", ParamUtil.getInteger(request, "draw"));
        DataTableRequest dataTableRequest = new DataTableRequest(request);
        PaginationCriteria pagination = dataTableRequest.getPaginationRequest();
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            if (StringUtils.isEmpty(query))
            {
                logger.error("No Query Found for QueryId : " + queryId);
                return result;
            }
            else if (ParamUtil.getBoolean(request, "RESTRICT"))
            {
                logger.error("Date range restriction applied! ");
                return result;
            }
            List<String> sColumns = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getName).collect(Collectors.toList());
            List<String> dataColumnName = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getData).collect(Collectors.toList());
            logger.trace("sCoumns=" + sColumns);
            String newQuery = buildQuery(request, sColumns, query, dataTableRequest);
            List<Object> items = new ArrayList<Object>();
            int startIndex = pagination.getPageNumber();
            int amount = pagination.getPageSize();
            Date date = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
            String dbDate = AjaxHelper.getDbDateFormat(dateFormat.format(date));
            if (newQuery != null)
            {
                query = newQuery;
                logger.debug("ADD_NO_SELECT = " + request.getParameter("ADD_NO_SELECT"));
                if (request.getParameter("ADD_NO_SELECT") == null)
                {
                    logger.trace("Selected columns needs to be mofied..with one passed from datatable");
                    StringBuilder selectClause = new StringBuilder();
                    for (String entityAttr : sColumns)
                    {
                        if (entityAttr.startsWith("table.") || entityAttr.startsWith("[d]table.") || entityAttr.startsWith("[ip]table.")
                                || entityAttr.startsWith("[aip]table."))
                        {
                            String searchColumn = replaceCOMMA(getSearchColumn(entityAttr));
                            selectClause.append(searchColumn.replace("@APPLICATION_DATE@", dbDate).replace("@", " AS ") + ", ");
                        }
                    }
                    query = QueryBuilderHepler.replaceSelectClause(query, selectClause);
                }
                query = query.replace("@APPLICATION_DATE@", dbDate);
                query = replaceParameters(request, query);
                query = replaceCOMMA(query);
                if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE && query.contains("group_concat"))
                {
                    query = QueryBuilderHepler.replaceGroupConcat(query);
                }
                logger.info(StringPool.NEW_LINE + queryId + " =  " + StringPool.NEW_LINE + query + StringPool.NEW_LINE);
                QueryContext queryContext = new QueryContextImpl(queryId);
                queryContext.setCustomQuery(query);
                queryContext.setStartCount(startIndex);
                queryContext.setMaxCount(amount);
                items = CustomQueryLocalServiceUtil.queryResultSet(queryContext);
                long totalRecords = getTotalMatchedRecordsCount(startIndex, amount, items.size(), queryId, query);
                logger.trace("items : " + items);
                result.put("data", getJSONOArray(request, sColumns, items, dataColumnName));
                result.put("recordsTotal", totalRecords);
                result.put("recordsFiltered", totalRecords);
                result.put("draw", ParamUtil.getInteger(request, "draw"));
            }
            else
            {
                result.put("data", new JSONArray());
                result.put("recordsTotal", 0);
                result.put("recordsFiltered", 0);
                result.put("draw", ParamUtil.getInteger(request, "draw"));
            }
        }
        catch (AlepoCustomException | SystemException | QueryNotFoundException e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return result;
    }


    private long getTotalMatchedRecordsCount(int startIndex, int amount, int itemsSize, String queryId, String newQuery)
    {
        long totalRecords = 0;
        boolean returnTotalRecordsCount = GetterUtil.getBoolean(ConfUtil.get("returnTotalRecordsCount"), true);
        if (returnTotalRecordsCount)
        {
            try
            {
                totalRecords = DatatableUtil.getTotalRecordsCount(queryId, newQuery);
            }
            catch (Exception e)
            {
                // Hack to display Pagination , in case of exception
                if (itemsSize < amount)
                {
                    totalRecords = startIndex + itemsSize;
                }
                else
                {
                    totalRecords = startIndex + itemsSize + 1;
                }
            }
        }
        else
        {
            // Hack to display Pagination even without getting the count in case of
            // configuration is disabled
            if (itemsSize < amount)
            {
                totalRecords = startIndex + itemsSize;
            }
            else
            {
                totalRecords = startIndex + itemsSize + 1;
            }
        }
        return totalRecords;
    }


    /**
     * Replaces the comma.
     * 
     * @param value the value
     * @return the string
     */
    protected String replaceCOMMA(String value)
    {
        String resultValue = value;
        if (!StringUtils.isEmpty(resultValue))
        {
            resultValue = resultValue.replace("@COMMA@", ",");
        }
        return resultValue;
    }


    /**
     * Replaces the parameters.
     * 
     * @param request the request
     * @param query the query
     * @return the string
     */
    public String replaceParameters(HttpServletRequest request, String query)
    {
        String resultQuery = query;
        String replaceValues = ParamUtil.getString(request, "replaceValues", null);
        if (!StringUtils.isEmpty(replaceValues))
        {
            String[] arrKeyValues = replaceValues.split(",", -1);
            for (String keyValues : arrKeyValues)
            {
                String[] keyValue = keyValues.split("=", -1);
                String key = keyValue[0];
                String value = "";
                if (keyValue.length > 1)
                {
                    value = keyValue[1];
                }
                logger.trace("replacing " + key + ", by: " + value);
                resultQuery = resultQuery.replaceAll("@" + key + "@", value);
            }
        }
        return resultQuery;
    }


    /**
     * Builds the query.
     * 
     * @param request the request
     * @param columns the columns
     * @param query the query
     * @param dataTableRequest
     * @param pagination
     * @return the string
     * @throws AlepoCustomException the alepo custom exception
     */
    public String buildQuery(HttpServletRequest request, List<String> columns, String query, DataTableRequest dataTableRequest)
            throws AlepoCustomException
    {
        String resultQuery = query;
        String criteria = "1=1";
        resultQuery = isDbType ? resultQuery.replaceAll("WHERE_CLAUSE", criteria) : resultQuery;
        String advancedCriteria = getAdvancedSearchCriteria(request, columns, criteria);
        if (advancedCriteria.equals(criteria) && !ParamUtil.getBoolean(request, "DISPLAY_ALL", true) && ParamUtil.getInteger(request, "draw") == 1)
        {
            logger.info("No advanced Search Criteria Present - DISPLAY ALL  is false.. Nothing will be displayed");
            return null;
        }
        criteria = advancedCriteria;
        criteria = getFilterCriteria(request, columns, criteria);
        String orderBy = addColumnOrdering(request, columns, dataTableRequest);
        resultQuery = resultQuery.replaceAll("1[\\s]*=[\\s]*1", Matcher.quoteReplacement(criteria));
        if (!StringUtils.isEmpty(orderBy))
        {
            resultQuery = resultQuery + " " + orderBy;
        }
        return resultQuery;
    }


    /**
     * Returns the filter criteria.
     * 
     * @param request the request
     * @param columns the columns
     * @param criteria the criteria
     * @return the filter criteria
     */
    protected String getFilterCriteria(HttpServletRequest request, List<String> columns, String criteria) throws AlepoCustomException
    {
        String resultCriteria = criteria;
        String appFilter = null;
        String filter = ParamUtil.getString(request, "appFilter");
        if (StringUtils.isEmpty(filter))
        {
            logger.trace("Application Filter Not Required.. Returning");
            return resultCriteria;
        }
        List<String> filterList = Arrays.asList(filter.split(","));
        logger.debug("appFilter List=" + filterList);
        Iterator<String> itr = filterList.iterator();
        while (itr.hasNext())
        {
            String filterString = itr.next();
            String[] keyVal = filterString.split(":");
            if (keyVal != null && keyVal.length > 0)
            {
                String column = keyVal[0];
                String entityAttr = column;
                if (entityAttr.startsWith("table.") && keyVal.length > 1)
                {
                    if (!StringUtils.isEmpty(keyVal[1]))
                    {
                        // WIND-45 - To support ipv6 address search
                        // input format should be
                        // <column-name>:[ipv6]<search-string>:<condition>
                        /// This code snippet taken from EMS - start
                        if (keyVal[1].startsWith("[ipv6]") && keyVal.length > 2)
                        {
                            keyVal[1] = filterString.substring(filterString.indexOf(":") + 1, filterString.lastIndexOf(":"));
                            keyVal[2] = filterString.substring(filterString.lastIndexOf(":") + 1);
                            keyVal[2] = (keyVal[2].equalsIgnoreCase("eq")) ? " = " : keyVal[2];
                        }
                        // AAA-1482: This code snippet handles userId as MACID which contains multiple ':'
                        else if (keyVal.length > 3) {
                            StringJoiner joiner = new StringJoiner(":");
                            Arrays.stream(keyVal, 1, keyVal.length).forEach(
                                joiner::add);
                            keyVal[1] = joiner.toString();
                            keyVal = Arrays.copyOf(keyVal, 2);
                        }
                        /// This code snippet taken from EMS - start
                        String value = valueToSearch(entityAttr, keyVal[1]);
                        logger.trace("AppFilter Key Value key=" + keyVal[0] + ", value=" + value);
                        String condition = " = ";
                        if (keyVal.length > 2)
                        {
                            condition = " " + keyVal[2] + " ";
                        }
                        if (condition.trim().equalsIgnoreCase("in"))
                        {
                            value = value.replace("@", ",");
                            value = value.replace("'", "");
                        }
                        else if (condition.trim().startsWith("customFilter"))
                        {
                            value = value.replace("'", "");
                            value = executeAndDerive(value);
                            condition = " " + condition.split("\\$")[1] + " ";
                        }
                        if (appFilter == null)
                        {
                            appFilter = StringEscapeUtils.escapeSql(entityAttr.replace("table.", "")) + condition + value;
                        }
                        else
                        {
                            if (condition.trim().equalsIgnoreCase("or"))
                            {
                                appFilter = appFilter + " or " + StringEscapeUtils.escapeSql(entityAttr.replace("table.", "")) + "=" + value;
                            }
                            else
                            {
                                appFilter = appFilter + " and " + StringEscapeUtils.escapeSql(entityAttr.replace("table.", "")) + condition + value;
                            }
                        }
                    }
                }
            }
        }
        if (appFilter != null)
        {
            resultCriteria = resultCriteria + " and (" + appFilter + ")";
        }
        return resultCriteria;
    }


    private String executeAndDerive(String value)
    {
        try
        {
            String[] executeInfo = value.split("@");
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
        return StringPool.BLANK;
    }


    /**
     * Returns the advanced search criteria.
     * 
     * @param request the request
     * @param columns the columns
     * @param criteria the criteria
     * @return the advanced search criteria
     */
    protected String getAdvancedSearchCriteria(HttpServletRequest request, List<String> columns, String criteria) throws AlepoCustomException
    {
        String resultCriteria = criteria;
        String columnFilter = null;
        String aColumn = ParamUtil.getString(request, "searchColumns");
        String aValues = ParamUtil.getString(request, "searchValues");
        String aCondition = ParamUtil.getString(request, "searchConditions");
        List<String> searchColumns = Arrays.asList(aColumn.split(","));
        List<String> searchValues = Arrays.asList(aValues.split(","));
        List<String> searchConditions = Arrays.asList(aCondition.split(","));
        logger.debug("searchColumns=" + searchColumns + "\n searchConditions=" + searchConditions + "\n" + "searchValues=" + searchValues);
        if (searchValues == null || searchValues.size() == 0)
        {
            logger.trace("Advanced Search Not Required.. Returning");
            return resultCriteria;
        }
        for (int i = 0; i < searchColumns.size(); i++)
        {
            String columnName = searchColumns.get(i);
            String entityAttr = columnName;
            String searchValue = "";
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
                    String searchKeys = "";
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
                        String[] orKeys = searchKeys.split(",");
                        if (orKeys.length > 0)
                        {
                            StringBuilder phoneFilter = new StringBuilder(" ( ");
                            for (int k = 0; k < orKeys.length; k++)
                            {
                                logger.debug("columnFilter : " + columnFilter);
                                if (!phoneFilter.toString().equals(" ( "))
                                {
                                    phoneFilter.append("OR");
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


    private String getDateInBetween(String columnName, String valueToSearch) throws AlepoCustomException
    {
        String[] values = valueToSearch.split("&&");
        columnName = columnName.replace("table.", StringPool.BLANK);
        String whereCondition = columnName + " BETWEEN '" + valueToSearch(columnName, values[0]) + "' AND '" + valueToSearch(columnName, values[1])
                + "'";
        return whereCondition;
    }


    /**
     * Adds the column ordering.
     * 
     * @param request the request
     * @param sColumns the s columns
     * @param dataTableRequest
     * @return the string
     */
    protected String addColumnOrdering(HttpServletRequest request, List<String> sColumns, DataTableRequest dataTableRequest)
    {
        String orderBy = null;
        List<DataTableColumnSpecs> sortableColumnList = dataTableRequest.getColumns().stream()
                .filter(column -> (StringUtils.isNotEmpty(column.getSortDir()))).collect(Collectors.toList());
        for (int i = 0; i < sortableColumnList.size(); i++)
        {
            logger.trace("DataTableRequest Columns : " + dataTableRequest.getOrder());
            String column = sortableColumnList.get(i).getName();
            String sortDir = sortableColumnList.get(i).getSortDir();
            String entityAttr = column;
            if (entityAttr.startsWith("table.") || entityAttr.startsWith("[ip]table.") || entityAttr.startsWith("[aip]table.")
                    || entityAttr.startsWith("[d]table."))
            {
                if (orderBy == null)
                {
                    orderBy = "order by " + AjaxHelper.getActualEntity(entityAttr);
                }
                else
                {
                    orderBy = orderBy + ", " + AjaxHelper.getActualEntity(entityAttr);
                }
                if (!StringUtils.isEmpty(orderBy) && orderBy != null && orderBy.contains("@"))
                {
                    String[] arr = orderBy.split("@");
                    orderBy = arr[0];
                }
                if (sortDir.equalsIgnoreCase("asc"))
                {
                    orderBy = orderBy + " asc";
                }
                else
                {
                    orderBy = orderBy + " desc";
                }
            }
        }
        return orderBy;
    }


    /**
     * Returns the JSON array.
     * 
     * @param request the request
     * @param sColumns the s columns
     * @param items the items
     * @return the JSONO array
     * @throws Exception the exception
     */
    @SuppressWarnings("rawtypes")
    protected JSONArray getJSONOArray(HttpServletRequest request, List<String> sColumns, List items, List<String> dataColumnName)
            throws RuntimeException
    {
        String formatter = "%.2f";
        JSONArray array = new JSONArray();
        for (Object item : items)
        {
            Object obj = item;
            JSONObject jsonObject = new JSONObject();
            int resultArrayIndex = 0;
            for (int i = 0; i < sColumns.size(); i++)
            {
                String columnName = sColumns.get(i);
                String entityAttr = columnName;
                Object[] values = (Object[]) obj;
                if (entityAttr.startsWith("table.") || entityAttr.startsWith("[ip]table.") || entityAttr.startsWith("[aip]table.")
                        || entityAttr.startsWith("[d]table."))
                {
                    if (values[resultArrayIndex] == null)
                    {
                        jsonObject.put(dataColumnName.get(i), valueToDisplay(entityAttr, ""));
                    }
                    else if (entityAttr.equalsIgnoreCase("table.a.kbDeducted"))
                    {
                        String dbValue = (values[resultArrayIndex]).toString();
                        Double valDouble = Double.parseDouble(dbValue);
                        valDouble = valDouble / 1024;
                        valDouble = valDouble / 1024;
                        String output = String.format(formatter, valDouble);
                        jsonObject.put(dataColumnName.get(i), output);
                    }
                    else
                    {
                        jsonObject.put(dataColumnName.get(i), valueToDisplay(entityAttr, String.valueOf(values[resultArrayIndex])));
                    }
                    resultArrayIndex++;
                }
                else
                {
                    if (entityAttr.equalsIgnoreCase("currentTime"))
                    {
                        Date dt = new Date();
                        String currentDate = DateUtil.getDate(dt, "dd MMM yyyy HH:mm:ss", Locale.getDefault());
                        jsonObject.put(dataColumnName.get(i), currentDate);
                    }
                    else
                    {
                        jsonObject.put(dataColumnName.get(i), "");
                    }
                }
            }
            array.put(jsonObject);
        }
        return array;
    }


    /**
     * Searches the value.
     * 
     * @param key the key
     * @param value the value
     * @return the string
     */
    protected String valueToSearch(String key, String value) throws AlepoCustomException
    {
        String resultValue = value;
        if (resultValue.trim().startsWith("[d]"))
        {
            resultValue = resultValue.replace("[d]", "").trim();
            return AjaxHelper.getDbDateFormat(resultValue);
        }
        if (resultValue.trim().startsWith("[dib]"))
        {
            resultValue = resultValue.replace("[dib]", "").trim();
            return AjaxHelper.getSQLdbDateFormate(AjaxHelper.convertStringToDate(resultValue));
        }
        if (resultValue.trim().startsWith("[ms]"))
        {
            resultValue = resultValue.replace("[ms]", "").trim();
            return AjaxHelper.getDbDateFormat(resultValue);
        }
        if (resultValue.trim().startsWith("[ip]"))
        {
            resultValue = resultValue.replace("[ip]", "");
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
            resultValue = resultValue.replace("[aip]", "");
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
            return "'" + resultValue.replace("[ipv6]", "") + "'";
        }
        return "'" + StringEscapeUtils.escapeSql(resultValue) + "'";
    }


    /**
     * Returns the search column.
     * 
     * @param coumnName the coumn name
     * @return the search column
     */
    protected String getSearchColumn(String coumnName)
    {
        String resultCoumnName = coumnName.trim().replace("table.", "");
       
        if (resultCoumnName.startsWith("[d]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[d]", "");
            
            if (resultCoumnName.contains("@")) {
                // Splitting the resultColumnName by '@'
                String[] parts = resultCoumnName.split("@");
                // Handling the case when there's something to append (i.e., more than one part)
                if (parts.length > 1) {
                	resultCoumnName = AjaxHelper.convertDateToString(parts[0].trim());
                    // Appending the part after '@' with "As"
                    resultCoumnName = resultCoumnName + " AS " + parts[1].trim();
                } else {
                    // if there is nothing after '@', just use the first part
                    resultCoumnName = AjaxHelper.convertDateToString(parts[0].trim());
                }
            } else
            	resultCoumnName = AjaxHelper.convertDateToString(resultCoumnName);
           
        }
        if (resultCoumnName.startsWith("[ms]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[ms]", "");
            // resultCoumnName = AjaxHelper.convertMStoStringDate(resultCoumnName);
        }
        if (resultCoumnName.startsWith("[ip]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[ip]", "");
        }
        if (resultCoumnName.startsWith("[aip]"))
        {
            resultCoumnName = resultCoumnName.trim().replace("[aip]", "");
        }
        return resultCoumnName;
    }


    /**
     * Displays the value.
     * 
     * @param key the key
     * @param value the value
     * @return the string
     */
    protected String valueToDisplay(String key, String value)
    {
        String resultValue = value;
        String resulrKey = key.trim().replace("table.", "");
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
                    resultValue = "";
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
                    resultValue = "";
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
     * Creates the bulk processing query.
     * 
     * @param request the request
     * @return the string
     * @throws Exception the exception
     */
    protected String createBulkProcesingQuery(HttpServletRequest request) throws Exception
    {
        String queryId = request.getParameter("queryId");
        String query = SqlQueriesUtil.getInstance().getQuery(queryId);
        if (StringUtils.isEmpty(query))
        {
            logger.error("No Query Found for QueryId : " + queryId);
            return "";
        }
        String sColumnList = request.getParameter("sColumns");
        List<String> sColumns = Arrays.asList(sColumnList.split(","));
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
                    if (entityAttr.startsWith("table.") || entityAttr.startsWith("[d]table.") || entityAttr.startsWith("[ip]table.")
                            || entityAttr.startsWith("[aip]table."))
                    {
                        selectClause.append(getSearchColumn(entityAttr).replace("@", " AS ") + ", ");
                    }
                }
                query = query.replaceFirst("(?i)select", selectClause.toString());
                query = query.replaceFirst("SELECT_CLAUSE", "1");
            }
            logger.debug("Executing Query : " + query);
        }
        return query;
    }
}
