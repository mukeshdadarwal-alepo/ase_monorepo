package com.alepo.se.workflow.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Utility class for handling SQL query placeholders.
 *
 * This class provides static methods to parse SQL queries, extract placeholders, and
 * replace them with actual values from a given input map. It is designed to facilitate
 * the construction and execution of dynamic SQL queries where the actual values are
 * determined at runtime.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class SQLQueryPlaceHolderUtil
{

    /**
     * Extracts variables from a given string content. This method is used to identify
     * placeholders within a string (typically an SQL query) that are to be replaced with
     * actual values. It helps in dynamically constructing the query by identifying the
     * parts that need substitution.
     *
     * @param contents The string from which variables are to be extracted.
     * @return A list of variables (placeholders) found within the contents.
     *
     * @AIGeneratedComment.
     */
    public static List<String> extractVariables(String contents)
    {
        List<String> variables = new ArrayList<String>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        for (Matcher m = pattern.matcher(contents); m.find(); variables.add(m.group(1)));
        return variables;
    }


    /**
     * Parses the SQL query and replaces its placeholders with values from the input map.
     * This method takes a query containing placeholders in a specific format and uses the
     * input map to substitute those placeholders with corresponding values. It is an
     * essential part of preparing dynamic SQL queries for execution.
     *
     * @param inputMap A map with keys corresponding to placeholders in the query and
     *            their respective values.
     * @param query The SQL query containing placeholders to be parsed.
     * @return The SQL query with placeholders replaced by values from the input map.
     *
     * @AIGeneratedComment.
     */
    public static String parseQueryPlaceHolders(Map<String, String> inputMap, String query)
    {
        List<String> extractVariables = extractVariables(query);
        return replaceVariablesFromInputMap(query, inputMap, extractVariables);
    }


    /**
     * Replaces placeholders in the given SQL query with corresponding values from the
     * input map. This method searches the query for placeholders, matches them with keys
     * in the input map, and replaces them with the associated values. It is used to
     * dynamically construct SQL queries with variable data.
     *
     * @param query The SQL query with placeholders to be replaced.
     * @param inputMap A map containing keys that match the placeholders in the query and
     *            values that should replace them.
     * @param extractVariables A list of placeholder variables extracted from the SQL
     *            query.
     * @return The modified SQL query with placeholders replaced by actual values from the
     *         input map.
     *
     * @AIGeneratedComment.
     */
    public static String replaceVariablesFromInputMap(String query, Map<String, String> inputMap, List<String> extractVariables)
    {
        String queryAfterReplace = query;
        for (String variable : extractVariables)
        {
            if (inputMap.containsKey(variable))
            {
                // Create the pattern with escaped brackets
                String pattern = "\\[" + Pattern.quote(variable) + "\\]";
                // Replace without using Matcher.quoteReplacement on the entire query
                queryAfterReplace = queryAfterReplace.replaceAll(pattern, Matcher.quoteReplacement(inputMap.get(variable)));
            }
        }
        return queryAfterReplace;
    }


    /**
     * Provides a new instance of StringBuilder. This method is a utility function to get
     * a fresh StringBuilder instance to be used for constructing strings efficiently in
     * other methods of this utility class.
     *
     * @return A new instance of StringBuilder.
     *
     * @AIGeneratedComment.
     */
    private static StringBuilder getStringBuilder()
    {
        return new StringBuilder();
    }
}
