package com.alepo.se.taglib.datatable;

import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;

import java.util.List;
import java.util.Map;


/**
 * The SearchCriteriasHelper class provides static utility methods for generating search
 * criteria strings. These methods are used to create query filters from various data
 * structures like lists and maps.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SearchCriteriasHelper
{

    private static final Object ALL = "All";


    /**
     * Generates a search criteria string from a list of objects using specified key and
     * value column names. This variant does not include an 'ALL' criterion and is used
     * for more specific filtering.
     *
     * @param objects the list of objects to derive the criteria from
     * @param keyColumnName the name of the column to use as the key
     * @param valueColumnName the name of the column to use as the value
     * @return a string representing the search criteria
     *
     * @AIGeneratedComment.
     */
    public static String getCriteriaByList(List<?> objects, String keyColumnName, String valueColumnName)
    {
        return getCriteriaByList(objects, keyColumnName, valueColumnName, true);
    }


    /**
     * Constructs a search criteria string from a list of objects using specified key and
     * value column names. If 'withAll' is true, an 'ALL' criterion is included. This is
     * useful for creating filter criteria from a list of database entities.
     *
     * @param objects the list of objects to derive the criteria from
     * @param keyColumnName the name of the column to use as the key
     * @param valueColumnName the name of the column to use as the value
     * @param withAll a boolean flag indicating whether to include an 'ALL' criterion
     * @return a string representing the search criteria
     *
     * @AIGeneratedComment.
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
     * Generates a search criteria string from a list of objects. The criteria are derived
     * from the objects' toString() representations. If 'withAll' is true, an 'ALL'
     * criterion is included.
     *
     * @param objects the list of objects to derive the criteria from
     * @param withAll a boolean flag indicating whether to include an 'ALL' criterion
     * @return a string representing the search criteria
     *
     * @AIGeneratedComment.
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
     * Appends an 'ALL' option to the StringBuilder if the withAll parameter is true. This
     * is used to modify search criteria to include all records when necessary.
     *
     * @param builder the StringBuilder to be modified
     * @param withAll a boolean flag indicating whether to append the 'ALL' option
     *
     * @AIGeneratedComment.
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
     * Constructs a search criteria string from a map of key-value pairs. If 'withAll' is
     * true, an additional 'ALL' criterion is included.
     *
     * @param objectMap a map containing the key-value pairs for criteria
     * @param withAll a boolean flag indicating whether to include an 'ALL' criterion
     * @return a string representing the search criteria
     *
     * @AIGeneratedComment.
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
     * Appends a key-value pair to the provided StringBuilder in the format 'key=value'.
     * This method is typically used to construct query strings or criteria expressions.
     *
     * @param builder the StringBuilder to which the key-value pair should be appended
     * @param key the key to append
     * @param value the value to append
     *
     * @AIGeneratedComment.
     */
    private static void appendKeyValue(StringBuilder builder, String key, String value)
    {
        builder.append(StringPool.COMMA);
        builder.append(key);
        builder.append(StringPool.EQUAL);
        builder.append(value);
    }
}
