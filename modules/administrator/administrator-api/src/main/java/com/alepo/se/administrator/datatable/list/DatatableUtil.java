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


/**
 * The DatatableUtil class provides static utility methods for common data table
 * operations. These operations include checking if objects or collections are empty,
 * generating count queries, and obtaining the total record count for a given query. It is
 * designed to assist in managing data retrieval and manipulation for database tables in a
 * consistent manner.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DatatableUtil
{

    /**
     * Determines whether a given collection is empty. This utility method is used
     * internally to check the emptiness of collections such as Lists, Sets, etc.
     *
     * @param collection The collection to check for emptiness.
     * @return true if the collection is empty or null; false otherwise.
     *
     * @AIGeneratedComment.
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
     * Checks if the provided object is empty. An object is considered empty if it is
     * null, its string representation is empty, or if it is a Collection or Map type, it
     * is empty.
     *
     * @param object The object to check for emptiness.
     * @return true if the object is empty; false otherwise.
     *
     * @AIGeneratedComment.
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


    /**
     * Generates a count query based on the provided result query. This method is
     * typically used to create a 'SELECT COUNT(*)' query that will return the number of
     * records that the resultQuery would return, without actually fetching the data.
     *
     * @param resultQuery The base query to derive the count query from.
     * @return A string representing the count query derived from the resultQuery.
     *
     * @AIGeneratedComment.
     */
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
            // Pattern to match the UNION clause and optional subsequent clauses.
            Pattern selectByColumns = Pattern.compile("UNION select(.*?)from ", Pattern.CASE_INSENSITIVE);
            Matcher selectClauseByCoulmnsMatcher = selectByColumns.matcher(resultQuery);
            if (selectClauseByCoulmnsMatcher.find())
            {
                String rowCountSubquery = "SELECT COUNT(*) FROM (" + resultQuery + ") AS subquery";
                return rowCountSubquery;
            }
            if (groupByMatcher.find())
            {
                // Extract the columns listed in the GROUP BY clause.
                String groupByColumns = groupByMatcher.group(1).trim();
                // Construct the count query by replacing the SELECT clause with
                // COUNT(DISTINCT
                // columns) and keeping the rest of the query.
                String countQuery = resultQuery.substring(0, selectClauseMatcher.start(1)) + " COUNT(DISTINCT " + groupByColumns + ") "
                        + resultQuery.substring(selectClauseMatcher.end(1));
                // Remove the GROUP BY clause from the count query.
                countQuery = countQuery.replaceFirst("(?i)group\\s+by.*?(order by|having|where|limit|$)", "$1").trim();
                return countQuery;
            }
            else
            {
                // If no GROUP BY clause is found, replace the SELECT clause with
                // COUNT(*).
                if (resultQuery.toLowerCase().contains("select distinct"))
                {
                    return "SELECT COUNT(*) FROM (" + resultQuery + ") AS subquery";
                }
                else
                {
                    return selectClauseMatcher.replaceFirst("select count(*) from ");
                }
            }
        }
        return resultQuery;
    }


    /**
     * Calculates the total number of records resulting from a database query. This static
     * method takes a query identifier and a modified query string, executes the new
     * query, and returns the count of records.
     *
     * @param queryId The identifier of the original query.
     * @param newQuery The modified query string to execute.
     * @return The total count of records from the result of the new query.
     * @throws SystemException If there is a system-level error during query execution.
     * @throws QueryNotFoundException If the query identified by queryId is not found.
     *
     * @AIGeneratedComment.
     */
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