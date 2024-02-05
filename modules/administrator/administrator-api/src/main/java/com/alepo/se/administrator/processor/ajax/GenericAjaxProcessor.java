/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.processor.ajax;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.liferay.portal.kernel.dao.orm.Junction;
import com.liferay.portal.kernel.util.DateUtil;

import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONArray;
import org.json.JSONException;


// TODO: Auto-generated Javadoc
/**
 * The class GenericAjaxProcessor extends Ajax processor class to add, filter, search and
 * list the final value.
 */
public class GenericAjaxProcessor extends AjaxProcessor
{

    /**
     * Instantiates a new generic Ajax processor.
     * 
     * @param request the request
     * @param className the class name
     */
    public GenericAjaxProcessor(HttpServletRequest request, Class<?> className)
    {
        super(request, className);
    }


    /*
     * Filters the result set.
     * 
     * @see com.alepo.util.tools.ajax.AjaxProcessor#filterResultSet(java.util.List,
     * java.util.List)
     */
    @Override
    protected List<Object> filterResultSet(List<String> sColumns, List<Object> items)
    {
        logger.trace("No implementation found for filterResultSet");
        return items;
    }


    /*
     * Adds to the JSON array.
     * 
     * @see com.alepo.util.tools.ajax.AjaxProcessor#addToJasonArray(org.json.JSONArray,
     * int, java.lang.String, java.lang.Object)
     */
    @Override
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


    /*
     * Searches the value.
     * 
     * @see com.alepo.util.tools.ajax.AjaxProcessor#valueToSearch(java.lang.String,
     * java.lang.String)
     */
    @Override
    protected Object valueToSearch(String column, String searchValue)
    {
        String resultSearchValue = searchValue;
        logger.debug("Input value=" + searchValue);
        if (searchValue.startsWith("[ip]"))
        {
            resultSearchValue = searchValue.replace("[ip]", "");
            try
            {
                resultSearchValue = String.valueOf(CommonUtils.getInstance().convertIpIntoLong(resultSearchValue));
            }
            catch (Exception e)
            {
                logger.error(e.getMessage());
            }
        }
        logger.debug("returning value=" + resultSearchValue);
        return resultSearchValue;
    }


    /*
     * Adds the customer filter.
     * 
     * @see
     * com.alepo.util.tools.ajax.AjaxProcessor#addCustomFilter(com.liferay.portal.kernel
     * .dao.orm.Junction, java.lang.String, java.lang.String)
     */
    @Override
    protected void addCustomFilter(Junction columnFilter, String entityAttr, String searchValue)
    {
    }


    /*
     * Displays the value.
     * 
     * @see com.alepo.util.tools.ajax.AjaxProcessor#valueToDisplay(java.lang.String,
     * java.lang.Object, java.lang.Object)
     */
    @Override
    protected Object valueToDisplay(String sColumn, Object item, Object value)
    {
        Object resultValue = value;
        try
        {
            if (value == null)
            {
                resultValue = "";
            }
            if (value != null && value instanceof Date)
            {
                resultValue = DateUtil.getDate((Date) value, ConfUtil.get("admin.date.format"), Locale.getDefault());
            }
            if (value != null && (value.getClass().equals(Float.class) || value.getClass().equals(float.class)))
            {
                resultValue = String.valueOf(String.format("%.2f", (Float) value));
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage() + " sColumn=" + sColumn + ", value=" + resultValue + ", item=" + item);
        }
        return resultValue;
    }
}
