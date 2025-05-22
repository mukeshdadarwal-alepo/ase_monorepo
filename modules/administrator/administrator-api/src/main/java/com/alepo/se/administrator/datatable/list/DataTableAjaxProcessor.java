package com.alepo.se.administrator.datatable.list;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.stream.Collectors;
import java.util.StringJoiner;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * The DataTableAjaxProcessor class is responsible for handling AJAX requests for
 * DataTables. It extends the TableAjaxProcessor to provide specific functionalities such
 * as parsing request parameters, building and executing queries, and formatting the
 * results as JSON for DataTables. This class plays a pivotal role in server-side
 * processing of DataTables, enabling efficient pagination, searching, and sorting of
 * large datasets.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DataTableAjaxProcessor extends TableAjaxProcessor
{

    /**
     * Constructs a new DataTableAjaxProcessor. This constructor is protected to prevent
     * direct instantiation and is typically called by the getInstance() method to create
     * the singleton instance. It initializes any necessary resources or state needed by
     * the processor.
     *
     * @throws Exception If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    protected DataTableAjaxProcessor() throws Exception
    {
        SqlQueriesUtil.getInstance().fetchQueriesFromDataBase();
    }


    /**
     * Provides a thread-safe way to obtain a singleton instance of the
     * DataTableAjaxProcessor. This method ensures that only one instance of the processor
     * is created and used throughout the application, which is essential for managing
     * shared resources and maintaining state.
     *
     * @return The singleton instance of the DataTableAjaxProcessor.
     * @throws Exception If there is an error creating the instance.
     *
     * @AIGeneratedComment.
     */
    public static synchronized DataTableAjaxProcessor getInstance() throws Exception
    {
        return new DataTableAjaxProcessor();
    }


    /**
     * Handles the incoming request for a DataTable and processes it to return the JSON
     * response. The method extracts parameters from the request, builds a query with
     * filters and ordering, executes the query to fetch the data, and formats the data
     * into a JSON object that is compatible with the DataTables plugin expectations.
     *
     * @param request The HTTP request object containing the DataTable parameters.
     * @param queryId An identifier for the specific DataTable query to be executed.
     * @return A JSONObject representing the data to be displayed in the DataTable along
     *         with additional meta-information like records total and records filtered
     *         count.
     *
     * @AIGeneratedComment.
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
                long totalRecords = getTotalMatchedRecordsCount(startIndex, amount, items.size(), queryId, query, request, sColumns,
                        dataTableRequest);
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


    /**
     * Calculates the total number of records that match the conditions specified in the
     * newQuery. This count is used for pagination purposes in a DataTable, to inform the
     * client about the total number of items available for navigation. It is called
     * internally after applying filters to the base query to determine the count of
     * filtered results.
     *
     * @param startIndex The index of the first record to consider in the count.
     * @param amount The number of records to include in the count from the startIndex.
     * @param itemsSize The total number of items before filtering.
     * @param queryId An identifier for the query, used for caching or logging purposes.
     * @param newQuery The query string with filters applied.
     * @return The count of records that match the filter conditions.
     *
     * @AIGeneratedComment.
     */
    private long getTotalMatchedRecordsCount(int startIndex, int amount, int itemsSize, String queryId, String newQuery, HttpServletRequest request,
            List<String> columns, DataTableRequest dataTableRequest)
    {
        long totalRecords = 0;
        boolean returnTotalRecordsCount = GetterUtil.getBoolean(ConfUtil.get("returnTotalRecordsCount"), true);
        if (returnTotalRecordsCount)
        {
            try
            {
                newQuery = validateCountQueryMapping(queryId, newQuery, request, columns, dataTableRequest);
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
     * Validates the count query mapping by checking if a default count query exists for
     * the given query ID. If a default count query is found and it ends with
     * ".count.default", the original count query is returned. Otherwise, the default
     * count query is returned.
     * 
     * @param queryId The ID of the query used to fetch the default count query from the
     *            SQL query map.
     * @param countQuery The original count query to be validated.
     * @return The original count query if the default count query ends with
     *         ".count.default", otherwise the default count query.
     */
    private String validateCountQueryMapping(String queryId, String countQuery, HttpServletRequest request, List<String> columns,
            DataTableRequest dataTableRequest)
    {
        String defaultCountQuery = SqlQueriesUtil.getInstance().getQuery(queryId + ".count.default");
        if (defaultCountQuery.endsWith(".count.default"))
        {
            return countQuery;
        }
        try
        {
            defaultCountQuery = buildQuery(request, columns, defaultCountQuery, dataTableRequest);
        }
        catch (AlepoCustomException e)
        {
            return countQuery;
        }
        return defaultCountQuery;
    }


    /**
     * Constructs a query string for the DataTable by incorporating additional filters and
     * ordering. It takes into account the columns that are searchable, the global search
     * value, individual column search values, and the ordering of columns as specified by
     * the DataTableRequest. This method ensures that the resulting query string reflects
     * the state of the DataTable as manipulated by the user.
     *
     * @param request The HTTP request object containing the DataTable parameters.
     * @param columns The list of column names that can be searched.
     * @param query The base query string to which filtering and ordering will be applied.
     * @param dataTableRequest The DataTableRequest object containing the search and order
     *            parameters.
     * @return The modified query string that includes the necessary filters and ordering.
     *
     * @AIGeneratedComment.
     */
    public String buildQuery(HttpServletRequest request, List<String> columns, String query, DataTableRequest dataTableRequest)
            throws AlepoCustomException
    {
        String resultQuery = query;
        String criteria = "1=1";
        resultQuery = getIsDbType() ? resultQuery.replaceAll("WHERE_CLAUSE", criteria) : resultQuery;
        String advancedCriteria = getAdvancedSearchCriteria(request, columns, criteria);
        if (advancedCriteria.equals(criteria) && !ParamUtil.getBoolean(request, "DISPLAY_ALL", true) && ParamUtil.getInteger(request, "draw") == 1)
        {
            logger.info("No advanced Search Criteria Present - DISPLAY ALL  is false.. Nothing will be displayed");
            return null;
        }
        criteria = advancedCriteria;
        criteria = getFilterCriteria(request, columns, criteria);
        String orderBy = addColumnOrdering(dataTableRequest);
        resultQuery = resultQuery.replaceAll("1[\\s]*=[\\s]*1", Matcher.quoteReplacement(criteria));
        if (!StringUtils.isEmpty(orderBy))
        {
            resultQuery = resultQuery + " " + orderBy;
        }
        return resultQuery;
    }


    /**
     * Constructs a string representing the SQL ORDER BY clause based on the column
     * ordering specified in the DataTableRequest. This method is used to maintain the
     * state of column ordering between client and server, ensuring that the data is
     * sorted correctly when presented to the user.
     *
     * @param dataTableRequest The DataTableRequest object containing the ordering
     *            information.
     * @return A string that represents the SQL ORDER BY clause to sort the query results.
     *
     * @AIGeneratedComment.
     */
    protected String addColumnOrdering(DataTableRequest dataTableRequest)
    {
        String orderBy = StringPool.BLANK;
        Map<String, String> mapOfOrdering = dataTableRequest.getColumnOrdering();
        for (Map.Entry<String, String> entry : mapOfOrdering.entrySet())
        {
            String column = entry.getKey();
            String sSortDir = entry.getValue();
            orderBy = getOrderBy(column, sSortDir, orderBy);
        }
        mapOfOrdering.clear();
        return orderBy;
    }


    /**
     * Converts a list of items into a JSONArray, where each item corresponds to a row in
     * a DataTable. This method utilizes the column names provided in sColumns to map
     * values from the items list to their respective columns in the JSON array. It is
     * intended for preparing the server response for a DataTables ajax request.
     *
     * @param request The HTTP request object containing the DataTable parameters.
     * @param sColumns The list of column names to be included in the JSON array.
     * @param items The list of data objects to be converted into the JSON array.
     * @param dataColumnName The list of data object field names corresponding to the
     *            column names.
     * @return A JSONArray where each element is a JSONObject representing a row in the
     *         DataTable.
     *
     * @AIGeneratedComment.
     */
	@SuppressWarnings("rawtypes")
	protected JSONArray getJSONOArray(HttpServletRequest request, List<String> sColumns, List items, List<String> dataColumnName) throws RuntimeException {
		logger.info("sColumns - "+ sColumns);
		logger.info("items - "+ items);
		logger.info("dataColumnName - "+ dataColumnName);
		
		String formatter = "%.2f";
		JSONArray array = new JSONArray();
		for (Object item : items) {
			Object obj = item;
			JSONObject jsonObject = new JSONObject();
			int resultArrayIndex = 0;
			for (int i = 0; i < sColumns.size(); i++) {
				String columnName = sColumns.get(i);
				String entityAttr = columnName;
				Object[] values = (Object[]) obj;
				logger.info("values - "+ Arrays.toString(values) + "for "+item);
				if (entityAttr.startsWith("table.") || entityAttr.startsWith("[ip]table.")
						|| entityAttr.startsWith("[aip]table.") /* || entityAttr.startsWith("[d]table.") */) {
					if (values[resultArrayIndex] == null) {
						jsonObject.put(dataColumnName.get(i), valueToDisplay(entityAttr, ""));
					} else if (entityAttr.equalsIgnoreCase("table.a.kbDeducted")) {
						String dbValue = (values[resultArrayIndex]).toString();
						Double valDouble = Double.parseDouble(dbValue);
						valDouble = valDouble / 1024;
						valDouble = valDouble / 1024;
						String output = String.format(formatter, valDouble);
						jsonObject.put(dataColumnName.get(i), output);
					} else {
						jsonObject.put(dataColumnName.get(i), valueToDisplay(entityAttr, String.valueOf(values[resultArrayIndex])));
					}
					resultArrayIndex++;
				}
				/*
				 * else { if (entityAttr.equalsIgnoreCase("currentTime")) { Date dt = new
				 * Date(); String currentDate = DateUtil.getDate(dt, "dd MMM yyyy HH:mm:ss",
				 * Locale.getDefault()); jsonObject.put(dataColumnName.get(i), currentDate); }
				 * else { jsonObject.put(dataColumnName.get(i), ""); } }
				 */
				
				
				//TODO:
				if (entityAttr.contains("Date") || entityAttr.contains("Expiry") || entityAttr.contains("Time") || entityAttr.contains("Modify")) {
					String timeZoneId = UserObjectThreadLocal.getObject().getUser().getTimeZoneId();
					logger.info("userTimeZone - "+timeZoneId);
					logger.info("values[resultArrayIndex] - "+values[resultArrayIndex]);
					logger.info("values[i] - "+values[i]);
			        Date dbDate = null;
					try {
						dbDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(String.valueOf(values[i]));
					} catch (ParseException e) {
						logger.error("error while parsing "+e.getMessage());
					}
					logger.info("dbDate - "+dbDate);
					jsonObject.put(dataColumnName.get(i), AjaxHelper.getTenantDateTime(dbDate, timeZoneId));
				}
				if (entityAttr.equalsIgnoreCase("currentTime") || entityAttr.equalsIgnoreCase("currentDate")) {
					
					//Date dt = new Date();
					//String currentDate = DateUtil.getDate(dt, "dd MMM yyyy HH:mm:ss", Locale.getDefault());
					String timeZoneId = UserObjectThreadLocal.getObject().getUser().getTimeZoneId();
					jsonObject.put(dataColumnName.get(i), AjaxHelper.getCurrentDateTimeAsString(timeZoneId)/*currentDate*/);
				}

			}
			array.put(jsonObject);
		}
		return array;
	}
}
