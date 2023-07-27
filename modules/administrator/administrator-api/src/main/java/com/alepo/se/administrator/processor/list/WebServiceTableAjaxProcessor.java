/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class WebServiceTableAjaxProcessor is used to process the web service Ajax table
 * request and display the result.
 */
public class WebServiceTableAjaxProcessor extends DataTableAjaxProcessor
{

    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(WebServiceTableAjaxProcessor.class);
    /** The instance_. */
    protected static WebServiceTableAjaxProcessor instance_ = null;


    /**
     * Instantiates a new web service table Ajax processor.
     * 
     * @throws Exception the exception
     */
    public WebServiceTableAjaxProcessor() throws Exception
    {
        super();
    }


    /**
     * Returns the single instance of web service table Ajax processor.
     * 
     * @return single instance of WebServiceTableAjaxProcessor
     * @throws Exception the exception
     */
    public static WebServiceTableAjaxProcessor getInstance() throws Exception
    {
        WebServiceTableAjaxProcessor process = new WebServiceTableAjaxProcessor();
        return process;
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor#processRequest(
     * javax.servlet.http .HttpServletRequest, java.lang.String)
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
            /**
             * Calling Loopback processor
             */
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
