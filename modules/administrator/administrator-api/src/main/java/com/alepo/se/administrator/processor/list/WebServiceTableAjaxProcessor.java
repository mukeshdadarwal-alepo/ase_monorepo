package com.alepo.se.administrator.processor.list;

import com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor;
import com.alepo.se.administrator.datatable.list.DataTableColumnSpecs;
import com.alepo.se.administrator.datatable.list.DataTableRequest;
import com.alepo.se.administrator.datatable.list.PaginationCriteria;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.WebServiceProcessor;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;


/**
 * Handles AJAX requests for web service tables by extending the DataTableAjaxProcessor.
 *
 * This class provides functionality to process AJAX requests specific to web service
 * tables. It includes methods for filtering parameters, processing requests, and
 * generating JSON responses. It follows the singleton pattern to ensure a consistent
 * state across the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class WebServiceTableAjaxProcessor extends DataTableAjaxProcessor
{

    protected static final Log logger = LogFactoryUtil.getLog(WebServiceTableAjaxProcessor.class);
    protected static WebServiceTableAjaxProcessor instance_ = null;


    /**
     * Constructor for the WebServiceTableAjaxProcessor. This constructor initializes the
     * processor and is designed to throw an exception if the initialization fails. It is
     * part of the singleton pattern and should not be called directly; use getInstance()
     * instead.
     *
     * @throws Exception If an error occurs during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public WebServiceTableAjaxProcessor() throws Exception
    {
        super();
    }


    /**
     * Retrieves the singleton instance of the WebServiceTableAjaxProcessor. This method
     * ensures that only one instance of the processor is used throughout the application,
     * following the singleton design pattern.
     *
     * @return The singleton instance of the WebServiceTableAjaxProcessor.
     * @throws Exception If an error occurs during the creation or retrieval of the
     *             singleton instance.
     *
     * @AIGeneratedComment.
     */
    public static WebServiceTableAjaxProcessor getInstance() throws Exception
    {
        WebServiceTableAjaxProcessor process = new WebServiceTableAjaxProcessor();
        return process;
    }


    /**
     * Processes an incoming HTTP request and performs the specified operation. This
     * method is the entry point for handling AJAX requests for a web service table. It
     * parses the request, applies necessary filters, and then delegates to the
     * appropriate operation handler.
     *
     * @param request The HttpServletRequest object containing the client's request.
     * @param operation The specific operation to be performed on the datatable.
     * @return A JSONObject representing the response to be sent back to the client.
     * @throws JSONException if there is an error in processing the request or generating
     *             the JSON response.
     *
     * @AIGeneratedComment.
     */
    public JSONObject processRequest(HttpServletRequest request, String operation)
    {
        JSONObject result = new JSONObject();
        DataTableRequest dataTableRequest = new DataTableRequest(request);
        PaginationCriteria pagination = dataTableRequest.getPaginationRequest();
        try
        {
            List<String> sColumns = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getName).collect(Collectors.toList());
            List<String> dataColumnName = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getData).collect(Collectors.toList());
            logger.debug("sCoumns=" + sColumns);
            // String newQuery = buildQuery(request, sColumns, query);
            List<Object> items = new ArrayList<Object>();
            int startIndex = pagination.getPageNumber();
            int amount = pagination.getPageSize();
            DelegateContext context = new DelegateContext();
            context.setOperationCode(operation);
            Map<String, String> parameterMap = filterOutDataTableParameter(CommonUtils.convertStringArrayTOString(request.getParameterMap()));
            context.getKeyparamMap().putAll(parameterMap);
            WebServiceProcessor proce = new WebServiceProcessor("config.ExternalSystems.AAAServerEndPoint|" + operation);
            DelegateResponse delegateResponse = proce.process(context);
            if (delegateResponse.isSucceeded())
            {
                try
                {
                    Map[] rowMap = (Map[]) delegateResponse.getKeyparamMap().get("rowMap");
                    for (int i = 0; i < rowMap.length; i++)
                    {
                        String[] objArray = new String[sColumns.size()];
                        for (int j = 0; j < sColumns.size(); j++)
                        {
                            objArray[j] = String.valueOf(rowMap[i].get(sColumns.get(j).replace("table.", "")));
                        }
                        items.add(objArray);
                    }
                }
                catch (Exception e)
                {
                    logger.debug(e);
                }
            }
            result.put("data", getJSONOArray(request, sColumns, items, dataColumnName));
            result.put("recordsTotal", items.size());
            result.put("recordsFiltered", items.size());
            result.put("draw", ParamUtil.getInteger(request, "draw"));
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return result;
    }


    /**
     * Filters out parameters from the provided map that should not be included in the
     * datatable. It utilizes the canFilterOutParameter method to determine which
     * parameters to exclude. The resulting map contains only the parameters that are
     * relevant for the datatable.
     *
     * @param parameterMap The original map of parameters to be filtered.
     * @return A map containing only the parameters that are necessary for the datatable.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, String> filterOutDataTableParameter(Map<String, String> parameterMap)
    {
        Map<String, String> map = new HashMap<>();
        for (Entry<String, String> entry : parameterMap.entrySet())
        {
            if (canFilterOutParameter(entry))
            {
                continue;
            }
            map.put(entry.getKey(), entry.getValue());
        }
        return map;
    }


    /**
     * Determines if a given parameter entry should be filtered out based on specific
     * criteria. This method checks the entry against certain conditions to decide whether
     * it should be included or excluded from further processing.
     *
     * @param entry The parameter entry to be evaluated.
     * @return true if the parameter entry meets the filter criteria and should be
     *         excluded; false otherwise.
     *
     * @AIGeneratedComment.
     */
    private static boolean canFilterOutParameter(Entry<String, String> entry)
    {
        Pattern pattern = Pattern.compile("^columns\\[\\d+\\]\\[search\\]\\[value\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(entry.getKey());
        //
        Pattern pattern1 = Pattern.compile("^columns\\[\\d+\\]\\[data\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher1 = pattern1.matcher(entry.getKey());
        //
        Pattern pattern2 = Pattern.compile("^columns\\[\\d+\\]\\[searchable\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher2 = pattern2.matcher(entry.getKey());
        //
        Pattern pattern3 = Pattern.compile("^order\\[\\d+\\]\\[column\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher3 = pattern3.matcher(entry.getKey());
        //
        Pattern pattern4 = Pattern.compile("^order\\[\\d+\\]\\[dir\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher4 = pattern4.matcher(entry.getKey());
        //
        Pattern pattern5 = Pattern.compile("^columns\\[\\d+\\]\\[search\\]\\[regex\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher5 = pattern5.matcher(entry.getKey());
        //
        Pattern pattern6 = Pattern.compile("^columns\\[\\d+\\]\\[name\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher6 = pattern6.matcher(entry.getKey());
        //
        Pattern pattern7 = Pattern.compile("^columns\\[\\d+\\]\\[orderable\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher7 = pattern7.matcher(entry.getKey());
        //
        Pattern pattern8 = Pattern.compile("^search\\[\\d+\\]\\[regex\\]$", Pattern.CASE_INSENSITIVE);
        Matcher matcher8 = pattern8.matcher(entry.getKey());
        //
        return matcher.find() || matcher1.find() || matcher2.find() || matcher3.find() || matcher4.find() || matcher5.find() || matcher6.find()
                || matcher7.find() || matcher8.find();
    }
}
