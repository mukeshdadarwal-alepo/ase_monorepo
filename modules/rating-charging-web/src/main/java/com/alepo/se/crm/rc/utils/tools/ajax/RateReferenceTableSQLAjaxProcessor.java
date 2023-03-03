/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.utils.tools.ajax;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The class RateReferenceTableSQLAjaxProcessor extends a SQL table AJAX processor class to maintain the information about rate reference table.
 */
public class RateReferenceTableSQLAjaxProcessor extends SQLTableAjaxProcessor
{

    /** The Constant processorMap. */
    protected static final Map<String, RateReferenceTableSQLAjaxProcessor> processorMap = new ConcurrentHashMap<String, RateReferenceTableSQLAjaxProcessor>();


    /**
     * Instantiates a new rate reference table SQL AJAX processor.
     *
     * @param propertyFile the property file
     * @throws Exception the exception
     */
    protected RateReferenceTableSQLAjaxProcessor(String propertyFile) throws Exception
    {
        super(propertyFile);
    }


    /**
     * Returns the single instance of rate reference table SQL AjJAX processor.
     *
     * @param propertyFile the property file
     * @param blockMode the block mode
     * @return single instance of RateReferenceTableSQLAjaxProcessor
     * @throws Exception the exception
     */
    public static synchronized RateReferenceTableSQLAjaxProcessor getInstance(String propertyFile, boolean blockMode) throws Exception
    {
        String sqlConfigType = SystemConfigurationsLocalServiceUtil.get("LoadSqlFrom");
        isDbType = (sqlConfigType != null && sqlConfigType.equals("DATABASE")) ? true : false;
        RateReferenceTableSQLAjaxProcessor process = null;
        if (isDbType)
        {
            process = new RateReferenceTableSQLAjaxProcessor(propertyFile, blockMode);
        }
        else
        {
            process = processorMap.get(propertyFile);
            if (process == null)
            {
                process = new RateReferenceTableSQLAjaxProcessor(propertyFile, blockMode);
                processorMap.put(propertyFile, process);
            }
        }
        return process;
    }


    /**
     * Instantiates a new rate reference table SQL AJAX processor.
     *
     * @param propertyFile the property file
     * @param blockMode the block mode
     * @throws Exception the exception
     */
    protected RateReferenceTableSQLAjaxProcessor(String propertyFile, boolean blockMode) throws Exception
    {
        super(propertyFile, blockMode);
    }


    /* Builds the query.
     * @see com.alepo.util.tools.ajax.SQLTableAjaxProcessor#buildQuery(javax.servlet.http.HttpServletRequest, java.util.List, java.lang.String)
     */
    public String buildQuery(HttpServletRequest request, List<String> columns, String query) throws AlepoCustomException
    {
        String resultQuery = query;
        String criteria = "1=1";
        resultQuery = isDbType ? resultQuery.replaceAll("WHERE_CLAUSE", criteria) : resultQuery;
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
        resultQuery = resultQuery.replace("[TABLE]", getTableName(request));
        if (!StringUtils.isEmpty(orderBy))
        {
            resultQuery = resultQuery + " " + orderBy;
        }
        return resultQuery;
    }


    /**
     * Returns the rate reference table name.
     *
     * @param request the request
     * @return the table name
     */
    private String getTableName(HttpServletRequest request)
    {
        String tableName = "";
        tableName = request.getParameter("rateReferenceTableName");
        return tableName;
    }
}
