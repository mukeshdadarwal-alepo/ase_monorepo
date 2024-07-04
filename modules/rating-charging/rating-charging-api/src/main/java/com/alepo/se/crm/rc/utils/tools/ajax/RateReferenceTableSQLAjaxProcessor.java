package com.alepo.se.crm.rc.utils.tools.ajax;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor;
import com.alepo.se.administrator.datatable.list.DataTableRequest;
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
 * The RateReferenceTableSQLAjaxProcessor class extends DataTableAjaxProcessor to provide
 * specialized handling for AJAX requests related to rate reference tables.
 *
 * This class includes methods to build and execute SQL queries based on HTTP requests,
 * manage singleton instances, and retrieve table names from requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RateReferenceTableSQLAjaxProcessor extends DataTableAjaxProcessor
{

    /**
     * A thread-safe map to hold instances of RateReferenceTableSQLAjaxProcessor
     * associated with their respective keys. It is static and final to ensure a single
     * shared instance across all threads.
     *
     * @AIGeneratedComment.
     */
    protected static final Map<String, RateReferenceTableSQLAjaxProcessor> processorMap = new ConcurrentHashMap<String, RateReferenceTableSQLAjaxProcessor>();


    /**
     * Constructor for RateReferenceTableSQLAjaxProcessor, initializing any necessary
     * resources. It is protected to prevent instantiation from outside the class and
     * ensure singleton pattern.
     *
     * @throws Exception If an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    protected RateReferenceTableSQLAjaxProcessor() throws Exception
    {
        super();
    }


    /**
     * Provides a thread-safe way to obtain a singleton instance of
     * RateReferenceTableSQLAjaxProcessor.
     *
     * @return The singleton instance of RateReferenceTableSQLAjaxProcessor.
     * @throws Exception If an error occurs during the instance retrieval process.
     *
     * @AIGeneratedComment.
     */
    public static synchronized RateReferenceTableSQLAjaxProcessor getInstance() throws Exception
    {
        return new RateReferenceTableSQLAjaxProcessor();
    }


    /**
     * Constructs a SQL query based on the parameters provided within the
     * HttpServletRequest, the list of columns, the base query, and the DataTableRequest.
     *
     * @param request The HttpServletRequest containing query parameters.
     * @param columns The list of columns to be included in the select clause of the
     *            query.
     * @param query The base SQL query string.
     * @param dataTableRequest An object containing additional data table request
     *            parameters.
     * @return A fully constructed SQL query as a String.
     *
     * @AIGeneratedComment.
     */
    public String buildQuery(HttpServletRequest request, List<String> columns, String query, DataTableRequest dataTableRequest)
            throws AlepoCustomException
    {
        String resultQuery = query;
        String criteria = "1=1";
        resultQuery = resultQuery.replaceAll("WHERE_CLAUSE", criteria);
        resultQuery = resultQuery.replace("[TABLE]", getTableName(request));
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
     * Extracts the table name from the HttpServletRequest object.
     *
     * @param request The HttpServletRequest containing the table name parameter.
     * @return The name of the table as a String.
     *
     * @AIGeneratedComment.
     */
    private String getTableName(HttpServletRequest request)
    {
        return ParamUtil.getString(request, "rateReferenceTableName");
    }
}