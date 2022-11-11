package com.alepo.se.administrator.datatable.list;

import java.util.Collection;


public class DatatableUtil
{

    /**
     * Checks if is collection empty.
     *
     * @param collection the collection
     * @return true, if is collection empty
     */
    private static boolean isCollectionEmpty(Collection<?> collection)
    {
        if (collection == null || collection.isEmpty())
        {
            return true;
        }
        return false;
    }


    /**
     * Checks if is object empty.
     *
     * @param object the object
     * @return true, if is object empty
     */
    public static boolean isObjectEmpty(Object object)
    {
        if (object == null)
            return true;
        else if (object instanceof String)
        {
            if (((String) object).trim().length() == 0)
            {
                return true;
            }
        }
        else if (object instanceof Collection)
        {
            return isCollectionEmpty((Collection<?>) object);
        }
        return false;
    }


    public static String getCountQuery(String resultQuery)
    {
        if (resultQuery.contains("order by"))
        {
            resultQuery = resultQuery.split("order by")[0];
        }
        else if (resultQuery.contains("ORDER BY"))
        {
            resultQuery = resultQuery.split("ORDER BY")[0];
        }
        if (resultQuery.contains("group by"))
        {
            resultQuery = resultQuery.split("group by")[0];
        }
        else if (resultQuery.contains("GROUP BY"))
        {
            resultQuery = resultQuery.split("GROUP BY")[0];
        }
        if (resultQuery.contains(" from "))
        {
            resultQuery = "select count(*) from " + resultQuery.split("from")[1];
        }
        else if (resultQuery.contains(" FROM "))
        {
            resultQuery = "select count(*) from " + resultQuery.split(" FROM ")[1];
        }
        resultQuery = resultQuery.replaceFirst("SELECT_CLAUSE", "1");
        return resultQuery.trim();
    }
}