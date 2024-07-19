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
 * The MetaDataUtils class provides utility methods for interacting with database
 * metadata. It includes methods for data type conversion, column type retrieval, and
 * other metadata-related operations. This class serves as a helper for ensuring data
 * integrity and consistency with the database schema.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class MetaDataUtils
{

    private static Log logger = LogFactoryUtil.getLog(MetaDataUtils.class);


    /**
     * Private constructor to prevent instantiation of this utility class. MetaDataUtils
     * provides static methods and should not be instantiated or subclassed.
     *
     * @AIGeneratedComment.
     */
    private MetaDataUtils()
    {
    }

    /**
     * The COLUMN_TYPES enum defines the set of possible data types for columns in a
     * database. It provides a standardized representation of column types to be used
     * throughout the application when dealing with database operations.
     *
     * @AIGeneratedComment.
     */
    public enum COLUMN_TYPES {
        BOOLEAN, VARCHAR, TIMESTAMP, INTEGER, BIGINT, DOUBLE, FLOAT
    }


    /**
     * Fetches the data type of a specified column in a given table. This method is used
     * to retrieve the column type information from metadata for various operations such
     * as data validation, conversion, and querying.
     *
     * @param tableName The name of the table.
     * @param columnName The name of the column.
     * @return The data type of the column as a string.
     *
     * @AIGeneratedComment.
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
     * Determines the data type of the provided reference object. This method is used to
     * identify the type of an object for database operations and type conversions.
     *
     * @param referenceObject The object whose data type is to be determined.
     * @return A string representing the data type of the reference object.
     *
     * @AIGeneratedComment.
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
     * Converts the given value to the appropriate type as defined by the column type in
     * the specified table. This method ensures that data types are consistent with the
     * database schema when inserting or updating records.
     *
     * @param value The value to be converted.
     * @param columnName The name of the column whose type will guide the conversion.
     * @param tableName The name of the table where the column resides.
     * @return The converted object that aligns with the column's data type.
     *
     * @AIGeneratedComment.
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
     * Retrieves an object based on the provided index and value. This method is typically
     * used to access elements within a data structure, ensuring that the retrieval is
     * done safely by handling any necessary type conversions or checks.
     *
     * @param index The index at which the object is to be retrieved.
     * @param value The value used for additional processing or as a default if the index
     *            is invalid.
     * @return The retrieved object, or the provided value if the index is out of bounds.
     *
     * @AIGeneratedComment.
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
