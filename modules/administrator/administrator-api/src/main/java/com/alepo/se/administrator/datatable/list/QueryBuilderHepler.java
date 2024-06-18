package com.alepo.se.administrator.datatable.list;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * The QueryBuilderHelper class provides utility methods for constructing and modifying
 * SQL queries.
 *
 * This class includes methods to replace or modify specific parts of an SQL query, such
 * as the SELECT clause or the GROUP_CONCAT function. These utilities facilitate the
 * generation of database-agnostic SQL code, enabling easier maintenance and better
 * compatibility across different database systems.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class QueryBuilderHepler
{

    /**
     * Modifies the SELECT clause of the provided SQL query using the given StringBuilder.
     * This method allows for dynamic construction of the SELECT part of an SQL statement,
     * enabling the inclusion of additional columns or calculations without altering the
     * rest of the query.
     *
     * @param query The original SQL query whose SELECT clause is to be modified.
     * @param selectClause A StringBuilder containing the new SELECT clause to be
     *            incorporated into the query.
     * @return The updated SQL query with the new SELECT clause.
     *
     * @AIGeneratedComment.
     */
    public static String replaceSelectClause(String query, StringBuilder selectClause)
    {
        // Compile a regular expression to match "select column1, column2 from"
        Pattern pattern = Pattern.compile("select(.*?)from", Pattern.CASE_INSENSITIVE);
        String modifiedQuery = query;
        // Use a Matcher to find the first occurrence of the regular expression
        Matcher matcher = pattern.matcher(query);
        if (matcher.find())
        {
            // Replace the matched substring with "select count(*) from"
            modifiedQuery = matcher.replaceFirst("select " + selectClause.toString() + "1 from");
        }
        // Output the modified query string
        System.out.println("Modified query: " + modifiedQuery);
        return modifiedQuery;
    }


    /**
     * Replaces the GROUP_CONCAT function in the provided SQL query with a
     * platform-specific equivalent. This method is particularly useful for adapting SQL
     * queries to run on databases that do not support the GROUP_CONCAT function natively.
     * It ensures cross-database compatibility for query execution.
     *
     * @param query The SQL query containing the GROUP_CONCAT function to be replaced.
     * @return A modified query string where GROUP_CONCAT has been replaced with an
     *         equivalent function.
     *
     * @AIGeneratedComment.
     */
    public static String replaceGroupConcat(String query)
    {
        Pattern IMPORT_PAGE_PATTERN1 = Pattern.compile("group_concat\\((.*?)\\)");
        Matcher matcher = IMPORT_PAGE_PATTERN1.matcher(query);
        String finalColumnName = "LISTAGG(REPL1, ',') WITHIN GROUP (ORDER BY REPL1) AS REPL2";
        if (matcher.find())
        {
            String queryReplSubString = matcher.group(0);
            System.out.println("queryReplSubString :" + queryReplSubString);
            // System.out.println();
            String columnName = matcher.group(1);
            String[] literalArray = columnName.split("\\.");
            String name = literalArray.length > 1 ? literalArray[1] : literalArray[0];
            finalColumnName = finalColumnName.replaceAll("REPL1", columnName).replaceAll("REPL2", name);
            query = query.replace(queryReplSubString, finalColumnName);
        }
        return query;
    }
}
