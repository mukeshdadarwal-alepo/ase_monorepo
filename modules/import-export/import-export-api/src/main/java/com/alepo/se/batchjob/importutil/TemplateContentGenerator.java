package com.alepo.se.batchjob.importutil;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.ClassName;
import com.liferay.portal.kernel.service.ClassNameLocalServiceUtil;
import com.alepo.se.administrator.conf.ConfUtil;


public class TemplateContentGenerator
{

    private static Log logger = LogFactoryUtil.getLog(TemplateContentGenerator.class);
    private static Map<String, String> entityClassMap_ = new HashMap<String, String>();
    private static final int CSV_FORMAT = 0;
    private static final int TXT_FORMAT = 1;
    private static final String COMMA_DELIMITER = ",";
    private static final String START_IP = "StartIp";
    private static final String END_IP = "EndIp";
    private static final String IP = "Ip";
    private static final String DEFAULT_GATEWAY = "DefaultGateway";

    public static String parseColumnList(String tableName, List<String> columnList) throws Exception
    {
        StringBuilder returnString = new StringBuilder();
        Map<String, String> allColumns = columnNameList(tableName);
        for (Iterator iterator = columnList.iterator(); iterator.hasNext();)
        {
            String columnName = (String) iterator.next();
            // logger.debug("Column Name : " + columnName);
            if (columnName.split("=").length == 2)
            {
                returnString.append("@" + columnName + "@");
            }
            else
            {
                returnString.append("@" + parseDataType(allColumns.get(columnName)) + columnName + "@");
            }
            if (iterator.hasNext())
            {
                returnString.append(",");
            }
        }
        // logger.debug("Parsed Column List : " + returnString.toString());
        return returnString.toString();
    }


