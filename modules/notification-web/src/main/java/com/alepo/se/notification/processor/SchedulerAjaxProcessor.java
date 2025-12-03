package com.alepo.se.notification.processor;

import static com.liferay.petra.string.StringPool.COMMA;

import com.alepo.notification.processors.vo.SchedulerRequestNotification;
import com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor;
import com.alepo.se.administrator.datatable.list.DataTableColumnSpecs;
import com.alepo.se.administrator.datatable.list.DataTableRequest;
import com.alepo.se.administrator.datatable.list.PaginationCriteria;
import com.alepo.se.administrator.utils.TimeZoneHelper;
import com.alepo.se.notification.Helper.CronConverterHelper;
import com.alepo.se.notification.processors.factory.NotificationSchedulerFactory;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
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
            int endIndex = items.size() > startIndex + amount ? startIndex + amount : items.size();
            List<SchedulerRequestNotification> subList = items.subList(startIndex, endIndex);
            //
            logger.info("items : " + items);
            result.put("data", getJSONOArray(request, sColumns, subList, dataColumnName));
            result.put("recordsTotal", items.size());
            result.put("recordsFiltered", items.size());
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
    @SuppressWarnings({"rawtypes", "unchecked"})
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
                if (GetterUtil.getLong(obj.getMessageBodyMap().get("companyId"), 0) != CompanyThreadLocal.getCompanyId())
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


    private List<SchedulerRequestNotification> getItems(HttpServletRequest request_)
    {
        List<SchedulerRequestNotification> items = new ArrayList<>();
        try
        {
            List<SchedulerRequestNotification> scheduledEvents = NotificationSchedulerFactory.getInstance().getScheduledEvents();
            scheduledEvents.sort(Comparator.comparing(SchedulerRequestNotification::getEventId));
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
                logger.info("Column Name : " + sColumn);
                if (value instanceof Date)
                {
                    String systemFormatted = AjaxHelper.formatDate((Date) value);
                    calculateValue = TimeZoneHelper.convertDateToTenantPreferredTimeZone(systemFormatted);
                }
                else if (value.getClass().equals(Float.class) || value.getClass().equals(float.class))
                {
                    calculateValue = String.valueOf(String.format("%.2f", (Float) value));
                }
                else if ("cronText".equalsIgnoreCase(sColumn))
                {
                    TimeZone systemTimeZone = TimeZone.getDefault();
                    TimeZone userTimeZone = ServiceContextThreadLocal.getServiceContext().getTimeZone();
                    calculateValue = CronConverterHelper.convertCron(String.valueOf(value), systemTimeZone, userTimeZone);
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
