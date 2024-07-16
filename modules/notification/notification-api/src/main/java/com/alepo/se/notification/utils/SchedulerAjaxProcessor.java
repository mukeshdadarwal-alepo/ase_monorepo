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
 * Handles AJAX processing for scheduler-related requests.
 *
 * SchedulerAjaxProcessor extends the DataTableAjaxProcessor to provide additional
 * functionality specific to scheduling operations. It is responsible for processing AJAX
 * requests, managing scheduler data, and responding with appropriate JSON objects.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SchedulerAjaxProcessor extends DataTableAjaxProcessor
{

    protected Map<String, Method> methodMap_;
    protected HttpServletRequest request_;
    private String searchValue;
    private String searchCondition;


    /**
     * Constructor for SchedulerAjaxProcessor. This protected constructor is part of the
     * singleton pattern implementation. It initializes the processor and should only be
     * called by getInstance() method.
     *
     * @throws Exception If an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    protected SchedulerAjaxProcessor() throws Exception
    {
        methodMap_ = getDeclaredMethodMap(SchedulerRequestNotification.class);
    }


    /**
     * Retrieves the singleton instance of SchedulerAjaxProcessor, creating it if
     * necessary. This method ensures that only one instance of SchedulerAjaxProcessor is
     * active at any time, following the singleton design pattern.
     *
     * @return The singleton instance of SchedulerAjaxProcessor.
     * @throws Exception If an error occurs during the instance creation.
     *
     * @AIGeneratedComment.
     */
    public static synchronized SchedulerAjaxProcessor getInstance() throws Exception
    {
        return new SchedulerAjaxProcessor();
    }


    /**
     * Processes an HTTP request and returns a JSON object with the response. This method
     * handles the incoming request, performs the necessary processing, and formats the
     * result as a JSON object to be sent back to the client.
     *
     * @param request The HttpServletRequest object representing the client's request.
     * @return A JSONObject containing the response to the client's request.
     *
     * @AIGeneratedComment.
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
     * Constructs a JSONArray containing JSON representations of items, formatted
     * according to specified columns.
     *
     * @param request The HttpServletRequest providing context for the operation.
     * @param sColumns A list of column names to be used in the JSON construction.
     * @param items The list of items to be converted into JSON format.
     * @param dataColumnName The list of column names corresponding to the data attributes
     *            of the items.
     * @return A JSONArray containing the JSON formatted items.
     *
     * @AIGeneratedComment.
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
                logger.info("TriggerNow value :" + GetterUtil.getBoolean(obj.getMessageBodyMap().get("TriggerNow"), false));
                if (obj.getMessageBodyMap().containsKey("TriggerNow") && GetterUtil.getBoolean(obj.getMessageBodyMap().get("TriggerNow"), false))
                {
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
                        // ja.put(i, getRenderURL(obj, valueToDisplay(entityAttr, obj,
                        // value)));
                    }
                }
                array.put(jsonObject);
            }
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return array;
    }


    /**
     * Retrieves a list of SchedulerRequestNotification items based on the criteria
     * specified in the HttpServletRequest.
     *
     * @param request_ The HttpServletRequest containing the criteria for item retrieval.
     * @return A list of SchedulerRequestNotification items that match the criteria.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Creates and returns a predicate to filter strings based on specific criteria.
     *
     * @return A Predicate object encapsulating the filtering logic.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a map of method names to Method objects for the provided class. The map
     * is ordered in a case-insensitive manner.
     *
     * @param className The class for which to retrieve the method map.
     * @return A map associating method names with their Method objects.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Method> getDeclaredMethodMap(Class<SchedulerRequestNotification> className)
    /**
     * Initializes a TreeMap to store method names and their corresponding Method objects
     * in a case-insensitive order.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Converts the provided value into a display-friendly format based on the specified
     * column.
     *
     * @param sColumn The name of the column that dictates the display format.
     * @param item The item that contains the value.
     * @param value The value to be formatted for display.
     * @return The formatted value ready for display.
     *
     * @AIGeneratedComment.
     */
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
                    /**
                     * Checks if the value is of type Float or float and processes it
                     * accordingly.
                     *
                     * @AIGeneratedComment.
                     */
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


    /**
     * Adds a JSON object to the provided JSONArray with information from the given entity
     * attribute and object.
     *
     * @param ja The JSONArray to which the JSON object will be added.
     * @param i The index at which the JSON object should be inserted.
     * @param entityAttr The attribute name of the entity to be used as a key in the JSON
     *            object.
     * @param obj The object whose value will be associated with the entity attribute in
     *            the JSON object.
     *
     * @AIGeneratedComment.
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


    /**
     * Constructs a render URL with query parameters based on the provided object and
     * value.
     *
     * @param obj The object used to generate the base URL.
     * @param value The value to be appended as a query parameter.
     * @return The complete render URL as a String.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Generates HTML code for a checkbox input element based on the provided object.
     *
     * @param obj The object to be represented as a checkbox.
     * @return The HTML string for the checkbox element.
     *
     * @AIGeneratedComment.
     */
    protected String getCheckBox(Object obj)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        Object pk = SchedulerRequestNotification.class.getMethod("getPrimaryKey").invoke(obj);
        return "<input type='checkbox' name='" + ParamUtil.getString(request_, "plns") + "deleteItem' value='" + pk + "' onClick='"
                + ParamUtil.getString(request_, "plns") + "checkAllRev(this);' />";
    }
}
