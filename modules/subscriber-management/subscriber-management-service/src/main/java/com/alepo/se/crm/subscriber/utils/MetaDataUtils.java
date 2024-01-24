/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.utils;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


/**
 * The class MetaDataUtils is used for meta-data parsing and writing.
 */
public final class MetaDataUtils
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(MetaDataUtils.class);


    /**
     * Instantiates a new meta data utils.
     */
    private MetaDataUtils()
    {
    }

    /**
     * Determines the enum column types.
     */
    public enum COLUMN_TYPES {
        /** The boolean. */
        BOOLEAN,
        /** The varchar. */
        VARCHAR,
        /** The timestamp. */
        TIMESTAMP,
        /** The integer. */
        INTEGER,
        /** The bigint. */
        BIGINT,
        /** The double. */
        DOUBLE,
        /** The float. */
        FLOAT
    }


    /**
     * Returns the column type.
     *
     * @param tableName the table name
     * @param columnName the column name
     * @return the column type
     * @throws ClassNotFoundException the class not found exception
     * @throws NoSuchFieldException the no such field exception
     * @throws IllegalAccessException the illegal access exception
     */
    // This method is being used to get data type of a DB table column.
    public static String getColumnType(String tableName, String columnName)
            throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException
    {
        Class<?> entity = Class.forName("com.alepo.se.crm.subscriber.model.impl." + tableName + "ModelImpl");
        Field tableColumnField = entity.getDeclaredField("TABLE_COLUMNS");
        tableColumnField.setAccessible(true);
        Object[][] rows = (Object[][]) tableColumnField.get(null);
        for (Object[] row : rows)
        {
            if (row[0].toString().equalsIgnoreCase(columnName))
            {
                String dataType = getDataType(row[1]);
                logger.trace("Field : " + row[0] + " DataType : " + dataType);
                return dataType;
            }
        }
        return "";
    }


    /**
     * Returns the data type.
     *
     * @param referenceObject the reference object
     * @return the data type
     */
    private static String getDataType(Object referenceObject)
    {
        if (referenceObject != null)
        {
            String dataType = StringPool.BLANK;
            try
            {
                Class<?> entity = Class.forName("java.sql.Types");
                Field[] fields = entity.getFields();
                for (int fieldIndex = 0; fieldIndex < fields.length; fieldIndex++)
                {
                    Object object = fields[fieldIndex].get(null);
                    if (referenceObject.equals(object))
                    {
                        dataType = fields[fieldIndex].getName();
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
        return null;
    }


    /**
     * Converts the value to column type.
     *
     * @param value the value
     * @param columnName the column name
     * @param tableName the table name
     * @return the object
     * @throws ClassNotFoundException the class not found exception
     * @throws NoSuchFieldException the no such field exception
     * @throws IllegalAccessException the illegal access exception
     * @throws SecurityException the security exception
     * @throws IllegalArgumentException the illegal argument exception
     */
    public static Object convertToColumnType(Object value, String columnName, String tableName)
            throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException
    {
        if (value != null && !value.toString().equals(""))
        {
            String columnTypeValue = getColumnType(tableName, String.valueOf(columnName));
            int index = COLUMN_TYPES.valueOf(columnTypeValue).ordinal();
            return getObject(index, value);
        }
        return null;
    }


    /**
     * Returns the object.
     *
     * @param index the index
     * @param value the value
     * @return the object
     */
    private static Object getObject(int index, Object value)
    {
        Object object = null;
        switch (index)
        {
            case 0 :
                object = Boolean.parseBoolean(value.toString());
                break;
            case 1 :
                object = String.valueOf(value);
                break;
            case 2 :
                object = GetterUtil.getDate(value.toString(), new SimpleDateFormat(new Date().toString(), Locale.getDefault()));
                break;
            case 3 :
                object = Integer.parseInt(value.toString());
                break;
            case 4 :
                object = Long.parseLong(value.toString());
                break;
            case 5 :
                object = Double.parseDouble(value.toString());
                break;
            case 6 :
                object = Float.parseFloat(value.toString());
                break;
            default :
                object = String.valueOf(value);
                break;
        }
        return object;
    }
}
