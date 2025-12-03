package com.alepo.se.batchjob.importutil.export.ems;

import com.alepo.se.batchjob.importutil.export.ems.ExportDataProcessor;


/**
 * A utility class for formatting export data across different table types in the system.
 * This class handles custom formatting for Groups, NAS, AAA Servers, and IP Pools data
 * during export operations. It provides static utility methods and works with
 * ExportDataProcessor for specific formatting implementations. @AIGeneratedComment.
 */
public final class ExportDataUtils
{

    private static final int CUSTOM_QUERY = 1;


    /**
     * Private constructor to prevent instantiation of this utility class. ExportDataUtils
     * is a static utility class and should not be instantiated. @AIGeneratedComment.
     */
    private ExportDataUtils()
    {
    }


    /**
     * The method getExportValue processes the given value based on the query type and
     * table name. For CUSTOM_QUERY type, it formats the value according to specific
     * business logic defined for different table names.
     * <p>
     * This method supports several tables such as "Add/Update Group", "Add/Update NAS",
     * "Add AAAServers", "Update AAAServers", "Add IpPool", and "Update IpPool". Depending
     * on the table, the method delegates the formatting task to the appropriate helper
     * method.
     * </p>
     * 
     * @param queryType The type of query being processed. Expected to be CUSTOM_QUERY for
     *            formatting to take place.
     * @param tableName The name of the table for which the data is being processed.
     * @param column The column name within the table.
     * @param value The value to be formatted.
     * @return The formatted value if the query type is CUSTOM_QUERY and the table name
     *         matches one of the predefined cases; otherwise, the original value.
     * @AIGeneratedComment
     */
    public static String getExportValue(int queryType, String tableName, String column, String value)
    {
        if (queryType == CUSTOM_QUERY)
        {
            switch (tableName)
            {
                case "Add/Update Group" :
                    return formatGroupData(column, value);
                case "Add/Update NAS" :
                    return formatNasData(column, value);
                case "Add AAAServers" :
                case "Update AAAServers" :
                    return formatAAAServerData(column, value);
                case "Add IpPool" :
                case "Update IpPool" :
                    return formatIpPoolData(column, value);
                default :
                    break;
            }
        }
        return value;
    }


    private static String formatGroupData(String column, String value)
    {
        if (column.equalsIgnoreCase("AllowedAccessTypes") || column.toLowerCase().contains("customnumfield") || column.equalsIgnoreCase("RemoteIp"))
        {
            return ExportDataProcessor.handleGroupsExport(value, column);
        }
        return value;
    }


    private static String formatNasData(String column, String value)
    {
        if (column.equalsIgnoreCase("NasIP"))
        {
            return ExportDataProcessor.handleNASExport(value, column);
        }
        return value;
    }


    private static String formatAAAServerData(String column, String value)
    {
        if (column.equalsIgnoreCase("IP"))
        {
            return ExportDataProcessor.handleAAAServersExport(value, column);
        }
        return value;
    }


    private static String formatIpPoolData(String column, String value)
    {
        if (column.equalsIgnoreCase("StartIp") || column.equalsIgnoreCase("EndIp") || column.equalsIgnoreCase("DefaultGateway"))
        {
            return ExportDataProcessor.handleIpPoolsExport(value, column);
        }
        return value;
    }
}
