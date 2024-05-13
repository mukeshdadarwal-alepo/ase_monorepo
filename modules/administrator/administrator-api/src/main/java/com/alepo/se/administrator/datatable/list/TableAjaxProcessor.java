package com.alepo.se.administrator.datatable.list;

import static com.alepo.se.utils.constants.StringPoolExt.*;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

import com.liferay.petra.string.StringPool;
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
            resultValue = resultValue.replace(AT + COMMA + AT, COMMA);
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


    private String getDateInBetween(String columnName, String valueToSearch) throws AlepoCustomException
    {
        String[] values = valueToSearch.split("&&");
        columnName = columnName.replace("table.", BLANK);
        String whereCondition = columnName + " BETWEEN '" + valueToSearch(columnName, values[0]) + "' AND '" + valueToSearch(columnName, values[1])
                + APOSTROPHE;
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
            resultValue = resultValue.replace("[d]", BLANK).trim();
            return AjaxHelper.getDbDateFormat(resultValue);
        }
        if (resultValue.trim().startsWith("[dib]"))
        {
            resultValue = resultValue.replace("[dib]", BLANK).trim();
            return AjaxHelper.getSQLdbDateFormate(AjaxHelper.convertStringToDate(resultValue));
        }
        if (resultValue.trim().startsWith("[ms]"))
        {
            resultValue = resultValue.replace("[ms]", BLANK).trim();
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
     * Displays the value.
     * 
     * @param key the key
     * @param value the value
     * @return the string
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
