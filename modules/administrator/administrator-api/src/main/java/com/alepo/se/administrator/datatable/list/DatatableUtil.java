package com.alepo.se.administrator.datatable.list;

import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.workflow.utils.context.QueryContextImpl;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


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
        // Compile a regular expression to match "select column1, column2 from"
        Pattern pattern = Pattern.compile("select(.*?)from ", Pattern.CASE_INSENSITIVE);
        String modifiedQuery = resultQuery;
        // Use a Matcher to find the first occurrence of the regular expression
        Matcher matcher = pattern.matcher(resultQuery.replace("\n", ""));
        if (matcher.find())
        {
            // Replace the matched substring with "select count(*) from"
            modifiedQuery = matcher.replaceFirst("select count(*) from ");
            // Output the modified query string
            System.out.println("Modified query: " + modifiedQuery);
        }
        return modifiedQuery;
    }


    public static long getTotalRecordsCount(String queryId, String newQuery) throws SystemException, QueryNotFoundException
    {
        QueryContext queryContext = new QueryContextImpl(queryId);
        queryContext.setCustomQuery(getCountQuery(newQuery));
        queryContext.setStartCount(0);
        queryContext.setMaxCount(1);
        List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(queryContext);
        return queryResultSet.isEmpty() ? 0 : ((Number) queryResultSet.get(0)).longValue();
    }
}