/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class AjaxProcessor is used to perform the search and filter operations for listing
 * the final result.
 * 
 */
public abstract class AjaxProcessor
{

    /** The logger. */
    protected Log logger;
    /** The method map_. */
    protected Map<String, Method> methodMap_;
    /** The s columns_. */
    protected List<String> sColumns_;
    /** The request_. */
    protected HttpServletRequest request_;
    /** The model class_. */
    protected Class<?> modelClass_;


    /**
     * Instantiates a new Ajax processor.
     * 
     * @param request the request
     * @param className the class name
     */
    public AjaxProcessor(HttpServletRequest request, Class<?> className)
    {
        initializeProcessor(request, className);
    }


    /**
     * Initializes the processor.
     * 
     * @param request the request
     * @param className the class name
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
            sColumns_ = Arrays.asList(sColumnList.split(","));
            logger.debug("sCoumns=" + sColumns_);
        }
        catch (Exception e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
    }


    /**
     * Processes the request.
     * 
     * @return the JSON object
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
     * Builds the query.
     * 
     * @return the dynamic query
     * @throws Exception the exception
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
     * Returns the global search criteria.
     * 
     * @return the global search criteria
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
     * Returns the filter criteria.
     * 
     * @return the filter criteria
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
     * Returns the advanced search criteria.
     * 
     * @return the advanced search criteria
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
     * Adds the column ordering.
     * 
     * @param query the query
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
     * Returns the JSON array.
     * 
     * @param sColumns the s columns
     * @param items the items
     * @return the JSONO array
     * @throws Exception the exception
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
        /*
         * Following Check added by Amit Dharpawar : for Defect No 5372. Need to Check
         * Start Index with New Result Set Count
         */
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
     * Invokes the method.
     *
     * @param getMethod the get method
     * @param obj the obj
     * @return the object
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
            // TODO Auto-generated catch block
            logger.debug(e);
        }
        catch (InvocationTargetException e)
        {
            // TODO Auto-generated catch block
            logger.debug(e);
        }
        return null;
    }


    /**
     * Returns the check box.
     * 
     * @param obj the obj
     * @return the check box
     * @throws IllegalArgumentException the illegal argument exception
     * @throws SecurityException the security exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws NoSuchMethodException the no such method exception
     */
    protected String getCheckBox(Object obj)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        Object pk = modelClass_.getMethod("getPrimaryKey").invoke(obj);
        return "<input type='checkbox' name='" + ParamUtil.getString(request_, "plns") + "deleteItem' value='" + pk + "' onClick='"
                + ParamUtil.getString(request_, "plns") + "checkAllRev(this);' />";
    }


    /**
     * Returns the render url.
     * 
     * @param obj the obj
     * @param value the value
     * @return the render url
     * @throws IllegalArgumentException the illegal argument exception
     * @throws SecurityException the security exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws NoSuchMethodException the no such method exception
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
     * Searches for internal value and returns it based on type.
     * 
     * @param columnName the column name
     * @param searchValue the search value
     * @param searchCondition the search condition
     * @return the object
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
     * Returns the column name.
     * 
     * @param column the column
     * @return the column name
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
     * Adds the custom filter.
     * 
     * @param columnFilter the column filter
     * @param entityAttr the entity attr
     * @param searchValue the search value
     */
    // Custom Filter for attributes not part of the Model
    protected abstract void addCustomFilter(Junction columnFilter, String entityAttr, String searchValue);


    /**
     * Adds to the JSON array.
     * 
     * @param ja the ja
     * @param i the i
     * @param entityAttr the entity attr
     * @param obj the obj
     */
    // Custom Display value for attributes not part of the Model
    protected abstract void addToJasonArray(JSONArray ja, int i, String entityAttr, Object obj);


    /**
     * Displays the value.
     * 
     * @param sColumn the s column
     * @param item the item
     * @param value the value
     * @return the object
     */
    // Custom Display value for attributes which are part of the Model
    protected abstract Object valueToDisplay(String sColumn, Object item, Object value);


    /**
     * Searches the value.
     * 
     * @param column the column
     * @param searchValue the search value
     * @return the object
     */
    // Custom Filter for attributes which are part of the Model
    protected abstract Object valueToSearch(String column, String searchValue);


    /**
     * Filters the result set.
     * 
     * @param sColumns the s columns
     * @param items the items
     * @return the list
     */
    // Filter the resultset programatically
    protected abstract List<Object> filterResultSet(List<String> sColumns, List<Object> items);
}
