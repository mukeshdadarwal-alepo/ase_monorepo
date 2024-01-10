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
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;


public class SQLTableAjaxProcessor extends TableAjaxProcessor
{

    /**
     * Instantiates a new SQL table Ajax processor.
     * 
     * @param propertyFile the property file
     * @throws Exception the exception
     */
    protected SQLTableAjaxProcessor() throws Exception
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
    public static synchronized SQLTableAjaxProcessor getInstance() throws Exception
    {
        return new SQLTableAjaxProcessor();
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
     * Builds the query.
     * 
     * @param request the request
     * @param columns the columns
     * @param query the query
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
     * Adds the column ordering.
     * 
     * @param request the request
     * @param sColumns the s columns
     * @return the string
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
     * Returns the JSON array.
     * 
     * @param request the request
     * @param sColumns the s columns
     * @param items the items
     * @return the JSONO array
     * @throws Exception the exception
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
                        ja.put(valueToDisplay(entityAttr, String.valueOf(values[resultArrayIndex])));
                    }
                    resultArrayIndex++;
                }
                else
                {
                    if (entityAttr.equalsIgnoreCase("currentTime"))
                    {
                        Date dt = new Date();
                        String currentDate = DateUtil.getDate(dt, "dd MMM yyyy HH:mm:ss", Locale.getDefault());
                        ja.put(currentDate);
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
