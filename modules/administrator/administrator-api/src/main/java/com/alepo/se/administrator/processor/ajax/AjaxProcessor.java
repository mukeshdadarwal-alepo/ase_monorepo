package com.alepo.se.administrator.processor.ajax;

import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.dao.orm.Criterion;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Junction;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * The AjaxProcessor class serves as an abstract base for handling asynchronous JavaScript
 * and XML (AJAX) requests.
 *
 * It provides the core functionality for processing AJAX calls, such as parsing input
 * parameters, managing session states, and formulating appropriate responses. This class
 * is intended to be subclassed by concrete implementations that tailor the request
 * handling to specific business logic and data handling requirements.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public abstract class AjaxProcessor
{

    protected Log logger;
    protected Map<String, Method> methodMap_;
    /**
     * A protected list of column names used for data mapping and JSON conversion. This
     * list is populated with the names of columns that are relevant to the AJAX request
     * and is used throughout the class to ensure consistent data representation.
     *
     * @AIGeneratedComment.
     */
    protected List<String> sColumns_ = new ArrayList<>();
    protected HttpServletRequest request_;
    protected Class<?> modelClass_;


    /**
     * Constructor for the AjaxProcessor class, initializes the processor with the
     * provided request and class. This constructor is responsible for setting up the
     * processor to handle AJAX requests for the specified class.
     *
     * @param request The HttpServletRequest object containing the request details.
     * @param className The class type that the processor will handle.
     *
     * @AIGeneratedComment.
     */
    public AjaxProcessor(HttpServletRequest request, Class<?> className)
    {
        initializeProcessor(request, className);
    }


    /**
     * Initializes the processor with the request and target class. This method sets up
     * the necessary configurations and parameters to process the AJAX request. It is
     * typically called at the beginning of the request handling process.
     *
     * @param request The HttpServletRequest object containing the request details.
     * @param className The class type that the processor will handle.
     *
     * @AIGeneratedComment.
     */
    private void initializeProcessor(HttpServletRequest request, Class<?> className)
    {
        logger = LogFactoryUtil.getLog(this.getClass());
        request_ = request;
        try
        {
            modelClass_ = className;
            methodMap_ = AjaxHelper.getGetterMethods(modelClass_);
            if (logger.isDebugEnabled())
            {
                Iterator<Map.Entry<String, Method>> itr = methodMap_.entrySet().iterator();
                StringBuffer buff = new StringBuffer("Method Map=[");
                while (itr.hasNext())
                {
                    Map.Entry<String, Method> entry = itr.next();
                    buff.append("\nCoumn name=" + entry.getKey() + " - Method=" + entry.getValue().getName() + ",");
                }
                buff.append("\n]");
                logger.debug(buff);
            }
            String sColumnList = request_.getParameter("sColumns");
            if (sColumnList != null)
            {
                sColumns_ = Arrays.asList(sColumnList.split(","));
            }
            logger.debug("sCoumns=" + sColumns_);
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
    }


    /**
     * Processes the incoming AJAX request and returns the response as a JSONObject. This
     * method acts as the central processing unit for AJAX requests, handling data
     * retrieval, search/filter application, and conversion to JSON format for the
     * response.
     *
     * @return A JSONObject representing the AJAX response data.
     *
     * @AIGeneratedComment.
     */
    public JSONObject processRequest()
    {
        JSONObject result = new JSONObject();
        try
        {
            List<Object> items = new ArrayList<Object>();
            String aValues = ParamUtil.getString(request_, "searchValues");
            List<String> searchValues = Arrays.asList(aValues.split(","));
            if ((searchValues == null || searchValues.size() == 0) && !ParamUtil.getBoolean(request_, "DISPLAY_ALL", true))
            {
                logger.info("Advanced Search Not Required.. Returning");
            }
            else
            {
                DynamicQuery query = buildQuery();
                if (query != null)
                {
                    items = AjaxHelper.getQueryResult(query, modelClass_);
                    items = filterResultSet(sColumns_, items);
                }
            }
            result.put("aaData", getJSONOArray(sColumns_, items));
            result.put("iTotalRecords", items.size());
            result.put("iTotalDisplayRecords", items.size());
            result.put("sEcho", ParamUtil.getInteger(request_, "sEcho"));
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
        return result;
    }


    /**
     * Constructs a DynamicQuery based on various search and filter criteria. This method
     * integrates different criteria like global search, advanced search, and filter
     * criteria along with column ordering to create a comprehensive query.
     *
     * @return A DynamicQuery object representing the constructed query.
     * @throws Exception If there is an issue constructing the query.
     *
     * @AIGeneratedComment.
     */
    public DynamicQuery buildQuery() throws Exception
    {
        DynamicQuery query = DynamicQueryFactoryUtil.forClass(modelClass_, this.getClass().getClassLoader());
        Junction advancedSearch = getAdvancedSearchCriteria();
        Junction appCriteria = getFilterCriteria();
        logger.trace("appCriteria : " + appCriteria);
        Criterion criteria = getGlobalSearchCriteria();
        logger.trace("criteria : " + criteria);
        if (criteria == null)
        {
            criteria = advancedSearch;
        }
        else if (advancedSearch != null)
        {
            criteria = RestrictionsFactoryUtil.and(criteria, advancedSearch);
        }
        if (criteria == null)
        {
            criteria = appCriteria;
        }
        else if (appCriteria != null)
        {
            criteria = RestrictionsFactoryUtil.and(criteria, appCriteria);
        }
        if (criteria != null)
        {
            query.add(criteria);
        }
        logger.trace("query returned from build query : " + query);
        addColumnOrdering(query);
        return query;
    }


    /**
     * Generates a Junction for global search conditions across multiple fields. This
     * method is used to create a search criterion that is applied to all searchable
     * fields in a query, typically used in a global search feature.
     *
     * @return A Junction object that can be used as a search criterion in queries.
     *
     * @AIGeneratedComment.
     */
    protected Junction getGlobalSearchCriteria()
    {
        Junction globalFilter = null;
        String sSearch = ParamUtil.getString(request_, "sSearch");
        if (StringUtils.isEmpty(sSearch))
        {
            logger.trace("Global search Not Required.. Returning");
            return null;
        }
        logger.info("sSearch=" + sSearch);
        Iterator<String> itr = sColumns_.iterator();
        while (itr.hasNext())
        {
            String sColumn = itr.next();
            String entityAttr = getColumnName(sColumn);
            if (methodMap_.containsKey(getColumnName(entityAttr)))
            {
                Object value = valueToSearchInternal(entityAttr, sSearch, "");
                if (value != null)
                {
                    Criterion c = AjaxHelper.getCriteria("", PropertyFactoryUtil.forName(sColumn), value);
                    if (c != null)
                    {
                        if (globalFilter == null)
                        {
                            globalFilter = RestrictionsFactoryUtil.disjunction();
                        }
                        globalFilter.add(c);
                        logger.trace("sSearch=Criteria Added EntityAttr=" + entityAttr + ", sSearch=" + sSearch);
                    }
                }
            }
        }
        return globalFilter;
    }


    /**
     * Creates a Junction representing filter criteria based on user input. This method
     * reads filter parameters from the request and constructs a search criterion to be
     * used in database queries to filter results.
     *
     * @return A Junction object with the filter criteria.
     *
     * @AIGeneratedComment.
     */
    protected Junction getFilterCriteria()
    {
        Junction appFilter = null;
        String filter = ParamUtil.getString(request_, "appFilter");
        if (StringUtils.isEmpty(filter))
        {
            logger.trace("Application Filter Not Required.. Returning");
            return null;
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
                String entityAttr = getColumnName(column);
                if (methodMap_.containsKey(entityAttr) && keyVal.length > 1)
                {
                    Object value = valueToSearchInternal(entityAttr, keyVal[1], "eq");
                    if (value != null)
                    {
                        logger.trace("AppFilter Key Value key=" + keyVal[0] + ", value=" + keyVal[1]);
                        Criterion c = AjaxHelper.getCriteria("eq", PropertyFactoryUtil.forName(column), value);
                        if (c != null)
                        {
                            if (appFilter == null)
                            {
                                appFilter = RestrictionsFactoryUtil.conjunction();
                            }
                            appFilter.add(c);
                            logger.trace("Criteria Added EntityAttr=" + entityAttr + ", value=" + keyVal[1]);
                        }
                    }
                }
            }
        }
        return appFilter;
    }


    /**
     * Constructs a Junction (a set of search criteria) for advanced search functionality.
     * This method combines multiple search conditions to create a complex search
     * criterion. It is used when advanced search filters are applied to a query.
     *
     * @return A Junction object representing the combined search criteria.
     *
     * @AIGeneratedComment.
     */
    protected Junction getAdvancedSearchCriteria()
    {
        Junction columnFilter = null;
        String aColumn = ParamUtil.getString(request_, "searchColumns");
        String aValues = ParamUtil.getString(request_, "searchValues");
        String aCondition = ParamUtil.getString(request_, "searchConditions");
        if (StringUtils.isEmpty(aColumn) || StringUtils.isEmpty(aCondition) || StringUtils.isEmpty(aValues))
        {
            logger.trace("Advanced Search Not Required.. Returning");
            return null;
        }
        List<String> searchColumns = Arrays.asList(aColumn.split(","));
        List<String> searchValues = Arrays.asList(aValues.split(","));
        List<String> searchConditions = Arrays.asList(aCondition.split(","));
        logger.trace("searchColumns=" + searchColumns + "searchValues=" + searchValues + "searchConditions=" + searchConditions);
        for (int i = 0; i < searchColumns.size(); i++)
        {
            String columnName = searchColumns.get(i);
            String entityAttr = getColumnName(columnName);
            logger.trace("entityAttr : " + entityAttr);
            String searchValue = "";
            if (searchValues.size() > i)
            {
                searchValue = searchValues.get(i);
            }
            if (!StringUtils.isEmpty(searchValue) && !StringUtils.isEmpty(columnName))
            {
                logger.trace("searchValue  getAdvancedSearchCriteria : " + searchValue);
                logger.trace("columnName getAdvancedSearchCriteria : " + columnName);
                if (methodMap_.containsKey(entityAttr))
                {
                    String searchCondition = "";
                    if (searchConditions.size() > i)
                    {
                        searchCondition = searchConditions.get(i);
                    }
                    Object value = valueToSearchInternal(entityAttr, searchValue, searchCondition);
                    if (value != null)
                    {
                        Criterion c = AjaxHelper.getCriteria(searchCondition, PropertyFactoryUtil.forName(columnName), value);
                        if (c != null)
                        {
                            if (columnFilter == null)
                            {
                                columnFilter = RestrictionsFactoryUtil.conjunction();
                            }
                            columnFilter.add(c);
                            logger.info("Criteria Added EntityAttr=" + entityAttr + ", value=" + searchValue);
                        }
                    }
                }
                else
                {
                    addCustomFilter(columnFilter, entityAttr, searchValue);
                }
            }
        }
        return columnFilter;
    }


    /**
     * Applies column ordering to the provided DynamicQuery based on request parameters.
     * This method is used to sort the results of a query according to the specified
     * column order.
     *
     * @param query The DynamicQuery to which the column ordering should be applied.
     *
     * @AIGeneratedComment.
     */
    protected void addColumnOrdering(DynamicQuery query)
    {
        for (int i = 0; i < sColumns_.size(); i++)
        {
            String iSortColumn = ParamUtil.getString(request_, "iSortCol_" + i);
            String sSortDir = ParamUtil.getString(request_, "sSortDir_" + i);
            if (!StringUtils.isEmpty(iSortColumn))
            {
                int toOrderIndex = Integer.parseInt(iSortColumn);
                String column = sColumns_.get(toOrderIndex);
                String entityAttr = getColumnName(column);
                if (methodMap_.containsKey(entityAttr))
                {
                    if (sSortDir.equalsIgnoreCase("asc"))
                    {
                        query.addOrder(OrderFactoryUtil.asc(column));
                    }
                    else
                    {
                        query.addOrder(OrderFactoryUtil.desc(column));
                    }
                }
            }
        }
    }


    /**
     * Converts a list of data items into a JSONArray. Each item in the list is
     * transformed into a JSONObject using the provided column names as keys. This method
     * is typically used to prepare data for AJAX responses in a tabular format.
     *
     * @param sColumns The column names to be used as keys in the JSONObjects.
     * @param items The list of data items to be converted.
     * @return A JSONArray containing the list of data items as JSONObjects.
     * @throws Exception If any error occurs during the conversion process.
     *
     * @AIGeneratedComment.
     */
    protected JSONArray getJSONOArray(List<String> sColumns, List<?> items) throws Exception
    {
        JSONArray array = new JSONArray();
        int startIndex = AjaxHelper.getStart(ParamUtil.getString(request_, "iDisplayStart"));
        logger.debug("startIndex => " + startIndex);
        int amount = AjaxHelper.getCount(ParamUtil.getString(request_, "iDisplayLength"));
        if (amount < 0)
        {
            amount = items.size();
        }
        logger.debug("amount => " + amount);
        int endIndex = startIndex + amount;
        logger.debug("endIndex => " + endIndex);
        logger.debug("Resultset Size=" + items.size());
        if (items.size() < endIndex)
        {
            endIndex = items.size();
        }
        if (startIndex > items.size())
        {
            startIndex = 1;
        }
        logger.debug("startIndex => " + startIndex + "endIndex => " + endIndex);
        List subList = items.subList(startIndex, endIndex);
        for (Object item : subList)
        {
            Object obj = item;
            JSONArray ja = new JSONArray();
            for (int i = 0; i < sColumns.size(); i++)
            {
                String columnName = sColumns.get(i);
                String entityAttr = getColumnName(columnName);
                Object value = null;
                if (methodMap_.get(entityAttr) != null)
                {
                    Method getMethod = methodMap_.get(entityAttr);
                    value = invokeMethod(getMethod, obj);
                    ja.put(i, getRenderURL(obj, valueToDisplay(entityAttr, obj, value)));
                }
                else if (entityAttr.equals("checkBox"))
                {
                    ja.put(i, getCheckBox(obj));
                }
                else
                {
                    addToJasonArray(ja, i, entityAttr, obj);
                }
            }
            array.put(ja);
        }
        return array;
    }


    /**
     * Invokes a specified method on the given object and returns the result. This utility
     * method is used to abstract the reflection call to invoke a method dynamically.
     *
     * @param getMethod The Method object representing the method to invoke.
     * @param obj The object on which the method is to be called.
     * @return The result of the method invocation.
     *
     * @AIGeneratedComment.
     */
    private Object invokeMethod(Method getMethod, Object obj)
    {
        try
        {
            return getMethod.invoke(obj);
        }
        catch (IllegalArgumentException e)
        {
            logger.debug(e);
        }
        catch (IllegalAccessException e)
        {
            logger.debug(e);
        }
        catch (InvocationTargetException e)
        {
            logger.debug(e);
        }
        return null;
    }


    /**
     * Generates the HTML markup for a checkbox input element based on the given object.
     * Subclasses should implement this method to provide custom checkbox rendering based
     * on object properties.
     *
     * @param obj The object based on which the checkbox is to be rendered.
     * @return The HTML markup for the checkbox element as a String.
     *
     * @AIGeneratedComment.
     */
    protected String getCheckBox(Object obj)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        Object pk = modelClass_.getMethod("getPrimaryKey").invoke(obj);
        return "<input type='checkbox' name='" + ParamUtil.getString(request_, "plns") + "deleteItem' value='" + pk + "' onClick='"
                + ParamUtil.getString(request_, "plns") + "checkAllRev(this);' />";
    }


    /**
     * Constructs a URL for rendering based on the provided object and its value. This
     * method should be overridden by subclasses to create context-specific URLs for
     * display purposes.
     *
     * @param obj The object for which the URL is being constructed.
     * @param value The value associated with the object that may influence the URL
     *            construction.
     * @return The constructed URL as a String.
     *
     * @AIGeneratedComment.
     */
    protected String getRenderURL(Object obj, Object value)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        String renderURL = String.valueOf(value);
        if (!StringUtils.isEmpty(ParamUtil.getString(request_, "renderURL")))
        {
            Object pk = modelClass_.getMethod("getPrimaryKey").invoke(obj);
            renderURL = "<a href=\"" + ParamUtil.getString(request_, "renderURL").replace("recId_value", String.valueOf(pk)) + "\">"
                    + String.valueOf(value) + "</a>";
        }
        return renderURL;
    }


    /**
     * Internal method to process the search value based on the column name and search
     * condition. This method handles the conversion and formatting of search values for
     * internal use in queries.
     *
     * @param columnName The name of the column to be searched.
     * @param searchValue The value to search for.
     * @param searchCondition The condition (e.g., equals, like, etc.) under which the
     *            search is to be performed.
     * @return The processed value suitable for the search condition.
     *
     * @AIGeneratedComment.
     */
    protected Object valueToSearchInternal(String columnName, String searchValue, String searchCondition)
    {
        if (searchValue == null)
        {
            return "";
        }
        logger.info("columnName : " + columnName + "  searchValue : " + searchValue);
        Object value = valueToSearch(columnName, searchValue);
        logger.trace("After ValueToSearch : " + value + "  searchValue : " + searchValue);
        logger.debug("Search Value Class : " + searchValue.getClass() + "\n  Value getClass  : " + value.getClass()
                + "\n searchValue.equals(value) : " + searchValue.equals(value));
        logger.trace("value : " + (!searchValue.getClass().equals(value.getClass()) && !searchValue.equals(value)));
        if (!searchValue.getClass().equals(value.getClass()) && !searchValue.equals(value))
        {
            return value;
        }
        else
        {
            Object valueByType = null;
            Class<?> returnType = methodMap_.get(columnName).getReturnType();
            logger.info("returnType : " + returnType + "   searchCondition : " + searchCondition);
            String valueReturn = (String) value;
            String[] valueArray = ((String) value).split("@");
            if (searchCondition != null && searchCondition.equalsIgnoreCase("in"))
            {
                logger.trace("valueReturn : " + valueReturn + " after split : " + Arrays.toString(valueArray));
                List values = new ArrayList();
                for (int i = 0; i < valueArray.length; i++)
                {
                    values.add(AjaxHelper.getValueByType(returnType, valueArray[i]));
                }
                valueByType = values;
            }
            else
            {
                valueByType = AjaxHelper.getValueByType(returnType, String.valueOf(value));
            }
            logger.trace("valueByType : " + valueByType);
            return valueByType;
        }
    }


    /**
     * Retrieves the database column name mapped to the given entity attribute. This
     * method may be used to translate between the attribute used in the entity class and
     * the actual database column name.
     *
     * @param column The entity attribute name.
     * @return The corresponding database column name.
     *
     * @AIGeneratedComment.
     */
    protected String getColumnName(String column)
    {
        if (column.startsWith("primaryKey."))
        {
            return column.replace("primaryKey.", "");
        }
        return column;
    }


    /**
     * Applies a custom filter to a Junction based on the entity attribute and search
     * value. Implementing classes should provide the logic to modify the Junction with
     * the appropriate filters.
     *
     * @param columnFilter The Junction to which the filter will be added.
     * @param entityAttr The attribute of the entity on which the filter will be applied.
     * @param searchValue The value to be used for filtering.
     *
     * @AIGeneratedComment.
     */
    // Custom Filter for attributes not part of the Model
    protected abstract void addCustomFilter(Junction columnFilter, String entityAttr, String searchValue);


    /**
     * Adds an object to a JSONArray with additional context such as entity attribute.
     * This abstract method should be implemented to define how objects are added to the
     * JSON array.
     *
     * @param ja The JSONArray to which the object should be added.
     * @param i The index at which the object should be added.
     * @param entityAttr The attribute of the entity that is being added to the array.
     * @param obj The object to add to the JSONArray.
     *
     * @AIGeneratedComment.
     */
    // Custom Display value for attributes not part of the Model
    protected abstract void addToJasonArray(JSONArray ja, int i, String entityAttr, Object obj);


    /**
     * Converts a value from the database format to a display format for a specific
     * column. Subclasses should implement this method to provide custom display
     * formatting.
     *
     * @param sColumn The column name associated with the value.
     * @param item The item object containing the value.
     * @param value The value to be formatted for display.
     * @return The formatted display value.
     *
     * @AIGeneratedComment.
     */
    // Custom Display value for attributes which are part of the Model
    protected abstract Object valueToDisplay(String sColumn, Object item, Object value);


    /**
     * Transforms a search value into the appropriate format for querying based on the
     * specified column. This method is abstract and should be implemented by subclasses
     * to handle different data types or formats.
     *
     * @param column The name of the column to search in.
     * @param searchValue The value to be transformed for searching.
     * @return The transformed value suitable for use in search queries.
     *
     * @AIGeneratedComment.
     */
    // Custom Filter for attributes which are part of the Model
    protected abstract Object valueToSearch(String column, String searchValue);


    /**
     * Filters the result set based on the specified columns and their corresponding
     * values. This method is intended to be implemented by subclasses to provide custom
     * filtering logic.
     *
     * @param sColumns The list of column names to filter by.
     * @param items The list of item objects to be filtered.
     * @return A list of filtered item objects based on the column criteria.
     *
     * @AIGeneratedComment.
     */
    // Filter the resultset programatically
    protected abstract List<Object> filterResultSet(List<String> sColumns, List<Object> items);
}
