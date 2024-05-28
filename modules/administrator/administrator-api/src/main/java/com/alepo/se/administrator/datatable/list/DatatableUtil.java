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
        // Normalize the query string by replacing newline and carriage return
        resultQuery = resultQuery.replace("\n", " ").replace("\r", " ");
        // Pattern to match the SELECT clause up to the FROM clause.
        Pattern selectClausePattern = Pattern.compile("select(.*?)from ", Pattern.CASE_INSENSITIVE);
        Matcher selectClauseMatcher = selectClausePattern.matcher(resultQuery);
        if (selectClauseMatcher.find())
        {
            // Pattern to match the GROUP BY clause and optional subsequent clauses.
            Pattern groupByPattern = Pattern.compile("group\\s+by(.*?)(order by|having|limit|$)", Pattern.CASE_INSENSITIVE);
            Matcher groupByMatcher = groupByPattern.matcher(resultQuery);
            if (groupByMatcher.find())
            {
                // Extract the columns listed in the GROUP BY clause.
                String groupByColumns = groupByMatcher.group(1).trim();
                // Construct the count query by replacing the SELECT clause with COUNT(DISTINCT columns) and keeping the rest of the query.
                String countQuery = resultQuery.substring(0, selectClauseMatcher.start(1)) + " COUNT(DISTINCT " + groupByColumns + ") "
                        + resultQuery.substring(selectClauseMatcher.end(1));
                // Remove the GROUP BY clause from the count query.
                countQuery = countQuery.replaceFirst("(?i)group\\s+by.*?(order by|having|where|limit|$)", "$1").trim();
                return countQuery;
            }
            else
            {
                // If no GROUP BY clause is found, replace the SELECT clause with COUNT(*).
                return selectClauseMatcher.replaceFirst("select count(*) from ");
            }
        }
        return resultQuery;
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