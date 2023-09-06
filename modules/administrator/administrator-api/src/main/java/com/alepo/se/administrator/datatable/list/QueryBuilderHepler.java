package com.alepo.se.administrator.datatable.list;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class QueryBuilderHepler
{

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
