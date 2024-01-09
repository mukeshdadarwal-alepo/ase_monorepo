package com.alepo.se.administrator.datatable.list;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import com.liferay.portal.kernel.exception.SystemException;


public class DataTableAjaxProcessor extends TableAjaxProcessor
{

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
        resultQuery = getIsDbType() ? resultQuery.replaceAll("WHERE_CLAUSE", criteria) : resultQuery;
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
     * Adds the column ordering.
     * 
     * @param request the request
     * @param sColumns the s columns
     * @param dataTableRequest
     * @return the string
     */
    protected String addColumnOrdering(HttpServletRequest request, List<String> sColumns, DataTableRequest dataTableRequest)
    {
        String orderBy = StringPool.BLANK;
        List<DataTableColumnSpecs> sortableColumnList = dataTableRequest.getColumns().stream()
                .filter(column -> (StringUtils.isNotEmpty(column.getSortDir()))).collect(Collectors.toList());
        for (int i = 0; i < sortableColumnList.size(); i++)
        {
            logger.trace("DataTableRequest Columns : " + dataTableRequest.getOrder());
            String column = sortableColumnList.get(i).getName();
            String sSortDir = sortableColumnList.get(i).getSortDir();
            orderBy = getOrderBy(column, sSortDir, orderBy);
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
}
