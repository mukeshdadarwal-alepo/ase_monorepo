package com.alepo.se.administrator.processor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.datatable.list.DataTableRequest;
import com.alepo.se.administrator.datatable.list.QueryBuilderHepler;
import com.alepo.se.administrator.datatable.list.TableAjaxProcessor;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.util.ParamUtil;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * The SQLTableAjaxProcessor class extends the functionality of TableAjaxProcessor to
 * handle SQL-specific AJAX table requests. This class provides methods to process
 * requests, build queries, and format the results as JSON objects for client-side
 * consumption. It is designed to work with SQL databases and integrates with the
 * DataTables JavaScript library.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SQLTableAjaxProcessor extends TableAjaxProcessor
{

    /**
     * Constructor for SQLTableAjaxProcessor. It is protected to prevent direct
     * instantiation and is typically called by the getInstance() method.
     *
     * @throws Exception If the processor initialization fails.
     *
     * @AIGeneratedComment.
     */
    protected SQLTableAjaxProcessor() throws Exception
    {
        SqlQueriesUtil.getInstance().fetchQueriesFromDataBase();
    }


    /**
     * Provides access to the singleton instance of SQLTableAjaxProcessor, ensuring
     * synchronized access in a multithreaded environment. If the instance does not exist,
     * it is created.
     *
     * @return The singleton instance of SQLTableAjaxProcessor.
     * @throws Exception If the instance creation fails.
     *
     * @AIGeneratedComment.
     */
    public static synchronized SQLTableAjaxProcessor getInstance() throws Exception
    {
        return new SQLTableAjaxProcessor();
    }


    /**
     * Processes an AJAX request for a table by constructing and executing a SQL query
     * based on the given queryId and request parameters. The results are then formatted
     * into a JSONObject to be sent back to the client.
     *
     * @param request The HttpServletRequest object, containing the client's request
     *            parameters.
     * @param queryId The identifier for the query to be executed.
     * @return A JSONObject containing the result set of the SQL query in a format
     *         suitable for the AJAX response.
     *
     * @AIGeneratedComment.
     */
    // TODO modify this method to get the query from map
    public JSONObject processRequest(HttpServletRequest request, String queryId)
    {
        JSONObject result = new JSONObject();
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            if (StringUtils.isEmpty(query))
            {
                logger.error("No Query Found for QueryId : " + queryId);
                return result;
            }
            String sColumnList = request.getParameter("sColumns");
            List<String> sColumns = Arrays.asList(sColumnList.split(","));
            logger.trace("sCoumns=" + sColumns);
            String newQuery = buildQuery(request, sColumns, query, null);
            List<Object> items = new ArrayList<Object>();
            int startIndex = AjaxHelper.getStart(ParamUtil.getString(request, "iDisplayStart"));
            int amount = AjaxHelper.getCount(ParamUtil.getString(request, "iDisplayLength"));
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
            }
            result.put("aaData", getJSONOArray(request, sColumns, items));
            // Hack to display Pagination even without getting the count
            if (items.size() < amount)
            {
                result.put("iTotalRecords", startIndex + items.size());
                result.put("iTotalDisplayRecords", startIndex + items.size());
            }
            else
            {
                result.put("iTotalRecords", startIndex + items.size() + 1);
                result.put("iTotalDisplayRecords", startIndex + items.size() + 1);
            }
            result.put("actual_records", startIndex + items.size());
            result.put("sEcho", ParamUtil.getInteger(request, "sEcho"));
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return result;
    }


    /**
     * Builds a complete SQL query by appending filters and ordering to the base query
     * based on the request parameters. It utilizes the DataTableRequest object to apply
     * pagination and other data table specific features.
     *
     * @param request The HttpServletRequest object, containing the client's request
     *            parameters.
     * @param columns The list of database column names to be used in the query.
     * @param query The base SQL query to which filters and ordering will be applied.
     * @param dataTableRequest An object encapsulating DataTable parameters like offset,
     *            limit, and search criteria.
     * @return A String representing the complete SQL query after applying the filters and
     *         ordering.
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
        if (advancedCriteria.equals(criteria) && !ParamUtil.getBoolean(request, "DISPLAY_ALL", true))
        {
            logger.info("No advanced Search Criteria Present - DISPLAY ALL  is false.. Nothing will be displayed");
            return null;
        }
        criteria = advancedCriteria;
        criteria = getFilterCriteria(request, columns, criteria);
        String orderBy = addColumnOrdering(request, columns);
        resultQuery = resultQuery.replaceAll("1[\\s]*=[\\s]*1", Matcher.quoteReplacement(criteria));
        if (!StringUtils.isEmpty(orderBy))
        {
            resultQuery = resultQuery + " " + orderBy;
        }
        return resultQuery;
    }


    /**
     * Constructs a SQL 'ORDER BY' clause using the column information provided by the
     * client's request. This method reads the request parameters to determine how the
     * results should be sorted.
     *
     * @param request The HttpServletRequest object, containing the client's request
     *            parameters.
     * @param sColumns The list of column names that can be ordered.
     * @return A String representing the 'ORDER BY' clause of a SQL query.
     *
     * @AIGeneratedComment.
     */
    protected String addColumnOrdering(HttpServletRequest request, List<String> sColumns)
    {
        String orderBy = StringPool.BLANK;
        for (int i = 0; i < sColumns.size(); i++)
        {
            String iSortColumn = ParamUtil.getString(request, "iSortCol_" + i);
            String sSortDir = ParamUtil.getString(request, "sSortDir_" + i);
            if (!StringUtils.isEmpty(iSortColumn))
            {
                int toOrderIndex = Integer.parseInt(iSortColumn);
                String column = sColumns.get(toOrderIndex);
                orderBy = getOrderBy(column, sSortDir, orderBy);
            }
        }
        return orderBy;
    }


    /**
     * Converts a list of items into a JSONArray, mapping each item's fields to the
     * corresponding column names provided. This method is typically used to prepare the
     * data for a JSON response in an AJAX request.
     *
     * @param request The HttpServletRequest object, providing information about the
     *            client's request.
     * @param sColumns The list of column names that are used to map the item fields to
     *            the JSON object.
     * @param items The list of items to be converted to a JSONArray.
     * @return A JSONArray where each item is represented as a JSONObject with key-value
     *         pairs matching the column names and item fields.
     * @throws RuntimeException If the conversion to JSONArray fails.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("rawtypes")
    protected JSONArray getJSONOArray(HttpServletRequest request, List<String> sColumns, List items) throws RuntimeException
    {
        String formatter = "%.2f";
        JSONArray array = new JSONArray();
        for (Object item : items)
        {
            Object obj = item;
            JSONArray ja = new JSONArray();
            int resultArrayIndex = 0;
            for (int i = 0; i < sColumns.size(); i++)
            {
                String columnName = sColumns.get(i);
                String entityAttr = columnName;
                Object[] values = (Object[]) obj;
                if (entityAttr.startsWith("table.") || entityAttr.startsWith("[ip]table.") || entityAttr.startsWith("[d]table."))
                {
                    if (values[resultArrayIndex] == null)
                    {
                        ja.put(valueToDisplay(entityAttr, ""));
                    }
                    else if (entityAttr.equalsIgnoreCase("table.a.kbDeducted"))
                    {
                        String dbValue = (values[resultArrayIndex]).toString();
                        Double valDouble = Double.parseDouble(dbValue);
                        valDouble = valDouble / 1024;
                        valDouble = valDouble / 1024;
                        String output = String.format(formatter, valDouble);
                        ja.put(output);
                    }
                    else
                    {
                        String value = String.valueOf(values[resultArrayIndex]);
                        if (entityAttr.startsWith("[d]table."))
                        {
                            String date = AjaxHelper.getTenantDateTime(value, AjaxHelper.ORACLE_TO_MARIADB_DATE_FORMAT);
                            ja.put(date);
                        }
                        else
                        {
                            ja.put(valueToDisplay(entityAttr, value));
                        }
                    }
                    resultArrayIndex++;
                }
                else
                {
                    if (entityAttr.equalsIgnoreCase("currentTime") || entityAttr.equalsIgnoreCase("currentDate"))
                    {
                        ja.put(AjaxHelper.getCurrentDateTimeAsString());
                    }
                    else
                    {
                        ja.put("");
                    }
                }
            }
            array.put(ja);
        }
        return array;
    }
}
