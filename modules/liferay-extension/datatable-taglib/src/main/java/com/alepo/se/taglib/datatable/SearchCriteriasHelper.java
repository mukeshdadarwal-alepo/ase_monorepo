/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.datatable;

import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;

import java.util.List;
import java.util.Map;


/**
 * The class SearchCriteriasHelper allows to perform the search operation and display
 * result based on input criterias.
 */
public class SearchCriteriasHelper
{

    /** The Constant ALL. */
    private static final Object ALL = "All";


    /**
     * Returns the criteria based on list.
     *
     * @param objects the objects
     * @param keyColumnName the key column name
     * @param valueColumnName the value column name
     * @return the criteria by list
     */
    public static String getCriteriaByList(List<?> objects, String keyColumnName, String valueColumnName)
    {
        return getCriteriaByList(objects, keyColumnName, valueColumnName, true);
    }


    /**
     * Returns the criteria based on list.
     *
     * @param objects the objects
     * @param keyColumnName the key column name
     * @param valueColumnName the value column name
     * @param withAll the with all
     * @return the criteria by list
     */
    public static String getCriteriaByList(List<?> objects, String keyColumnName, String valueColumnName, boolean withAll)
    {
        StringBuilder builder = new StringBuilder();
        appendWithAllOption(builder, withAll);
        for (Object obj : objects)
        {
            appendKeyValue(builder, UIHelper.getValue(obj, keyColumnName), UIHelper.getValue(obj, valueColumnName));
        }
        return builder.length() > 0 ? builder.substring(1) : builder.toString();
    }


    /**
     * Returns the criteria based on list.
     * 
     * @param objects
     * @param withAll
     * @return
     */
    public static String getCriteriaByList(List<?> objects, boolean withAll)
    {
        StringBuilder builder = new StringBuilder();
        appendWithAllOption(builder, withAll);
        for (Object obj : objects)
        {
            String value = (String) obj;
            appendKeyValue(builder, value, value);
        }
        return builder.length() > 0 ? builder.substring(1) : builder.toString();
    }


    /**
     * Appends with all option.
     *
     * @param builder the builder
     * @param withAll the with all
     */
    private static void appendWithAllOption(StringBuilder builder, boolean withAll)
    {
        if (withAll)
        {
            builder.append(StringPool.COMMA);
            builder.append(StringPool.EQUAL);
            builder.append(ALL);
        }
    }


    /**
     * Returns the criteria based on map.
     *
     * @param objectMap the object map
     * @param withAll the with all
     * @return the criteria by map
     */
    public static String getCriteriaByMap(Map<String, String> objectMap, boolean withAll)
    {
        StringBuilder builder = new StringBuilder();
        appendWithAllOption(builder, withAll);
        for (Map.Entry<String, String> entry : objectMap.entrySet())
        {
            System.out.println(entry.getKey() + "/" + entry.getValue());
            appendKeyValue(builder, entry.getKey(), entry.getValue());
        }
        return builder.length() > 0 ? builder.substring(1) : builder.toString();
    }


    /**
     * Appends the key value.
     *
     * @param builder the builder
     * @param key the key
     * @param value the value
     */
    private static void appendKeyValue(StringBuilder builder, String key, String value)
    {
        builder.append(StringPool.COMMA);
        builder.append(key);
        builder.append(StringPool.EQUAL);
        builder.append(value);
    }
}
