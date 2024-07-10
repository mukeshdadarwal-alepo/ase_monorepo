/*
 * Alepo Copyright
 */
package com.alepo.se.notification.utils;

import static com.liferay.petra.string.StringPool.COMMA;

import com.alepo.notification.processors.vo.SchedulerRequestNotification;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor;
import com.alepo.se.administrator.datatable.list.DataTableColumnSpecs;
import com.alepo.se.administrator.datatable.list.DataTableRequest;
import com.alepo.se.administrator.datatable.list.PaginationCriteria;
import com.alepo.se.notification.processors.factory.NotificationSchedulerFactory;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * The class SchedulerAjaxProcessor allows Ajax scheduling using the generic Ajax
 * processor.
 */
public class SchedulerAjaxProcessor extends DataTableAjaxProcessor
{

    protected Map<String, Method> methodMap_;
    /** The request_. */
    protected HttpServletRequest request_;
    private String searchValue;
    private String searchCondition;


    protected SchedulerAjaxProcessor() throws Exception
    {
        methodMap_ = getDeclaredMethodMap(SchedulerRequestNotification.class);
    }


    public static synchronized SchedulerAjaxProcessor getInstance() throws Exception
    {
        return new SchedulerAjaxProcessor();
    }


    /**
     * Processes the request.
     * 
     * @param request the request
     * @param queryId the query id
     * @return the JSON object
     */
    // TODO modify this method to get the query from map
    public JSONObject processRequest(HttpServletRequest request)
    {
        JSONObject result = new JSONObject();
        request_ = request;
        String searchValues = ParamUtil.getString(request, "searchValues");
        String searchConditions = ParamUtil.getString(request, "searchConditions");
        searchValue = Arrays.asList(searchValues.split(COMMA)).get(0);
        searchCondition = Arrays.asList(searchConditions.split(COMMA)).get(0);
        DataTableRequest dataTableRequest = new DataTableRequest(request);
        PaginationCriteria pagination = dataTableRequest.getPaginationRequest();
        try
        {
            List<String> sColumns = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getName).collect(Collectors.toList());
            List<String> dataColumnName = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getData).collect(Collectors.toList());
            logger.trace("sCoumns=" + sColumns);
            List<SchedulerRequestNotification> items = new ArrayList<SchedulerRequestNotification>();
            int startIndex = pagination.getPageNumber();
            int amount = pagination.getPageSize();
            //
            items = getItems(request);
            //
            logger.info("items : " + items);
            result.put("data", getJSONOArray(request, sColumns, items, dataColumnName));
            // Hack to display Pagination even without getting the count
            if (items.size() < amount)
            {
                result.put("recordsTotal", startIndex + items.size());
                result.put("recordsFiltered", startIndex + items.size());
            }
            else
            {
                result.put("recordsTotal", startIndex + items.size() + 1);
                result.put("recordsFiltered", startIndex + items.size() + 1);
            }
            // result.put("actual_records", startIndex + items.size());
            result.put("draw", ParamUtil.getInteger(request, "draw"));
        }
        catch (SystemException e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return result;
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
        JSONArray array = new JSONArray();
        try
        {
            List<SchedulerRequestNotification> items_ = (List<SchedulerRequestNotification>) items;
            for (SchedulerRequestNotification item : items_)
            {
                SchedulerRequestNotification obj = item;
                boolean triggerNow = GetterUtil.getBoolean(obj.getMessageBodyMap().get("TriggerNow"), false);
                logger.info("TriggerNow value: " + triggerNow);
                if (obj.getMessageBodyMap().containsKey("TriggerNow") && triggerNow)
                {
                    logger.info("Skipping item due to TriggerNow being true: " + obj);
                    continue;
                }
                JSONObject jsonObject = new JSONObject();
                for (int i = 0; i < sColumns.size(); i++)
                {
                    String columnName = sColumns.get(i);
                    Object value = null;
                    if (methodMap_.get(columnName) != null)
                    {
                        Method getMethod = methodMap_.get(columnName);
                        value = getMethod.invoke(obj);
                        jsonObject.put(columnName, valueToDisplay(columnName, obj, value));
                        logger.debug("Added key-value pair to JSON object: " + columnName + " : " + valueToDisplay(columnName, obj, value));
                    }
                }
                array.put(jsonObject);
                logger.debug("JSON object added to array: " + jsonObject);
            }
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return array;
    }


    private List<SchedulerRequestNotification> getItems(HttpServletRequest request_)
    {
        List<SchedulerRequestNotification> items = new ArrayList<>();
        try
        {
            List<SchedulerRequestNotification> scheduledEvents = NotificationSchedulerFactory.getInstance().getScheduledEvents();
            if (StringUtils.isEmpty(searchValue))
            {
                items.addAll(scheduledEvents);
            }
            else
            {
                Predicate<String> filter = getFilterPredicate();
                for (SchedulerRequestNotification scheduledEvent : scheduledEvents)
                {
                    if (filter.test(scheduledEvent.getEventId()))
                    {
                        items.add(scheduledEvent);
                    }
                }
            }
        }
        catch (IllegalArgumentException e)
        {
            logger.fatal(e.getMessage());
        }
        return items;
    }


    private Predicate<String> getFilterPredicate()
    {
        if (searchCondition.equals(StringPoolExt.EQ))
        {
            return eventId -> searchValue.equalsIgnoreCase(eventId);
        }
        else if (searchCondition.equals(StringPoolExt.NE))
        {
            return eventId -> !searchValue.equalsIgnoreCase(eventId);
        }
        else if (searchCondition.equals(StringPoolExt.LIKE))
        {
            return eventId -> eventId.toLowerCase().contains(searchValue.toLowerCase());
        }
        return scheduledEvent -> true;
    }


    private Map<String, Method> getDeclaredMethodMap(Class<SchedulerRequestNotification> className)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        try
        {
            Method[] mth = className.getDeclaredMethods();
            for (int i = 0; i < mth.length; i++)
            {
                if (mth[i].getName().startsWith("get"))
                {
                    String columnName = mth[i].getName().replace("get", "").toUpperCase();
                    methods.put(columnName, mth[i]);
                }
            }
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
        }
        return methods;
    }


    protected Object valueToDisplay(String sColumn, Object item, Object value)
    {
        String calculateValue = "";
        if (value == null)
        {
            calculateValue = "";
        }
        try
        {
            if (value != null)
            {
                if (value instanceof Date)
                {
                    calculateValue = DateUtil.getDate((Date) value, ConfUtil.get("admin.date.format") + " " + ConfUtil.get("admin.time.format"),
                            Locale.getDefault());
                }
                else if (value.getClass().equals(Float.class) || value.getClass().equals(float.class))
                {
                    calculateValue = String.valueOf(String.format("%.2f", (Float) value));
                }
                else
                {
                    calculateValue = String.valueOf(value);
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage() + " sColumn=" + sColumn + ", value=" + calculateValue + ", item=" + item);
        }
        return calculateValue;
    }


    /*
     * Adds to the JSON array.
     * 
     * @see com.alepo.util.tools.ajax.AjaxProcessor#addToJasonArray(org.json.JSONArray,
     * int, java.lang.String, java.lang.Object)
     */
    protected void addToJasonArray(JSONArray ja, int i, String entityAttr, Object obj)
    {
        logger.trace("No implementation found for index=" + i + ", columnName=" + entityAttr + ", Object=" + obj);
        try
        {
            ja.put(i, "");
        }
        catch (JSONException e)
        {
            logger.error(e);
        }
    }


    protected String getRenderURL(Object obj, Object value)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        String renderURL = String.valueOf(value);
        if (!StringUtils.isEmpty(ParamUtil.getString(request_, "renderURL")))
        {
            Object pk = SchedulerRequestNotification.class.getMethod("getPrimaryKey").invoke(obj);
            renderURL = "<a href=\"" + ParamUtil.getString(request_, "renderURL").replace("recId_value", String.valueOf(pk)) + "\">"
                    + String.valueOf(value) + "</a>";
        }
        return renderURL;
    }


    protected String getCheckBox(Object obj)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        Object pk = SchedulerRequestNotification.class.getMethod("getPrimaryKey").invoke(obj);
        return "<input type='checkbox' name='" + ParamUtil.getString(request_, "plns") + "deleteItem' value='" + pk + "' onClick='"
                + ParamUtil.getString(request_, "plns") + "checkAllRev(this);' />";
    }
}