    public static List<String> fetchTables()
    {
        List<String> tablesList = new ArrayList<String>();
        try
        {
            DynamicQuery dynamicQuery = ClassNameLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.ilike("value", "%aaa.ems.server.model%"))
                    .setProjection(ProjectionFactoryUtil.property("value"));
            List<Object> entityList = (List) ClassNameLocalServiceUtil.dynamicQuery(dynamicQuery);
            for (Object entity : entityList)
            {
                try
                {
                    String entitySimpleName = entity.toString().substring(entity.toString().lastIndexOf(".") + 1, entity.toString().length());
                    Class<?> entityClass = Class.forName("com.alepo.aaa.ems.server.model.impl." + entitySimpleName + "ModelImpl");
                    Field tableColumnField = entityClass.getDeclaredField("TABLE_NAME");
                    tableColumnField.setAccessible(true);
                    String tableName = (String) tableColumnField.get(null);
                    tablesList.add(tableName);
                    entityClassMap_.put(tableName, entitySimpleName);
                }
                catch (ClassNotFoundException ce)
                {
                    logger.error(ce.getMessage());
                }
            }
        }
        catch (Exception e)
        {
            logger.warn(e.getMessage());
            logger.error(e);
        }
        return tablesList;
    }


    public static List<String> fetchTablesModelClasses()
    {
        List<String> tablesList = new ArrayList<String>();
        try
        {
            DynamicQuery dynamicQuery = ClassNameLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.ilike("value", "%aaa.ems.server.model%"))
                    .setProjection(ProjectionFactoryUtil.property("value"));
            List<Object> entityList = (List) ClassNameLocalServiceUtil.dynamicQuery(dynamicQuery);
            for (Object entity : entityList)
            {
                String entitySimpleName = entity.toString().substring(entity.toString().lastIndexOf(".") + 1, entity.toString().length());
                tablesList.add(entitySimpleName);
            }
        }
        catch (Exception e)
        {
            logger.warn(e.getMessage());
            logger.error(e);
        }
        return tablesList;
    }


    public static String getCaseSesitiveModelClass(String tableName)
    {
        logger.debug("entering getCaseSesitiveDBModelClass. tableName : " + tableName);
        String modelClassName = "";
        List<String> tablesList = fetchTablesModelClasses();
        if (tablesList != null && tablesList.size() > 0 && tableName != null && !tableName.equalsIgnoreCase(""))
        {
            for (int i = 0; i < tablesList.size(); i++)
            {
                if (tableName.equalsIgnoreCase(tablesList.get(i)))
                {
                    modelClassName = tablesList.get(i);
                    break;
                }
            }
        }
        logger.debug("leaving getCaseSesitiveDBModelClass. modelClassName : " + modelClassName);
        return modelClassName;
    }


    public static String getDataType(Object i)
    {
        String dataType = "";
        try
        {
            Class<?> entity = Class.forName("java.sql.Types");
            Field[] fields = entity.getFields();
            for (int j = 0; j < fields.length; j++)
            {
                if (fields[j].get(null).equals(i))
                {
                    dataType = fields[j].getName();
                }
            }
        }
        catch (Exception e)
        {
            logger.warn(e.getMessage());
            logger.error(e);
            logger.debug(e);
        }
        return dataType;
    }


    public static String parseDataType(String dataType)
    {
        String parseDataType = "";
        if (dataType.equals("VARCHAR") || dataType.equals("VARCHAR2") || dataType.equals("CHAR2") || dataType.equals("CHAR")
                || dataType.equals("LONGNVARCHAR"))
        {
            parseDataType = "[S]";
        }
        else if (dataType.equals("INTEGER") || dataType.equals("DOUBLE") || dataType.equals("DECIMAL") || dataType.equals("NUMBER")
                || dataType.equals("TINYINT UNSIGNED"))
        {
            parseDataType = "[N]";
        }
        else if (dataType.equals("SMALLINT"))
        {
            parseDataType = "[B]";
        }
        else if (dataType.equals("TIMESTAMP"))
        {
            parseDataType = "[D]";
        }
        else if (dataType.equals("BIGINT"))
        {
            parseDataType = "[L]";
        }
        else
        {
            parseDataType = "[" + dataType.substring(0, 1) + "]";
        }
        return parseDataType;
    }


    public static Map<String, String> columnNameList(String tableName) throws Exception
    {
        Map<String, String> columnMap = new HashMap<String, String>();
        Class<?> entity = Class.forName("com.alepo.aaa.ems.server.model.impl." + entityClassMap_.get(tableName) + "ModelImpl");
        Field tableColumnField = entity.getDeclaredField("TABLE_COLUMNS");
        tableColumnField.setAccessible(true);
        Object[][] rows = (Object[][]) tableColumnField.get(null);
        for (Object[] row : rows)
        {
            // logger.debug("Field : " + row[0] + " DataType : " +
            // getDataType(row[1]) +
            // " Parsed Data Type : "
            // + parseDataType(getDataType(row[1])));
            columnMap.put(row[0].toString(), getDataType(row[1]));
        }
        return columnMap;
    }

    public static Map<String, String[]> parseInsertableData(String columnList, List<String> dataToInsert, int outputFormat) throws AlepoCustomException
    {
        String[] columns = shredDataType(columnList, true).split("\\,", -1);
        String[] dataValues = new String[dataToInsert.size()];
        String[] invalidDaaValues = null;
        Map<String, String[]> resultMap = new HashMap<String, String[]>();
        int j = 0;
        String delimiter = ConfUtil.getInstance().getKeyValue("[ImportTemplates]", "Delimiter",
                            "admin.conf");
        for (Iterator iterator = dataToInsert.iterator(); iterator.hasNext();)
        {
            String _data = (String) iterator.next();
            String[] _columnData = {};

            if (outputFormat == TXT_FORMAT) {
                _columnData = _data.split("\\" + delimiter, -1);
            } else {
                _columnData = _data.split("\\" + COMMA_DELIMITER, -1);
            }

            StringBuilder returnValuesString = new StringBuilder();
            boolean validBankRecordFlag = true;
            for (int i = 0; i < columns.length; i++)
            {
                try
                {
                    // code to check for valid banks
                    if (columns[i].contains("Bank") && null != _columnData[i] && _columnData[i].contains(":"))
                    {
                        String[] bankName = _columnData[i].split(":");
                        List<Object> bankList = CustomQueryLocalServiceUtil
                                .queryResultSet("Select * from banktypes where bankname = '" + bankName[0] + "'", null, null, null);
                        logger.debug("Bank List : " + bankList.toString());
                        if (bankList.size() == 0)
                        {
                            logger.debug("No Bank Defined with name - [" + bankName[0] + "]");
                            logger.debug("Record not imported - [" + _data + "]");
                            invalidDaaValues = _columnData;
                            validBankRecordFlag = false;
                            break;
                        }
                        else
                        {
                            List<Object> bankIndex = CustomQueryLocalServiceUtil
                                    .queryResultSet("Select banktypeindex from banktypes where bankname = '" + bankName[0] + "'", null, null, null);
                            _columnData[i] = _columnData[i].replaceAll(bankName[0], bankIndex.get(0).toString());
                            logger.debug("After replacing bank name with its index [" + _columnData[i] + "]");
                            validBankRecordFlag = true;
                        }
                    }
                }
                catch (SystemException e1)
                {
                    e1.printStackTrace();
                }
                if (columns[i].split("=").length == 2)
                {
                    if (_columnData[i].equals("") || _columnData[i].equals(" "))
                    {
                        _columnData[i] = columns[i].split("=")[1];
                    }
                }
                else
                {
                    if (getDataType(columnList.split(",")[i]).equalsIgnoreCase("[S]"))
                    {
                        if ((_columnData[i].startsWith("\"") && _columnData[i].endsWith("\"")))
                        {
                            _columnData[i] = _columnData[i].replace("\"", "\'");
                        }
                        else if (!_columnData[i].startsWith("\'") && !_columnData[i].endsWith("\'"))
                        {
                            String str = _columnData[i];
                            try
                            {
                                if (columns[i].equalsIgnoreCase("password"))
                                {
                                    EncoderAlgo algo = EncoderFactory.createAlgoFactory("com.alepo.product.ase.model.impl.PrePayCardsImpl");
                                    str = algo.encrypt(_columnData[i]) == null ? "" : algo.encrypt(_columnData[i]);
                                }
                            }
                            catch (Exception e)
                            {
                                // TODO: handle exception
                            }
                            _columnData[i] = "\'" + str + "\'";
                        }
                    }
                    else if (getDataType(columnList.split(",")[i]).startsWith("[D"))
                    {
                        // Code Added by Jayshree to support specific Db Format
                        String _dataType = getDataType(columnList.split(",")[i]);
                        if (_dataType.contains("{"))
                        {
                            String _dateFormat = columnList.substring(columnList.indexOf("{") + 1, columnList.indexOf("}"));
                            if (_dateFormat != null)
                                // earlier code _columnData[i] =
                                // AjaxHelper.getDbDateFormat(_columnData[i],
                                // _dateFormat);
                                _columnData[i] = AjaxHelper.getDbDateFormat(_columnData[i]);
                        }
                        else
                        {
                            if (!_columnData[i].startsWith("\'") && !_columnData[i].endsWith("\'"))
                            {
                                _columnData[i] = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(_columnData[i]));
                            }
                        }
                    }
                    else if (getDataType(columnList.split(",")[i]).equalsIgnoreCase("[I]"))
                    {
                        if (!_columnData[i].startsWith("\'") && !_columnData[i].endsWith("\'"))
                        {
                            _columnData[i] = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(_columnData[i]));
                        }
                    }
                }
                returnValuesString.append(_columnData[i]);

                if (i != columns.length - 1) {
                    if (outputFormat == TXT_FORMAT) {
                        returnValuesString.append(delimiter);
                    } else if (outputFormat == CSV_FORMAT) {
                        returnValuesString.append(COMMA_DELIMITER);
                    }
                }
            }
            if (validBankRecordFlag)
            {
                dataValues[j++] = returnValuesString.toString();
            }
        }
        resultMap.put("validDataValues", dataValues);
        if (invalidDaaValues != null)
        {
            resultMap.put("inValidDataValues", invalidDaaValues);
        }
        return resultMap;
    }


    public static String shredDataType(String columnList, boolean flag)
    {
        StringBuilder returnString = new StringBuilder();
        List<String> columns = Arrays.asList(columnList.split("\\,", -1));
        for (Iterator iterator = columns.iterator(); iterator.hasNext();)
        {
            String column = (String) iterator.next();
            // logger.debug("Column Name : " + column);
            if (column.replaceAll("@", "").split("=").length != 2)
            {
                returnString.append(
                        column.replaceAll("@", "").substring(column.replaceAll("@", "").indexOf("]") + 1, column.replaceAll("@", "").length()));
            }
            else
            {
                if (flag)
                {
                    returnString.append(column.replaceAll("@", ""));
                }
                else
                {
                    returnString.append(column.replaceAll("@", "").split("=")[0]);
                }
            }
            if (iterator.hasNext())
            {
                returnString.append(",");
            }
        }
        // logger.debug("Column List : " + columnList +
        // "\nParsed Column List : " +
        // returnString.toString());
        return returnString.toString();
    }

    public static String getDataType(String columnName)
    {
        String actualColumName = columnName.replaceAll("@", "");
        if ((actualColumName.split("=").length != 2) && (actualColumName.indexOf("[") != -1))
        {
            return actualColumName.substring(actualColumName.indexOf("["), actualColumName.indexOf("]") + 1);
        }
        else
        {
            return actualColumName;
        }
    }

	/**
	 * Handles the export of group data by modifying certain column values based on
	 * the column type. This method processes the string value of a column depending
	 * on the column name and applies specific logic for different column types: -
	 * "AllowedAccessTypes": Converts a comma-separated list of access types into
	 * their respective names. - Columns containing "CustomNumField": Converts the
	 * string value to an integer representation. - "RemoteIp": Converts a numeric
	 * IP address to its string representation.
	 *
	 * @param stringValue The value of the column to be processed.
	 * @param column      The name of the column which determines the processing
	 *                    logic to be applied.
	 * @return The processed string value based on the column type.
	 */
	public static String handleGroupsExport(String stringValue, String column) {
		if (column.equalsIgnoreCase("AllowedAccessTypes")) {
			if (!stringValue.isEmpty()) {
				String[] accessTypes = stringValue.split(",");
				List<String> allowedAccessTypeNames = new ArrayList<String>();
				for (String accessType : accessTypes) {
					String allowedAccessTypeName = ConfUtil.getInstance().getKeyValue("[AllowedAccessTypes]",
							accessType.trim(), "admin.conf");
					if (allowedAccessTypeName != null && !allowedAccessTypeName.isEmpty()) {
						allowedAccessTypeNames.add(allowedAccessTypeName);
					}
				}
				String combinedAllowedAccessTypes = String.join(",", allowedAccessTypeNames);
				return combinedAllowedAccessTypes;
			}
		}
		if (column.toLowerCase().contains("customnumfield")) {
			stringValue = String.valueOf((int) Double.parseDouble(stringValue));
		}
		if (column.equalsIgnoreCase("RemoteIp")) {
            return convertIpAddress(stringValue);
		}
		return stringValue;
	}

	/**
	 * Handles the NAS export by converting the IP address if the column is "NasIP".
	 * 
	 * @param stringValue The string representation of a long integer that may
	 *                    represent an IP address.
	 * @param column      The name of the column that is being processed.
	 * @return The original string value or the converted IP address string if the
	 *         column is "NasIP".
	 */
	public static String handleNASExport(String stringValue, String column) {
		if (column.equalsIgnoreCase("NasIP")) {
            return convertIpAddress(stringValue);
		}
		return stringValue;
	}

	/**
	 * Converts and handles the export of AAA server IP addresses.
	 * 
	 * @param stringValue The string representation of the value to be processed.
	 *                    For the "Ip" column, this should be a numeric string
	 *                    representing an IP address.
	 * @param column      The name of the column being processed. If this is "Ip",
	 *                    the string value will be treated as an IP address.
	 * @return The processed string value. If the column is "Ip", returns the IP
	 *         address in dotted-decimal notation; otherwise, returns the original
	 *         string value.
	 */
	public static String handleAAAServersExport(String stringValue, String column) {
		if (column.equalsIgnoreCase("Ip")) {
            return convertIpAddress(stringValue);
		}
		return stringValue;
	}

	/**
	 * Handles the export of IP pool values by converting long integer
	 * representations of IP addresses to their corresponding string format for
	 * specified columns.
	 * 
	 * @param stringValue The string representation of the long integer IP address
	 *                    to be converted.
	 * @param column      The column name indicating whether the conversion should
	 *                    be applied. Supported columns are "StartIP", "EndIp", and
	 *                    "DefaultGateway".
	 * @return The string value of the IP address if the column matches the
	 *         specified names, otherwise the original stringValue.
	 */
	public static String handleIpPoolsExport(String stringValue, String column) {
		if (column.equalsIgnoreCase(START_IP) || column.equalsIgnoreCase(END_IP)
				|| column.equalsIgnoreCase(DEFAULT_GATEWAY)) {
            return convertIpAddress(stringValue);
		}
		return stringValue;
	}

    private static String convertIpAddress(String stringValue) {
        long ipAddress = Long.parseLong(stringValue);
        return CommonUtils.getInstance().convertIpToString(ipAddress);
    }
}
