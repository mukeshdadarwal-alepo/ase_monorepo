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


/**
 * The TemplateContentGenerator class is responsible for generating content based on
 * templates. It provides functionality to parse and replace placeholders with actual
 * data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class TemplateContentGenerator
{

    private static Log logger = LogFactoryUtil.getLog(TemplateContentGenerator.class);
    private static Map<String, Class<?>> entityClassMap_ = new HashMap<String, Class<?>>();
    private static final int CSV_FORMAT = 0;
    private static final int TXT_FORMAT = 1;
    private static final String COMMA_DELIMITER = ",";
    private static final String START_IP = "StartIp";
    private static final String END_IP = "EndIp";
    private static final String IP = "Ip";
    private static final String DEFAULT_GATEWAY = "DefaultGateway";


    /**
     * Parses a list of column names and generates a string representation for a specified
     * table.
     *
     * @param tableName The name of the table.
     * @param columnList The list of column names to parse.
     * @return A string representation of the column list.
     * @throws Exception if an error occurs during parsing.
     *
     * @AIGeneratedComment.
     */
    public static String parseColumnList(String tableName, List<String> columnList) throws Exception
    {
        // Creates a StringBuilder instance for constructing the return string.
        // @AIGeneratedComment.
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


    /**
     * Retrieves a list of all table names in the database.
     *
     * @return A list of table names.
     *
     * @AIGeneratedComment.
     */
    public static List<String> fetchTables()
    {
        // Initializes a list to store the names of tables.
        // @AIGeneratedComment.
        List<String> tablesList = new ArrayList<String>();
        try
        {
            DynamicQuery dynamicQuery = ClassNameLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.ilike("value", "com.alepo.se.%.model.%"))
                    .setProjection(ProjectionFactoryUtil.property("value"));
            List<Object> entityList = (List) ClassNameLocalServiceUtil.dynamicQuery(dynamicQuery);
            for (Object entity : entityList)
            {
                try
                {
                    String entitySimpleName = entity.toString().substring(entity.toString().lastIndexOf(".") + 1, entity.toString().length());
                    String entityPackageName = entity.toString().substring(0, entity.toString().lastIndexOf("."));
                    Class<?> entityClass = Class.forName(entityPackageName + ".impl." + entitySimpleName + "ModelImpl");
                    Field tableColumnField = entityClass.getDeclaredField("TABLE_NAME");
                    tableColumnField.setAccessible(true);
                    String tableName = (String) tableColumnField.get(null);
                    tablesList.add(tableName);
                    entityClassMap_.put(tableName, entityClass);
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


    /**
     * Fetches a list of model class names for all tables in the database.
     *
     * @return A list containing the model class names of the tables.
     *
     * @AIGeneratedComment.
     */
    public static List<String> fetchTablesModelClasses()
    {
        // Initializes a list to store the names of tables.
        // @AIGeneratedComment.
        List<String> tablesList = new ArrayList<String>();
        try
        {
            DynamicQuery dynamicQuery = ClassNameLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.ilike("value", "com.alepo.se.%.model.%"))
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


    /**
     * Retrieves the case-sensitive model class name for the specified table.
     *
     * @param tableName The name of the table for which the model class name is required.
     * @return The case-sensitive model class name corresponding to the given table name.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines the data type of the given object.
     *
     * @param i The object whose data type is to be determined.
     * @return A string representing the data type of the object.
     *
     * @AIGeneratedComment.
     */
    public static String getDataType(Object i)
    {
        String dataType = "";
        try
        {
            Class<?> entity = Class.forName("java.sql.Types");
            Field[] fields = entity.getFields();
            for (int j = 0; j < fields.length; j++)
            {
                if (fields[j].get(null) == (i))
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


    /**
     * Parses the provided data type string and returns a standardized version of it. This
     * method is typically used to normalize the data types obtained from the database
     * metadata.
     *
     * @param dataType The data type string to parse.
     * @return The parsed and standardized data type string.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a map of column names for a given table name in the database. This method
     * is used to obtain the schema details of a table to assist in various database
     * operations.
     *
     * @param tableName The name of the table for which the column names are to be
     *            retrieved.
     * @return A map where each key-value pair corresponds to a column name and its
     *         associated value as a string.
     * @throws Exception if there is an error accessing the database schema information.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, String> columnNameList(String tableName) throws Exception
    {
        // Creates a new HashMap to store the mapping of column names to their respective
        // values as Strings.
        // @AIGeneratedComment.
        Map<String, String> columnMap = new HashMap<String, String>();
        Class<?> entity = entityClassMap_.get(tableName);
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


    /**
     * Parses the data to be inserted into the database and organizes it into a map where
     * the column names are keys. This method is used to ensure that the data is correctly
     * formatted for insertion into the database.
     *
     * @param columnList A comma-separated list of column names.
     * @param dataToInsert A list of data values to be inserted corresponding to the
     *            column names.
     * @return A map with column names as keys and array of string values as the
     *         associated data to be inserted.
     * @throws AlepoCustomException if there is an error during data parsing.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, String[]> parseInsertableData(String columnList, List<String> dataToInsert, int outputFormat)
            throws AlepoCustomException
    {
        String[] columns = shredDataType(columnList, true).split("\\,", -1);
        // Initializes a new String array to hold the data values to be inserted, with the
        // size based on the dataToInsert list.
        // @AIGeneratedComment.
        String[] dataValues = new String[dataToInsert.size()];
        String[] invalidDaaValues = null;
        // Creates a new HashMap to store the result mapping of String keys to String
        // array values.
        // @AIGeneratedComment.
        Map<String, String[]> resultMap = new HashMap<String, String[]>();
        int j = 0;
        String delimiter = ConfUtil.getInstance().getKeyValue("[ImportTemplates]", "Delimiter", "admin.conf");
        for (Iterator iterator = dataToInsert.iterator(); iterator.hasNext();)
        {
            String _data = (String) iterator.next();
            String[] _columnData = {};
            if (outputFormat == TXT_FORMAT)
            {
                _columnData = _data.split("\\" + delimiter, -1);
            }
            else
            {
                _columnData = _data.split("\\" + COMMA_DELIMITER, -1);
            }
            // Initializes a new StringBuilder instance to build a string for return
            // values.
            // @AIGeneratedComment.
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
                if (i != columns.length - 1)
                {
                    if (outputFormat == TXT_FORMAT)
                    {
                        returnValuesString.append(delimiter);
                    }
                    else if (outputFormat == CSV_FORMAT)
                    {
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


    /**
     * Processes a list of column data types and optionally shreds them based on the flag
     * provided. This method is typically used to manipulate the data type information for
     * further processing.
     *
     * @param columnList A comma-separated list of column data types.
     * @param flag A boolean flag indicating whether to perform shredding of the data
     *            types.
     * @return A processed string based on the column data types and the flag.
     *
     * @AIGeneratedComment.
     */
    public static String shredDataType(String columnList, boolean flag)
    {
        // Initializes a new StringBuilder instance to build a return string.
        // @AIGeneratedComment.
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


    /**
     * Retrieves the data type of a specified column in the database.
     *
     * @param columnName The name of the column for which the data type is to be
     *            retrieved.
     * @return The data type of the column as a String.
     *
     * @AIGeneratedComment.
     */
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
     * Handles the export of group-related data based on the specified column.
     * 
     * This method processes the given string value according to the column type: - If the
     * column is "AllowedAccessTypes", it converts the access types into their respective
     * names from the configuration. - If the column contains "customnumfield", it
     * converts the string value to an integer. - If the column is "RemoteIp", it converts
     * the IP address to its numerical representation.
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
     * Handles the export of NAS-related data based on the specified column.
     * 
     * This method processes the given string value according to the column type: - If the
     * column is "NasIP", it converts the IP address to its numerical representation. -
     * For other columns, it returns the original string value.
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
     * Handles the export of AAA server-related data based on the specified column.
     * 
     * This method processes the given string value according to the column type: - If the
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
     * Handles the export of IP pool-related data based on the specified column.
     * 
     * This method processes the given string value according to the column type: - If the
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
