package com.alepo.se.batchjob.importutil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;


/**
 * Provides utility methods for handling template files, including reading, writing, and
 * purging operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class TemplateHelper
{

    private static Log logger = LogFactoryUtil.getLog(TemplateHelper.class);
    private static final int BUILD_QUERY = 0;
    private static final int CUSTOM_QUERY = 1;
    private static final int CSV_FORMAT = 0;
    private static final String COMMA_DELIMITER = ",";


    /**
     * Writes a list of strings to a template file with the specified file name.
     *
     * @param fileName The name of the file to write to.
     * @param writingContent The content to be written to the file.
     *
     * @AIGeneratedComment.
     */
    public static void tplWriter(String fileName, List<String> writingContent)
    {
        String fileLocation = ConfUtil.get("tpl.file.location");
        logger.info("File Location defined in Portal-ext.properties : " + fileLocation);
        File fDirs = new File(fileLocation);
        boolean flag = fDirs.mkdirs();
        File f = new File(fileLocation + File.separator + fileName);
        if (fileLocation.endsWith(File.separator))
        {
            f = new File(fileLocation + fileName);
        }
        try
        {
            if (f.exists())
            {
                boolean isDelete = f.delete();
                if (isDelete)
                {
                    logger.info("File is deleted.");
                }
                boolean isNewFile = f.createNewFile();
                if (isNewFile)
                {
                    logger.info("New File is created.");
                }
            }
            FileUtils.writeContents(f, writingContent, true);
        }
        catch (IOException e)
        {
            logger.debug(e);
            logger.error(e);
            logger.warn(e.getMessage());
        }
    }


    /**
     * Reads the content of a template file and returns it as a list of strings.
     *
     * @param fileName The name of the file to read from.
     * @return A List of strings containing the file content.
     *
     * @AIGeneratedComment.
     */
    public static List<String> tplReader(String fileName)
    {
        // Initializes an ArrayList to hold the content read from a file.
        // @AIGeneratedComment.
        List<String> readContent = new ArrayList<String>();
        String fileLocation = ConfUtil.get("tpl.file.location");
        logger.info("File Location defined in Portal-ext.properties : " + fileLocation);
        File f = new File(fileLocation + File.separator + fileName);
        if (fileLocation.endsWith(File.separator))
        {
            f = new File(fileLocation + fileName);
        }
        try
        {
            readContent = FileUtils.readContents(f);
        }
        catch (IOException e)
        {
            logger.debug(e);
            logger.error(e);
            logger.warn(e.getMessage());
        }
        return readContent;
    }


    /**
     * Attempts to delete the template file with the specified file name.
     *
     * @param fileName The name of the file to be deleted.
     * @return True if the file was successfully deleted, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean purgeTpl(String fileName)
    {
        String fileLocation = ConfUtil.get("tpl.file.location");
        logger.info("File Location defined in Portal-ext.properties : " + fileLocation);
        File f = new File(fileLocation + File.separator + fileName);
        if (fileLocation.endsWith(File.separator))
        {
            f = new File(fileLocation + fileName);
        }
        if (f.exists())
        {
            return f.delete();
        }
        return false;
    }


    // TODO @Jitendra Jaware Please check
    /**
     * Parses the data content based on a specified parsing character and other
     * parameters. This method takes raw data content and parses it into individual data
     * strings, considering the number of columns and a flag that may alter the parsing
     * behavior.
     *
     * @param dataContent The raw data content to be parsed.
     * @param flag A boolean flag that may affect the parsing logic.
     * @param columnNumbers The number of columns to consider during parsing.
     * @param parsingChar The character used to split the data strings.
     * @return A list of parsed data strings.
     * @throws Exception If an error occurs during parsing.
     *
     * @AIGeneratedComment.
     */
    public static List<String> parseDataContent(List dataContent, boolean flag, int columnNumbers, String parsingChar)
    {
        /**
         * Initializes a list to store the parsed data content. This list is used to
         * accumulate the data strings that have been parsed based on a specific parsing
         * character.
         *
         * @AIGeneratedComment.
         */
        List<String> parsedDataContent = new ArrayList<String>();
        if (flag)
        {
            for (Iterator iterator = dataContent.iterator(); iterator.hasNext();)
            {
                String contentString = (String) iterator.next();
                for (int i = 0; i < columnNumbers; i++)
                {
                    contentString += parsingChar;
                }
                parsedDataContent.add(contentString);
            }
        }
        else
        {
            parsedDataContent = dataContent;
        }
        return parsedDataContent;
    }


    /**
     * Generates a map of column names to arrays of data extracted from file data. This
     * method processes the file data and organizes it into a map where each column name
     * from the column list is associated with an array of corresponding data values.
     *
     * @param columnList Comma-separated list of column names.
     * @param fileData List of file data strings to be processed.
     * @return A map with keys as column names and values as arrays of data strings.
     * @throws Exception If an error occurs during data mapping.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, String[]> generateDataMap(String columnList, List<String> fileData) throws Exception
    {
        /**
         * Initializes a map to store column data arrays associated with their respective
         * column names. This map is used to return the processed data where each column
         * name is mapped to an array of values.
         *
         * @AIGeneratedComment.
         */
        Map<String, String[]> returnDataMap = new HashMap<String, String[]>();
        if (TemplateValidator.validateDataFile(columnList, fileData))
        {
            String[] columns = TemplateContentGenerator.shredDataType(columnList, false).split("\\,", -1);
            /**
             * Initializes a two-dimensional array to store values from file data for each
             * column. This array is used to hold the data that will be processed and
             * mapped to the respective columns.
             *
             * @AIGeneratedComment.
             */
            String[][] valuesArray = new String[columns.length][fileData.size()];
            int j = 0;
            Map<String, String[]> allDataValues = TemplateContentGenerator.parseInsertableData(columnList, fileData, CSV_FORMAT);
            String[] dataRow = allDataValues.get("validDataValues");
            for (int k = 0; k < dataRow.length; k++)
            {
                String[] data = dataRow[k].split("\\,", -1);
                for (int i = 0; i < data.length; i++)
                {
                    valuesArray[i][j] = data[i];
                }
                logger.debug("Parsed Data Values : " + Arrays.toString(valuesArray));
                j++;
            }
            for (int i = 0; i < columns.length; i++)
            {
                returnDataMap.put(columns[i], valuesArray[i]);
            }
            logger.debug("Parsed Map : ");
            for (Iterator iterator = returnDataMap.keySet().iterator(); iterator.hasNext();)
            {
                String key = (String) iterator.next();
            }
        }
        else
        {
            logger.debug("Data validation failed with template defined");
            throw new Exception("Data validation failed with template defined");
        }
        return returnDataMap;
    }


    /**
     * Constructs a SQL query string based on the specified table name, column list, and
     * where clause. This method is used to dynamically generate a SQL query for data
     * retrieval operations.
     *
     * @param tableName The name of the database table to build the query for.
     * @param columnList Comma-separated list of columns to include in the query.
     * @param whereclause The WHERE clause to apply to the query.
     * @return A string representing the constructed SQL query.
     *
     * @AIGeneratedComment.
     */
    public static String buildQuery(String tableName, String columnList, String whereclause)
    {
        if ((StringUtils.isEmpty(whereclause)))
        {
            return "Select " + columnList + " from " + tableName;
        }
        return "Select " + columnList + " from " + tableName + " where " + whereclause;
    }


    /**
     * Exports data from a specified table based on the provided query parameters. This
     * method constructs a query to retrieve data from the table, applying the where
     * clause without pagination.
     *
     * @param tableName The name of the database table to export data from.
     * @param columnList Comma-separated list of columns to include in the export.
     * @param whereclause The WHERE clause to apply to the query.
     * @return A list of strings representing the exported data rows.
     * @throws Exception If an error occurs during the export process.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public static List<String> exportData(String tableName, String columnList, String whereclause) throws Exception, SystemException
    {
        return exportData(tableName, columnList, whereclause, 0, 10000, BUILD_QUERY);
    }


    /**
     * Exports data from a specified table based on the provided query parameters with
     * pagination support. This method constructs a query to retrieve data from the table,
     * applying the where clause, and limits the results based on start index and maximum
     * limit.
     *
     * @param tableName The name of the database table to export data from.
     * @param columnList Comma-separated list of columns to include in the export.
     * @param whereclause The WHERE clause to apply to the query.
     * @param start The starting index for result pagination.
     * @param maxLimit The maximum number of records to return.
     * @return A list of strings representing the exported data rows.
     * @throws Exception If an error occurs during the export process.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public static List<String> exportData(String tableName, String columnList, String whereclause, int start, int maxLimit, int queryType)
            throws Exception, SystemException
    {
        /**
         * Initializes a list to store strings that are to be returned by the method. This
         * list accumulates the processed data that will be the output of the method.
         *
         * @AIGeneratedComment.
         */
        List<String> returnList = new ArrayList<String>();
        String customQuery = "";
        if (queryType == BUILD_QUERY)
        {
            customQuery = buildQuery(tableName, columnList, whereclause);
        }
        else if (queryType == CUSTOM_QUERY)
        {
            customQuery = SqlQueriesUtil.getInstance().getQuery(tableName) + " where " + whereclause;
            String baseQuery = "SELECT %s FROM (%s) subquery";
            customQuery = String.format(baseQuery, columnList, customQuery);
        }
        logger.debug("custom query form " + customQuery);
        List<Object> exportData = new ArrayList<Object>();
        try
        {
            exportData = CustomQueryLocalServiceUtil.queryResultSet(customQuery, start, maxLimit);
        }
        catch (SystemException e)
        {
            logger.error("Error executing custom query: " + e.getMessage(), e);
            returnList = null;
            return returnList;
        }
        String[] columns = columnList.split(COMMA_DELIMITER);
        String delimiter = ConfUtil.getInstance().getKeyValue("[ImportTemplates]", "Delimiter", "admin.conf");
        for (Iterator iterator = exportData.iterator(); iterator.hasNext();)
        {
            Object valueString = (Object) iterator.next();
            /**
             * Temporary list to handle comma-related issues in data strings. This list is
             * used to temporarily store strings that are split incorrectly due to
             * embedded commas.
             *
             * @AIGeneratedComment.
             */
            List<String> forCommaIssue = new ArrayList<String>();
            if (valueString.getClass().isArray())
            {
                Object[] values = (Object[]) valueString;
                int index = 0;
                for (Object object : values)
                {
                    String stringValue = String.valueOf(object);
                    if (queryType == BUILD_QUERY && stringValue.contains(","))
                    {
                        stringValue = stringValue.replaceAll(",", " ");
                    }
                    else if (queryType == CUSTOM_QUERY)
                    {
                        stringValue = getExportValue(queryType, tableName, columns[index], stringValue);
                    }
                    forCommaIssue.add(stringValue);
                    index++;
                }
                if (queryType == BUILD_QUERY)
                {
                    returnList.add(StringUtils.join(forCommaIssue, COMMA_DELIMITER));
                }
                else if (queryType == CUSTOM_QUERY)
                {
                    returnList.add(StringUtils.join(forCommaIssue, delimiter));
                }
            }
            else
            {
                String values = String.valueOf(valueString);
                returnList.add(values);
            }
        }
        return returnList;
    }


    /**
     * The method getExportValue processes the given value based on the query type and
     * table name. For CUSTOM_QUERY type, it formats the value according to specific
     * business logic defined for different table names.
     * 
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
    private static String getExportValue(int queryType, String tableName, String column, String value)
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
            return TemplateContentGenerator.handleGroupsExport(value, column);
        }
        return value;
    }


    private static String formatNasData(String column, String value)
    {
        if (column.equalsIgnoreCase("NasIP"))
        {
            return TemplateContentGenerator.handleNASExport(value, column);
        }
        return value;
    }


    private static String formatAAAServerData(String column, String value)
    {
        if (column.equalsIgnoreCase("IP"))
        {
            return TemplateContentGenerator.handleAAAServersExport(value, column);
        }
        return value;
    }


    private static String formatIpPoolData(String column, String value)
    {
        if (column.equalsIgnoreCase("StartIp") || column.equalsIgnoreCase("EndIp") || column.equalsIgnoreCase("DefaultGateway"))
        {
            return TemplateContentGenerator.handleIpPoolsExport(value, column);
        }
        return value;
    }
}
