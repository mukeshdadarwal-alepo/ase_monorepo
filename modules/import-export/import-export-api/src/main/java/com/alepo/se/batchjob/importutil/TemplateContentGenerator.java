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


public class TemplateContentGenerator
{

    private static Log logger = LogFactoryUtil.getLog(TemplateContentGenerator.class);
    private static Map<String, String> entityClassMap_ = new HashMap<String, String>();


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


    // public static Map<String, String[]> parseInsertableData(String columnList, List<String> dataToInsert) throws AlepoCustomException
    // {
    //     String[] columns = shredDataType(columnList, true).split("\\,", -1);
    //     String[] dataValues = new String[dataToInsert.size()];
    //     String[] invalidDaaValues = null;
    //     Map<String, String[]> resultMap = new HashMap<String, String[]>();
    //     int j = 0;
    //     for (Iterator iterator = dataToInsert.iterator(); iterator.hasNext();)
    //     {
    //         String _data = (String) iterator.next();
    //         String[] _columnData = _data.split("\\,", -1);
    //         StringBuilder returnValuesString = new StringBuilder();
    //         boolean validBankRecordFlag = true;
    //         for (int i = 0; i < columns.length; i++)
    //         {
    //             try
    //             {
    //                 // code to check for valid banks
    //                 if (columns[i].contains("Bank") && null != _columnData[i] && _columnData[i].contains(":"))
    //                 {
    //                     String[] bankName = _columnData[i].split(":");
    //                     List<Object> bankList = CustomQueryLocalServiceUtil
    //                             .queryResultSet("Select * from banktypes where bankname = '" + bankName[0] + "'", null, null, null);
    //                     logger.debug("Bank List : " + bankList.toString());
    //                     if (bankList.size() == 0)
    //                     {
    //                         logger.debug("No Bank Defined with name - [" + bankName[0] + "]");
    //                         logger.debug("Record not imported - [" + _data + "]");
    //                         invalidDaaValues = _columnData;
    //                         validBankRecordFlag = false;
    //                         break;
    //                     }
    //                     else
    //                     {
    //                         List<Object> bankIndex = CustomQueryLocalServiceUtil
    //                                 .queryResultSet("Select banktypeindex from banktypes where bankname = '" + bankName[0] + "'", null, null, null);
    //                         _columnData[i] = _columnData[i].replaceAll(bankName[0], bankIndex.get(0).toString());
    //                         logger.debug("After replacing bank name with its index [" + _columnData[i] + "]");
    //                         validBankRecordFlag = true;
    //                     }
    //                 }
    //             }
    //             catch (SystemException e1)
    //             {
    //                 e1.printStackTrace();
    //             }
    //             if (columns[i].split("=").length == 2)
    //             {
    //                 if (_columnData[i].equals("") || _columnData[i].equals(" "))
    //                 {
    //                     _columnData[i] = columns[i].split("=")[1];
    //                 }
    //             }
    //             else
    //             {
    //                 if (getDataType(columnList.split(",")[i]).equalsIgnoreCase("[S]"))
    //                 {
    //                     if ((_columnData[i].startsWith("\"") && _columnData[i].endsWith("\"")))
    //                     {
    //                         _columnData[i] = _columnData[i].replace("\"", "\'");
    //                     }
    //                     else if (!_columnData[i].startsWith("\'") && !_columnData[i].endsWith("\'"))
    //                     {
    //                         String str = _columnData[i];
    //                         try
    //                         {
    //                             if (columns[i].equalsIgnoreCase("password"))
    //                             {
    //                                 EncoderAlgo algo = EncoderFactory.createAlgoFactory("com.alepo.product.ase.model.impl.PrePayCardsImpl");
    //                                 str = algo.encrypt(_columnData[i]) == null ? "" : algo.encrypt(_columnData[i]);
    //                             }
    //                         }
    //                         catch (Exception e)
    //                         {
    //                             // TODO: handle exception
    //                         }
    //                         _columnData[i] = "\'" + str + "\'";
    //                     }
    //                 }
    //                 else if (getDataType(columnList.split(",")[i]).startsWith("[D"))
    //                 {
    //                     // Code Added by Jayshree to support specific Db Format
    //                     String _dataType = getDataType(columnList.split(",")[i]);
    //                     if (_dataType.contains("{"))
    //                     {
    //                         String _dateFormat = columnList.substring(columnList.indexOf("{") + 1, columnList.indexOf("}"));
    //                         if (_dateFormat != null)
    //                             // earlier code _columnData[i] =
    //                             // AjaxHelper.getDbDateFormat(_columnData[i],
    //                             // _dateFormat);
    //                             _columnData[i] = AjaxHelper.getDbDateFormat(_columnData[i]);
    //                     }
    //                     else
    //                     {
    //                         if (!_columnData[i].startsWith("\'") && !_columnData[i].endsWith("\'"))
    //                         {
    //                             _columnData[i] = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(_columnData[i]));
    //                         }
    //                     }
    //                 }
    //                 else if (getDataType(columnList.split(",")[i]).equalsIgnoreCase("[I]"))
    //                 {
    //                     if (!_columnData[i].startsWith("\'") && !_columnData[i].endsWith("\'"))
    //                     {
    //                         _columnData[i] = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(_columnData[i]));
    //                     }
    //                 }
    //             }
    //             returnValuesString.append(_columnData[i]);
    //             if (i != columns.length - 1)
    //             {
    //                 returnValuesString.append(",");
    //             }
    //         }
    //         if (validBankRecordFlag)
    //         {
    //             dataValues[j++] = returnValuesString.toString();
    //         }
    //     }
    //     resultMap.put("validDataValues", dataValues);
    //     if (invalidDaaValues != null)
    //     {
    //         resultMap.put("inValidDataValues", invalidDaaValues);
    //     }
    //     return resultMap;
    // }

    public static Map<String, String[]> parseInsertableData(String columnList, List<String> dataToInsert) throws AlepoCustomException
    {
        String[] columns = shredDataType(columnList, true).split("\\,", -1);
        String[] dataValues = new String[dataToInsert.size()];
        String[] invalidDaaValues = null;
        Map<String, String[]> resultMap = new HashMap<String, String[]>();
        int j = 0;
        for (Iterator iterator = dataToInsert.iterator(); iterator.hasNext();)
        {
            String _data = (String) iterator.next();
            String[] _columnData = _data.split("\\|", -1);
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
                    returnValuesString.append("|");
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
}
