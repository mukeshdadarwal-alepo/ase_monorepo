package com.alepo.se.administrator.datatable.list;

import com.google.gson.Gson;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;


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
        if (resultQuery.contains("group by"))
        {
            resultQuery = resultQuery.split("group by")[0];
        }
        resultQuery = "select count(*) from" + resultQuery.split("from")[1];
        return resultQuery.trim();
    }
}