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
 * The class TemplateHelper acts as a helper for creating templates.
 * 
 */
public class TemplateHelper
{

    private static Log logger = LogFactoryUtil.getLog(TemplateHelper.class);
    private static final int BUILD_QUERY = 0;
	private static final int CUSTOM_QUERY = 1;
    private static final int CSV_FORMAT = 0;
    private static final String COMMA_DELIMITER = ",";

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


    public static List<String> tplReader(String fileName)
    {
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
    /*
     * public static Map<String, String[]> importData(String tableName, String columnList,
     * List<String> valueList) throws Exception { String[] invalidDatavalues = null;
     * Map<String, String[]> resultMap = new HashMap<String, String[]>(); if
     * (TemplateValidator.validateDataFile(columnList, valueList)) {
     * logger.debug("Data validated with template defined"); try { Map<String, String[]>
     * allDataValues = TemplateContentGenerator.parseInsertableData(columnList,
     * valueList); logger.debug("Column list : " +
     * TemplateContentGenerator.shredDataType(columnList, false)); int returnCode =
     * CustomQueryLocalServiceUtil.executeInsert(tableName,
     * TemplateContentGenerator.shredDataType(columnList, false),
     * allDataValues.get("validDataValues")); logger.debug(returnCode +
     * " records successfully imported"); if (allDataValues.get("inValidDataValues") !=
     * null) { invalidDatavalues = allDataValues.get("inValidDataValues"); } String[]
     * errorCode = {returnCode + ""}; resultMap.put("errorCode", errorCode); if
     * (invalidDatavalues != null) { resultMap.put("invalidRecords", invalidDatavalues); }
     * return resultMap; } catch (Exception e) { logger.warn(e.getMessage());
     * logger.error(e); logger.debug(e); } } else {
     * logger.debug("Data validation failed with template defined"); throw new
     * Exception("Data validation failed with template defined"); } return resultMap; }
     */
    public static List<String> parseDataContent(List dataContent, boolean flag, int columnNumbers, String parsingChar)
    {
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


    public static Map<String, String[]> generateDataMap(String columnList, List<String> fileData) throws Exception
    {
        Map<String, String[]> returnDataMap = new HashMap<String, String[]>();
        if (TemplateValidator.validateDataFile(columnList, fileData))
        {
            String[] columns = TemplateContentGenerator.shredDataType(columnList, false).split("\\,", -1);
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


    public static String buildQuery(String tableName, String columnList, String whereclause)
    {
        if ((StringUtils.isEmpty(whereclause)))
        {
            return "Select " + columnList + " from " + tableName;
        }
        return "Select " + columnList + " from " + tableName + " where " + whereclause;
    }


    public static List<String> exportData(String tableName, String columnList, String whereclause) throws Exception, SystemException
    {
        return exportData(tableName, columnList, whereclause, 0, 10000, BUILD_QUERY);
    }


    public static List<String> exportData(String tableName, String columnList, String whereclause, int start, int maxLimit, int queryType)
            throws Exception, SystemException
    {
        List<String> returnList = new ArrayList<String>();
		String customQuery = "";

		if (queryType == BUILD_QUERY) {
			customQuery = buildQuery(tableName, columnList, whereclause);
		} else if (queryType == CUSTOM_QUERY) {
			customQuery = SqlQueriesUtil.getInstance().getQuery(tableName) + " where " + whereclause;
			String baseQuery = "SELECT %s FROM (%s) as subquery";
			customQuery = String.format(baseQuery, columnList, customQuery);
		}

        logger.debug("custom query form " + customQuery);
		List<Object> exportData = new ArrayList<Object>();
		try {
			exportData = CustomQueryLocalServiceUtil.queryResultSet(customQuery, start, maxLimit);
		} catch (SystemException e) {
            logger.error("Error executing custom query: " + e.getMessage(), e);
			returnList = null;
			return returnList;
		}
		String[] columns = columnList.split(COMMA_DELIMITER);
		String delimiter = ConfUtil.getInstance().getKeyValue("[ImportTemplates]", "Delimiter", "admin.conf");
        for (Iterator iterator = exportData.iterator(); iterator.hasNext();)
        {
            Object valueString = (Object) iterator.next();
            List<String> forCommaIssue = new ArrayList<String>();
            if (valueString.getClass().isArray())
            {
                Object[] values = (Object[]) valueString;
                int index = 0;
                for (Object object : values)
                {
                    String stringValue = String.valueOf(object);
                    if(queryType == BUILD_QUERY && stringValue.contains(",")){
                        stringValue = stringValue.replaceAll(",", " ");
                    } else if(queryType == CUSTOM_QUERY){
                        stringValue = getExportValue(queryType, tableName, columns[index], stringValue);
                    }
                    forCommaIssue.add(stringValue);
                    index++;
                }
                if (queryType == BUILD_QUERY) {
                    returnList.add(StringUtils.join(forCommaIssue, COMMA_DELIMITER));
                }
                else if(queryType == CUSTOM_QUERY) {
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
     * The method getExportValue processes the given value based on the query type and table name.
     * For CUSTOM_QUERY type, it formats the value according to specific business logic defined for different table names.
     * 
     * <p>This method supports several tables such as "Add/Update Group", "Add/Update NAS", "Add AAAServers", 
     * "Update AAAServers", "Add IpPool", and "Update IpPool". Depending on the table, the method delegates 
     * the formatting task to the appropriate helper method.</p>
     * 
     * @param queryType The type of query being processed. Expected to be CUSTOM_QUERY for formatting to take place.
     * @param tableName The name of the table for which the data is being processed.
     * @param column The column name within the table.
     * @param value The value to be formatted.
     * @return The formatted value if the query type is CUSTOM_QUERY and the table name matches one of the predefined cases; otherwise, the original value.
     * @AIGeneratedComment
     */
	private static String getExportValue(int queryType, String tableName, String column, String value) {
		if (queryType == CUSTOM_QUERY) {
			switch (tableName) {
			case "Add/Update Group":
				return formatGroupData(column, value);
			case "Add/Update NAS":
				return formatNasData(column, value);
			case "Add AAAServers":
			case "Update AAAServers":
				return formatAAAServerData(column, value);
			case "Add IpPool":
			case "Update IpPool":
				return formatIpPoolData(column, value);
			default:
				break;
			}
		}
		return value;
	}

	private static String formatGroupData(String column, String value) {
		if (column.equalsIgnoreCase("AllowedAccessTypes") || column.toLowerCase().contains("customnumfield")
				|| column.equalsIgnoreCase("RemoteIp")) {
			return TemplateContentGenerator.handleGroupsExport(value, column);
		}
		return value;
	}

	private static String formatNasData(String column, String value) {
		if (column.equalsIgnoreCase("NasIP")) {
			return TemplateContentGenerator.handleNASExport(value, column);
		}
		return value;
	}

	private static String formatAAAServerData(String column, String value) {
		if (column.equalsIgnoreCase("IP")) {
			return TemplateContentGenerator.handleAAAServersExport(value, column);
		}
		return value;
	}

	private static String formatIpPoolData(String column, String value) {
		if (column.equalsIgnoreCase("StartIp") || column.equalsIgnoreCase("EndIp")
				|| column.equalsIgnoreCase("DefaultGateway")) {
			return TemplateContentGenerator.handleIpPoolsExport(value, column);
		}
		return value;
	}
}
