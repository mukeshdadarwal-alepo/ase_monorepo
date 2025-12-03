package com.alepo.se.batchjob.importutil.export.ems;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;


/**
 * A utility class for processing data during export operations with specific handling for
 * different entities. This class provides methods to format IP addresses, access types,
 * and custom numeric fields for Groups, NAS, AAA Servers, and IP Pools. It works in
 * conjunction with CommonUtils and ConfUtil for data conversion and configuration
 * access. @AIGeneratedComment.
 */
public final class ExportDataProcessor
{

    private static final String START_IP = "StartIp";
    private static final String END_IP = "EndIp";
    private static final String IP = "Ip";
    private static final String DEFAULT_GATEWAY = "DefaultGateway";


    /**
     * Private constructor to prevent instantiation of this utility class.
     * ExportDataProcessor is a static utility class and should not be
     * instantiated. @AIGeneratedComment.
     */
    private ExportDataProcessor()
    {
    }


    /**
     * Handles the export of group-related data based on the specified column. This method
     * processes the given string value according to the column type: - If the column is
     * "AllowedAccessTypes", it converts the access types into their respective names from
     * the configuration. - If the column contains "customnumfield", it converts the
     * string value to an integer. - If the column is "RemoteIp", it converts the IP
     * address to its numerical representation.
     * 
     * @param stringValue The value to be processed.
     * @param column The name of the column that determines the processing logic.
     * @return The processed string value based on the column type. @AIGeneratedComment.
     */
    public static String handleGroupsExport(String stringValue, String column)
    {
        if (column.equalsIgnoreCase("AllowedAccessTypes"))
        {
            if (!stringValue.isEmpty())
            {
                String[] accessTypes = stringValue.split(",");
                List<String> allowedAccessTypeNames = new ArrayList<String>();
                for (String accessType : accessTypes)
                {
                    String allowedAccessTypeName = ConfUtil.getInstance().getKeyValue("[AllowedAccessTypes]", accessType.trim(), "admin.conf");
                    if (allowedAccessTypeName != null && !allowedAccessTypeName.isEmpty())
                    {
                        allowedAccessTypeNames.add(allowedAccessTypeName);
                    }
                }
                String combinedAllowedAccessTypes = String.join(",", allowedAccessTypeNames);
                return combinedAllowedAccessTypes;
            }
        }
        if (column.toLowerCase().contains("customnumfield"))
        {
            stringValue = String.valueOf((int) Double.parseDouble(stringValue));
        }
        if (column.equalsIgnoreCase("RemoteIp"))
        {
            return convertIpAddress(stringValue);
        }
        return stringValue;
    }


    /**
     * Handles the export of NAS-related data based on the specified column. This method
     * processes the given string value according to the column type: - If the column is
     * "NasIP", it converts the IP address to its numerical representation. - For other
     * columns, it returns the original string value.
     * 
     * @param stringValue The value to be processed.
     * @param column The name of the column that determines the processing logic.
     * @return The processed string value based on the column type. @AIGeneratedComment.
     */
    public static String handleNASExport(String stringValue, String column)
    {
        if (column.equalsIgnoreCase("NasIP"))
        {
            return convertIpAddress(stringValue);
        }
        return stringValue;
    }


    /**
     * Handles the export of AAA server-related data based on the specified column. This
     * method processes the given string value according to the column type: - If the
     * column is "Ip", it converts the IP address to its numerical representation. - For
     * other columns, it returns the original string value.
     * 
     * @param stringValue The value to be processed.
     * @param column The name of the column that determines the processing logic.
     * @return The processed string value based on the column type. @AIGeneratedComment.
     */
    public static String handleAAAServersExport(String stringValue, String column)
    {
        if (column.equalsIgnoreCase("Ip"))
        {
            return convertIpAddress(stringValue);
        }
        return stringValue;
    }


    /**
     * Handles the export of IP pool-related data based on the specified column. This
     * method processes the given string value according to the column type: - If the
     * column is "START_IP", "END_IP", or "DEFAULT_GATEWAY", it converts the IP address to
     * its numerical representation. - For other columns, it returns the original string
     * value.
     * 
     * @param stringValue The value to be processed.
     * @param column The name of the column that determines the processing logic.
     * @return The processed string value based on the column type. @AIGeneratedComment.
     */
    public static String handleIpPoolsExport(String stringValue, String column)
    {
        if (column.equalsIgnoreCase(START_IP) || column.equalsIgnoreCase(END_IP) || column.equalsIgnoreCase(DEFAULT_GATEWAY))
        {
            return convertIpAddress(stringValue);
        }
        return stringValue;
    }


    private static String convertIpAddress(String stringValue)
    {
        long ipAddress = Long.parseLong(stringValue);
        return CommonUtils.getInstance().convertIpToString(ipAddress);
    }
}
