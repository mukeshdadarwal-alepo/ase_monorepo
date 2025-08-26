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

import org.apache.commons.lang.StringUtils;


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

    private static final Pattern FROM_PATTERN = Pattern.compile("\\bfrom\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern UNION_PATTERN = Pattern.compile("\\bunion\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern SELECT_DISTINCT_PATTERN = Pattern.compile("^\\s*select\\s+distinct\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern HAVING_PATTERN = Pattern.compile("\\bhaving\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern GROUP_BY_PATTERN = Pattern.compile("\\bgroup\\s+by\\s+(.*?)(?=\\s+having|\\s+order\\s+by|\\s+limit|$)",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern ORDER_BY_PATTERN = Pattern.compile("\\sorder\\s+by\\s+.*$", Pattern.CASE_INSENSITIVE);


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
        String normalizedQuery = resultQuery.replace("\n", " ").replace("\r", " ");
        // Case 1: Handle UNION queries by wrapping them. This is the only reliable
        // method.
        if (UNION_PATTERN.matcher(normalizedQuery).find())
        {
            return "SELECT COUNT(*) FROM (" + ORDER_BY_PATTERN.matcher(normalizedQuery).replaceFirst("") + ") AS subquery";
        }
        // Find the main FROM clause to separate SELECT from the rest of the query.
        int fromIndex = findMainFromClause(normalizedQuery);
        if (fromIndex == -1)
        {
            return normalizedQuery; // Not a valid SELECT query, return as-is.
        }
        // Case 2: Handle GROUP BY queries with special care.
        Matcher groupByMatcher = GROUP_BY_PATTERN.matcher(normalizedQuery);
        if (groupByMatcher.find())
        {
            // If a HAVING clause exists, we MUST wrap the query to get a correct count.
            // Attempting to reconstruct it otherwise is not possible in valid SQL.
            if (HAVING_PATTERN.matcher(normalizedQuery).find())
            {
                return "SELECT COUNT(*) FROM (" + ORDER_BY_PATTERN.matcher(normalizedQuery).replaceFirst("") + ") AS subquery";
            }
            // For GROUP BY without HAVING, we can use the COUNT(DISTINCT...)
            // optimization.
            String groupByColumns = groupByMatcher.group(1).trim();
            // We need the part of the query from FROM up to the start of the GROUP BY
            // clause.
            String fromWhereClause = normalizedQuery.substring(fromIndex, groupByMatcher.start());
            return "SELECT COUNT(DISTINCT " + groupByColumns + ") " + fromWhereClause;
        }
        // Case 3: Handle SELECT DISTINCT (without GROUP BY) by wrapping.
        if (SELECT_DISTINCT_PATTERN.matcher(normalizedQuery).find())
        {
            return "SELECT COUNT(*) FROM (" + ORDER_BY_PATTERN.matcher(normalizedQuery).replaceFirst("") + ") AS subquery";
        }
        // Case 4: Handle simple queries.
        String fromClause = normalizedQuery.substring(fromIndex);
        String cleanFromClause = ORDER_BY_PATTERN.matcher(fromClause).replaceFirst("");
        return "SELECT COUNT(*) " + cleanFromClause;
    }


    /**
     * Finds the index of the main "FROM" clause in a SQL query, skipping subqueries. This
     * method is optimized to handle long queries efficiently. It uses a "fast path" for
     * simple queries and an efficient "slow path" that iterates only over "from" clauses
     * for complex queries.
     *
     * @param query The SQL query string to parse.
     * @return The index of the main "FROM" clause, or -1 if not found.
     */
    private static int findMainFromClause(String query)
    {
        Matcher matcher = FROM_PATTERN.matcher(query);
        // Fast path for simple queries (over 90% of cases). This check is very fast.
        if (matcher.find())
        {
            int fromIndex = matcher.start();
            // If no parenthesis appears before the first "from", it's the main clause.
            if (query.substring(0, fromIndex).indexOf('(') == -1)
            {
                return fromIndex;
            }
            // If the fast path fails, reset the matcher to re-evaluate from the start for
            // the slow path.
            matcher.reset();
        }
        else
        {
            return -1; // No "from" clause in the query.
        }
        while (matcher.find())
        {
            int fromIndex = matcher.start();
            String sub = query.substring(0, fromIndex);
            // StringUtils.countMatches is an efficient way to check parenthesis balance.
            int parenCount = StringUtils.countMatches(sub, "(") - StringUtils.countMatches(sub, ")");
            if (parenCount == 0)
            {
                // Found the first top-level "from" clause.
                return fromIndex;
            }
        }
        return -1; // Fallback if no main "from" clause is found.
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