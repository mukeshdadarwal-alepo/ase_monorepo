package com.alepo.se.administrator.datatable.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

import com.liferay.portal.kernel.exception.SystemException;


public abstract class TableAjaxProcessor
{

    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(DataTableAjaxProcessor.class);
    /** The processor map. */
    protected static final Map<String, DataTableAjaxProcessor> processorMap = new ConcurrentHashMap<String, DataTableAjaxProcessor>();
    /** The is db type. */
    private static boolean isDbType = true;


    public static boolean getIsDbType()
    {
        return isDbType;
    }


    public static void setDbType(boolean isDbType)
    {
        TableAjaxProcessor.isDbType = isDbType;
    }


    public abstract JSONObject processRequest(HttpServletRequest request, String queryId);


    public abstract String buildQuery(HttpServletRequest request, List<String> columns, String query, DataTableRequest dataTableRequest)
            throws AlepoCustomException;


    /**
     * Clears the data.
     */
    protected void clear()
    {
        processorMap.clear();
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
        logger.info("appFilter List=" + filterList);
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
     * @throws AlepoCustomException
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
                    if (entityAttr.startsWith("table.") || entityAttr.startsWith("[d]table.") || entityAttr.startsWith("[ip]table."))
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


    protected String getOrderBy(String entityAttr, String sSortDir, String orderBy)
    {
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
