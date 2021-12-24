/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


// TODO: Auto-generated Javadoc
/**
 * The class SQLQueryPlaceHolderUtil is a utility class to extract, parse, replace and manage the SQL query place holder variables.
 */
public final class SQLQueryPlaceHolderUtil
{

    /**
     * Extracts the variable.
     * 
     * @param contents the contents
     * @return the list
     */
    public static List<String> extractVariables(String contents)
    {
        List<String> variables = new ArrayList<String>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        for (Matcher m = pattern.matcher(contents); m.find(); variables.add(m.group(1)));
        return variables;
    }


    /**
     * Parses the query place holder.
     *
     * @param inputMap the input map
     * @param query the query
     * @return the string
     */
    public static String parseQueryPlaceHolders(Map<String, String> inputMap, String query)
    {
        List<String> extractVariables = extractVariables(query);
        return replaceVariablesFromInputMap(query, inputMap, extractVariables);
    }


    /**
     * Replaces the variables from input map.
     *
     * @param query the query
     * @param inputMap the input map
     * @param extractVariables the extract variables
     * @return the string
     */
    public static String replaceVariablesFromInputMap(String query, Map<String, String> inputMap, List<String> extractVariables)
    {
        String queryAfterReplace = query;
        for (String variable : extractVariables)
        {
            if (inputMap.containsKey(variable))
            {
                queryAfterReplace = Matcher.quoteReplacement(queryAfterReplace).replaceAll(
                        getStringBuilder().append("\\[").append(variable).append("\\]").toString(), Matcher.quoteReplacement(inputMap.get(variable)));
            }
        }
        return queryAfterReplace;
    }


    /**
     * Returns the string builder.
     *
     * @return the string builder
     */
    private static StringBuilder getStringBuilder()
    {
        return new StringBuilder();
    }
}
